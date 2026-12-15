package lowered.com.google.android.material.floatingactionbutton;

/** FloatingActionButton.java (com.google.android.material.floatingactionbutton.FloatingActionButton) */
public final class FloatingActionButton {
    public static final int AUTO_MINI_LARGEST_SCREEN_WIDTH = 470;
    public static final int DEF_STYLE_RES = 0;
    public static final String EXPANDABLE_WIDGET_HELPER_KEY = "expandableWidgetHelper";
    public static final String LOG_TAG = "FloatingActionButton";
    public static final int NO_CUSTOM_SIZE = 0;
    public static final int SIZE_AUTO = -1;
    public static final int SIZE_MINI = 1;
    public static int SIZE_NORMAL;
    /** Landroid/content/res/ColorStateList; */
    public Object backgroundTint;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object backgroundTintMode;
    public int borderWidth;
    public boolean compatPadding;
    public int customSize;
    /** Lcom/google/android/material/expandable/ExpandableWidgetHelper; */
    public Object expandableWidgetHelper;
    /** Landroidx/appcompat/widget/AppCompatImageHelper; */
    public Object imageHelper;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object imageMode;
    public int imagePadding;
    /** Landroid/content/res/ColorStateList; */
    public Object imageTint;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object impl;
    public int maxImageSize;
    /** Landroid/content/res/ColorStateList; */
    public Object rippleColor;
    /** Landroid/graphics/Rect; */
    public Object shadowPadding;
    public int size;
    /** Landroid/graphics/Rect; */
    public Object touchArea;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_FloatingActionButton;
        api.com.google.android.material.floatingactionbutton.FloatingActionButton.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.floatingActionButtonStyle;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        i6 = api.com.google.android.material.floatingactionbutton.FloatingActionButton.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i6);
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).$init(arg1, arg2, arg3);
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).shadowPadding = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).touchArea = arg1;
        arg1 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.R$styleable.FloatingActionButton;
        i7 = 0;
        o7 = null;
        o5 = new int[i7];
        o0 = arg1;
        o1 = arg2;
        i3 = arg3;
        i4 = i6;
        o0 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_backgroundTint;
        o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o0, i1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTint = o1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_backgroundTintMode;
        i2 = -1;
        i1 = ((api.android.content.res.TypedArray) o0).getInt(i1, i2);
        i3 = 0;
        o3 = null;
        o1 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i1, o3);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTintMode = o1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_rippleColor;
        o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o0, i1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor = o1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_fabSize;
        i1 = ((api.android.content.res.TypedArray) o0).getInt(i1, i2);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).size = i1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_fabCustomSize;
        i1 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, i7);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize = i1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_borderWidth;
        i1 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, i7);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).borderWidth = i1;
        i1 = api.com.google.android.material.R$styleable.FloatingActionButton_elevation;
        i2 = 0;
        o2 = null;
        i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i1, Float.intBitsToFloat(i2)));
        i3 = api.com.google.android.material.R$styleable.FloatingActionButton_hoveredFocusedTranslationZ;
        i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i3, Float.intBitsToFloat(i2)));
        i4 = api.com.google.android.material.R$styleable.FloatingActionButton_pressedTranslationZ;
        i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i4, Float.intBitsToFloat(i2)));
        i4 = api.com.google.android.material.R$styleable.FloatingActionButton_useCompatPadding;
        i4 = ((api.android.content.res.TypedArray) o0).getBoolean(i4, i7);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).compatPadding = i4;
        o4 = ((api.android.view.View) self).getResources();
        i5 = api.com.google.android.material.R$dimen.mtrl_fab_min_touch_target;
        i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
        i5 = api.com.google.android.material.R$styleable.FloatingActionButton_maxImageSize;
        i5 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i5, i7);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setMaxImageSize(i5);
        i5 = api.com.google.android.material.R$styleable.FloatingActionButton_showMotionSpec;
        o5 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(arg1, o0, i5);
        i8 = api.com.google.android.material.R$styleable.FloatingActionButton_hideMotionSpec;
        o8 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(arg1, o0, i8);
        o9 = api.com.google.android.material.shape.ShapeAppearanceModel.PILL;
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, i6, o9);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        i6 = api.com.google.android.material.R$styleable.FloatingActionButton_ensureMinTouchTargetSize;
        i6 = ((api.android.content.res.TypedArray) o0).getBoolean(i6, i7);
        i7 = api.com.google.android.material.R$styleable.FloatingActionButton_android_enabled;
        i9 = 1;
        i7 = ((api.android.content.res.TypedArray) o0).getBoolean(i7, i9);
        ((api.android.view.View) self).setEnabled(i7);
        ((api.android.content.res.TypedArray) o0).recycle();
        o0 = api.androidx.appcompat.widget.AppCompatImageHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).$init(self);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageHelper = o0;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).loadFromAttributes(arg2, arg3);
        arg2 = api.com.google.android.material.expandable.ExpandableWidgetHelper.$allocate();
        ((api.com.google.android.material.expandable.ExpandableWidgetHelper) arg2).$init(self);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper = arg2;
        arg2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg2).setShapeAppearance(arg1);
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        arg2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTint;
        oA3 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTintMode;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor;
        i7 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).borderWidth;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).initializeBackgroundDrawable(arg2, oA3, o0, i7);
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setMinTouchTargetSize(i4);
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setElevation(Float.intBitsToFloat(i1));
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setHoveredFocusedTranslationZ(Float.intBitsToFloat(i3));
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setPressedTranslationZ(Float.intBitsToFloat(i2));
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setShowMotionSpec(o5);
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setHideMotionSpec(o8);
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setEnsureMinTouchTargetSize(i6);
        arg1 = api.android.widget.ImageView$ScaleType.MATRIX;
        ((api.android.widget.ImageView) self).setScaleType(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).imagePadding;
        return iA0;
    }

    /** access$101(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;Landroid/graphics/drawable/Drawable;)V */
    public static void access$101(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).$parent$setBackgroundDrawable(arg2);
        return;
    }

    /** createImpl()Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public static Object createImpl(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.$allocate();
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl) o1).$init(self);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop) o0).$init(self, o1);
        return o0;
    }

    /** getImpl()Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public static Object getImpl(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).impl;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).createImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).impl = o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).impl;
                    return o0;
            }
        }
    }

    /** getSizeDimension(I)I */
    public static int getSizeDimension(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = -1;
                    i2 = 1;
                    if (arg1 == i1) { block = 6; continue; }
                case 3:
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    arg1 = api.com.google.android.material.R$dimen.design_fab_size_normal;
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    return arg1;
                case 5:
                    arg1 = api.com.google.android.material.R$dimen.design_fab_size_mini;
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    return arg1;
                case 6:
                    oA1 = ((api.android.content.res.Resources) o0).getConfiguration();
                    arg1 = ((api.android.content.res.Configuration) oA1).screenWidthDp;
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).screenHeightDp;
                    arg1 = api.java.lang.Math.max(arg1, i0);
                    i0 = 470;
                    if (arg1 >= i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getSizeDimension(i2);
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getSizeDimension(arg1);
                case 9:
                    return arg1;
            }
        }
    }

    /** offsetRectWithShadow(Landroid/graphics/Rect;)V */
    public static void offsetRectWithShadow(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.graphics.Rect) arg1).left;
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).shadowPadding;
        i2 = ((api.android.graphics.Rect) o1).left;
        i0 = i0 + i2;
        ((api.android.graphics.Rect) arg1).left = i0;
        i0 = ((api.android.graphics.Rect) arg1).top;
        i2 = ((api.android.graphics.Rect) o1).top;
        i0 = i0 + i2;
        ((api.android.graphics.Rect) arg1).top = i0;
        i0 = ((api.android.graphics.Rect) arg1).right;
        i2 = ((api.android.graphics.Rect) o1).right;
        i0 = i0 - i2;
        ((api.android.graphics.Rect) arg1).right = i0;
        i0 = ((api.android.graphics.Rect) arg1).bottom;
        i1 = ((api.android.graphics.Rect) o1).bottom;
        i0 = i0 - i1;
        ((api.android.graphics.Rect) arg1).bottom = i0;
        return;
    }

    /** onApplySupportImageTint()V */
    public static void onApplySupportImageTint(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageTint;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    api.androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(o0);
                    return;
                case 4:
                    o2 = ((api.android.view.View) self).getDrawableState();
                    i3 = 0;
                    o3 = null;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(o2, i3);
                    o2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageMode;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                case 6:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(i1, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    return;
            }
        }
    }

    /** wrapOnVisibilityChangedListener(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;)Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener; */
    public static Object wrapOnVisibilityChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$1.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$1) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** addOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).addOnHideAnimationListener(arg1);
        return;
    }

    /** addOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).addOnShowAnimationListener(arg1);
        return;
    }

    /** addTransformationCallback(Lcom/google/android/material/animation/TransformationCallback;)V */
    public static void addTransformationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper) o1).$init(self, arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).addTransformationCallback(o1);
        return;
    }

    /** clearCustomSize()V */
    public static void clearCustomSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setCustomSize(i0);
        return;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.view.View) self).$parent$drawableStateChanged();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o1 = ((api.android.view.View) self).getDrawableState();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).onDrawableStateChanged(o1);
        return;
    }

    /** getBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTint;
        return o0;
    }

    /** getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTintMode;
        return o0;
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$Behavior.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$Behavior) o0).$init();
        return o0;
    }

    /** getCompatElevation()F */
    public static float getCompatElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getElevation());
        return Float.intBitsToFloat(i0);
    }

    /** getCompatHoveredFocusedTranslationZ()F */
    public static float getCompatHoveredFocusedTranslationZ(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getHoveredFocusedTranslationZ());
        return Float.intBitsToFloat(i0);
    }

    /** getCompatPressedTranslationZ()F */
    public static float getCompatPressedTranslationZ(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getPressedTranslationZ());
        return Float.intBitsToFloat(i0);
    }

    /** getContentBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getContentBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getContentBackground();
        return o0;
    }

    /** getContentRect(Landroid/graphics/Rect;)Z */
    public static int getContentRect(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getWidth();
                    i2 = ((api.android.view.View) self).getHeight();
                    ((api.android.graphics.Rect) arg1).set(i1, i1, i0, i2);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).offsetRectWithShadow(arg1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    return i1;
            }
        }
    }

    /** getCustomSize()I */
    public static int getCustomSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize;
        return i0;
    }

    /** getExpandedComponentIdHint()I */
    public static int getExpandedComponentIdHint(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
        i0 = ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o0).getExpandedComponentIdHint();
        return i0;
    }

    /** getHideMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getHideMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getHideMotionSpec();
        return o0;
    }

    /** getMeasuredContentRect(Landroid/graphics/Rect;)V */
    public static void getMeasuredContentRect(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) self).getMeasuredWidth();
        i1 = ((api.android.view.View) self).getMeasuredHeight();
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Rect) arg1).set(i2, i2, i0, i1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).offsetRectWithShadow(arg1);
        return;
    }

    /** getRippleColor()I */
    public static int getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getRippleColorStateList()Landroid/content/res/ColorStateList; */
    public static Object getRippleColorStateList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor;
        return o0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getShapeAppearance();
        o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.ShapeAppearanceModel.class);
        return o0;
    }

    /** getShowMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShowMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getShowMotionSpec();
        return o0;
    }

    /** getSize()I */
    public static int getSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).size;
        return i0;
    }

    /** getSizeDimension()I */
    public static int getSizeDimension$2(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).size;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getSizeDimension(i0);
        return i0;
    }

    /** getSupportBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getBackgroundTintList();
        return o0;
    }

    /** getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getBackgroundTintMode();
        return o0;
    }

    /** getSupportImageTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportImageTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageTint;
        return o0;
    }

    /** getSupportImageTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportImageTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageMode;
        return o0;
    }

    /** getUseCompatPadding()Z */
    public static int getUseCompatPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).compatPadding;
        return i0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).hide(o0);
        return;
    }

    /** hide(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;)V */
    public static void hide$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).hide(arg1, i0);
        return;
    }

    /** hide(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;Z)V */
    public static void hide$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).wrapOnVisibilityChangedListener(arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).hide(arg1, arg2);
        return;
    }

    /** isExpanded()Z */
    public static int isExpanded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
        i0 = ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o0).isExpanded();
        return i0;
    }

    /** isOrWillBeHidden()Z */
    public static int isOrWillBeHidden(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).isOrWillBeHidden();
        return i0;
    }

    /** isOrWillBeShown()Z */
    public static int isOrWillBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).isOrWillBeShown();
        return i0;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$jumpDrawablesToCurrentState();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).jumpDrawableToCurrentState();
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).onAttachedToWindow();
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).onDetachedFromWindow();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getSizeDimension();
        i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).maxImageSize;
        i1 = i0 - i1;
        i1 = i1 / 2;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imagePadding = i1;
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o1).updatePadding();
        arg1 = api.android.view.View.resolveSize(i0, arg1);
        arg2 = api.android.view.View.resolveSize(i0, arg2);
        arg1 = api.java.lang.Math.min(arg1, arg2);
        oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).shadowPadding;
        i0 = ((api.android.graphics.Rect) oA2).left;
        i0 = i0 + arg1;
        i1 = ((api.android.graphics.Rect) oA2).right;
        i0 = i0 + i1;
        i1 = ((api.android.graphics.Rect) oA2).top;
        arg1 = arg1 + i1;
        arg2 = ((api.android.graphics.Rect) oA2).bottom;
        arg1 = arg1 + arg2;
        ((api.android.view.View) self).setMeasuredDimension(i0, arg1);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.stateful.ExtendableSavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.stateful.ExtendableSavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
                    arg1 = ((api.com.google.android.material.stateful.ExtendableSavedState) arg1).extendableStates;
                    o1 = "expandableWidgetHelper";
                    arg1 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o0).onRestoreInstanceState(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                case 2:
                    o1 = api.com.google.android.material.stateful.ExtendableSavedState.$allocate();
                    ((api.com.google.android.material.stateful.ExtendableSavedState) o1).$init(o0);
                    o0 = ((api.com.google.android.material.stateful.ExtendableSavedState) o1).extendableStates;
                    o2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
                    o2 = ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o2).onSaveInstanceState();
                    o3 = "expandableWidgetHelper";
                    ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
                    return o1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).touchArea;
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getContentRect(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).touchArea;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i2 = (int) Float.intBitsToFloat(i2);
                    i0 = ((api.android.graphics.Rect) o0).contains(i1, i2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** removeOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).removeOnHideAnimationListener(arg1);
        return;
    }

    /** removeOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).removeOnShowAnimationListener(arg1);
        return;
    }

    /** removeTransformationCallback(Lcom/google/android/material/animation/TransformationCallback;)V */
    public static void removeTransformationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$TransformationCallbackWrapper) o1).$init(self, arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).removeTransformationCallback(o1);
        return;
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = "FloatingActionButton";
        o0 = "Setting a custom background is not supported.";
        api.android.util.Log.i(oA1, o0);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = "FloatingActionButton";
        o0 = "Setting a custom background is not supported.";
        api.android.util.Log.i(arg1, o0);
        return;
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = "FloatingActionButton";
        o0 = "Setting a custom background is not supported.";
        api.android.util.Log.i(oA1, o0);
        return;
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTint;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTint = arg1;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setBackgroundTintList(arg1);
                case 2:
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
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).backgroundTintMode = arg1;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setBackgroundTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCompatElevation(F)V */
    public static void setCompatElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setElevation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setCompatElevationResource(I)V */
    public static void setCompatElevationResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setCompatElevation(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCompatHoveredFocusedTranslationZ(F)V */
    public static void setCompatHoveredFocusedTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setHoveredFocusedTranslationZ(Float.intBitsToFloat(bits1));
        return;
    }

    /** setCompatHoveredFocusedTranslationZResource(I)V */
    public static void setCompatHoveredFocusedTranslationZResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setCompatHoveredFocusedTranslationZ(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCompatPressedTranslationZ(F)V */
    public static void setCompatPressedTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setPressedTranslationZ(Float.intBitsToFloat(bits1));
        return;
    }

    /** setCompatPressedTranslationZResource(I)V */
    public static void setCompatPressedTranslationZResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setCompatPressedTranslationZ(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCustomSize(I)V */
    public static void setCustomSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Custom size must be non-negative";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).updateShapeElevation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setEnsureMinTouchTargetSize(Z)V */
    public static void setEnsureMinTouchTargetSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getEnsureMinTouchTargetSize();
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setEnsureMinTouchTargetSize(arg1);
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setExpanded(Z)Z */
    public static int setExpanded(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
        arg1 = ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o0).setExpanded(arg1);
        return arg1;
    }

    /** setExpandedComponentIdHint(I)V */
    public static void setExpandedComponentIdHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).expandableWidgetHelper;
        ((api.com.google.android.material.expandable.ExpandableWidgetHelper) o0).setExpandedComponentIdHint(arg1);
        return;
    }

    /** setHideMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setHideMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setHideMotionSpec(arg1);
        return;
    }

    /** setHideMotionSpecResource(I)V */
    public static void setHideMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setHideMotionSpec(oA1);
        return;
    }

    /** setImageDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setImageDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    if (o0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.android.widget.ImageView) self).$parent$setImageDrawable(arg1);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).updateImageMatrixScale();
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageTint;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).onApplySupportImageTint();
                case 3:
                    return;
            }
        }
    }

    /** setImageResource(I)V */
    public static void setImageResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageHelper;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).setImageResource(arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).onApplySupportImageTint();
        return;
    }

    /** setMaxImageSize(I)V */
    public static void setMaxImageSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).maxImageSize = arg1;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setMaxImageSize(arg1);
        return;
    }

    /** setRippleColor(I)V */
    public static void setRippleColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setRippleColor(oA1);
        return;
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor = arg1;
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).rippleColor;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).setRippleColor(o0);
                case 2:
                    return;
            }
        }
    }

    /** setScaleX(F)V */
    public static void setScaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setScaleX(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onScaleChanged();
        return;
    }

    /** setScaleY(F)V */
    public static void setScaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setScaleY(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onScaleChanged();
        return;
    }

    /** setShadowPaddingEnabled(Z)V */
    public static void setShadowPaddingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setShadowPaddingEnabled(arg1);
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setShapeAppearance(arg1);
        return;
    }

    /** setShowMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShowMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).setShowMotionSpec(arg1);
        return;
    }

    /** setShowMotionSpecResource(I)V */
    public static void setShowMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setShowMotionSpec(oA1);
        return;
    }

    /** setSize(I)V */
    public static void setSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).customSize = i0;
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).size;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).size = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setBackgroundTintList(arg1);
        return;
    }

    /** setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportBackgroundTintMode(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).setBackgroundTintMode(arg1);
        return;
    }

    /** setSupportImageTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportImageTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageTint;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageTint = arg1;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).onApplySupportImageTint();
                case 2:
                    return;
            }
        }
    }

    /** setSupportImageTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportImageTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).imageMode = arg1;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).onApplySupportImageTint();
                case 2:
                    return;
            }
        }
    }

    /** setTranslationX(F)V */
    public static void setTranslationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setTranslationX(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onTranslationChanged();
        return;
    }

    /** setTranslationY(F)V */
    public static void setTranslationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setTranslationY(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onTranslationChanged();
        return;
    }

    /** setTranslationZ(F)V */
    public static void setTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setTranslationZ(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onTranslationChanged();
        return;
    }

    /** setUseCompatPadding(Z)V */
    public static void setUseCompatPadding(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).compatPadding;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).compatPadding = arg1;
                    oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) oA1).onCompatShadowChanged();
                case 2:
                    return;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) self).$parent$setVisibility(arg1);
        return;
    }

    /** shouldEnsureMinTouchTargetSize()Z */
    public static int shouldEnsureMinTouchTargetSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).getEnsureMinTouchTargetSize();
        return i0;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).show(o0);
        return;
    }

    /** show(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;)V */
    public static void show$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).show(arg1, i0);
        return;
    }

    /** show(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;Z)V */
    public static void show$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).getImpl();
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) self).wrapOnVisibilityChangedListener(arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).show(arg1, arg2);
        return;
    }
}
