package p169Q8;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import p323e7.Result2;
import p323e7.Result3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q8.e, reason: use source file name */
/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u0012\u0004\b\b\u0010\t\"\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Landroid/os/Looper;", "", "async", "Landroid/os/Handler;", "a", "(Landroid/os/Looper;Z)Landroid/os/Handler;", "LQ8/d;", "LQ8/d;", "getMain$annotations", "()V", "Main", "Landroid/view/Choreographer;", "choreographer", "Landroid/view/Choreographer;", "kotlinx-coroutines-android"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class HandlerDispatcher4 {

    /* JADX INFO: renamed from: a */
    public static final HandlerDispatcher3 f8722a;
    private static volatile Choreographer choreographer;

    static {
        Object objM27668a;
        try {
            Result2.Companion companion = Result2.INSTANCE;
            objM27668a = Result2.m27668a(new HandlerDispatcher2(m10256a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        f8722a = (HandlerDispatcher3) (Result2.m27670c(objM27668a) ? null : objM27668a);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public static final Handler m10256a(Looper looper, boolean z9) throws IllegalAccessException, InvocationTargetException {
        if (!z9) {
            return new Handler(looper);
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
