package io.sentry.android.sqlite;

import androidx.sqlite.db.SupportSQLiteStatement;
import io.sentry.android.sqlite.e$b;
import io.sentry.android.sqlite.e$c;
import io.sentry.android.sqlite.e$d;
import kotlin.jvm.internal.p;

/** SentrySupportSQLiteStatement.kt */
@kotlin.Metadata(
    d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0010H\u0096\u0001\u00a2\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0013H\u0096\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0096\u0001\u00a2\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0096\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\rH\u0016\u00a2\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\b\"\u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b)\u0010*\u00a8\u0006+"},
    d2 = {"Lio/sentry/android/sqlite/e;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "delegate", "Lio/sentry/android/sqlite/a;", "sqLiteSpanManager", "", "sql", "<init>", "(Landroidx/sqlite/db/SupportSQLiteStatement;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V", "", "index", "", "value", "Le7/E;", "bindBlob", "(I[B)V", "", "bindDouble", "(ID)V", "", "bindLong", "(IJ)V", "bindNull", "(I)V", "bindString", "(ILjava/lang/String;)V", "clearBindings", "()V", "close", "execute", "executeUpdateDelete", "()I", "executeInsert", "()J", "simpleQueryForLong", "simpleQueryForString", "()Ljava/lang/String;", "e", "Landroidx/sqlite/db/SupportSQLiteStatement;", "sqLiteSpanManager", "Lio/sentry/android/sqlite/a;", "sql", "Ljava/lang/String;", "sentry-android-sqlite_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class e implements SupportSQLiteStatement {
    public final SupportSQLiteStatement e;
    public final a sqLiteSpanManager;
    public final String sql;

    public e(SupportSQLiteStatement delegate, a sqLiteSpanManager, String sql) {
        p.g(delegate, "delegate");
        p.g(sqLiteSpanManager, "sqLiteSpanManager");
        p.g(sql, "sql");
        this.e = delegate;
        this.sqLiteSpanManager = sqLiteSpanManager;
        this.sql = sql;
    }

    public static final SupportSQLiteStatement f(e value) {
        return value.e;
    }

    public void bindBlob(int index, byte[] value) {
        p.g(value, "value");
        this.e.bindBlob(index, value);
    }

    public void bindDouble(int index, double value) {
        this.e.bindDouble(index, value);
    }

    public void bindLong(int index, long value) {
        this.e.bindLong(index, value);
    }

    public void bindNull(int index) {
        this.e.bindNull(index);
    }

    public void bindString(int index, String value) {
        p.g(value, "value");
        this.e.bindString(index, value);
    }

    public void clearBindings() {
        this.e.clearBindings();
    }

    public void close() throws java.io.IOException {
        this.e.close();
    }

    public void execute() {
        this.sqLiteSpanManager.a(this.sql, new io.sentry.android.sqlite.e$a(this));
    }

    public long executeInsert() {
        return ((Number)this.sqLiteSpanManager.a(this.sql, new e$b(this))).longValue();
    }

    public int executeUpdateDelete() {
        return ((Number)this.sqLiteSpanManager.a(this.sql, new e$c(this))).intValue();
    }

    public long simpleQueryForLong() {
        return ((Number)this.sqLiteSpanManager.a(this.sql, new e$d(this))).longValue();
    }

    public String simpleQueryForString() {
        return (String)this.sqLiteSpanManager.a(this.sql, new io.sentry.android.sqlite.e$e(this));
    }
}
