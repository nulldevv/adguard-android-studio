package io.sentry.android.sqlite;

import android.database.CrossProcessCursor;
import io.sentry.HubAdapter;
import io.sentry.IHub;
import io.sentry.ISpan;
import io.sentry.Instrumenter;
import io.sentry.SentryDate;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryStackTraceFactory;
import io.sentry.SpanContext;
import io.sentry.SpanStatus;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.sqlite.a, reason: use source file name */
/* JADX INFO: compiled from: SQLiteSpanManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"Lio/sentry/android/sqlite/a;", "", "Lio/sentry/O;", "hub", "", "databaseName", "<init>", "(Lio/sentry/O;Ljava/lang/String;)V", "T", "sql", "Lkotlin/Function0;", "operation", "a", "(Ljava/lang/String;Lt7/a;)Ljava/lang/Object;", "Lio/sentry/O;", "b", "Ljava/lang/String;", "Lio/sentry/w2;", "c", "Lio/sentry/w2;", "stackTraceFactory", "sentry-android-sqlite_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SQLiteSpanManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String databaseName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SentryStackTraceFactory stackTraceFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public SQLiteSpanManager() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m31508a(String sql, InterfaceC10177a<? extends T> operation) {
        ISpan iSpanMo30120i;
        SpanContext spanContextMo30130q;
        Intrinsics3.m34267g(sql, "sql");
        Intrinsics3.m34267g(operation, "operation");
        SentryDate sentryDateNow = this.hub.mo30216v().getDateProvider().now();
        try {
            T tInvoke = operation.invoke();
            if (tInvoke instanceof CrossProcessCursor) {
                return (T) new SentryCrossProcessCursor((CrossProcessCursor) tInvoke, this, sql);
            }
            ISpan iSpanMo30205i = this.hub.mo30205i();
            iSpanMo30120i = iSpanMo30205i != null ? iSpanMo30205i.mo30120i("db.sql.query", sql, sentryDateNow, Instrumenter.SENTRY) : null;
            if (iSpanMo30120i != null) {
                try {
                    spanContextMo30130q = iSpanMo30120i.mo30130q();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ISpan iSpanMo30205i2 = this.hub.mo30205i();
                        iSpanMo30120i = iSpanMo30205i2 != null ? iSpanMo30205i2.mo30120i("db.sql.query", sql, sentryDateNow, Instrumenter.SENTRY) : null;
                        SpanContext spanContextMo30130q2 = iSpanMo30120i != null ? iSpanMo30120i.mo30130q() : null;
                        if (spanContextMo30130q2 != null) {
                            spanContextMo30130q2.m30268m("auto.db.sqlite");
                        }
                        if (iSpanMo30120i != null) {
                            iSpanMo30120i.mo30104a(SpanStatus.INTERNAL_ERROR);
                        }
                        if (iSpanMo30120i != null) {
                            iSpanMo30120i.mo30116g(th);
                        }
                        throw th;
                    } catch (Throwable th2) {
                        if (iSpanMo30120i != null) {
                            boolean zMo30992a = this.hub.mo30216v().getMainThreadChecker().mo30992a();
                            iSpanMo30120i.mo30108c("blocked_main_thread", Boolean.valueOf(zMo30992a));
                            if (zMo30992a) {
                                iSpanMo30120i.mo30108c("call_stack", this.stackTraceFactory.m32872c());
                            }
                            if (this.databaseName != null) {
                                iSpanMo30120i.mo30108c("db.system", "sqlite");
                                iSpanMo30120i.mo30108c("db.name", this.databaseName);
                            } else {
                                iSpanMo30120i.mo30108c("db.system", "in-memory");
                            }
                            iSpanMo30120i.mo30122j();
                        }
                        throw th2;
                    }
                }
            } else {
                spanContextMo30130q = null;
            }
            if (spanContextMo30130q != null) {
                spanContextMo30130q.m30268m("auto.db.sqlite");
            }
            if (iSpanMo30120i != null) {
                iSpanMo30120i.mo30104a(SpanStatus.OK);
            }
            if (iSpanMo30120i != null) {
                boolean zMo30992a2 = this.hub.mo30216v().getMainThreadChecker().mo30992a();
                iSpanMo30120i.mo30108c("blocked_main_thread", Boolean.valueOf(zMo30992a2));
                if (zMo30992a2) {
                    iSpanMo30120i.mo30108c("call_stack", this.stackTraceFactory.m32872c());
                }
                if (this.databaseName != null) {
                    iSpanMo30120i.mo30108c("db.system", "sqlite");
                    iSpanMo30120i.mo30108c("db.name", this.databaseName);
                } else {
                    iSpanMo30120i.mo30108c("db.system", "in-memory");
                }
                iSpanMo30120i.mo30122j();
            }
            return tInvoke;
        } catch (Throwable th3) {
            th = th3;
            iSpanMo30120i = null;
        }
    }

    public SQLiteSpanManager(IHub hub, String str) {
        Intrinsics3.m34267g(hub, "hub");
        this.hub = hub;
        this.databaseName = str;
        this.stackTraceFactory = new SentryStackTraceFactory(hub.mo30216v());
        SentryIntegrationPackageStorage.m31731c().m31732a("SQLite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SQLiteSpanManager(IHub iHub, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            iHub = HubAdapter.m30226a();
            Intrinsics3.m34266f(iHub, "getInstance()");
        }
        this(iHub, (i10 & 2) != 0 ? null : str);
    }
}
