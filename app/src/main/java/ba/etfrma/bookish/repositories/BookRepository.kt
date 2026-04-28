package ba.etfrma.bookish.repositories

import ba.etfrma.bookish.model.Book
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object BookRepository {

    private const val API_KEY = "AIzaSyCMZiIyD3kwdsJdrrcbKEkE2kHPyV_b6RM"


    suspend fun searchBooks(query: String): List<Book> =
        withContext(Dispatchers.IO) {

            try {

                val encodedQuery =
                    URLEncoder.encode(query, "UTF-8")

                val apiUrl =
                    "https://www.googleapis.com/books/v1/volumes?q=$encodedQuery&maxResults=10&key=$API_KEY"

                val url = URL(apiUrl)

                val connection =
                    url.openConnection() as HttpURLConnection

                connection.requestMethod = "GET"
                connection.connectTimeout = 10000
                connection.readTimeout = 10000
                connection.connect()

                val response =
                    connection.inputStream.bufferedReader().use {
                        it.readText()
                    }

                connection.disconnect()

                parseBooksFromJson(response)

            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }


    suspend fun getBookById(id: String): Book? =
        withContext(Dispatchers.IO) {

            try {

                val url = URL(
                    "https://www.googleapis.com/books/v1/volumes/$id?key=$API_KEY"
                )

                val connection =
                    url.openConnection() as HttpURLConnection

                connection.requestMethod = "GET"
                connection.connect()

                val response =
                    connection.inputStream.bufferedReader().use {
                        it.readText()
                    }

                connection.disconnect()

                parseSingleBookFromJson(response)

            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }


    private fun parseBooksFromJson(json: String): List<Book> {

        val books = mutableListOf<Book>()

        try {

            val jsonObj = JSONObject(json)

            val itemsArray =
                jsonObj.optJSONArray("items")
                    ?: return emptyList()

            for (i in 0 until minOf(itemsArray.length(), 10)) {

                val item =
                    itemsArray.optJSONObject(i) ?: continue

                val volumeInfo =
                    item.optJSONObject("volumeInfo") ?: continue

                val imageLinks =
                    volumeInfo.optJSONObject("imageLinks")

                val thumbnail =
                    imageLinks?.optString("thumbnail", null)
                        ?.replace("http://", "https://")

                books.add(
                    Book(
                        id = item.optString("id", "N/A"),

                        title = volumeInfo.optString(
                            "title",
                            "No title"
                        ),

                        authors = volumeInfo
                            .optJSONArray("authors")
                            ?.let { arr ->
                                List(arr.length()) { j ->
                                    arr.optString(j)
                                }
                            } ?: listOf("Unknown"),

                        publisher = volumeInfo.optString(
                            "publisher",
                            "Unknown"
                        ),

                        categories = volumeInfo
                            .optJSONArray("categories")
                            ?.let { arr ->
                                List(arr.length()) { j ->
                                    arr.optString(j)
                                }
                            } ?: listOf("Uncategorized"),

                        infoLink = volumeInfo.optString(
                            "infoLink",
                            ""
                        ),

                        description = volumeInfo.optString(
                            "description",
                            "No description"
                        ),

                        thumbnail = thumbnail
                    )
                )
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        return books
    }


    private fun parseSingleBookFromJson(json: String): Book? {

        return try {

            val item = JSONObject(json)

            val volumeInfo =
                item.optJSONObject("volumeInfo") ?: return null

            val imageLinks =
                volumeInfo.optJSONObject("imageLinks")

            val thumbnail =
                imageLinks?.optString("thumbnail", null)
                    ?.replace("http://", "https://")

            Book(
                id = item.optString("id", "N/A"),

                title = volumeInfo.optString(
                    "title",
                    "No title"
                ),

                authors = volumeInfo
                    .optJSONArray("authors")
                    ?.let { arr ->
                        List(arr.length()) { i ->
                            arr.optString(i)
                        }
                    } ?: listOf("Unknown"),

                publisher = volumeInfo.optString(
                    "publisher",
                    "Unknown"
                ),

                categories = volumeInfo
                    .optJSONArray("categories")
                    ?.let { arr ->
                        List(arr.length()) { i ->
                            arr.optString(i)
                        }
                    } ?: listOf("Uncategorized"),

                infoLink = volumeInfo.optString(
                    "infoLink",
                    ""
                ),

                description = volumeInfo.optString(
                    "description",
                    "No description"
                ),

                thumbnail = thumbnail
            )

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}