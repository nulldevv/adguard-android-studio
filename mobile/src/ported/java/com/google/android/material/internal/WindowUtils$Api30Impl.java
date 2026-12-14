package com.google.android.material.internal;

/** WindowUtils.java */
class WindowUtils$Api30Impl {
    private WindowUtils$Api30Impl() {}

    public static android.graphics.Rect getCurrentWindowBounds(android.view.WindowManager windowManager) {
        android.view.WindowMetrics windowMetrics = androidx.window.layout.c.a(windowManager);
        return androidx.window.layout.b.a(windowMetrics);
    }
}
