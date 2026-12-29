package us.myong.openhealth.domain.model

public enum class SequenceType(
    wire: String,
) : BoundCode {
    DNA("dna"),
    RNA("rna"),
    AMINO_ACID("aa"),
    ;

    override val code: Code = Code(wire)
}
