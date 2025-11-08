package com.simstring

import org.junit.Test
import kotlin.test.assertEquals

class SimilarityTest {

    @Test
    fun testCosineSimilarity() {
        val similarity = computeSimilarity(
            intersection = 2,
            sizeX = 4,
            sizeY = 4,
            metric = SimilarityMetric.COSINE
        )
        assertEquals(0.5, similarity)
    }

    @Test
    fun testDiceSimilarity() {
        val similarity = computeSimilarity(
            intersection = 2,
            sizeX = 4,
            sizeY = 4,
            metric = SimilarityMetric.DICE
        )
        assertEquals(0.5, similarity)
    }

    @Test
    fun testJaccardSimilarity() {
        val similarity = computeSimilarity(
            intersection = 2,
            sizeX = 4,
            sizeY = 4,
            metric = SimilarityMetric.JACCARD
        )
        assertEquals(0.333333333, similarity, 0.0001)
    }

    @Test
    fun testOverlapSimilarity() {
        val similarity = computeSimilarity(
            intersection = 2,
            sizeX = 4,
            sizeY = 4,
            metric = SimilarityMetric.OVERLAP
        )
        assertEquals(2.0, similarity)
    }

    @Test
    fun testMinIntersectionCosine() {
        val minIntersect = getMinIntersection(
            sizeX = 4,
            sizeY = 4,
            threshold = 0.5,
            metric = SimilarityMetric.COSINE
        )
        assertEquals(2, minIntersect)
    }

    @Test
    fun testMinIntersectionDice() {
        val minIntersect = getMinIntersection(
            sizeX = 4,
            sizeY = 4,
            threshold = 0.5,
            metric = SimilarityMetric.DICE
        )
        assertEquals(2, minIntersect)
    }

    @Test
    fun testMinIntersectionJaccard() {
        val minIntersect = getMinIntersection(
            sizeX = 4,
            sizeY = 4,
            threshold = 0.5,
            metric = SimilarityMetric.JACCARD
        )
        assertEquals(3, minIntersect)
    }
}
