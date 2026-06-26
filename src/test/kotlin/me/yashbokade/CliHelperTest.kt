package me.yashbokade

import kotlin.test.Test
import kotlin.test.assertEquals

class CliHelperTest {

    @Test
    fun testResolveApiKey_prioritizesArgs() {
        val args = arrayOf("model-arg", "api-key-arg")
        val envKey = "env-key"
        val configKey = "config-key"

        val result = resolveApiKey(args, envKey, configKey)
        assertEquals("api-key-arg", result)
    }

    @Test
    fun testResolveApiKey_fallsBackToEnv() {
        val args = arrayOf("model-arg") // Missing api key in args
        val envKey = "env-key"
        val configKey = "config-key"

        val result = resolveApiKey(args, envKey, configKey)
        assertEquals("env-key", result)
    }

    @Test
    fun testResolveApiKey_fallsBackToConfig() {
        val args = emptyArray<String>()
        val envKey = null
        val configKey = "config-key"

        val result = resolveApiKey(args, envKey, configKey)
        assertEquals("config-key", result)
    }

    @Test
    fun testResolveModel_prioritizesArgs() {
        val args = arrayOf("model-arg", "api-key-arg")
        val configModel = "config-model"

        val result = resolveModel(args, configModel)
        assertEquals("model-arg", result)
    }

    @Test
    fun testResolveModel_fallsBackToConfig() {
        val args = emptyArray<String>()
        val configModel = "config-model"

        val result = resolveModel(args, configModel)
        assertEquals("config-model", result)
    }

    @Test
    fun testResolveModel_fallsBackToDefault() {
        val args = emptyArray<String>()
        val configModel = null

        val result = resolveModel(args, configModel)
        assertEquals("mistral-small-latest", result)
    }

    @Test
    fun testStripMarkdownCodeBlocks_stripsLanguageTag() {
        val input = "```bash\nls -la\n```"
        val expected = "ls -la"
        assertEquals(expected, stripMarkdownCodeBlocks(input))
    }

    @Test
    fun testStripMarkdownCodeBlocks_handlesCRLF() {
        val input = "```bash\r\nls -la\r\n```"
        val expected = "ls -la"
        assertEquals(expected, stripMarkdownCodeBlocks(input))
    }

    @Test
    fun testStripMarkdownCodeBlocks_noLanguageTag() {
        val input = "```\nls -la\n```"
        val expected = "ls -la"
        assertEquals(expected, stripMarkdownCodeBlocks(input))
    }

    @Test
    fun testStripMarkdownCodeBlocks_plainText() {
        val input = "ls -la"
        val expected = "ls -la"
        assertEquals(expected, stripMarkdownCodeBlocks(input))
    }
}
