package lowered.androidx.room;

/** androidx.room.Relation */
public abstract class Relation {

    /** associateBy()Landroidx/room/Junction; */
    public abstract Object associateBy();

    /** entity()Ljava/lang/Class; */
    public abstract Object entity();

    /** entityColumn()Ljava/lang/String; */
    public abstract String entityColumn();

    /** parentColumn()Ljava/lang/String; */
    public abstract String parentColumn();

    /** projection()[Ljava/lang/String; */
    public abstract String[] projection();
}
