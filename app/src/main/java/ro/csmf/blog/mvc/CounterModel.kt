package ro.csmf.blog.mvc

class CounterModel {
    var count: Int = 0
        private set

    fun increment() {
        count += 1
    }
}
