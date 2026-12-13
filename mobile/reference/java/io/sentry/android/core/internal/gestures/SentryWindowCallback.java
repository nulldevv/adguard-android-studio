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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryWindowCallback extends WindowCallbackAdapter {

    /* JADX INFO: renamed from: i */
    public final Window.Callback f34532i;

    /* JADX INFO: renamed from: j */
    public final SentryGestureListener f34533j;

    /* JADX INFO: renamed from: k */
    public final GestureDetectorCompat f34534k;

    /* JADX INFO: renamed from: l */
    public final SentryOptions f34535l;

    /* JADX INFO: renamed from: m */
    public final b f34536m;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$a */
    /* JADX INFO: compiled from: SentryWindowCallback.java */
    public class a implements b {
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$b */
    /* JADX INFO: compiled from: SentryWindowCallback.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        default MotionEvent m30967a(MotionEvent motionEvent) {
            return MotionEvent.obtain(motionEvent);
        }
    }

    public SentryWindowCallback(Window.Callback callback, Context context, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions) {
        this(callback, new GestureDetectorCompat(context, sentryGestureListener), sentryGestureListener, sentryOptions, new a());
    }

    /* JADX INFO: renamed from: a */
    public Window.Callback m30964a() {
        return this.f34532i;
    }

    /* JADX INFO: renamed from: b */
    public final void m30965b(MotionEvent motionEvent) {
        this.f34534k.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            this.f34533j.m30950o(motionEvent);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m30966c() {
        this.f34533j.m30952q(SpanStatus.CANCELLED);
    }

    @Override // io.sentry.android.core.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            MotionEvent motionEventM30967a = this.f34536m.m30967a(motionEvent);
            try {
                m30965b(motionEventM30967a);
            } catch (Throwable th) {
                try {
                    if (this.f34535l != null) {
                        this.f34535l.getLogger().mo30036b(SentryLevel.ERROR, "Error dispatching touch event", th);
                    }
                } finally {
                    motionEventM30967a.recycle();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SentryWindowCallback(Window.Callback callback, GestureDetectorCompat gestureDetectorCompat, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions, b bVar) {
        super(callback);
        this.f34532i = callback;
        this.f34533j = sentryGestureListener;
        this.f34535l = sentryOptions;
        this.f34534k = gestureDetectorCompat;
        this.f34536m = bVar;
    }
}
