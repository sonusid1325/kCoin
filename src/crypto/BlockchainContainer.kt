package kcoin.crypto

import kcoin.modals.Block

class Blockchain(val difficulty: Int = 3) {
    val blocks = mutableListOf<Block>()

    fun add(data: String) {
        val previousHash = blocks.lastOrNull()?.hash ?: "0"
        val block = Block(previousHash, data)
        blocks.add(mine(block, difficulty = 2))
    }

    fun mine(block: Block, difficulty: Int): Block {
        val target = "0".repeat(difficulty)
        var current = block
        while (!current.hash.startsWith(target)) {
            current = current.copy(nonce = current.nonce + 1)
        }
        return current
    }

    fun isValid(): Boolean {
        val target = "0".repeat(difficulty)

        return when {
            blocks.isEmpty() -> true
            blocks.size == 1 -> blocks[0].hash.startsWith(target)
            else -> blocks.zipWithNext().all { (prev, curr) ->
                curr.previousHash == prev.hash &&
                        curr.hash.startsWith(target) &&
                        prev.hash.startsWith(target)
            }
        }
    }
}

