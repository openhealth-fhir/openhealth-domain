package us.myong.openhealth.domain.model

public data class ConnectionRegistration(
    public val provider: PersonalProvider,
    public val connectionId: PersonalConnectionId,
)
