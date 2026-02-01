package outpostState

import java.io.File
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

@Serializable
data class ResourceData(val name: String, val amount: Int)

object StateStorage {
    private val dataFile = File("outpost_state.json")
    private val json = Json { prettyPrint = true }

    fun saveState(resources: List<ObservableResource>) {
        val resourceData = resources.map { ResourceData(it.name, it.amount) }
        val jsonString = json.encodeToString(resourceData)

        dataFile.writeText(jsonString)
        println("Состояние сохранено в файл: ${dataFile.absolutePath}")
        println("Сохранено ресурсов: ${resources.size}")
    }

    fun loadState(): List<ResourceData> {
        return if (dataFile.exists()) {
            val jsonString = dataFile.readText()
            val loadedData = json.decodeFromString<List<ResourceData>>(jsonString)
            println("Состояние загружено из файла")
            println("Загружено ресурсов: ${loadedData.size}")
            loadedData
        } else {
            println("Файл состояния не найден, возвращаем пустой список")
            emptyList()
        }
    }

    fun printSavedState() {
        if (dataFile.exists()) {
            println("\n=== СОДЕРЖИМОЕ ФАЙЛА СОХРАНЕНИЯ ===")
            println(dataFile.readText())
            println("====================================\n")
        } else {
            println("Файл сохранения не существует")
        }
    }
}