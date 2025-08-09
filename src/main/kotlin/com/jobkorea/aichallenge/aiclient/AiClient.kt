package com.jobkorea.aichallenge.aiclient

import org.springframework.ai.chat.client.ChatClient
import org.springframework.stereotype.Component
import reactor.core.publisher.Flux

interface AiClient {
    fun answerWithStream(question: String): Flux<String>
}

@Component
class SimpleAiClient(
    private val chatClient: ChatClient
) : AiClient {

    override fun answerWithStream(question: String): Flux<String> {

        return chatClient
            .prompt()
            .user(question)
            .stream()
            .content()
    }
}