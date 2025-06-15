package cz.cvut.fit.wladaosk.core.domain

// Custom exception class to represent HTTP errors in a clean, readable way
class HttpException(statusCode: Int, bodyAsText: String) : Exception() {

    // Overrides the default exception message to include useful debug info:
    // - the HTTP status code
    // - the response body text (usually an error message)
    override val message = "statusCode=$statusCode, bodyAsText=$bodyAsText"
}