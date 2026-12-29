package us.myong.openhealth.domain.model

public sealed interface MultipleBirth {
    public data object Single : MultipleBirth

    public data class Multiple(
        public val birthOrder: Int? = null,
    ) : MultipleBirth {
        init {
            require(birthOrder == null || birthOrder > 0)
        }
    }
}
