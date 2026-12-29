package us.myong.openhealth.domain.model

/** Closed R4 bindings. Example and preferred terminology remains open to other coding systems. */
public interface BoundCode {
    public val code: Code
}

internal fun <T : BoundCode> Code.requireBinding(values: List<T>): T =
    requireNotNull(values.firstOrNull { it.code == this }) { "Unknown code in required binding" }

internal fun <T : BoundCode> CodeableConcept.requireBinding(
    system: Namespace,
    values: List<T>,
): T {
    val codes = codings.filter { it.system == system }.map { it.code }.distinct()
    return requireNotNull(codes.singleOrNull()) { "Expected one code in the bound system" }.requireBinding(values)
}

internal fun List<Code>.resourceTypes(): ImmutableList<R4ResourceType> =
    ImmutableList(map { requireNotNull(R4ResourceType.from(it)) })
