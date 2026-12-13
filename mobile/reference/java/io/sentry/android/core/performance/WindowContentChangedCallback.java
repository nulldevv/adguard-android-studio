package io.sentry.android.core.performance;

import android.view.Window;
import io.sentry.android.core.internal.gestures.WindowCallbackAdapter;

/* JADX INFO: renamed from: io.sentry.android.core.performance.g, reason: use source file name */
/* JADX INFO: compiled from: WindowContentChangedCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class WindowContentChangedCallback extends WindowCallbackAdapter {

    /* JADX INFO: renamed from: i */
    public final Runnable f34674i;

    public WindowContentChangedCallback(Window.Callback callback, Runnable runnable) {
        super(callback);
        this.f34674i = runnable;
    }

    @Override // io.sentry.android.core.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        this.f34674i.run();
    }
}
