package dev.hermitm0nk.flowbubble.core

import org.junit.Assert.assertEquals
import org.junit.Test

class LiveEndpointTest {
    @Test fun constructsAWebSocketUpgradableUrlAndEncodesTheKey() {
        val url = liveEndpoint("test key&value")
        assertEquals("https", url.scheme)
        assertEquals("generativelanguage.googleapis.com", url.host)
        assertEquals("/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent", url.encodedPath)
        assertEquals("test key&value", url.queryParameter("key"))
        assertEquals("test%20key%26value", url.encodedQuery?.substringAfter("key="))
    }

    @Test fun normalizesDefaultAndCustomModelIds() {
        assertEquals("gemini-transcribe-live-1", DEFAULT_TRANSCRIPTION_MODEL)
        assertEquals("gemini-transcribe-live-1", normalizeModelId(null))
        assertEquals("gemini-transcribe-live-1", normalizeModelId("   "))
        assertEquals("gemini-transcribe-live-1", normalizeModelId("models/"))
        assertEquals("gemini-transcribe-live-1", normalizeModelId("models/gemini-transcribe-live-1"))
        assertEquals("gemini-3.5-transcribe-live", normalizeModelId("  models/gemini-3.5-transcribe-live  "))
        assertEquals("models/gemini-transcribe-live-1", liveModelResource(""))
        assertEquals("models/custom-model", liveModelResource("custom-model"))
        assertEquals("models/custom-model", liveModelResource("models/custom-model"))
    }
}
