package lowered.androidx.room;

/** androidx.room.Insert */
public abstract class Insert {

    /** entity()Ljava/lang/Class; */
    public abstract Object entity();

    /** onConflict()I */
    public abstract int onConflict();
}
