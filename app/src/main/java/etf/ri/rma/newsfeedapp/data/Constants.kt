package etf.ri.rma.newsfeedapp.data

object Constants {
    val CATEGORY_MAP = mapOf(
        "Sve" to "general",
        "Nauka" to "science",
        "Sport" to "sports",
        "Ekonomija" to "business",
        "Zdravlje" to "health",
        "Zabava" to "entertainment",
        "Tehnologija" to "tech",
        "Politika" to "politics",
        "Hrana" to "food",
        "Putovanje" to "travel"
    )

    val UI_CATEGORIES: List<String> = CATEGORY_MAP.keys.toList()
}