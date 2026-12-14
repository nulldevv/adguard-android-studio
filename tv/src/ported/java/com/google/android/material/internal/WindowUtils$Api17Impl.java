package com.google.android.material.internal;

/** WindowUtils.java */
class WindowUtils$Api17Impl {
    private WindowUtils$Api17Impl() {}

    public static android.graphics.Rect getCurrentWindowBounds(android.view.WindowManager windowManager) {
        android.view.Display display = windowManager.getDefaultDisplay();
        android.graphics.Point point = new android.graphics.Point();
        display.getRealSize(point);
        android.graphics.Rect rect = new android.graphics.Rect();
        int value = point.x;
        rect.right = value;
        int value2 = point.y;
        rect.bottom = value2;
        return rect;
    }
}
