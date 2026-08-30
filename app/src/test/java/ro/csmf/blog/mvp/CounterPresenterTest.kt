package ro.csmf.blog.mvp

import org.junit.Assert.assertEquals
import org.junit.Test

private class FakeCounterView : CounterContract.View {
    val shownCounts = mutableListOf<Int>()

    override fun showCount(count: Int) {
        shownCounts.add(count)
    }
}

class CounterPresenterTest {

    @Test
    fun `presenter shows zero on creation, no Activity needed`() {
        val view = FakeCounterView()

        CounterPresenter(view)

        assertEquals(listOf(0), view.shownCounts)
    }

    @Test
    fun `onIncrementClicked pushes the new count to the view`() {
        val view = FakeCounterView()
        val presenter = CounterPresenter(view)

        presenter.onIncrementClicked()
        presenter.onIncrementClicked()

        assertEquals(listOf(0, 1, 2), view.shownCounts)
    }
}
