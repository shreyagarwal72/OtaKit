package com.shrey.otakit.catalog.model

data class Region(
    val name: String,
    val code: String,
    val nvid: String,
    val serverCode: String
) {
    override fun toString(): String = "$name ($code)"
}

