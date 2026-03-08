package com.smartdesk.smartdesk_agent.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class VectorStoreConfig {

    private final EmbeddingModel embeddingModel;

    @Bean
    public VectorStore vectorStore() {
        return new SimpleVectorStore(embeddingModel);
    }

    @PostConstruct
    public void loadDocuments() {
        log.info("📚 Loading knowledge base documents into VectorStore...");

        var documents = List.of(
                new Document(
                        "My work priorities for Q1 2025: " +
                                "1) Complete the SmartDesk AI project prototype. " +
                                "2) Write tech blog post about Spring AI and MCP. " +
                                "3) Review team performance and set Q2 OKRs.",
                        java.util.Map.of("source", "q1-priorities.txt", "category", "work")),
                new Document(
                        "SmartDesk project notes: " +
                                "The project uses Spring AI 1.0, Anthropic Claude as the LLM, " +
                                "and demonstrates all 6 phases of agentic AI development. " +
                                "Key technologies: Spring Boot 3.3, Model Context Protocol (MCP), " +
                                "Micrometer for observability, Spring Security for auth.",
                        java.util.Map.of("source", "project-notes.txt", "category", "technical")),
                new Document(
                        "Personal reminders: " +
                                "Team standup every Monday at 9am. " +
                                "1:1 with manager every other Wednesday. " +
                                "Submit timesheets by Friday 5pm. " +
                                "Coffee budget: $50/month.",
                        java.util.Map.of("source", "reminders.txt", "category", "personal")),
                new Document(
                        "Learning goals for 2025: " +
                                "Master Spring AI and agentic workflows. " +
                                "Build at least 3 production AI features. " +
                                "Complete AWS Solutions Architect certification. " +
                                "Read 12 technical books.",
                        java.util.Map.of("source", "learning-goals.txt", "category", "personal")));

        vectorStore().add(documents);
        log.info("✅ Loaded {} documents into VectorStore", documents.size());
    }
}
