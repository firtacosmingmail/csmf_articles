package ro.csmf.blog

import org.junit.Assert.assertTrue
import org.junit.Test

class MessageLoaderTest {

    @Test
    fun `loadMessage blocks the calling thread before returning`() {
        val before = System.currentTimeMillis()

        MessageLoader.loadMessage()

        val elapsed = System.currentTimeMillis() - before
        assertTrue(elapsed >= 2000)
    }
}
