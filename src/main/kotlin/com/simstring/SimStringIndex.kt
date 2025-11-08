package com.simstring

/**
 * SimString index for fast approximate string retrieval.
 *
 * Builds an inverted index of n-grams and performs efficient similarity searches
 * with aggressive pruning based on length and posting-list analysis.
 */
class SimStringIndex(
    val n: Int = 2,
    val metric: SimilarityMetric = SimilarityMetric.COSINE
) {
    private val tokenizer = NGramTokenizer(n)
    
    // Maps: stringId -> original string
    private val strings = mutableMapOf<Int, String>()
    
    // Maps: n-gram -> list of (stringId, count in that string)
    private val invertedIndex = mutableMapOf<String, MutableList<Pair<Int, Int>>>()
    
    // Maps: stringId -> set of n-grams for that string
    private val stringTokens = mutableMapOf<Int, Set<String>>()
    
    private var nextId = 0

    /**
     * Adds a string to the index.
     * Returns the assigned ID.
     */
    fun add(text: String): Int {
        val id = nextId++
        strings[id] = text
        
        val tokens = tokenizer.tokenize(text)
        val tokenSet = tokens.toSet()
        stringTokens[id] = tokenSet
        
        // Count occurrences of each token in this string
        val tokenCounts = tokens.groupingBy { it }.eachCount()
        
        // Add to inverted index
        for ((token, count) in tokenCounts) {
            invertedIndex.getOrPut(token) { mutableListOf() }.add(id to count)
        }
        
        return id
    }

    /**
     * Searches for strings similar to the query within the threshold.
     * Returns a map of (stringId -> similarity score) for matching results.
     */
    fun search(query: String, threshold: Double): Map<Int, Double> {
        require(threshold in 0.0..1.0) { "Threshold must be in [0, 1]" }
        
        val queryTokens = tokenizer.tokenize(query)
        val querySet = queryTokens.toSet()
        val querySize = querySet.size
        
        if (querySize == 0) return emptyMap()
        
        // Count candidates by intersection size
        val candidateCounts = mutableMapOf<Int, Int>()
        
        // Process each query token's posting list
        for (token in querySet) {
            val postingList = invertedIndex[token] ?: continue
            for ((stringId, _) in postingList) {
                candidateCounts[stringId] = (candidateCounts[stringId] ?: 0) + 1
            }
        }
        
        val results = mutableMapOf<Int, Double>()
        
        // Filter candidates by threshold
        for ((stringId, intersectionCount) in candidateCounts) {
            val candidateSize = stringTokens[stringId]?.size ?: continue
            
            // Compute minimum intersection needed
            val minIntersection = getMinIntersection(querySize, candidateSize, threshold, metric)
            
            // Prune if intersection is too small
            if (intersectionCount < minIntersection) continue
            
            // Compute actual similarity
            val similarity = computeSimilarity(intersectionCount, querySize, candidateSize, metric)
            
            if (similarity >= threshold) {
                results[stringId] = similarity
            }
        }
        
        return results
    }

    /**
     * Returns the original string for a given ID.
     */
    fun getString(id: Int): String? = strings[id]

    /**
     * Returns the number of strings in the index.
     */
    fun size(): Int = strings.size

    /**
     * Returns all indexed strings.
     */
    fun getAllStrings(): List<String> = strings.values.toList()

    /**
     * Clears the index.
     */
    fun clear() {
        strings.clear()
        invertedIndex.clear()
        stringTokens.clear()
        nextId = 0
    }
}
