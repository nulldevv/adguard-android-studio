package lowered.com.google.android.material.ripple;

/** RippleDrawableCompat.java (com.google.android.material.ripple.RippleDrawableCompat) */
public final class RippleDrawableCompat {
    /** Lcom/google/android/material/ripple/RippleDrawableCompat$RippleDrawableCompatState; */
    public Object drawableState;

    /** <init>(Lcom/google/android/material/ripple/RippleDrawableCompat$RippleDrawableCompatState;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).$init();
        ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState = arg1;
        return;
    }

    /** <init>(Lcom/google/android/material/ripple/RippleDrawableCompat$RippleDrawableCompatState;Lcom/google/android/material/ripple/RippleDrawableCompat$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.ripple.RippleDrawableCompat) self).$init$2(arg1);
        return;
    }

    /** <init>(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState.$allocate();
        o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init(arg1);
        ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).$init(o1);
        ((api.com.google.android.material.ripple.RippleDrawableCompat) self).$init$2(o0);
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
                    i1 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).shouldDrawDelegate;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
                case 2:
                    return;
            }
        }
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        return o0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getOpacity();
        return i0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
        return o0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).mutate();
        return o0;
    }

    /** mutate()Lcom/google/android/material/ripple/RippleDrawableCompat; */
    public static Object mutate$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState.$allocate();
        o1 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).$init$2(o1);
        ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState = o0;
        return self;
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.graphics.drawable.Drawable) self).$parent$onBoundsChange(arg1);
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
        return;
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$onStateChange(arg1);
                    o1 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
                    o1 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o1).delegate;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setState(arg1);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                case 2:
                    iA1 = api.com.google.android.material.ripple.RippleUtils.shouldDrawRippleCompat(arg1);
                    o1 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
                    i3 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o1).shouldDrawDelegate;
                    if (i3 == iA1) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o1).shouldDrawDelegate = iA1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    return i2;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setAlpha(arg1);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setColorFilter(arg1);
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
        return;
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTint(arg1);
        return;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTintList(arg1);
        return;
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat) self).drawableState;
        o0 = ((api.com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState) o0).delegate;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTintMode(arg1);
        return;
    }
}
