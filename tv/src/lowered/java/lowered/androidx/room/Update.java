package lowered.androidx.room;

/** androidx.room.Update */
public abstract class Update {

    /** entity()Ljava/lang/Class; */
    public abstract Object entity();

    /** onConflict()I */
    public abstract int onConflict();
}
