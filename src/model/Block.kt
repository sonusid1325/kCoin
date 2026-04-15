package kcoin.modals

import kcoin.crypto.sha256

data class Block(
    val previousHash: String,
    val data: String,
    val timestamp: Long = System.currentTimeMillis(),
    val nonce: Int = 0
) {
    val hash: String
        get() = "$previousHash$data$timestamp$nonce".sha256()
}