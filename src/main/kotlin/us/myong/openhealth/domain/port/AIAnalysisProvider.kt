package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AIAnalysisArtifact
import us.myong.openhealth.domain.model.AIAnalysisRequest

/** A provider adapter resolves the approved input and stores output outside the shared domain. */
public fun interface AIAnalysisProvider {
    public fun analyze(request: AIAnalysisRequest): AIAnalysisArtifact
}
