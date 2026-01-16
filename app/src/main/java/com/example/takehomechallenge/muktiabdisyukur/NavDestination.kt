package com.example.takehomechallenge.muktiabdisyukur

object NavDestination {

    // home
    const val HOME = "home"

    // detail character
    const val CHARACTER_DETAIL_ROUTE = "character_detail"
    const val CHARACTER_ID_ARG = "characterId"
    const val CHARACTER_DETAIL = "$CHARACTER_DETAIL_ROUTE/{$CHARACTER_ID_ARG}"

    // search
    const val SEARCH_ROUTE = "search"
    const val SEARCH_QUERY_ARG = "searchQuery"
    const val SEARCH = "$SEARCH_ROUTE/{$SEARCH_QUERY_ARG}"

    // favorite
    const val FAVORITE = "favorite"
}
