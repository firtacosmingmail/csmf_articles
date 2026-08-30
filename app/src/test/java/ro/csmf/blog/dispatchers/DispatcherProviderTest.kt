package ro.csmf.blog.dispatchers

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class DispatcherProviderTest {

    @Test
    fun `io, default and main point at the real kotlinx dispatchers`() {
        assertSame(Dispatchers.IO, DefaultDispatcherProvider.io)
        assertSame(Dispatchers.Default, DefaultDispatcherProvider.default)
        assertSame(Dispatchers.Main, DefaultDispatcherProvider.main)
    }

    @Test
    fun `singleThreadDb actually runs submitted work on its own thread`() = runBlocking {
        val threadName = withContext(DefaultDispatcherProvider.singleThreadDb) {
            Thread.currentThread().name
        }

        assertTrue(threadName.startsWith("db-writer"))
    }
}
