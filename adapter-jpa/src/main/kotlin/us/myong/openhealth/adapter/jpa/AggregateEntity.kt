package us.myong.openhealth.adapter.jpa

import jakarta.persistence.Column
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.Version

/** Spring Data detects a new row by the nullable version even when its ID is assigned by the domain. */
@MappedSuperclass
public abstract class AggregateEntity protected constructor(
    id: String,
) {
    protected constructor() : this("")

    @field:Id
    @field:Column(nullable = false, updatable = false)
    public open var id: String = id
        protected set

    @field:Version
    public open var version: Long? = null
        protected set
}
