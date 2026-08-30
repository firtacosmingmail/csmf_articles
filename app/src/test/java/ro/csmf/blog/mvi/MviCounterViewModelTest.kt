package ro.csmf.blog.mvi

import org.junit.Assert.assertEquals
import org.junit.Test

class MviCounterViewModelTest {

    @Test
    fun `dispatching Increment is the only way state changes`() {
        val viewModel = MviCounterViewModel()

        viewModel.dispatch(CounterIntent.Increment)
        viewModel.dispatch(CounterIntent.Increment)

        assertEquals(CounterState(count = 2), viewModel.state.value)
    }
}
