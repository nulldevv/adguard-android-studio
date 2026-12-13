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
/* JADX INFO: loaded from: classes2.dex */
public class FirstDrawDoneListener implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: e */
    public final Handler f14731e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public final AtomicReference<View> f14732i;

    /* JADX INFO: renamed from: j */
    public final Runnable f14733j;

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
        this.f14732i = new AtomicReference<>(view);
        this.f14733j = runnable;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16825c(View view) {
        return view.getViewTreeObserver().isAlive() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m16826e(Window window, Window.Callback callback, Runnable runnable, BuildInfoProvider buildInfoProvider) {
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            window.setCallback(callback);
            m16828g(viewPeekDecorView, runnable, buildInfoProvider);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m16827f(Activity activity, final Runnable runnable, final BuildInfoProvider buildInfoProvider) {
        final Window window = activity.getWindow();
        if (window != null) {
            View viewPeekDecorView = window.peekDecorView();
            if (viewPeekDecorView != null) {
                m16828g(viewPeekDecorView, runnable, buildInfoProvider);
            } else {
                final Window.Callback callback = window.getCallback();
                window.setCallback(new WindowContentChangedCallback(callback != null ? callback : new NoOpWindowCallback(), new Runnable() { // from class: io.sentry.android.core.internal.util.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        FirstDrawDoneListener.m16826e(window, callback, runnable, buildInfoProvider);
                    }
                }));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m16828g(View view, Runnable runnable, BuildInfoProvider buildInfoProvider) {
        FirstDrawDoneListener firstDrawDoneListener = new FirstDrawDoneListener(view, runnable);
        if (buildInfoProvider.m16628d() >= 26 || m16825c(view)) {
            view.getViewTreeObserver().addOnDrawListener(firstDrawDoneListener);
        } else {
            view.addOnAttachStateChangeListener(firstDrawDoneListener.new a());
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m16829d(View view) {
        view.getViewTreeObserver().removeOnDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View andSet = this.f14732i.getAndSet(null);
        if (andSet == null) {
            return;
        }
        andSet.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.sentry.android.core.internal.util.j
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f14729e.m16829d(andSet);
            }
        });
        this.f14731e.postAtFrontOfQueue(this.f14733j);
    }
}
