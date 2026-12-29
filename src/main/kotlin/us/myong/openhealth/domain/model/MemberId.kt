package us.myong.openhealth.domain.model

import java.util.UUID

@JvmInline
public value class MemberId(
    public val value: String,
) {
    public constructor(uuid: UUID = UUID.randomUUID()) : this(uuid.toString())

    public val uuid: UUID? get() = value.canonicalUuid()

    init {
        require(value.isNotBlank() && value == value.trim())
    }
}
