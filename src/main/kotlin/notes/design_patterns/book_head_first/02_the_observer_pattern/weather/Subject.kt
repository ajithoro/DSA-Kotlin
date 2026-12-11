package notes.design_patterns.book_head_first.`02_the_observer_pattern`.weather

interface Subject {
    fun registerObserver(observer: Observer)
    fun removeObserver(observer: Observer)
    fun notifyObservers()
}
