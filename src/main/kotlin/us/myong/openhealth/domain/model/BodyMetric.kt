package us.myong.openhealth.domain.model

/** Units describe the measurements, independent of a vendor's field names or unverified terminology. */
public enum class BodyMetric(
    public val clinicalUnit: ClinicalUnit,
) {
    WEIGHT(ClinicalUnit.KILOGRAM),
    BODY_MASS_INDEX(ClinicalUnit.KILOGRAM_PER_SQUARE_METRE),
    FAT_PERCENT(ClinicalUnit.PERCENT),
    TOTAL_BODY_WATER(ClinicalUnit.LITRE),
    BASAL_METABOLIC_RATE(ClinicalUnit.KILOCALORIE_PER_DAY),
    FAT_MASS(ClinicalUnit.KILOGRAM),
    SKELETAL_MUSCLE(ClinicalUnit.KILOGRAM),
    FAT_FREE_MASS(ClinicalUnit.KILOGRAM),
    INTRACELLULAR_WATER(ClinicalUnit.LITRE),
    EXTRACELLULAR_WATER(ClinicalUnit.LITRE),
    EXTRACELLULAR_WATER_RATIO(ClinicalUnit.RATIO),
    PROTEIN(ClinicalUnit.KILOGRAM),
    MINERALS(ClinicalUnit.KILOGRAM),
    VISCERAL_FAT_LEVEL(ClinicalUnit.LEVEL),
    SCORE(ClinicalUnit.SCORE),
    WAIST_HIP_RATIO(ClinicalUnit.RATIO),
    ;

    public val unit: String get() = clinicalUnit.code.value
}
