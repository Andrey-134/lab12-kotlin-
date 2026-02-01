package outpostState

import kotlin.properties.Delegates

class ObservableResource(val name: String, initialAmount: Int) {
    var amount: Int by Delegates.observable(initialAmount) { property, oldValue, newValue ->
        if (oldValue != newValue) {
            println("Ресурс $name изменён: $oldValue → $newValue")
            notifyObservers(oldValue, newValue)
        }
    }

    private val observers = mutableListOf<(String, Int, Int) -> Unit>()

    fun addObserver(observer: (String, Int, Int) -> Unit) {
        observers.add(observer)
    }

    private fun notifyObservers(oldValue: Int, newValue: Int) {
        observers.forEach { observer ->
            observer(name, oldValue, newValue)
        }
    }

    override fun toString(): String = "$name: $amount"
}