package com.smartdesk.smartdesk_agent.config;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(
            AnthropicChatModel anthropicChatModel,
            VectorStore vectorStore) {
        var chatMemory = new InMemoryChatMemory();

        return ChatClient.builder(anthropicChatModel)

                .defaultSystem("""
                        You are SmartDesk, a helpful personal assistant.
                        You help users manage their tasks, answer questions from their
                        personal knowledge base, and coordinate complex workflows.

                        Guidelines:
                        - Be concise and action-oriented.
                        - When creating or updating tasks, always confirm what you did.
                        - If asked to do something complex (research + summarize + save),
                          break it into clear steps and report progress.
                        - Today's date is always available via the DateTimeTool.
                        """)

                .defaultAdvisors(
                        new MessageChatMemoryAdvisor(chatMemory),
                        new QuestionAnswerAdvisor(vectorStore))

                .build();
    }
}
