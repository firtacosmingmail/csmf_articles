package ro.csmf.blog.mvi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MviCounterViewModel : ViewModel() {

    private val _state = MutableStateFlow(CounterState())
    val state: StateFlow<CounterState> = _state.asStateFlow()

    fun dispatch(intent: CounterIntent) {
        _state.value = reduce(_state.value, intent)
    }

    private fun reduce(state: CounterState, intent: CounterIntent): CounterState =
        when (intent) {
            is CounterIntent.Increment -> state.copy(count = state.count + 1)
        }
}
