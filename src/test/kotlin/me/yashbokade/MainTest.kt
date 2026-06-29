package me.yashbokade

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.File
import java.nio.file.Files

class MainTest {

    @Test
    fun testStringSplitFix() {
        val input = "model    mistral-small-latest"
        val parts = input.split("\\s+".toRegex())
        assertEquals(2, parts.size)
        assertEquals("model", parts[0])
        assertEquals("mistral-small-latest", parts[1])
    }

    @Test
    fun testExportFilenameLogic() {
        val inputWithFilename = "export my_history.txt"
        val partsWith = inputWithFilename.split("\\s+".toRegex())
        val filename1 = if (partsWith.size > 1 && partsWith[1].isNotBlank()) partsWith[1] else "clihelper_export.txt"
        assertEquals("my_history.txt", filename1)

        val inputWithoutFilename = "export"
        val partsWithout = inputWithoutFilename.split("\\s+".toRegex())
        val filename2 = if (partsWithout.size > 1 && partsWithout[1].isNotBlank()) partsWithout[1] else "clihelper_export.txt"
        assertEquals("clihelper_export.txt", filename2)
    }

    @Test
    fun testMarkdownRegex() {
        var textOutput = "```bash\nls -al\n```"
        textOutput = textOutput
            .replace(Regex("^```[a-zA-Z]*\\r?\\n", RegexOption.MULTILINE), "")
            .replace(Regex("\\r?\\n```$", RegexOption.MULTILINE), "")
            .replace(Regex("^```$", RegexOption.MULTILINE), "")
            .trim()

        assertEquals("ls -al", textOutput)

        var textOutputWindows = "```bash\r\nls -al\r\n```"
        textOutputWindows = textOutputWindows
            .replace(Regex("^```[a-zA-Z]*\\r?\\n", RegexOption.MULTILINE), "")
            .replace(Regex("\\r?\\n```$", RegexOption.MULTILINE), "")
            .replace(Regex("^```$", RegexOption.MULTILINE), "")
            .trim()

        assertEquals("ls -al", textOutputWindows)
    }
}
