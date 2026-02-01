package outpostState

class OutpostManager {
    val resources = mutableListOf<ObservableResource>()

    fun addResource(resource: ObservableResource) {
        resources.add(resource)
        println("Ресурс '${resource.name}' добавлен в менеджер")
    }

    fun findResourceByName(name: String): ObservableResource? {
        return resources.find { it.name == name }
    }

    fun printAllResources() {
        println("\n=== ТЕКУЩЕЕ СОСТОЯНИЕ РЕСУРСОВ ===")
        if (resources.isEmpty()) {
            println("Ресурсы отсутствуют")
        } else {
            resources.forEach { println(it) }
        }
        println("================================\n")
    }
}
object OutpostManagerProvider {
    val manager: OutpostManager by lazy {
        println("Менеджер аванпоста инициализирован (только при первом обращении!)")
        OutpostManager()
    }
}