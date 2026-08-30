package ro.csmf.blog.mvc

import org.junit.Assert.assertEquals
import org.junit.Test

class CounterModelTest {

    @Test
    fun `increment adds one to count`() {
        val model = CounterModel()

        model.increment()
        model.increment()

        assertEquals(2, model.count)
    }
}
