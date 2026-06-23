package me.yashbokade

import kotlin.test.Test
import kotlin.test.assertEquals

class UtilsTest {

    @Test
    fun testCleanMarkdownCodeBlocks() {
        val inputUnix = "```bash\necho 'hello'\n```"
        val expectedUnix = "echo 'hello'"
        assertEquals(expectedUnix, cleanMarkdownCodeBlocks(inputUnix))

        val inputWindows = "```cmd\r\ndir\r\n```"
        val expectedWindows = "dir"
        assertEquals(expectedWindows, cleanMarkdownCodeBlocks(inputWindows))

        val inputMixed = "```\nmulti\r\nline\n```"
        val expectedMixed = "multi\r\nline"
        assertEquals(expectedMixed, cleanMarkdownCodeBlocks(inputMixed))

        val inputNoCodeBlock = "just text"
        val expectedNoCodeBlock = "just text"
        assertEquals(expectedNoCodeBlock, cleanMarkdownCodeBlocks(inputNoCodeBlock))
    }
}
