package lowered.com.google.android.material.internal;

/** ForegroundLinearLayout.java (com.google.android.material.internal.ForegroundLinearLayout) */
public final class ForegroundLinearLayout {
    /** Landroid/graphics/drawable/Drawable; */
    public Object foreground;
    public boolean foregroundBoundsChanged;
    public int foregroundGravity;
    public boolean mForegroundInPadding;
    /** Landroid/graphics/Rect; */
    public Object overlayBounds;
    /** Landroid/graphics/Rect; */
    public Object selfBounds;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.ForegroundLinearLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.ForegroundLinearLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).selfBounds = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).overlayBounds = o0;
                    i0 = 119;
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity = i0;
                    i0 = 1;
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).mForegroundInPadding = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged = i1;
                    o4 = api.com.google.android.material.R$styleable.ForegroundLinearLayout;
                    i6 = 0;
                    o6 = null;
                    o7 = new int[i1];
                    o2 = arg1;
                    o3 = arg2;
                    i5 = arg3;
                    arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o2, o3, o4, i5, i6, o7);
                    iA2 = api.com.google.android.material.R$styleable.ForegroundLinearLayout_android_foregroundGravity;
                    arg3 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity = iA2;
                    iA2 = api.com.google.android.material.R$styleable.ForegroundLinearLayout_android_foreground;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).setForeground(arg2);
                case 2:
                    iA2 = api.com.google.android.material.R$styleable.ForegroundLinearLayout_foregroundInsidePadding;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).mForegroundInPadding = iA2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged;
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged = i1;
                    o2 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).selfBounds;
                    o3 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).overlayBounds;
                    i4 = ((api.android.view.View) self).getRight();
                    i5 = ((api.android.view.View) self).getLeft();
                    i4 = i4 - i5;
                    i5 = ((api.android.view.View) self).getBottom();
                    i6 = ((api.android.view.View) self).getTop();
                    i5 = i5 - i6;
                    i6 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).mForegroundInPadding;
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.Rect) o2).set(i1, i1, i4, i5);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i6 = ((api.android.view.View) self).getPaddingTop();
                    i7 = ((api.android.view.View) self).getPaddingRight();
                    i4 = i4 - i7;
                    i7 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i7;
                    ((api.android.graphics.Rect) o2).set(i1, i6, i4, i5);
                case 5:
                    i1 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity;
                    i4 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    i5 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    api.android.view.Gravity.apply(i1, i4, i5, o2, o3);
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o3);
                case 6:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 7:
                    return;
            }
        }
    }

    /** drawableHotspotChanged(FF)V */
    public static void drawableHotspotChanged(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableHotspotChanged(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setHotspot(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 2:
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 3:
                    return;
            }
        }
    }

    /** getForeground()Landroid/graphics/drawable/Drawable; */
    public static Object getForeground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
        return o0;
    }

    /** getForegroundGravity()I */
    public static int getForegroundGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity;
        return i0;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$jumpDrawablesToCurrentState();
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 2:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        arg2 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged;
        arg1 = arg1 | arg2;
        ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged = arg1;
        return;
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        arg1 = 1;
        ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged = arg1;
        return;
    }

    /** setForeground(Landroid/graphics/drawable/Drawable;)V */
    public static void setForeground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (o0 == arg1) { block = 10; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    ((api.android.view.View) self).unscheduleDrawable(o0);
                case 3:
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground = arg1;
                    i0 = 1;
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundBoundsChanged = i0;
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 6:
                    i0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity;
                    i1 = 119;
                    if (i0 != i1) { block = 9; continue; }
                case 7:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.android.graphics.drawable.Drawable) arg1).getPadding(o0);
                    block = 9; continue;
                case 8:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                case 9:
                    ((api.android.view.View) self).requestLayout();
                    ((api.android.view.View) self).invalidate();
                case 10:
                    return;
            }
        }
    }

    /** setForegroundGravity(I)V */
    public static void setForegroundGravity(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity;
                    if (i0 == arg1) { block = 9; continue; }
                case 1:
                    i0 = 0x800007;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0x800003;
                    arg1 = arg1 | i0;
                case 3:
                    i0 = arg1 & 112;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = arg1 | 48;
                case 5:
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foregroundGravity = arg1;
                    i0 = 119;
                    if (arg1 != i0) { block = 8; continue; }
                case 6:
                    oA1 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) oA1).$init();
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(oA1);
                case 8:
                    ((api.android.view.View) self).requestLayout();
                case 9:
                    return;
            }
        }
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.ForegroundLinearLayout) self).foreground;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }
}
