package p224Y7;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import p376m6.Result2;
import p376m6.Result3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.e, reason: use source file name */
/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u0012\u0004\b\b\u0010\t\"\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Landroid/os/Looper;", "", "async", "Landroid/os/Handler;", "a", "(Landroid/os/Looper;Z)Landroid/os/Handler;", "LY7/d;", "LY7/d;", "getMain$annotations", "()V", "Main", "Landroid/view/Choreographer;", "choreographer", "Landroid/view/Choreographer;", "kotlinx-coroutines-android"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class HandlerDispatcher4 {

    /* JADX INFO: renamed from: a */
    public static final HandlerDispatcher3 f6659a;
    private static volatile Choreographer choreographer;

    static {
        Object objM21612a;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM21612a = Result2.m21612a(new HandlerDispatcher2(m8306a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        f6659a = (HandlerDispatcher3) (Result2.m21614c(objM21612a) ? null : objM21612a);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public static final Handler m8306a(Looper looper, boolean z9) throws IllegalAccessException, InvocationTargetException {
        if (!z9) {
            return new Handler(looper);
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics.m19857d(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
