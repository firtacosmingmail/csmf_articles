package ro.csmf.blog.mvp

interface CounterContract {
    interface View {
        fun showCount(count: Int)
    }

    interface Presenter {
        fun onIncrementClicked()
    }
}
