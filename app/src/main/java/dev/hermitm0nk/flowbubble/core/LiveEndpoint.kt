package dev.hermitm0nk.flowbubble.core

import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl

internal const val DEFAULT_TRANSCRIPTION_MODEL = "gemini-transcribe-live-1"

internal fun normalizeModelId(raw: String?): String =
    raw?.trim()?.removePrefix("models/")?.trim()?.takeIf { it.isNotEmpty() } ?: DEFAULT_TRANSCRIPTION_MODEL

internal fun liveModelResource(model: String?): String = "models/${normalizeModelId(model)}"

/** OkHttp upgrades an HTTPS request to WebSocket; HttpUrl itself rejects wss. */
internal fun liveEndpoint(apiKey: String): HttpUrl =
    "https://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent"
        .toHttpUrl().newBuilder().addQueryParameter("key", apiKey).build()
