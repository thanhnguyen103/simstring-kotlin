package com.simstring

/**
 * Demo application showing SimString usage.
 */

fun main() {
    println("=== SimString Demo ===\n")

    // Create an index with cosine similarity and bigrams
    val index = SimStringIndex(n = 2, metric = SimilarityMetric.COSINE)

    // Add some sample data
    val data = listOf(
        "hello world",
        "hello there",
        "hi there",
        "goodbye world",
        "helllo world",  // typo
        "hello word",    // typo
        "world peace",
        "peaceful world"
    )

    println("Building index with ${data.size} strings...")
    data.forEachIndexed { i, str ->
        index.add(str)
        println("  [$i] $str")
    }
    println()

    // Example 1: Query with high threshold
    val query1 = "hello world"
    val threshold1 = 0.8
    println("Query: \"$query1\" (threshold: $threshold1)")
    val results1 = index.search(query1, threshold1).toList().sortedByDescending { it.second }
    for ((id, score) in results1) {
        println("  ID $id: \"${index.getString(id)}\" (score: %.4f)".format(score))
    }
    println()

    // Example 2: Query with lower threshold
    val query2 = "hello"
    val threshold2 = 0.5
    println("Query: \"$query2\" (threshold: $threshold2)")
    val results2 = index.search(query2, threshold2).toList().sortedByDescending { it.second }
    for ((id, score) in results2) {
        println("  ID $id: \"${index.getString(id)}\" (score: %.4f)".format(score))
    }
    println()

    // Example 3: Typo detection
    val query3 = "helllo world"  // Extra 'l'
    val threshold3 = 0.7
    println("Query: \"$query3\" (threshold: $threshold3) [typo detection]")
    val results3 = index.search(query3, threshold3).toList().sortedByDescending { it.second }
    for ((id, score) in results3) {
        println("  ID $id: \"${index.getString(id)}\" (score: %.4f)".format(score))
    }
    println()

    // Example 4: Different metric (Jaccard)
    val indexJaccard = SimStringIndex(n = 2, metric = SimilarityMetric.JACCARD)
    data.forEach { indexJaccard.add(it) }
    
    val query4 = "world"
    val threshold4 = 0.3
    println("Query: \"$query4\" (threshold: $threshold4, Jaccard metric)")
    val results4 = indexJaccard.search(query4, threshold4).toList().sortedByDescending { it.second }
    for ((id, score) in results4) {
        println("  ID $id: \"${indexJaccard.getString(id)}\" (score: %.4f)".format(score))
    }
    println()

    // Example 5: Using trigrams
    val indexTrigram = SimStringIndex(n = 3, metric = SimilarityMetric.COSINE)
    data.forEach { indexTrigram.add(it) }
    
    val query5 = "hello"
    val threshold5 = 0.6
    println("Query: \"$query5\" (threshold: $threshold5, trigrams)")
    val results5 = indexTrigram.search(query5, threshold5).toList().sortedByDescending { it.second }
    for ((id, score) in results5) {
        println("  ID $id: \"${indexTrigram.getString(id)}\" (score: %.4f)".format(score))
    }
}
