package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.internal.gestures.NoOpWindowCallback;
import io.sentry.android.core.performance.WindowContentChangedCallback;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.k, reason: use source file name */
/* JADX INFO: compiled from: FirstDrawDoneListener.java */
/* JADX INFO: loaded from: classes3.dex */
public class FirstDrawDoneListener implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: e */
    public final Handler f34583e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public final AtomicReference<View> f34584i;

    /* JADX INFO: renamed from: j */
    public final Runnable f34585j;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.k$a */
    /* JADX INFO: compiled from: FirstDrawDoneListener.java */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnDrawListener(FirstDrawDoneListener.this);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public FirstDrawDoneListener(View view, Runnable runnable) {
        this.f34584i = new AtomicReference<>(view);
        this.f34585j = runnable;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31005c(View view) {
        return view.getViewTreeObserver().isAlive() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m31006e(Window window, Window.Callback callback, Runnable runnable, BuildInfoProvider buildInfoProvider) {
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            window.setCallback(callback);
            m31008g(viewPeekDecorView, runnable, buildInfoProvider);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m31007f(Activity activity, final Runnable runnable, final BuildInfoProvider buildInfoProvider) {
        final Window window = activity.getWindow();
        if (window != null) {
            View viewPeekDecorView = window.peekDecorView();
            if (viewPeekDecorView != null) {
                m31008g(viewPeekDecorView, runnable, buildInfoProvider);
            } else {
                final Window.Callback callback = window.getCallback();
                window.setCallback(new WindowContentChangedCallback(callback != null ? callback : new NoOpWindowCallback(), new Runnable() { // from class: io.sentry.android.core.internal.util.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        FirstDrawDoneListener.m31006e(window, callback, runnable, buildInfoProvider);
                    }
                }));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m31008g(View view, Runnable runnable, BuildInfoProvider buildInfoProvider) {
        FirstDrawDoneListener firstDrawDoneListener = new FirstDrawDoneListener(view, runnable);
        if (buildInfoProvider.m30808d() >= 26 || m31005c(view)) {
            view.getViewTreeObserver().addOnDrawListener(firstDrawDoneListener);
        } else {
            view.addOnAttachStateChangeListener(firstDrawDoneListener.new a());
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m31009d(View view) {
        view.getViewTreeObserver().removeOnDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View andSet = this.f34584i.getAndSet(null);
        if (andSet == null) {
            return;
        }
        andSet.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.sentry.android.core.internal.util.j
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f34581e.m31009d(andSet);
            }
        });
        this.f34583e.postAtFrontOfQueue(this.f34585j);
    }
}
