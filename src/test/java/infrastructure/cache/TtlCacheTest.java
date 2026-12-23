package infrastructure.cache;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TtlCacheTest {

    private static class MutableClock extends Clock {
        final AtomicLong now = new AtomicLong(1_000);
        public java.time.ZoneId getZone() { return ZoneOffset.UTC; }
        public Clock withZone(java.time.ZoneId z) { return this; }
        public Instant instant() { return Instant.ofEpochMilli(now.get()); }
    }

    @Test
    void secondCallIsServedFromCacheAndExpiresAfterTtl() {
        MutableClock clock = new MutableClock();
        TtlCache<String, Integer> cache = new TtlCache<>(100, 10, clock);
        AtomicInteger loads = new AtomicInteger();

        cache.get("a", loads::incrementAndGet);
        cache.get("a", loads::incrementAndGet);
        assertEquals(1, loads.get());
        assertEquals(1, cache.hits());

        clock.now.addAndGet(150);
        assertEquals(2, cache.get("a", loads::incrementAndGet));
    }

    @Test
    void failuresAreNotCached() {
        TtlCache<String, Integer> cache = new TtlCache<>(1000, 10, Clock.systemUTC());
        assertThrows(IllegalStateException.class, () -> cache.get("a", () -> { throw new IllegalStateException("boom"); }));
        assertEquals(7, cache.get("a", () -> 7));
    }

    @Test
    void respectsMaxEntries() {
        TtlCache<Integer, Integer> cache = new TtlCache<>(10_000, 3, Clock.systemUTC());
        for (int i = 0; i < 10; i++) {
            cache.get(i, () -> 1);
        }
        assertEquals(3, cache.size());
    }
}
