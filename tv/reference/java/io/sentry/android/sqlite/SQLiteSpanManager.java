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
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.sqlite.a, reason: use source file name */
/* JADX INFO: compiled from: SQLiteSpanManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lio/sentry/android/sqlite/a;", "", "Lio/sentry/O;", "hub", "", "databaseName", "<init>", "(Lio/sentry/O;Ljava/lang/String;)V", "T", "sql", "Lkotlin/Function0;", "operation", "a", "(Ljava/lang/String;LB6/a;)Ljava/lang/Object;", "Lio/sentry/O;", "b", "Ljava/lang/String;", "Lio/sentry/w2;", "c", "Lio/sentry/w2;", "stackTraceFactory", "sentry-android-sqlite_release"}, m19803k = 1, m19804mv = {1, 8, 0})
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
    public final <T> T m17328a(String sql, InterfaceC0107a<? extends T> operation) {
        ISpan iSpanMo15940i;
        SpanContext spanContextMo15950q;
        Intrinsics.m19859f(sql, "sql");
        Intrinsics.m19859f(operation, "operation");
        SentryDate sentryDateNow = this.hub.mo16036v().getDateProvider().now();
        try {
            T tInvoke = operation.invoke();
            if (tInvoke instanceof CrossProcessCursor) {
                return (T) new SentryCrossProcessCursor((CrossProcessCursor) tInvoke, this, sql);
            }
            ISpan iSpanMo16025i = this.hub.mo16025i();
            iSpanMo15940i = iSpanMo16025i != null ? iSpanMo16025i.mo15940i("db.sql.query", sql, sentryDateNow, Instrumenter.SENTRY) : null;
            if (iSpanMo15940i != null) {
                try {
                    spanContextMo15950q = iSpanMo15940i.mo15950q();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ISpan iSpanMo16025i2 = this.hub.mo16025i();
                        iSpanMo15940i = iSpanMo16025i2 != null ? iSpanMo16025i2.mo15940i("db.sql.query", sql, sentryDateNow, Instrumenter.SENTRY) : null;
                        SpanContext spanContextMo15950q2 = iSpanMo15940i != null ? iSpanMo15940i.mo15950q() : null;
                        if (spanContextMo15950q2 != null) {
                            spanContextMo15950q2.m16088m("auto.db.sqlite");
                        }
                        if (iSpanMo15940i != null) {
                            iSpanMo15940i.mo15924a(SpanStatus.INTERNAL_ERROR);
                        }
                        if (iSpanMo15940i != null) {
                            iSpanMo15940i.mo15936g(th);
                        }
                        throw th;
                    } catch (Throwable th2) {
                        if (iSpanMo15940i != null) {
                            boolean zMo16812a = this.hub.mo16036v().getMainThreadChecker().mo16812a();
                            iSpanMo15940i.mo15928c("blocked_main_thread", Boolean.valueOf(zMo16812a));
                            if (zMo16812a) {
                                iSpanMo15940i.mo15928c("call_stack", this.stackTraceFactory.m18692c());
                            }
                            if (this.databaseName != null) {
                                iSpanMo15940i.mo15928c("db.system", "sqlite");
                                iSpanMo15940i.mo15928c("db.name", this.databaseName);
                            } else {
                                iSpanMo15940i.mo15928c("db.system", "in-memory");
                            }
                            iSpanMo15940i.mo15942j();
                        }
                        throw th2;
                    }
                }
            } else {
                spanContextMo15950q = null;
            }
            if (spanContextMo15950q != null) {
                spanContextMo15950q.m16088m("auto.db.sqlite");
            }
            if (iSpanMo15940i != null) {
                iSpanMo15940i.mo15924a(SpanStatus.OK);
            }
            if (iSpanMo15940i != null) {
                boolean zMo16812a2 = this.hub.mo16036v().getMainThreadChecker().mo16812a();
                iSpanMo15940i.mo15928c("blocked_main_thread", Boolean.valueOf(zMo16812a2));
                if (zMo16812a2) {
                    iSpanMo15940i.mo15928c("call_stack", this.stackTraceFactory.m18692c());
                }
                if (this.databaseName != null) {
                    iSpanMo15940i.mo15928c("db.system", "sqlite");
                    iSpanMo15940i.mo15928c("db.name", this.databaseName);
                } else {
                    iSpanMo15940i.mo15928c("db.system", "in-memory");
                }
                iSpanMo15940i.mo15942j();
            }
            return tInvoke;
        } catch (Throwable th3) {
            th = th3;
            iSpanMo15940i = null;
        }
    }

    public SQLiteSpanManager(IHub hub, String str) {
        Intrinsics.m19859f(hub, "hub");
        this.hub = hub;
        this.databaseName = str;
        this.stackTraceFactory = new SentryStackTraceFactory(hub.mo16036v());
        SentryIntegrationPackageStorage.m17551c().m17552a("SQLite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SQLiteSpanManager(IHub iHub, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 1) != 0) {
            iHub = HubAdapter.m16046a();
            Intrinsics.m19858e(iHub, "getInstance()");
        }
        this(iHub, (i9 & 2) != 0 ? null : str);
    }
}
