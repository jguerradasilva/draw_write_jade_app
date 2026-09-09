package com.cadernoinfantil

import org.junit.Assert.assertEquals
import org.junit.Test

class FileNamesTest {
    @Test fun `first name starts at one`() = assertEquals("desenho_001.png", FileNames.next(emptyList(), "desenho", "png"))
    @Test fun `name follows greatest matching index`() = assertEquals("texto_013.txt", FileNames.next(listOf("texto_001.txt", "texto_012.txt", "outro.txt"), "texto", "txt"))
    @Test fun `other prefixes are ignored`() = assertEquals("desenho_001.png", FileNames.next(listOf("texto_009.txt"), "desenho", "png"))
    @Test fun `palette contains thirteen fixed colors including black`() {
        assertEquals(13, notebookPalette.size)
        assertEquals("Preto", notebookPalette.first().name)
    }
}
