package us.myong.openhealth.domain.model

/** Scalar readings have explicit units. Blood pressure is an observation with two required component slots. */
public enum class VitalSign(
    public val term: LoincTerm,
    public val unit: ClinicalUnit,
) {
    RESPIRATORY_RATE(LoincTerm.L9279_1, ClinicalUnit.PER_MINUTE),
    HEART_RATE(LoincTerm.L8867_4, ClinicalUnit.PER_MINUTE),
    OXYGEN_SATURATION(LoincTerm.L2708_6, ClinicalUnit.PERCENT),
    BODY_TEMPERATURE(LoincTerm.L8310_5, ClinicalUnit.CELSIUS),
    HEIGHT(LoincTerm.L8302_2, ClinicalUnit.CENTIMETRE),
    WEIGHT(LoincTerm.L29463_7, ClinicalUnit.KILOGRAM),
    HEAD_CIRCUMFERENCE(LoincTerm.L9843_4, ClinicalUnit.CENTIMETRE),
    BODY_MASS_INDEX(LoincTerm.L39156_5, ClinicalUnit.KILOGRAM_PER_SQUARE_METRE),
}
