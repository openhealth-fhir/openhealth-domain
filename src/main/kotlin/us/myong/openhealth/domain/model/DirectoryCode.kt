package us.myong.openhealth.domain.model

/** Recognized codes assist local workflows. Other codings remain on the original CodeableConcept. */
public interface DirectoryCode {
    public val system: Namespace
    public val code: Code

    public fun concept(): CodeableConcept = CodeableConcept(immutableListOf(Coding(code, system)))

    public fun matches(term: CodeableConcept): Boolean = term.contains(system, code)
}
