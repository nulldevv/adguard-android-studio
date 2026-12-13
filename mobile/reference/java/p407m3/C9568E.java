package p407m3;

import java.util.List;
import java.util.concurrent.ExecutionException;
import p323e7.Result2;
import p323e7.Result3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.E */
/* JADX INFO: compiled from: ReportedFailures.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lm3/E;", "Ljava/util/concurrent/ExecutionException;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", "a", "()Z", "", "", "e", "Ljava/util/List;", "suppressedAtReport", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9568E extends ExecutionException {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<Integer> suppressedAtReport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9568E(Throwable cause) {
        Object objM27668a;
        super(cause);
        Intrinsics3.m34267g(cause, "cause");
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM27668a = Result2.m27668a(C9570G.m34943e(cause));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        this.suppressedAtReport = (List) (Result2.m27670c(objM27668a) ? null : objM27668a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m34936a() {
        if (this.suppressedAtReport != null) {
            Throwable cause = getCause();
            if (Intrinsics3.m34262b(cause != null ? C9570G.m34943e(cause) : null, this.suppressedAtReport)) {
                return false;
            }
        }
        return true;
    }
}
