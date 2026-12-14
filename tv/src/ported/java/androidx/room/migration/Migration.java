package androidx.room.migration;

/** Migration.java */
public abstract class Migration {
    public final int endVersion;
    public final int startVersion;

    public Migration(int value, int value2) {
        this.startVersion = value;
        this.endVersion = value2;
    }

    public abstract void migrate(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase);
}
