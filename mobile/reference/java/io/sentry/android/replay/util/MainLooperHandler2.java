package io.sentry.android.replay.util;

import android.os.Handler;
import android.os.Looper;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.i, reason: use source file name */
/* JADX INFO: compiled from: MainLooperHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lio/sentry/android/replay/util/i;", "", "Landroid/os/Looper;", "looper", "<init>", "(Landroid/os/Looper;)V", "Ljava/lang/Runnable;", "runnable", "Le7/E;", "b", "(Ljava/lang/Runnable;)V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "()Landroid/os/Handler;", "handler", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class MainLooperHandler2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX WARN: Multi-variable type inference failed */
    public MainLooperHandler2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Handler getHandler() {
        return this.handler;
    }

    /* JADX INFO: renamed from: b */
    public final void m31428b(Runnable runnable) {
        Intrinsics3.m34267g(runnable, "runnable");
        this.handler.post(runnable);
    }

    public MainLooperHandler2(Looper looper) {
        Intrinsics3.m34267g(looper, "looper");
        this.handler = new Handler(looper);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MainLooperHandler2(Looper looper, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            looper = Looper.getMainLooper();
            Intrinsics3.m34266f(looper, "getMainLooper()");
        }
        this(looper);
    }
}
