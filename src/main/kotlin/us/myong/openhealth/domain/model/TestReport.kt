package us.myong.openhealth.domain.model

import java.math.BigDecimal

public typealias TestReportId = Id<TestReport>

public class TestReport(
    id: TestReportId = TestReportId(),
    public val status: TestReportStatus,
    public val script: TestScriptId,
    public val result: TestResult,
    public val issued: ClinicalTime? = null,
    public val score: BigDecimal? = null,
    public val cases: ImmutableList<Code> = immutableListOf(),
) : AggregateRoot<TestReport>(id) {
    init {
        require(score == null || score in BigDecimal.ZERO..BigDecimal.ONE)
    }
}
