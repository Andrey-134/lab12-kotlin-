package outpostState

class ResourceObserver(val observerName: String) {

    init {
        println("Наблюдатель '$observerName' создан")
    }

    fun createObserver(): (String, Int, Int) -> Unit = { resourceName, oldValue, newValue ->
        println("[Наблюдатель $observerName]: Ресурс '$resourceName' изменился на $newValue " +
                "(было $oldValue, изменение: ${newValue - oldValue})")

        // Пример логики наблюдателя
        when {
            newValue <= 10 -> println("   ⚠️ Внимание! $resourceName на критически низком уровне!")
            newValue - oldValue > 50 -> println("   📈 Значительное пополнение $resourceName!")
            oldValue - newValue > 30 -> println("   📉 Значительный расход $resourceName!")
        }
    }
}