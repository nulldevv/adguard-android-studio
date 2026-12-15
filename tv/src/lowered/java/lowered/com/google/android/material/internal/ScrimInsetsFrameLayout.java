package lowered.com.google.android.material.internal;

/** ScrimInsetsFrameLayout.java (com.google.android.material.internal.ScrimInsetsFrameLayout) */
public final class ScrimInsetsFrameLayout {
    public boolean drawBottomInsetForeground;
    public boolean drawLeftInsetForeground;
    public boolean drawRightInsetForeground;
    public boolean drawTopInsetForeground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object insetForeground;
    /** Landroid/graphics/Rect; */
    public Object insets;
    /** Landroid/graphics/Rect; */
    public Object tempRect;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA2 = 0;
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect = o0;
        i0 = 1;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawTopInsetForeground = i0;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawBottomInsetForeground = i0;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawLeftInsetForeground = i0;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawRightInsetForeground = i0;
        o3 = api.com.google.android.material.R$styleable.ScrimInsetsFrameLayout;
        i5 = api.com.google.android.material.R$style.Widget_Design_ScrimInsetsFrameLayout;
        i1 = 0;
        o1 = null;
        o6 = new int[i1];
        o1 = arg1;
        o2 = arg2;
        i4 = arg3;
        arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
        iA2 = api.com.google.android.material.R$styleable.ScrimInsetsFrameLayout_insetForeground;
        arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground = arg2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        ((api.android.view.View) self).setWillNotDraw(i0);
        arg1 = api.com.google.android.material.internal.ScrimInsetsFrameLayout$1.$allocate();
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout$1) arg1).$init(self);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, arg1);
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    o2 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insets;
                    if (o2 == null) { block = 11; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    if (o2 == null) { block = 11; continue; }
                case 2:
                    i2 = ((api.android.graphics.Canvas) arg1).save();
                    i3 = ((api.android.view.View) self).getScrollX();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = ((api.android.view.View) self).getScrollY();
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawTopInsetForeground;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    o5 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insets;
                    i5 = ((api.android.graphics.Rect) o5).top;
                    ((api.android.graphics.Rect) o3).set(i4, i4, i0, i5);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    o5 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(o5);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    ((api.android.graphics.drawable.Drawable) o3).draw(arg1);
                case 4:
                    i3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawBottomInsetForeground;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    o5 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insets;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i5 = i1 - i5;
                    ((api.android.graphics.Rect) o3).set(i4, i5, i0, i1);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    o5 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(o5);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    ((api.android.graphics.drawable.Drawable) o3).draw(arg1);
                case 6:
                    i3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawLeftInsetForeground;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    o5 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insets;
                    i6 = ((api.android.graphics.Rect) o5).top;
                    i7 = ((api.android.graphics.Rect) o5).left;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i5 = i1 - i5;
                    ((api.android.graphics.Rect) o3).set(i4, i6, i7, i5);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    o4 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(o4);
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    ((api.android.graphics.drawable.Drawable) o3).draw(arg1);
                case 8:
                    i3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawRightInsetForeground;
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    o4 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insets;
                    i5 = ((api.android.graphics.Rect) o4).right;
                    i5 = i0 - i5;
                    i6 = ((api.android.graphics.Rect) o4).top;
                    i4 = ((api.android.graphics.Rect) o4).bottom;
                    i1 = i1 - i4;
                    ((api.android.graphics.Rect) o3).set(i5, i6, i0, i1);
                    o0 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    o1 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).tempRect;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o1);
                    o0 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 10:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i2);
                case 11:
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(self);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    o0 = ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 2:
                    return;
            }
        }
    }

    /** onInsetsChanged(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void onInsetsChanged(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setDrawBottomInsetForeground(Z)V */
    public static void setDrawBottomInsetForeground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawBottomInsetForeground = arg1;
        return;
    }

    /** setDrawLeftInsetForeground(Z)V */
    public static void setDrawLeftInsetForeground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawLeftInsetForeground = arg1;
        return;
    }

    /** setDrawRightInsetForeground(Z)V */
    public static void setDrawRightInsetForeground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawRightInsetForeground = arg1;
        return;
    }

    /** setDrawTopInsetForeground(Z)V */
    public static void setDrawTopInsetForeground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).drawTopInsetForeground = arg1;
        return;
    }

    /** setScrimInsetForeground(Landroid/graphics/drawable/Drawable;)V */
    public static void setScrimInsetForeground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).insetForeground = arg1;
        return;
    }
}
