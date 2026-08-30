package ro.csmf.blog.mvvm

import org.junit.Assert.assertEquals
import org.junit.Test

class CounterViewModelTest {

    @Test
    fun `increment updates the exposed StateFlow, no View involved`() {
        val viewModel = CounterViewModel()

        viewModel.increment()
        viewModel.increment()
        viewModel.increment()

        assertEquals(3, viewModel.count.value)
    }
}
