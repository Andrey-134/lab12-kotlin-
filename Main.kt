package outpostState

fun main() {
    println("=== СИСТЕМА УПРАВЛЕНИЯ РЕСУРСАМИ АВАНПОСТА ===\n")

    // 1. Lazy-инициализация менеджера
    println("1. Получение менеджера (должно сработать lazy)...")
    val manager = OutpostManagerProvider.manager

    println("\n2. Получение менеджера повторно (ничего не должно выводиться)...")
    val sameManager = OutpostManagerProvider.manager
    println("   Это тот же менеджер? ${manager === sameManager}")

    // 2. Создание ресурсов с observable свойствами
    println("\n3. Создание ресурсов...")
    val minerals = ObservableResource("Minerals", 100)
    val energy = ObservableResource("Energy", 50)
    val food = ObservableResource("Food", 80)

    // 3. Добавление наблюдателей
    println("\n4. Настройка наблюдателей...")
    val systemObserver = ResourceObserver("Системный монитор")
    val alertObserver = ResourceObserver("Система оповещений")

    minerals.addObserver(systemObserver.createObserver())
    energy.addObserver(systemObserver.createObserver())
    food.addObserver(alertObserver.createObserver())

    // 4. Добавление ресурсов в менеджер
    println("\n5. Добавление ресурсов в менеджер...")
    manager.addResource(minerals)
    manager.addResource(energy)
    manager.addResource(food)

    // 5. Изменение ресурсов (триггерит observable и наблюдателей)
    println("\n6. Изменение количества ресурсов...")
    manager.printAllResources()

    println("--- Добыча минералов ---")
    minerals.amount = 120

    println("\n--- Расход энергии ---")
    energy.amount = 30

    println("\n--- Пополнение продовольствия ---")
    food.amount = 150

    println("\n--- Критическое снижение ---")
    food.amount = 5

    // 6. Сохранение состояния
    println("\n7. Сохранение состояния...")
    manager.printAllResources()
    StateStorage.saveState(manager.resources)

    // 7. Загрузка состояния
    println("\n8. Загрузка состояния...")
    val loadedData = StateStorage.loadState()

    println("\n9. Вывод загруженных данных:")
    if (loadedData.isNotEmpty()) {
        println("Загруженные ресурсы:")
        loadedData.forEach { println("  - ${it.name}: ${it.amount}") }
    }

    // 8. Показать содержимое файла
    println("\n10. Проверка файла сохранения:")
    StateStorage.printSavedState()

    println("\n=== ПРОГРАММА ЗАВЕРШЕНА ===")
}