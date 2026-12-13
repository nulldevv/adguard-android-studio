package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: io.sentry.android.core.i0, reason: use source file name */
/* JADX INFO: compiled from: MainLooperHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MainLooperHandler {

    /* JADX INFO: renamed from: a */
    public final Handler f14655a;

    public MainLooperHandler() {
        this(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public Thread m16747a() {
        return this.f14655a.getLooper().getThread();
    }

    /* JADX INFO: renamed from: b */
    public void m16748b(Runnable runnable) {
        this.f14655a.post(runnable);
    }

    public MainLooperHandler(Looper looper) {
        this.f14655a = new Handler(looper);
    }
}
