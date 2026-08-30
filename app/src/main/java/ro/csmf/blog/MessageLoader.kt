package ro.csmf.blog

object MessageLoader {

    fun loadMessage(): String {
        Thread.sleep(2000)
        return "Loaded at ${System.currentTimeMillis()}"
    }
}
