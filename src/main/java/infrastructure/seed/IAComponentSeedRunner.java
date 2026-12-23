package infrastructure.seed;

import domain.model.IAComponent;
import domain.model.IAComponent.OptimizationStatus;
import domain.model.IAComponent.Resource;
import domain.model.IAComponent.ServiceInteraction;
import domain.model.IAComponent.ServiceInteraction.InteractionType;
import domain.port.IAComponentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class IAComponentSeedRunner implements CommandLineRunner {

    public static final UUID CHATBOT_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");
    public static final UUID RAG_FAQ_ID = UUID.fromString("22222222-2222-2222-2222-222222222222");

    private static final Logger logger = LoggerFactory.getLogger(IAComponentSeedRunner.class);

    private final IAComponentRepository repository;

    public IAComponentSeedRunner(IAComponentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        seed(chatbot());
        seed(ragFaq());
    }

    private void seed(IAComponent component) {
        if (repository.findById(component.id()).isPresent()) {
            logger.info("Seed omitido, ya existe el componente {}", component.name());
            return;
        }
        repository.save(component);
        logger.info("Seed insertado: {}", component.name());
    }

    private IAComponent chatbot() {
        return new IAComponent(
                CHATBOT_ID,
                "chatbot-langchain",
                "Chatbot de atencion al cliente fintech orquestado con LangChain sobre un LLM en Amazon Bedrock",
                List.of(
                        new Resource("chatbot-tokens", "LLM_TOKENS", 2_000_000, 1_450_000, "tokens/dia"),
                        new Resource("chatbot-memory", "MEMORY", 2048, 1700, "MB"),
                        new Resource("chatbot-cpu", "CPU", 2, 1.4, "vCPU")),
                List.of(
                        new ServiceInteraction("bedrock-llm", "https://mock.bedrock.local/invoke",
                                InteractionType.API_CALL, 900, 1200),
                        new ServiceInteraction("conversation-history", "jdbc:h2:mem:iadb",
                                InteractionType.DATABASE_QUERY, 1800, 15),
                        new ServiceInteraction("rag-faq", "internal:rag-faq",
                                InteractionType.API_CALL, 400, 350)),
                OptimizationStatus.NOT_OPTIMIZED);
    }

    private IAComponent ragFaq() {
        return new IAComponent(
                RAG_FAQ_ID,
                "rag-faq",
                "RAG de preguntas frecuentes: embeddings de documentos y busqueda en un vector store",
                List.of(
                        new Resource("rag-embedding-calls", "EMBEDDING_CALLS", 50_000, 41_000, "llamadas/dia"),
                        new Resource("rag-vectorstore", "STORAGE", 5120, 3900, "MB"),
                        new Resource("rag-memory", "MEMORY", 1024, 870, "MB")),
                List.of(
                        new ServiceInteraction("embedding-service", "https://mock.bedrock.local/embeddings",
                                InteractionType.API_CALL, 600, 180),
                        new ServiceInteraction("vector-store", "https://mock.vectorstore.local/search",
                                InteractionType.API_CALL, 400, 90),
                        new ServiceInteraction("faq-documents", "file:/data/faq",
                                InteractionType.FILE_IO, 20, 40)),
                OptimizationStatus.NOT_OPTIMIZED);
    }
}
