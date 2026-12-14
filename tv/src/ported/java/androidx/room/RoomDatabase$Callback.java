package androidx.room;

/** RoomDatabase.kt */
public abstract class RoomDatabase$Callback {
    public RoomDatabase$Callback() {}

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
    }

    public void onDestructiveMigration(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
    }
}
