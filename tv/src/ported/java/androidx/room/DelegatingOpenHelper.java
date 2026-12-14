package androidx.room;

/** DelegatingOpenHelper.kt */
public interface DelegatingOpenHelper {
    androidx.sqlite.db.SupportSQLiteOpenHelper getDelegate();
}
