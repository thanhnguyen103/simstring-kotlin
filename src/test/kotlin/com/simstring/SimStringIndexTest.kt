package com.simstring

import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class SimStringIndexTest {

    private lateinit var index: SimStringIndex

    @Before
    fun setUp() {
        index = SimStringIndex(n = 2, metric = SimilarityMetric.COSINE)
    }

    @Test
    fun testBasicIndexing() {
        val id1 = index.add("hello")
        val id2 = index.add("world")
        
        assertEquals(2, index.size())
        assertEquals("hello", index.getString(id1))
        assertEquals("world", index.getString(id2))
    }

    @Test
    fun testExactMatchSearch() {
        index.add("hello")
        index.add("world")
        index.add("hello")
        
        val results = index.search("hello", threshold = 0.9)
        
        assertTrue(results.isNotEmpty())
        // Should find at least the exact matches
        assertTrue(results.values.any { it >= 0.99 })
    }

    @Test
    fun testSimilarSearch() {
        index.add("kitten")
        index.add("sitting")
        index.add("hello")
        
        val results = index.search("kit", threshold = 0.5)
        
        // Should find "kitten" as similar
        assertTrue(results.isNotEmpty())
    }

    @Test
    fun testThresholdFiltering() {
        index.add("apple")
        index.add("application")
        index.add("apply")
        
        // High threshold - stricter
        val highThreshold = index.search("apple", threshold = 0.9)
        
        // Low threshold - more permissive
        val lowThreshold = index.search("apple", threshold = 0.3)
        
        assertTrue(lowThreshold.size >= highThreshold.size)
    }

    @Test
    fun testDifferentMetrics() {
        index.add("abc")
        index.add("abcd")
        index.add("ab")
        
        val cosineSimilar = SimStringIndex(n = 2, metric = SimilarityMetric.COSINE)
        cosineSimilar.add("abc")
        cosineSimilar.add("abcd")
        cosineSimilar.add("ab")
        
        val diceIndex = SimStringIndex(n = 2, metric = SimilarityMetric.DICE)
        diceIndex.add("abc")
        diceIndex.add("abcd")
        diceIndex.add("ab")
        
        // Different metrics may yield different results
        val cosineResults = cosineSimilar.search("abc", 0.5)
        val diceResults = diceIndex.search("abc", 0.5)
        
        // Both should find some matches
        assertTrue(cosineResults.isNotEmpty())
        assertTrue(diceResults.isNotEmpty())
    }

    @Test
    fun testEmptyQuery() {
        index.add("hello")
        index.add("world")
        
        val results = index.search("", threshold = 0.5)
        assertTrue(results.isEmpty())
    }

    @Test
    fun testClear() {
        index.add("hello")
        index.add("world")
        assertEquals(2, index.size())
        
        index.clear()
        assertEquals(0, index.size())
    }
}
