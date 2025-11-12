package org.delyo

import ai.koog.agents.core.agent.AIAgent
import ai.koog.prompt.executor.clients.google.GoogleModels
import ai.koog.prompt.executor.llms.all.simpleGoogleAIExecutor
import kotlinx.coroutines.runBlocking
import org.delyo.config.LocalProperties

fun main() {
    runBlocking {
        val apiKey = LocalProperties.API_KEY()

        val agent = AIAgent(
            promptExecutor = simpleGoogleAIExecutor(apiKey),
            systemPrompt = "You are a helpful assistant. Answer user questions concisely.",
            llmModel = GoogleModels.Gemini2_5FlashLite,
        )
        agent.run("What is the capital of France?")
        println(agent.result())
    }
}