package com.example.zoospot.data.remote.dto

data class SearchResponse(
    val results: List<SearchResult>
)

data class SearchResult(

    val scientificName: String? = null,

    val canonicalName: String? = null,

    val vernacularName: String? = null,

    val kingdom: String? = null
)