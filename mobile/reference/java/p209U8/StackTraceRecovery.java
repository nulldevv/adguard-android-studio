package p209U8;

import p260a.CoroutineDebugging;
import p323e7.Result2;
import p323e7.Result3;
import p400l7.ContinuationImpl;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.E, reason: use source file name */
/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001c\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b*\f\b\u0000\u0010\u0010\"\u00020\u000f2\u00020\u000f*\f\b\u0000\u0010\u0011\"\u00020\u00052\u00020\u0005¨\u0006\u0012"}, m34209d2 = {"", "E", "exception", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/StackTraceElement;", "Ljava/lang/StackTraceElement;", "ARTIFICIAL_FRAME", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "baseContinuationImplClassName", "c", "stackTraceRecoveryClassName", "Ll7/e;", "CoroutineStackFrame", "StackTraceElement", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class StackTraceRecovery {

    /* JADX INFO: renamed from: a */
    public static final StackTraceElement f10483a = new CoroutineDebugging().m14226a();

    /* JADX INFO: renamed from: b */
    public static final String f10484b;

    /* JADX INFO: renamed from: c */
    public static final String f10485c;

    static {
        Object objM27668a;
        Object objM27668a2;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM27668a = Result2.m27668a(ContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        if (Result2.m27669b(objM27668a) != null) {
            objM27668a = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f10484b = (String) objM27668a;
        try {
            objM27668a2 = Result2.m27668a(StackTraceRecovery.class.getCanonicalName());
        } catch (Throwable th2) {
            Result2.Companion companion3 = Result2.INSTANCE;
            objM27668a2 = Result2.m27668a(Result3.m27672a(th2));
        }
        if (Result2.m27669b(objM27668a2) != null) {
            objM27668a2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f10485c = (String) objM27668a2;
    }

    /* JADX INFO: renamed from: a */
    public static final <E extends Throwable> E m11895a(E e10) {
        return e10;
    }
}
