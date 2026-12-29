package us.myong.openhealth.domain.model

public typealias StructureMapId = Id<StructureMap>

public class StructureMap(
    id: StructureMapId = StructureMapId(),
    public val publication: Publication,
    public val groups: ImmutableList<MappingGroup>,
    public val imports: ImmutableList<Canonical> = immutableListOf(),
) : AggregateRoot<StructureMap>(id) {
    init {
        require(groups.isNotEmpty())
        require(groups.distinctBy { it.name }.size == groups.size)
    }
}
