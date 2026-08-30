package ro.csmf.blog.mvp

class CounterPresenter(private val view: CounterContract.View) : CounterContract.Presenter {

    private var count = 0

    init {
        view.showCount(count)
    }

    override fun onIncrementClicked() {
        count += 1
        view.showCount(count)
    }
}
