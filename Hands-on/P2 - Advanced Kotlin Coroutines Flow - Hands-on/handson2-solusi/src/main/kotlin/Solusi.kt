import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

// Solusi Hands-on 2: Flow dengan Operators
// filter suhu > 30, map ke warning, collect.

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40)
        emit(temp)
    }
}

fun main() = runBlocking {
    temperatureSensor()
        .filter { it > 30 }
        .map { temp -> "WARNING: Suhu tinggi terdeteksi: ${temp}C" }
        .collect { warning -> println(warning) }
}
