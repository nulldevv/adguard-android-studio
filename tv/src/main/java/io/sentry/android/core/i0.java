package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/** MainLooperHandler.java */
public final class i0 {
    public final Handler a;

    public i0() {
        this(Looper.getMainLooper());
    }

    public i0(Looper looper) {
        this.a = new Handler(looper);
    }

    public Thread a() {
        return this.a.getLooper().getThread();
    }

    public void b(Runnable runnable) {
        this.a.post(runnable);
    }
}
