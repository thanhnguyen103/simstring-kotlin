package com.simstring

/**
 * Enumeration of supported similarity metrics.
 */
enum class SimilarityMetric {
    COSINE,
    DICE,
    JACCARD,
    OVERLAP
}

/**
 * Computes similarity between two sets of tokens.
 *
 * @param intersection size of intersection |X ∩ Y|
 * @param sizeX size of set X
 * @param sizeY size of set Y
 * @param metric the similarity metric to use
 * @return similarity score in range [0, 1]
 */
fun computeSimilarity(
    intersection: Int,
    sizeX: Int,
    sizeY: Int,
    metric: SimilarityMetric
): Double {
    return when (metric) {
        SimilarityMetric.COSINE -> intersection.toDouble() / kotlin.math.sqrt((sizeX * sizeY).toDouble())
        SimilarityMetric.DICE -> (2 * intersection).toDouble() / (sizeX + sizeY)
        SimilarityMetric.JACCARD -> intersection.toDouble() / (sizeX + sizeY - intersection)
        SimilarityMetric.OVERLAP -> intersection.toDouble()
    }
}

/**
 * Computes the minimum intersection size required to meet a similarity threshold.
 *
 * @param sizeX size of query string tokens
 * @param sizeY size of candidate string tokens
 * @param threshold similarity threshold
 * @param metric the similarity metric
 * @return minimum intersection size needed
 */
fun getMinIntersection(
    sizeX: Int,
    sizeY: Int,
    threshold: Double,
    metric: SimilarityMetric
): Int {
    return when (metric) {
        SimilarityMetric.COSINE -> {
            val minIntersect = threshold * kotlin.math.sqrt((sizeX * sizeY).toDouble())
            kotlin.math.ceil(minIntersect).toInt()
        }
        SimilarityMetric.DICE -> {
            val minIntersect = threshold * (sizeX + sizeY) / 2.0
            kotlin.math.ceil(minIntersect).toInt()
        }
        SimilarityMetric.JACCARD -> {
            val minIntersect = threshold * (sizeX + sizeY) / (1.0 + threshold)
            kotlin.math.ceil(minIntersect).toInt()
        }
        SimilarityMetric.OVERLAP -> kotlin.math.ceil(threshold).toInt()
    }
}
