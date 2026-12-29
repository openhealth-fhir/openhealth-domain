package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.ImmutableList

/** One-based page number. Storage adapters translate to their own indexing scheme. */
public data class PageRequest(
    public val number: Int,
    public val size: Int,
) {
    init {
        require(number > 0) { "Page numbers start at one" }
        require(size > 0) { "Page size must be positive" }
    }

    public val offset: Long get() = (number - 1).toLong() * size
}

/** Compatibility for an already ordered snapshot. Persistent adapters should page at the data source. */
public fun <T> List<T>.page(request: PageRequest): PageResult<T> {
    val start = minOf(request.offset, size.toLong()).toInt()
    val end = start + minOf(request.size, size - start)
    return PageResult(request, ImmutableList(subList(start, end)), size.toLong())
}
