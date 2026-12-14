package com.google.android.material.internal;

/** ScrimInsetsFrameLayout.java */
class ScrimInsetsFrameLayout$1 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.internal.ScrimInsetsFrameLayout this$0;

    public ScrimInsetsFrameLayout$1(com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout) {
        this.this$0 = scrimInsetsFrameLayout;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout = this.this$0;
        android.graphics.Rect rect = scrimInsetsFrameLayout.insets;
        if (rect != null) {
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout2 = this.this$0;
            android.graphics.Rect rect2 = scrimInsetsFrameLayout2.insets;
            int value = windowInsetsCompat.getSystemWindowInsetLeft();
            int value2 = windowInsetsCompat.getSystemWindowInsetTop();
            int value3 = windowInsetsCompat.getSystemWindowInsetRight();
            int value4 = windowInsetsCompat.getSystemWindowInsetBottom();
            rect2.set(value, value2, value3, value4);
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout3 = this.this$0;
            scrimInsetsFrameLayout3.onInsetsChanged(windowInsetsCompat);
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout4 = this.this$0;
            boolean flag = windowInsetsCompat.hasSystemWindowInsets();
            if (!flag) {
                ((android.view.View) scrimInsetsFrameLayout4).setWillNotDraw(true);
                com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout5 = this.this$0;
                androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout5);
                return windowInsetsCompat.consumeSystemWindowInsets();
            }
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout6 = this.this$0;
            android.graphics.drawable.Drawable drawable = scrimInsetsFrameLayout6.insetForeground;
            if (drawable != null) {
                ((android.view.View) scrimInsetsFrameLayout4).setWillNotDraw(false);
                com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout7 = this.this$0;
                androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout7);
                return windowInsetsCompat.consumeSystemWindowInsets();
            }
            ((android.view.View) scrimInsetsFrameLayout4).setWillNotDraw(true);
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout8 = this.this$0;
            androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout8);
            return windowInsetsCompat.consumeSystemWindowInsets();
        }
        android.graphics.Rect rect3 = new android.graphics.Rect();
        scrimInsetsFrameLayout.insets = rect3;
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout9 = this.this$0;
        android.graphics.Rect rect4 = scrimInsetsFrameLayout9.insets;
        int value5 = windowInsetsCompat.getSystemWindowInsetLeft();
        int value6 = windowInsetsCompat.getSystemWindowInsetTop();
        int value7 = windowInsetsCompat.getSystemWindowInsetRight();
        int value8 = windowInsetsCompat.getSystemWindowInsetBottom();
        rect4.set(value5, value6, value7, value8);
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout10 = this.this$0;
        scrimInsetsFrameLayout10.onInsetsChanged(windowInsetsCompat);
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout11 = this.this$0;
        boolean flag2 = windowInsetsCompat.hasSystemWindowInsets();
        if (!flag2) {
            ((android.view.View) scrimInsetsFrameLayout11).setWillNotDraw(true);
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout12 = this.this$0;
            androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout12);
            return windowInsetsCompat.consumeSystemWindowInsets();
        }
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout13 = this.this$0;
        android.graphics.drawable.Drawable drawable2 = scrimInsetsFrameLayout13.insetForeground;
        if (drawable2 != null) {
            ((android.view.View) scrimInsetsFrameLayout11).setWillNotDraw(false);
            com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout14 = this.this$0;
            androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout14);
            return windowInsetsCompat.consumeSystemWindowInsets();
        }
        ((android.view.View) scrimInsetsFrameLayout11).setWillNotDraw(true);
        com.google.android.material.internal.ScrimInsetsFrameLayout scrimInsetsFrameLayout15 = this.this$0;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) scrimInsetsFrameLayout15);
        return windowInsetsCompat.consumeSystemWindowInsets();
    }
}
