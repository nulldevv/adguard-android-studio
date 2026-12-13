package p402p2;

import java.util.List;
import java.util.concurrent.ExecutionException;
import p376m6.Result2;
import p376m6.Result3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.D */
/* JADX INFO: compiled from: ReportedFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"Lp2/D;", "Ljava/util/concurrent/ExecutionException;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", "a", "()Z", "", "", "e", "Ljava/util/List;", "suppressedAtReport", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6847D extends ExecutionException {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<Integer> suppressedAtReport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6847D(Throwable cause) {
        Object objM21612a;
        super(cause);
        Intrinsics.m19859f(cause, "cause");
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM21612a = Result2.m21612a(C6849F.m22962e(cause));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        this.suppressedAtReport = (List) (Result2.m21614c(objM21612a) ? null : objM21612a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22955a() {
        if (this.suppressedAtReport != null) {
            Throwable cause = getCause();
            if (Intrinsics.m19854a(cause != null ? C6849F.m22962e(cause) : null, this.suppressedAtReport)) {
                return false;
            }
        }
        return true;
    }
}
