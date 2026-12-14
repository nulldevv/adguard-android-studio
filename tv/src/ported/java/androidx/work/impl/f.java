package androidx.work.impl;

/** R8$$SyntheticClass */
public final class f implements androidx.sqlite.db.SupportSQLiteOpenHelper$Factory {
    public final android.content.Context a;

    public f(android.content.Context context) {
        this.a = context;
    }

    public final androidx.sqlite.db.SupportSQLiteOpenHelper create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        android.content.Context context = this.a;
        return androidx.work.impl.WorkDatabase$Companion.a(context, configuration);
    }
}
