package us.myong.openhealth.domain.model

import java.net.URI

@JvmInline
public value class Namespace(
    public val value: String,
) {
    init {
        require(URI.create(value).isAbsolute) { "An absolute namespace URI is required" }
    }
}
