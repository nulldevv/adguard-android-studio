package p159P8;

import p209U8.DispatchedContinuation;
import p323e7.Result2;
import p323e7.Result3;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.K, reason: use source file name */
/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m34209d2 = {"Lj7/d;", "", "c", "(Lj7/d;)Ljava/lang/String;", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "a", "classSimpleName", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class DebugStrings {
    /* JADX INFO: renamed from: a */
    public static final String m9852a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public static final String m9853b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final String m9854c(Continuation<?> continuation) {
        Object objM27668a;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM27668a = Result2.m27668a(continuation + '@' + m9853b(continuation));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        if (Result2.m27669b(objM27668a) != null) {
            objM27668a = continuation.getClass().getName() + '@' + m9853b(continuation);
        }
        return (String) objM27668a;
    }
}
