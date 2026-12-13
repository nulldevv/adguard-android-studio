package io.sentry.android.sqlite;

import androidx.annotation.RequiresApi;
import androidx.sqlite.p274db.SupportSQLiteDatabase;
import androidx.sqlite.p274db.SupportSQLiteOpenHelper;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p477s7.JvmPlatformAnnotations;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.sqlite.d, reason: use source file name */
/* JADX INFO: compiled from: SentrySupportSQLiteOpenHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0016¨\u0006%"}, m34209d2 = {"Lio/sentry/android/sqlite/d;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegate", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V", "Le7/E;", "close", "()V", "", "enabled", "setWriteAheadLoggingEnabled", "(Z)V", "e", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Lio/sentry/android/sqlite/a;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/sqlite/a;", "sqLiteSpanManager", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "j", "Le7/g;", "v", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "sentryWritableDatabase", "k", "p", "sentryReadableDatabase", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "getWritableDatabase", "writableDatabase", "getReadableDatabase", "readableDatabase", "l", "a", "sentry-android-sqlite_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SentrySupportSQLiteOpenHelper implements SupportSQLiteOpenHelper {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SupportSQLiteOpenHelper delegate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SQLiteSpanManager sqLiteSpanManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 sentryWritableDatabase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 sentryReadableDatabase;

    /* JADX INFO: renamed from: io.sentry.android.sqlite.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SentrySupportSQLiteOpenHelper.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lio/sentry/android/sqlite/d$a;", "", "<init>", "()V", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegate", "a", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "sentry-android-sqlite_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final SupportSQLiteOpenHelper m31521a(SupportSQLiteOpenHelper delegate) {
            Intrinsics3.m34267g(delegate, "delegate");
            return delegate instanceof SentrySupportSQLiteOpenHelper ? delegate : new SentrySupportSQLiteOpenHelper(delegate, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.d$b */
    /* JADX INFO: compiled from: SentrySupportSQLiteOpenHelper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lio/sentry/android/sqlite/c;", "a", "()Lio/sentry/android/sqlite/c;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<SentrySupportSQLiteDatabase> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SentrySupportSQLiteDatabase invoke() {
            return new SentrySupportSQLiteDatabase(SentrySupportSQLiteOpenHelper.this.delegate.getReadableDatabase(), SentrySupportSQLiteOpenHelper.this.sqLiteSpanManager);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.d$c */
    /* JADX INFO: compiled from: SentrySupportSQLiteOpenHelper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lio/sentry/android/sqlite/c;", "a", "()Lio/sentry/android/sqlite/c;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SentrySupportSQLiteDatabase> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SentrySupportSQLiteDatabase invoke() {
            return new SentrySupportSQLiteDatabase(SentrySupportSQLiteOpenHelper.this.delegate.getWritableDatabase(), SentrySupportSQLiteOpenHelper.this.sqLiteSpanManager);
        }
    }

    public /* synthetic */ SentrySupportSQLiteOpenHelper(SupportSQLiteOpenHelper supportSQLiteOpenHelper, DefaultConstructorMarker defaultConstructorMarker) {
        this(supportSQLiteOpenHelper);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: n */
    public static final SupportSQLiteOpenHelper m31518n(SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        return INSTANCE.m31521a(supportSQLiteOpenHelper);
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteOpenHelper
    /* JADX INFO: renamed from: getDatabaseName */
    public String getName() {
        return this.delegate.getName();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getReadableDatabase() {
        return m31519p();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getWritableDatabase() {
        return m31520v();
    }

    /* JADX INFO: renamed from: p */
    public final SupportSQLiteDatabase m31519p() {
        return (SupportSQLiteDatabase) this.sentryReadableDatabase.getValue();
    }

    @Override // androidx.sqlite.p274db.SupportSQLiteOpenHelper
    @RequiresApi(api = 16)
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        this.delegate.setWriteAheadLoggingEnabled(enabled);
    }

    /* JADX INFO: renamed from: v */
    public final SupportSQLiteDatabase m31520v() {
        return (SupportSQLiteDatabase) this.sentryWritableDatabase.getValue();
    }

    public SentrySupportSQLiteOpenHelper(SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.delegate = supportSQLiteOpenHelper;
        this.sqLiteSpanManager = new SQLiteSpanManager(null, supportSQLiteOpenHelper.getName(), 1, null);
        this.sentryWritableDatabase = LazyJVM.m27662b(new c());
        this.sentryReadableDatabase = LazyJVM.m27662b(new b());
    }
}
