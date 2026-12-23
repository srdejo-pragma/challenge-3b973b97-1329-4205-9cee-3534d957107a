package infrastructure.cache;

import java.time.Clock;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

/**
 * Cache en memoria con TTL, tope de entradas y "single-flight": si varios hilos piden la misma clave
 * a la vez, solo uno ejecuta la carga remota y los demas esperan su resultado. Los fallos no se cachean.
 */
public final class TtlCache<K, V> {

    private final Map<K, Entry<V>> entries = new ConcurrentHashMap<>();
    private final long ttlMillis;
    private final int maxEntries;
    private final Clock clock;
    private final AtomicLong hits = new AtomicLong();
    private final AtomicLong misses = new AtomicLong();
    private final AtomicLong evictions = new AtomicLong();

    public TtlCache(long ttlMillis, int maxEntries, Clock clock) {
        if (ttlMillis <= 0 || maxEntries <= 0) {
            throw new IllegalArgumentException("ttlMillis y maxEntries deben ser positivos");
        }
        this.ttlMillis = ttlMillis;
        this.maxEntries = maxEntries;
        this.clock = clock;
    }

    public V get(K key, Supplier<V> loader) {
        long now = clock.millis();
        Entry<V> fresh = new Entry<>(new CompletableFuture<>(), now + ttlMillis);
        Entry<V> current = entries.compute(key, (k, existing) ->
                existing != null && !existing.isExpired(now) ? existing : fresh);

        if (current != fresh) {
            hits.incrementAndGet();
            return await(current.future);
        }

        misses.incrementAndGet();
        try {
            V value = loader.get();
            fresh.future.complete(value);
            evictIfNeeded(now);
            return value;
        } catch (RuntimeException ex) {
            entries.remove(key, fresh);
            fresh.future.completeExceptionally(ex);
            throw ex;
        }
    }

    public void clear() {
        entries.clear();
    }

    public int size() {
        return entries.size();
    }

    public long hits() {
        return hits.get();
    }

    public long misses() {
        return misses.get();
    }

    public long evictions() {
        return evictions.get();
    }

    private V await(CompletableFuture<V> future) {
        try {
            return future.join();
        } catch (CompletionException ex) {
            if (ex.getCause() instanceof RuntimeException runtime) {
                throw runtime;
            }
            throw ex;
        }
    }

    private void evictIfNeeded(long now) {
        if (entries.size() <= maxEntries) {
            return;
        }
        entries.entrySet().removeIf(e -> {
            boolean expired = e.getValue().isExpired(now);
            if (expired) {
                evictions.incrementAndGet();
            }
            return expired;
        });
        while (entries.size() > maxEntries) {
            K oldest = null;
            long oldestExpiry = Long.MAX_VALUE;
            for (Map.Entry<K, Entry<V>> e : entries.entrySet()) {
                if (e.getValue().expiresAt < oldestExpiry) {
                    oldestExpiry = e.getValue().expiresAt;
                    oldest = e.getKey();
                }
            }
            if (oldest == null || entries.remove(oldest) == null) {
                break;
            }
            evictions.incrementAndGet();
        }
    }

    private record Entry<V>(CompletableFuture<V> future, long expiresAt) {
        boolean isExpired(long now) {
            return now >= expiresAt;
        }
    }
}
