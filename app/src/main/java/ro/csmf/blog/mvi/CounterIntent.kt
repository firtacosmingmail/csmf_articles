package ro.csmf.blog.mvi

sealed interface CounterIntent {
    data object Increment : CounterIntent
}
