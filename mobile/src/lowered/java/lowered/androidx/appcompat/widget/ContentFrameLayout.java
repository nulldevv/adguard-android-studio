package lowered.androidx.appcompat.widget;

/** ContentFrameLayout.java (androidx.appcompat.widget.ContentFrameLayout) */
public final class ContentFrameLayout {
    /** Landroidx/appcompat/widget/ContentFrameLayout$OnAttachListener; */
    public Object mAttachListener;
    /** Landroid/graphics/Rect; */
    public Object mDecorPadding;
    /** Landroid/util/TypedValue; */
    public Object mFixedHeightMajor;
    /** Landroid/util/TypedValue; */
    public Object mFixedHeightMinor;
    /** Landroid/util/TypedValue; */
    public Object mFixedWidthMajor;
    /** Landroid/util/TypedValue; */
    public Object mFixedWidthMinor;
    /** Landroid/util/TypedValue; */
    public Object mMinWidthMajor;
    /** Landroid/util/TypedValue; */
    public Object mMinWidthMinor;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ContentFrameLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ContentFrameLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.appcompat.widget.ContentFrameLayout) self).mDecorPadding = arg1;
        return;
    }

    /** dispatchFitSystemWindows(Landroid/graphics/Rect;)V */
    public static void dispatchFitSystemWindows(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).fitSystemWindows(arg1);
        return;
    }

    /** getFixedHeightMajor()Landroid/util/TypedValue; */
    public static Object getFixedHeightMajor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMajor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMajor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMajor;
                    return o0;
            }
        }
    }

    /** getFixedHeightMinor()Landroid/util/TypedValue; */
    public static Object getFixedHeightMinor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMinor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMinor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMinor;
                    return o0;
            }
        }
    }

    /** getFixedWidthMajor()Landroid/util/TypedValue; */
    public static Object getFixedWidthMajor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMajor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMajor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMajor;
                    return o0;
            }
        }
    }

    /** getFixedWidthMinor()Landroid/util/TypedValue; */
    public static Object getFixedWidthMinor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMinor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMinor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMinor;
                    return o0;
            }
        }
    }

    /** getMinWidthMajor()Landroid/util/TypedValue; */
    public static Object getMinWidthMajor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMajor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMajor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMajor;
                    return o0;
            }
        }
    }

    /** getMinWidthMinor()Landroid/util/TypedValue; */
    public static Object getMinWidthMinor(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMinor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMinor = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMinor;
                    return o0;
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
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mAttachListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ContentFrameLayout$OnAttachListener) o0).onAttachedFromWindow();
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mAttachListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ContentFrameLayout$OnAttachListener) o0).onDetachedFromWindow();
                case 2:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i1 = ((api.android.util.DisplayMetrics) o0).widthPixels;
                    i2 = ((api.android.util.DisplayMetrics) o0).heightPixels;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i4;
                case 3:
                    i2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i5 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i6 = 6;
                    i7 = 5;
                    i8 = -2147483648;
                    i9 = 0x40000000;
                    if (i2 != i8) { block = 17; continue; }
                case 4:
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o10 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMinor;
                    block = 7; continue;
                case 6:
                    o10 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedWidthMajor;
                case 7:
                    if (o10 == null) { block = 17; continue; }
                case 8:
                    i11 = ((api.android.util.TypedValue) o10).type;
                    if (i11 == 0) { block = 17; continue; }
                case 9:
                    if (i11 != i7) { block = 12; continue; }
                case 10:
                    i10 = Float.floatToRawIntBits(((api.android.util.TypedValue) o10).getDimension(o0));
                case 11:
                    i10 = (int) Float.intBitsToFloat(i10);
                    block = 15; continue;
                case 12:
                    if (i11 != i6) { block = 14; continue; }
                case 13:
                    i11 = ((api.android.util.DisplayMetrics) o0).widthPixels;
                    i12 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits((float) i11);
                    i10 = Float.floatToRawIntBits(((api.android.util.TypedValue) o10).getFraction(Float.intBitsToFloat(i12), Float.intBitsToFloat(i11)));
                    block = 11; continue;
                case 14:
                    i10 = i4;
                case 15:
                    if (i10 <= 0) { block = 17; continue; }
                case 16:
                    o11 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mDecorPadding;
                    i12 = ((api.android.graphics.Rect) o11).left;
                    i11 = ((api.android.graphics.Rect) o11).right;
                    i12 = i12 + i11;
                    i10 = i10 - i12;
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.java.lang.Math.min(i10, arg1);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i9);
                    i10 = i3;
                    block = 18; continue;
                case 17:
                    i10 = i4;
                case 18:
                    if (i5 != i8) { block = 32; continue; }
                case 19:
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o5 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMajor;
                    block = 22; continue;
                case 21:
                    o5 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mFixedHeightMinor;
                case 22:
                    if (o5 == null) { block = 32; continue; }
                case 23:
                    i11 = ((api.android.util.TypedValue) o5).type;
                    if (i11 == 0) { block = 32; continue; }
                case 24:
                    if (i11 != i7) { block = 27; continue; }
                case 25:
                    i5 = Float.floatToRawIntBits(((api.android.util.TypedValue) o5).getDimension(o0));
                case 26:
                    i5 = (int) Float.intBitsToFloat(i5);
                    block = 30; continue;
                case 27:
                    if (i11 != i6) { block = 29; continue; }
                case 28:
                    i11 = ((api.android.util.DisplayMetrics) o0).heightPixels;
                    i12 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits((float) i11);
                    i5 = Float.floatToRawIntBits(((api.android.util.TypedValue) o5).getFraction(Float.intBitsToFloat(i12), Float.intBitsToFloat(i11)));
                    block = 26; continue;
                case 29:
                    i5 = i4;
                case 30:
                    if (i5 <= 0) { block = 32; continue; }
                case 31:
                    o11 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mDecorPadding;
                    i12 = ((api.android.graphics.Rect) o11).top;
                    i11 = ((api.android.graphics.Rect) o11).bottom;
                    i12 = i12 + i11;
                    i5 = i5 - i12;
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    arg2 = api.java.lang.Math.min(i5, arg2);
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i9);
                case 32:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i9);
                    if (i10 != 0) { block = 49; continue; }
                case 33:
                    if (i2 != i8) { block = 49; continue; }
                case 34:
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    o1 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMinor;
                    block = 37; continue;
                case 36:
                    o1 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mMinWidthMajor;
                case 37:
                    if (o1 == null) { block = 49; continue; }
                case 38:
                    i2 = ((api.android.util.TypedValue) o1).type;
                    if (i2 == 0) { block = 49; continue; }
                case 39:
                    if (i2 != i7) { block = 42; continue; }
                case 40:
                    i0 = Float.floatToRawIntBits(((api.android.util.TypedValue) o1).getDimension(o0));
                case 41:
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 45; continue;
                case 42:
                    if (i2 != i6) { block = 44; continue; }
                case 43:
                    i0 = ((api.android.util.DisplayMetrics) o0).widthPixels;
                    i2 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(((api.android.util.TypedValue) o1).getFraction(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0)));
                    block = 41; continue;
                case 44:
                    i0 = i4;
                case 45:
                    if (i0 <= 0) { block = 47; continue; }
                case 46:
                    o1 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mDecorPadding;
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i2 = i2 + i1;
                    i0 = i0 - i2;
                case 47:
                    if (arg1 >= i0) { block = 49; continue; }
                case 48:
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i9);
                    block = 50; continue;
                case 49:
                    i3 = i4;
                case 50:
                    if (i3 == 0) { block = 52; continue; }
                case 51:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(i5, arg2);
                case 52:
                    return;
            }
        }
    }

    /** setAttachListener(Landroidx/appcompat/widget/ContentFrameLayout$OnAttachListener;)V */
    public static void setAttachListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ContentFrameLayout) self).mAttachListener = arg1;
        return;
    }

    /** setDecorPadding(IIII)V */
    public static void setDecorPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ContentFrameLayout) self).mDecorPadding;
                    ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
                    arg1 = ((api.android.view.View) self).isLaidOut();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }
}
