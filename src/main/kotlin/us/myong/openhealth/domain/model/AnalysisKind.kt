package us.myong.openhealth.domain.model

/** Shared registry for the existing queue, worker selection and reporting. Other codes remain representable. */
public enum class AnalysisKind(
    public val code: Code,
) {
    IMAGING(Code("imaging")),
    VITALS(Code("vitals")),
    EXERCISE(Code("exercise")),
    LAB(Code("lab")),
    COMPREHENSIVE(Code("comprehensive")),
    DIET_PLAN(Code("dietPlan")),
    SUPPLEMENT_PLAN(Code("supplementPlan")),
    MEDICATION(Code("medication")),
    CHECKUP_PLAN(Code("checkupPlan")),
    MESH_GENERATION(Code("meshGeneration")),
    SEGMENTATION(Code("segmentation")),
    MUSCLE_SEGMENTATION(Code("muscleSegmentation")),
    LUNG_ANALYSIS(Code("lungAnalysis")),
    LIVER_ANALYSIS(Code("liverAnalysis")),
    ;

    public companion object {
        private val byCode = entries.associateBy { it.code }

        public fun from(code: Code): AnalysisKind? = byCode[code]
    }
}
