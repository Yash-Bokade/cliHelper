package me.yashbokade

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class MainTest {

    @Test
    fun testRegexParsingAndCRLF() {
        val input = "model mistral-small-latest"
        val parts = input.split("\\s+".toRegex())
        assertEquals("model", parts[0])
        assertEquals("mistral-small-latest", parts[1])

        val inputWithMultipleSpaces = "model   mistral-small-latest"
        val parts2 = inputWithMultipleSpaces.split("\\s+".toRegex())
        assertEquals("model", parts2[0])
        assertEquals("mistral-small-latest", parts2[1])

        val commandOutput = "```bash\nls -l\n```"
        val cleaned = commandOutput
            .replace(Regex("^```[a-zA-Z]*\\r?\\n", RegexOption.MULTILINE), "")
            .replace(Regex("\\r?\\n```$", RegexOption.MULTILINE), "")
            .replace(Regex("^```$", RegexOption.MULTILINE), "")
            .trim()
        assertEquals("ls -l", cleaned)

        val crlfOutput = "```bash\r\nls -l\r\n```"
        val cleanedCrLf = crlfOutput
            .replace(Regex("^```[a-zA-Z]*\\r?\\n", RegexOption.MULTILINE), "")
            .replace(Regex("\\r?\\n```$", RegexOption.MULTILINE), "")
            .replace(Regex("^```$", RegexOption.MULTILINE), "")
            .trim()
        assertEquals("ls -l", cleanedCrLf)
    }

    @Test
    fun testBlockedCommands() {
        val blockedCommands = listOf("rmdir", "del", "rm")
        assertTrue(blockedCommands.contains("rm"))
        assertTrue(blockedCommands.contains("rmdir"))
        assertFalse(blockedCommands.contains("ls"))
    }
}
