package com.filmcraft.engine

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Estructuras idénticas a las de blood-engine/src/main.blood
@Serializable
data class VideoConfig(
    val inputPath: String,
    val outputPath: String,
    val clips: List<ClipConfig> = emptyList(),
    val audioTracks: List<AudioConfig> = emptyList(),
    val exportSettings: ExportSettings = ExportSettings()
)

@Serializable
data class ClipConfig(
    val id: Long = 0,
    val startTimeMs: Long = 0,
    val endTimeMs: Long = 0,
    val speed: Float = 1f,
    val volume: Float = 1f,
    val keyframes: List<Keyframe> = emptyList(),
    val filters: List<Filter> = emptyList()
)

@Serializable
data class Keyframe(
    val timeMs: Long = 0,
    val scale: Float = 1f,
    val rotation: Float = 0f,
    val opacity: Float = 1f,
    val curveType: String = "linear"
)

@Serializable
data class Filter(
    val name: String = "",
    val intensity: Float = 1f
)

@Serializable
data class AudioConfig(
    val path: String = "",
    val startTimeMs: Long = 0,
    val volume: Float = 1f,
    val isTts: Boolean = false
)

@Serializable
data class ExportSettings(
    val resolution: String = "1080p",
    val fps: Long = 30,
    val codec: String = "h264",
    val bitrateMbps: Long = 8
)

// Motor de video - hoy implementado en Kotlin, mañana reemplazable por JNI a Blood
object VideoEngine {
    private val json = Json { ignoreUnknownKeys = true }

    fun processVideo(configJson: String): Result<Long> {
        return runCatching {
            val config = json.decodeFromString<VideoConfig>(configJson)
            validate(config)
            processClips(config)
            mixAudio(config)
            System.currentTimeMillis()
        }
    }

    private fun validate(config: VideoConfig) {
        require(config.inputPath.isNotBlank()) { "inputPath vacío" }
        require(config.outputPath.isNotBlank()) { "outputPath vacío" }
    }

    private fun processClips(config: VideoConfig) {
        config.clips.forEach { clip ->
            val interpolated = interpolateKeyframes(clip.keyframes)
            // Aquí se integrará FFmpeg/MediaCodec para render real
            interpolated.forEach { frame ->
                applyFilters(clip.filters, frame)
            }
        }
    }

    private fun mixAudio(config: VideoConfig) {
        config.audioTracks.forEach { track ->
            // Integración futura con MediaMuxer
        }
    }

    fun interpolateKeyframes(keyframes: List<Keyframe>): List<Keyframe> {
        if (keyframes.size < 2) return keyframes
        val result = mutableListOf<Keyframe>()
        for (i in 0 until keyframes.size - 1) {
            val start = keyframes[i]
            val end = keyframes[i + 1]
            val duration = end.timeMs - start.timeMs
            val steps = (duration / 16).toInt().coerceAtLeast(1)
            for (step in 0..steps) {
                val t = step.toFloat() / steps
                val progress = applyCurve(t, start.curveType)
                result.add(
                    Keyframe(
                        timeMs = start.timeMs + (step * 16),
                        scale = lerp(start.scale, end.scale, progress),
                        rotation = lerp(start.rotation, end.rotation, progress),
                        opacity = lerp(start.opacity, end.opacity, progress),
                        curveType = start.curveType
                    )
                )
            }
        }
        return result
    }

    private fun applyCurve(t: Float, curveType: String): Float = when (curveType) {
        "linear" -> t
        "ease_in" -> t * t
        "ease_out" -> 1f - (1f - t) * (1f - t)
        "ease_in_out" -> if (t < 0.5f) 2f * t * t else 1f - (-2f * t + 2f) * (-2f * t + 2f) / 2f
        else -> t
    }

    private fun lerp(a: Float, b: Float, t: Float): Float = a + (b - a) * t

    private fun applyFilters(filters: List<Filter>, frame: Keyframe) {
        filters.forEach { /* aplicar vía MediaCodec/OpenGL */ }
    }
}
