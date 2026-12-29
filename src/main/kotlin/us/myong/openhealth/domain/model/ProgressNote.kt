package us.myong.openhealth.domain.model

import java.time.LocalDate

public typealias ProgressNoteId = Id<ProgressNote>

public class ProgressNote(
    id: ProgressNoteId = ProgressNoteId(),
    public val patientId: PatientId,
    public val conditionId: MemberConditionId,
    public val date: LocalDate,
    public val type: NoteType = NoteType.PROGRESS,
    public val encounterId: EncounterId? = null,
    public val providerName: String? = null,
    public val hospitalName: String? = null,
    public val attending: DoctorAssignment? = null,
) : AggregateRoot<ProgressNote>(id) {
    init {
        require(attending == null || attending.on == date)
        require(providerName == null || providerName.isNotBlank())
        require(hospitalName == null || hospitalName.isNotBlank())
    }

    public var versions: ImmutableList<SignedNote> = immutableListOf()
        private set

    public fun sign(
        content: SoapNote,
        author: PractitionerId,
        context: ActionContext,
    ): SignedNote {
        check(versions.isEmpty())
        val signed = SignedNote(1, content, author, context)
        versions = immutableListOf(signed)
        return signed
    }

    public fun amend(
        expectedVersion: Long,
        content: SoapNote,
        author: PractitionerId,
        context: ActionContext,
        reason: CodeableConcept,
    ): SignedNote {
        val previous = checkNotNull(versions.lastOrNull())
        check(expectedVersion == previous.version)
        require(context.recordedAt >= previous.context.recordedAt && content != previous.content)
        require(versions.none { it.context.requestId == context.requestId })
        val signed = SignedNote(previous.version + 1, content, author, context, reason)
        versions = ImmutableList(versions + signed)
        return signed
    }
}
