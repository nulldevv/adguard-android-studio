package lowered.androidx.room;

/** androidx.room.AutoMigration */
public abstract class AutoMigration {

    /** from()I */
    public abstract int from();

    /** spec()Ljava/lang/Class; */
    public abstract Object spec();

    /** to()I */
    public abstract int to();
}
