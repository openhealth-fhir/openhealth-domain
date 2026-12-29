package us.myong.openhealth.domain.port

import us.myong.openhealth.domain.model.AuditEvent

public fun interface AccessAudit {
    public fun append(event: AuditEvent)
}
