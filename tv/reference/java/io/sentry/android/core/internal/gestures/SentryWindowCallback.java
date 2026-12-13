package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Window;
import androidx.core.view.GestureDetectorCompat;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h, reason: use source file name */
/* JADX INFO: compiled from: SentryWindowCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryWindowCallback extends WindowCallbackAdapter {

    /* JADX INFO: renamed from: i */
    public final Window.Callback f14680i;

    /* JADX INFO: renamed from: j */
    public final SentryGestureListener f14681j;

    /* JADX INFO: renamed from: k */
    public final GestureDetectorCompat f14682k;

    /* JADX INFO: renamed from: l */
    public final SentryOptions f14683l;

    /* JADX INFO: renamed from: m */
    public final b f14684m;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$a */
    /* JADX INFO: compiled from: SentryWindowCallback.java */
    public class a implements b {
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$b */
    /* JADX INFO: compiled from: SentryWindowCallback.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        default MotionEvent m16787a(MotionEvent motionEvent) {
            return MotionEvent.obtain(motionEvent);
        }
    }

    public SentryWindowCallback(Window.Callback callback, Context context, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions) {
        this(callback, new GestureDetectorCompat(context, sentryGestureListener), sentryGestureListener, sentryOptions, new a());
    }

    /* JADX INFO: renamed from: a */
    public Window.Callback m16784a() {
        return this.f14680i;
    }

    /* JADX INFO: renamed from: b */
    public final void m16785b(MotionEvent motionEvent) {
        this.f14682k.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            this.f14681j.m16770o(motionEvent);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m16786c() {
        this.f14681j.m16772q(SpanStatus.CANCELLED);
    }

    @Override // io.sentry.android.core.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            MotionEvent motionEventM16787a = this.f14684m.m16787a(motionEvent);
            try {
                m16785b(motionEventM16787a);
            } catch (Throwable th) {
                try {
                    if (this.f14683l != null) {
                        this.f14683l.getLogger().mo15856b(SentryLevel.ERROR, "Error dispatching touch event", th);
                    }
                } finally {
                    motionEventM16787a.recycle();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SentryWindowCallback(Window.Callback callback, GestureDetectorCompat gestureDetectorCompat, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions, b bVar) {
        super(callback);
        this.f14680i = callback;
        this.f14681j = sentryGestureListener;
        this.f14683l = sentryOptions;
        this.f14682k = gestureDetectorCompat;
        this.f14684m = bVar;
    }
}
