package us.myong.openhealth.domain.model

public data class ProfileDetails(
    public val nickname: String,
    public val locale: String? = null,
    public val avatar: Namespace? = null,
    public val avatarColor: String? = null,
    public val demographics: Demographics = Demographics(),
    public val bloodType: CodeableConcept? = null,
    public val notes: String? = null,
) {
    init {
        require(nickname.isNotBlank() && nickname.length <= 100)
        require(listOfNotNull(locale, avatarColor, notes).none(String::isBlank))
    }
}
