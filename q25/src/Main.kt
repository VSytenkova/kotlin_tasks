sealed class NetworkResponse {
    data class Success(val data: String) : NetworkResponse()
    data class Error(val message: String) : NetworkResponse()
    object Loading : NetworkResponse()
}

fun handleResponse(response: NetworkResponse) {
    when (response) {
        is NetworkResponse.Success -> println("Success: ${response.data}")
        is NetworkResponse.Error -> println("Error: ${response.message}")
        NetworkResponse.Loading -> println("Loading...")
    }
}

fun main() {
    val success = NetworkResponse.Success("Data loaded")
    val error = NetworkResponse.Error("Something went wrong")
    val loading = NetworkResponse.Loading

    handleResponse(success)
    handleResponse(error)
    handleResponse(loading)
}