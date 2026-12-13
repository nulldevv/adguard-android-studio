package io.sentry.android.replay.util;

import android.os.Handler;
import android.os.Looper;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.i, reason: use source file name */
/* JADX INFO: compiled from: MainLooperHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lio/sentry/android/replay/util/i;", "", "Landroid/os/Looper;", "looper", "<init>", "(Landroid/os/Looper;)V", "Ljava/lang/Runnable;", "runnable", "Lm6/E;", "b", "(Ljava/lang/Runnable;)V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "()Landroid/os/Handler;", "handler", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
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
    public final void m17248b(Runnable runnable) {
        Intrinsics.m19859f(runnable, "runnable");
        this.handler.post(runnable);
    }

    public MainLooperHandler2(Looper looper) {
        Intrinsics.m19859f(looper, "looper");
        this.handler = new Handler(looper);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MainLooperHandler2(Looper looper, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 1) != 0) {
            looper = Looper.getMainLooper();
            Intrinsics.m19858e(looper, "getMainLooper()");
        }
        this(looper);
    }
}
