package io.sentry.android.core.performance;

import android.view.Window;
import io.sentry.android.core.internal.gestures.WindowCallbackAdapter;

/* JADX INFO: renamed from: io.sentry.android.core.performance.g, reason: use source file name */
/* JADX INFO: compiled from: WindowContentChangedCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class WindowContentChangedCallback extends WindowCallbackAdapter {

    /* JADX INFO: renamed from: i */
    public final Runnable f14822i;

    public WindowContentChangedCallback(Window.Callback callback, Runnable runnable) {
        super(callback);
        this.f14822i = runnable;
    }

    @Override // io.sentry.android.core.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        this.f14822i.run();
    }
}
