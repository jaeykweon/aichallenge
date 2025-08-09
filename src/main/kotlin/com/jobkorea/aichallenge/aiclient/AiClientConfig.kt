package com.jobkorea.aichallenge.aiclient

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.client.advisor.api.Advisor
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AiClientConfig {

    @Bean
    fun simpleLoggerAdvisor(): SimpleLoggerAdvisor {
        return SimpleLoggerAdvisor()
    }

    @Bean
    fun chatClient(
        ollamaChatModel: OllamaChatModel,
        advisors: List<Advisor>,
    ): ChatClient {
        return ChatClient
            .builder(ollamaChatModel)
            .defaultAdvisors(advisors)
            .build()
    }
}
