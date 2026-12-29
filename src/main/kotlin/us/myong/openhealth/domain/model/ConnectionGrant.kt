package us.myong.openhealth.domain.model

import java.time.Instant

/** Consent metadata only. Adapters resolve provider credentials using the connection ID. */
public data class ConnectionGrant(
    public val authorizedAt: Instant,
    public val expiresAt: Instant? = null,
    public val automatic: Boolean = false,
) {
    init {
        require(expiresAt == null || expiresAt > authorizedAt)
    }
}
