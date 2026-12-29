package us.myong.openhealth.domain.model

/** The R4 all-types binding combines resource, data and abstract types. Wire spellings are case sensitive. */
public sealed interface R4Type : BoundCode {
    public companion object {
        public fun from(code: Code): R4Type? =
            R4ResourceType.from(code) ?: R4DataType.from(code) ?: R4AbstractType.from(code)
    }
}
