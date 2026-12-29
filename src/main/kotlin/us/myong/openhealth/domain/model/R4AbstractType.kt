package us.myong.openhealth.domain.model

public enum class R4AbstractType(
    wire: String,
) : R4Type {
    TYPE("Type"),
    ANY("Any"),
    ;

    override val code: Code = Code(wire)

    public companion object {
        private val byCode = entries.associateBy { it.code }

        public fun from(code: Code): R4AbstractType? = byCode[code]
    }
}
