package com.makemywin.app.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.client.statement.HttpResponse

/**
 * Executes a [HttpClient] POST request, with the specified [url] as URL and
 * specified [body] as request body
 */
suspend inline fun <reified T> HttpClient.post(
    urlString: String,
    body: T,
): HttpResponse = post { url(urlString); setBody(body) }