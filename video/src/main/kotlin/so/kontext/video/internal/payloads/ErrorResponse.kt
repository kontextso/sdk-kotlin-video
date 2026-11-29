package so.kontext.video.internal.payloads

/**
 * The ad server's error body (JSON:API-shaped, see the API's Common page). Each item's fields are read leniently:
 * a missing, null or wrongly typed field is `null`, so an item with less than the contract still reaches the log.
 * The list itself is not: an entry that is not an object fails the whole body, which then counts as none, and the
 * client reports the HTTP status alone, which still decides everything. The SDK acts on no code today; the item
 * goes to the log as its `title` and `detail`, else its `code`. As the Swift SDK's `ErrorResponse`.
 */
internal object ErrorResponse {
    class Item(val status: String?, val code: String?, val title: String?, val detail: String?) {
        /**
         * The item as one log phrase; `null` when the server sent none of the three. The title is the kind of
         * problem and the detail what is wrong this time (the field of a refused request), so both are shown,
         * `title: detail`; the code stands in when there is neither. An empty title is shown as it is, on purpose:
         * the contract always sets `title`, so an empty one is a server bug the log should show.
         */
        val summary: String? get() = if (title != null && detail != null) "$title: $detail" else title ?: detail ?: code
    }

    /** The items of an error body; empty when it is not one. */
    fun parse(text: String): List<Item> = runCatching {
        JsonParser.parse(text).obj()?.get("errors")?.arr()?.map { element ->
            val item = element.obj() ?: error("not an object")
            Item(item.str("status"), item.str("code"), item.str("title"), item.str("detail"))
        }
    }.getOrNull() ?: emptyList()
}
