package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: io.sentry.android.core.i0, reason: use source file name */
/* JADX INFO: compiled from: MainLooperHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MainLooperHandler {

    /* JADX INFO: renamed from: a */
    public final Handler f34507a;

    public MainLooperHandler() {
        this(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public Thread m30927a() {
        return this.f34507a.getLooper().getThread();
    }

    /* JADX INFO: renamed from: b */
    public void m30928b(Runnable runnable) {
        this.f34507a.post(runnable);
    }

    public MainLooperHandler(Looper looper) {
        this.f34507a = new Handler(looper);
    }
}
