package com.example.learnobserverpattern

interface CounterObserver {
    fun onCountChanged(newCount: Int)
}

class ObservableCounter {
    private var counter = 0
    private val observers = mutableListOf<CounterObserver>()

    fun addObserver(observer: CounterObserver){
        observers.add(observer)
        // Notify the new observer with the current value
        observer.onCountChanged(counter)
    }

    fun removeObserver(observer: CounterObserver) {
        observers.remove(observer)
    }

    fun increment() {
        counter++
        notifyObservers()
    }

    private fun notifyObservers() {
        observers.forEach { it.onCountChanged(counter) }
    }
}