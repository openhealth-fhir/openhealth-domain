package us.myong.openhealth.domain.model

public enum class R4Version(
    wire: String,
) : BoundCode {
    V0_01("0.01"),
    V0_05("0.05"),
    V0_06("0.06"),
    V0_11("0.11"),
    V0_0_80("0.0.80"),
    V0_0_81("0.0.81"),
    V0_0_82("0.0.82"),
    V0_4_0("0.4.0"),
    V0_5_0("0.5.0"),
    V1_0_0("1.0.0"),
    V1_0_1("1.0.1"),
    V1_0_2("1.0.2"),
    V1_1_0("1.1.0"),
    V1_4_0("1.4.0"),
    V1_6_0("1.6.0"),
    V1_8_0("1.8.0"),
    V3_0_0("3.0.0"),
    V3_0_1("3.0.1"),
    V3_3_0("3.3.0"),
    V3_5_0("3.5.0"),
    V4_0_0("4.0.0"),
    V4_0_1("4.0.1"),
    ;

    override val code: Code = Code(wire)

    public companion object {
        private val byCode = entries.associateBy { it.code }

        public fun from(code: Code): R4Version? = byCode[code]
    }
}
