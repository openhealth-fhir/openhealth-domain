package us.myong.openhealth.domain.model

public enum class MeshFormat(
    public val code: String,
) {
    STL("stl"),
    OBJ("obj"),
    PLY("ply"),
    GLB("glb"),
}
