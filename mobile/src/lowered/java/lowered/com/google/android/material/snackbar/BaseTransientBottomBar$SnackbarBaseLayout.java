package lowered.com.google.android.material.snackbar;

/** BaseTransientBottomBar.java (com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) */
public final class BaseTransientBottomBar$SnackbarBaseLayout {
    /** Landroid/view/View$OnTouchListener; */
    public static Object consumeAllTouchListener;
    public float actionTextColorAlpha;
    public boolean addingToTargetParent;
    public int animationMode;
    public float backgroundOverlayColorAlpha;
    /** Landroid/content/res/ColorStateList; */
    public Object backgroundTint;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object backgroundTintMode;
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public Object baseTransientBottomBar;
    public int maxInlineActionWidth;
    public int maxWidth;
    /** Landroid/graphics/Rect; */
    public Object originalMargins;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$1.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$1) o0).$init();
        api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.consumeAllTouchListener = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, i0, i0);
                    ((api.android.widget.FrameLayout) self).$init(arg1, arg2);
                    arg1 = ((api.android.view.View) self).getContext();
                    o1 = api.com.google.android.material.R$styleable.SnackbarLayout;
                    o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
                    i2 = api.com.google.android.material.R$styleable.SnackbarLayout_elevation;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = api.com.google.android.material.R$styleable.SnackbarLayout_elevation;
                    i2 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(i2, i0);
                    i2 = Float.floatToRawIntBits((float) i2);
                    api.androidx.core.view.ViewCompat.setElevation(self, Float.intBitsToFloat(i2));
                case 2:
                    i2 = api.com.google.android.material.R$styleable.SnackbarLayout_animationMode;
                    i2 = ((api.android.content.res.TypedArray) o1).getInt(i2, i0);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).animationMode = i2;
                    i2 = api.com.google.android.material.R$styleable.SnackbarLayout_shapeAppearance;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i2 = api.com.google.android.material.R$styleable.SnackbarLayout_shapeAppearanceOverlay;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, i0, i0);
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg2).build();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).shapeAppearanceModel = arg2;
                case 5:
                    iA2 = api.com.google.android.material.R$styleable.SnackbarLayout_backgroundOverlayColorAlpha;
                    i0 = 0x3f800000;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getFloat(iA2, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundOverlayColorAlpha = Float.intBitsToFloat(iA2);
                    iA2 = api.com.google.android.material.R$styleable.SnackbarLayout_backgroundTint;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o1, iA2);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).setBackgroundTintList(arg1);
                    iA1 = api.com.google.android.material.R$styleable.SnackbarLayout_backgroundTintMode;
                    iA2 = -1;
                    iA1 = ((api.android.content.res.TypedArray) o1).getInt(iA1, iA2);
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    arg1 = api.com.google.android.material.internal.ViewUtils.parseTintMode(iA1, o2);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).setBackgroundTintMode(arg1);
                    iA1 = api.com.google.android.material.R$styleable.SnackbarLayout_actionTextColorAlpha;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getFloat(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).actionTextColorAlpha = Float.intBitsToFloat(iA1);
                    iA1 = api.com.google.android.material.R$styleable.SnackbarLayout_android_maxWidth;
                    iA1 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(iA1, iA2);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxWidth = iA1;
                    iA1 = api.com.google.android.material.R$styleable.SnackbarLayout_maxActionInlineWidth;
                    iA1 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(iA1, iA2);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxInlineActionWidth = iA1;
                    ((api.android.content.res.TypedArray) o1).recycle();
                    arg1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.consumeAllTouchListener;
                    ((api.android.view.View) self).setOnTouchListener(arg1);
                    iA1 = 1;
                    ((api.android.view.View) self).setFocusable(iA1);
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).createThemedBackground();
                    api.androidx.core.view.ViewCompat.setBackground(self, arg1);
                case 7:
                    return;
            }
        }
    }

    /** access$1000(Lcom/google/android/material/snackbar/BaseTransientBottomBar$SnackbarBaseLayout;)Landroid/graphics/Rect; */
    public static Object access$1000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) arg1).originalMargins;
        return arg1;
    }

    /** access$500(Lcom/google/android/material/snackbar/BaseTransientBottomBar$SnackbarBaseLayout;Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void access$500(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) arg1).setBaseTransientBottomBar(arg2);
        return;
    }

    /** createThemedBackground()Landroid/graphics/drawable/Drawable; */
    public static Object createThemedBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$attr.colorSurface;
                    i1 = api.com.google.android.material.R$attr.colorOnSurface;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).getBackgroundOverlayColorAlpha());
                    i0 = api.com.google.android.material.color.MaterialColors.layer(self, i0, i1, Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).shapeAppearanceModel;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1900(i0, o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.android.view.View) self).getResources();
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$2000(i0, o1);
                case 3:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTint;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                    return o0;
                case 5:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    return o0;
            }
        }
    }

    /** setBaseTransientBottomBar(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void setBaseTransientBottomBar(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).baseTransientBottomBar = arg1;
        return;
    }

    /** updateOriginalMargins(Landroid/view/ViewGroup$MarginLayoutParams;)V */
    public static void updateOriginalMargins(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        i1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
        i3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
        ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA1);
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).originalMargins = o0;
        return;
    }

    /** addToTargetParent(Landroid/view/ViewGroup;)V */
    public static void addToTargetParent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 1;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).addingToTargetParent = i0;
        ((api.android.view.ViewGroup) arg1).addView(self);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).addingToTargetParent = iA1;
        return;
    }

    /** getActionTextColorAlpha()F */
    public static float getActionTextColorAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).actionTextColorAlpha);
        return Float.intBitsToFloat(i0);
    }

    /** getAnimationMode()I */
    public static int getAnimationMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).animationMode;
        return i0;
    }

    /** getBackgroundOverlayColorAlpha()F */
    public static float getBackgroundOverlayColorAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundOverlayColorAlpha);
        return Float.intBitsToFloat(i0);
    }

    /** getMaxInlineActionWidth()I */
    public static int getMaxInlineActionWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxInlineActionWidth;
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxWidth;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).baseTransientBottomBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o0).onAttachedToWindow();
                case 2:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(self);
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
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).baseTransientBottomBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o0).onDetachedFromWindow();
                case 2:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).baseTransientBottomBar;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) oA1).onLayoutChange();
                case 2:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxWidth;
                    if (arg1 <= 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).maxWidth;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = 0x40000000;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, arg1);
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setAnimationMode(I)V */
    public static void setAnimationMode(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).animationMode = arg1;
        return;
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).setBackgroundDrawable(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTint;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(arg1, o0);
                case 3:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    return;
            }
        }
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTint = arg1;
                    o0 = ((api.android.view.View) self).getBackground();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getBackground();
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                    arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, arg1);
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(o0);
                case 3:
                    return;
            }
        }
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).backgroundTintMode = arg1;
                    o0 = ((api.android.view.View) self).getBackground();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getBackground();
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, arg1);
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(o0);
                case 3:
                    return;
            }
        }
    }

    /** setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setLayoutParams(arg1);
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).addingToTargetParent;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).updateOriginalMargins(arg1);
                    arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).baseTransientBottomBar;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    api.com.google.android.material.snackbar.BaseTransientBottomBar.access$900(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.consumeAllTouchListener;
                case 3:
                    ((api.android.view.View) self).setOnTouchListener(o0);
                    ((api.android.view.View) self).$parent$setOnClickListener(arg1);
                    return;
            }
        }
    }
}
