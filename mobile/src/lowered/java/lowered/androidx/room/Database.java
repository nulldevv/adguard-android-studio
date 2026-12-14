package lowered.androidx.room;

/** androidx.room.Database */
public abstract class Database {

    /** autoMigrations()[Landroidx/room/AutoMigration; */
    public abstract Object[] autoMigrations();

    /** entities()[Ljava/lang/Class; */
    public abstract Object[] entities();

    /** exportSchema()Z */
    public abstract boolean exportSchema();

    /** version()I */
    public abstract int version();

    /** views()[Ljava/lang/Class; */
    public abstract Object[] views();
}
