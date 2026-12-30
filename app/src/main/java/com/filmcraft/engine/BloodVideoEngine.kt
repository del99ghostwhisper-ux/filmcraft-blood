package com.filmcraft.engine

object BloodVideoEngine {
    init {
        System.loadLibrary("filmcraft_engine")
    }

    external fun processVideo(configJson: String): Long
}
