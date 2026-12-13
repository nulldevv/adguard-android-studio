package p215X7;

import p267c8.DispatchedContinuation;
import p376m6.Result2;
import p376m6.Result3;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.K, reason: use source file name */
/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m19802d2 = {"Lr6/d;", "", "c", "(Lr6/d;)Ljava/lang/String;", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "a", "classSimpleName", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class DebugStrings {
    /* JADX INFO: renamed from: a */
    public static final String m7841a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public static final String m7842b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final String m7843c(Continuation<?> continuation) {
        Object objM21612a;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM21612a = Result2.m21612a(continuation + '@' + m7842b(continuation));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        if (Result2.m21613b(objM21612a) != null) {
            objM21612a = continuation.getClass().getName() + '@' + m7842b(continuation);
        }
        return (String) objM21612a;
    }
}
