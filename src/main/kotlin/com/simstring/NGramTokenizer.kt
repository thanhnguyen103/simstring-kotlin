package com.simstring

/**
 * N-gram tokenizer for strings.
 *
 * Converts a string into a sorted list of n-grams.
 * For padding, special markers are added to the start and end.
 */
class NGramTokenizer(val n: Int) {
    init {
        require(n >= 2) { "N-gram size must be at least 2" }
    }

    /**
     * Tokenizes a string into n-grams with padding.
     *
     * Example: tokenize("cat", 2) → [("_c"), ("ca"), ("at"), ("t_")]
     */
    fun tokenize(text: String): List<String> {
        if (text.isEmpty()) return emptyList()
        
        val padded = "_".repeat(n - 1) + text + "_".repeat(n - 1)
        val tokens = mutableListOf<String>()
        
        for (i in 0..padded.length - n) {
            tokens.add(padded.substring(i, i + n))
        }
        
        return tokens.sorted()
    }

    /**
     * Returns n-grams as a set (removes duplicates).
     */
    fun tokenizeAsSet(text: String): Set<String> {
        return tokenize(text).toSet()
    }
}
