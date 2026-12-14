package lowered.androidx.room;

/** androidx.room.Entity */
public abstract class Entity {

    /** foreignKeys()[Landroidx/room/ForeignKey; */
    public abstract Object[] foreignKeys();

    /** ignoredColumns()[Ljava/lang/String; */
    public abstract String[] ignoredColumns();

    /** indices()[Landroidx/room/Index; */
    public abstract Object[] indices();

    /** inheritSuperIndices()Z */
    public abstract boolean inheritSuperIndices();

    /** primaryKeys()[Ljava/lang/String; */
    public abstract String[] primaryKeys();

    /** tableName()Ljava/lang/String; */
    public abstract String tableName();
}
