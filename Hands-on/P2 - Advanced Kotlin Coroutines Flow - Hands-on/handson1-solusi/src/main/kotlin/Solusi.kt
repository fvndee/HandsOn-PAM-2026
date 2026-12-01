import kotlinx.coroutines.*

// Solusi Hands-on 1: Coroutines Dasar
// fetchUserProfile dan fetchUserPosts dijalankan paralel dengan async.

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: Fandhy"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profile = async { fetchUserProfile("user-1") }
    val posts = async { fetchUserPosts("user-1") }

    println(profile.await())
    println(posts.await())

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
