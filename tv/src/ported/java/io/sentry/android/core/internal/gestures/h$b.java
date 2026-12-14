package io.sentry.android.core.internal.gestures;

/** SentryWindowCallback.java */
public interface h$b {
    default android.view.MotionEvent a(android.view.MotionEvent motionEvent) {
        return android.view.MotionEvent.obtain(motionEvent);
    }
}
