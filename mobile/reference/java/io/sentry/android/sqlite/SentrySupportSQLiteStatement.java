package io.sentry.android.sqlite;

import androidx.sqlite.p274db.SupportSQLiteStatement;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.sqlite.e, reason: use source file name */
/* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m34209d2 = {"Lio/sentry/android/sqlite/e;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "delegate", "Lio/sentry/android/sqlite/a;", "sqLiteSpanManager", "", "sql", "<init>", "(Landroidx/sqlite/db/SupportSQLiteStatement;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V", "", "index", "", "value", "Le7/E;", "bindBlob", "(I[B)V", "", "bindDouble", "(ID)V", "", "bindLong", "(IJ)V", "bindNull", "(I)V", "bindString", "(ILjava/lang/String;)V", "clearBindings", "()V", "close", "execute", "executeUpdateDelete", "()I", "executeInsert", "()J", "simpleQueryForLong", "simpleQueryForString", "()Ljava/lang/String;", "e", "Landroidx/sqlite/db/SupportSQLiteStatement;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/sqlite/a;", "j", "Ljava/lang/String;", "sentry-android-sqlite_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SentrySupportSQLiteStatement implements SupportSQLiteStatement {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SupportSQLiteStatement delegate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SQLiteSpanManager sqLiteSpanManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String sql;

    /* JADX INFO: renamed from: io.sentry.android.sqlite.e$a */
    /* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SentrySupportSQLiteStatement.this.delegate.execute();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.e$b */
    /* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Long> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SentrySupportSQLiteStatement.this.delegate.executeInsert());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.e$c */
    /* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Integer> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(SentrySupportSQLiteStatement.this.delegate.executeUpdateDelete());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.e$d */
    /* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Long> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SentrySupportSQLiteStatement.this.delegate.simpleQueryForLong());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.e$e */
    /* JADX INFO: compiled from: SentrySupportSQLiteStatement.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return SentrySupportSQLiteStatement.this.delegate.simpleQueryForString();
        }
    }

    public SentrySupportSQLiteStatement(SupportSQLiteStatement delegate, SQLiteSpanManager sqLiteSpanManager, String sql) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(sqLiteSpanManager, "sqLiteSpanManager");
        Intrinsics3.m34267g(sql, "sql");
        this.delegate = delegate;
        this.sqLiteSpanManager = sqLiteSpanManager;
        this.sql = sql;
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void bindBlob(int index, byte[] value) {
        Intrinsics3.m34267g(value, "value");
        this.delegate.bindBlob(index, value);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void bindDouble(int index, double value) {
        this.delegate.bindDouble(index, value);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void bindLong(int index, long value) {
        this.delegate.bindLong(index, value);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void bindNull(int index) {
        this.delegate.bindNull(index);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void bindString(int index, String value) {
        Intrinsics3.m34267g(value, "value");
        this.delegate.bindString(index, value);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteProgram
    public void clearBindings() {
        this.delegate.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteStatement
    public void execute() {
        this.sqLiteSpanManager.m31508a(this.sql, new a());
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteStatement
    public long executeInsert() {
        return ((Number) this.sqLiteSpanManager.m31508a(this.sql, new b())).longValue();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteStatement
    public int executeUpdateDelete() {
        return ((Number) this.sqLiteSpanManager.m31508a(this.sql, new c())).intValue();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteStatement
    public long simpleQueryForLong() {
        return ((Number) this.sqLiteSpanManager.m31508a(this.sql, new d())).longValue();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteStatement
    public String simpleQueryForString() {
        return (String) this.sqLiteSpanManager.m31508a(this.sql, new e());
    }
}
