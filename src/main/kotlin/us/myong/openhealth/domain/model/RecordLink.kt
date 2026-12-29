package us.myong.openhealth.domain.model

import kotlin.reflect.KClass

/** A heterogeneous reference still pairs the record class and ID at the call site. */
public data class RecordLink<T : Any>(
    public val type: KClass<T>,
    public val id: Id<T>,
)
