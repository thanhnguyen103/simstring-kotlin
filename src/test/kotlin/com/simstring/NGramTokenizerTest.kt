package com.simstring

import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class NGramTokenizerTest {

    private lateinit var tokenizer: NGramTokenizer

    @Before
    fun setUp() {
        tokenizer = NGramTokenizer(n = 2)
    }

    @Test
    fun testBasicTokenization() {
        val tokens = tokenizer.tokenize("cat")
        assertEquals(listOf("_c", "at", "ca", "t_").sorted(), tokens)
    }

    @Test
    fun testTokenizeAsSet() {
        val tokens = tokenizer.tokenizeAsSet("aaa")
        // "aaa" with padding: "_aaa_" → ["_a", "aa", "aa", "a_"] → set: ["_a", "aa", "a_"]
        assertTrue(tokens.contains("aa"))
    }

    @Test
    fun testEmptyString() {
        val tokens = tokenizer.tokenize("")
        assertTrue(tokens.isEmpty())
    }

    @Test
    fun testSingleCharacter() {
        val tokens = tokenizer.tokenize("a")
        assertEquals(listOf("_a", "a_"), tokens)
    }

    @Test
    fun testTrigramTokenization() {
        val trigramTokenizer = NGramTokenizer(n = 3)
        val tokens = trigramTokenizer.tokenize("ab")
        // "__ab__" → ["__a", "_ab", "ab_", "b__"]
        assertEquals(4, tokens.size)
        assertTrue(tokens.contains("__a"))
    }
}
