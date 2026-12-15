package lowered.com.google.android.material.bottomappbar;

/** BottomAppBar.java (com.google.android.material.bottomappbar.BottomAppBar) */
public final class BottomAppBar {
    public static final int DEF_STYLE_RES = 0;
    public static final int FAB_ALIGNMENT_ANIM_DURATION_ATTR = 0;
    public static final int FAB_ALIGNMENT_ANIM_DURATION_DEFAULT = 300;
    public static final int FAB_ALIGNMENT_ANIM_EASING_ATTR = 0;
    public static final float FAB_ALIGNMENT_ANIM_EASING_MIDPOINT = 0x1.99999a0000000p-3f;
    public static final int FAB_ALIGNMENT_MODE_CENTER = 0;
    public static final int FAB_ALIGNMENT_MODE_END = 1;
    public static final int FAB_ANCHOR_MODE_CRADLE = 1;
    public static final int FAB_ANCHOR_MODE_EMBED = 0;
    public static final int FAB_ANIMATION_MODE_SCALE = 0;
    public static final int FAB_ANIMATION_MODE_SLIDE = 1;
    public static final int MENU_ALIGNMENT_MODE_AUTO = 0;
    public static final int MENU_ALIGNMENT_MODE_START = 1;
    public static final int NO_FAB_END_MARGIN = -1;
    public static int NO_MENU_RES_ID;
    public int animatingModeChangeCounter;
    /** Ljava/util/ArrayList; */
    public Object animationListeners;
    /** Lcom/google/android/material/bottomappbar/BottomAppBar$Behavior; */
    public Object behavior;
    public int bottomInset;
    public int fabAlignmentMode;
    public int fabAlignmentModeEndMargin;
    public int fabAnchorMode;
    /** Landroid/animation/AnimatorListenerAdapter; */
    public Object fabAnimationListener;
    public int fabAnimationMode;
    public boolean fabAttached;
    public int fabOffsetEndMode;
    /** Lcom/google/android/material/animation/TransformationCallback; */
    public Object fabTransformationCallback;
    public boolean hideOnScroll;
    public int leftInset;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object materialShapeDrawable;
    public int menuAlignmentMode;
    public boolean menuAnimatingWithFabAlignmentMode;
    /** Landroid/animation/Animator; */
    public Object menuAnimator;
    /** Landroid/animation/Animator; */
    public Object modeAnimator;
    /** Ljava/lang/Integer; */
    public Object navigationIconTint;
    public boolean paddingBottomSystemWindowInsets;
    public boolean paddingLeftSystemWindowInsets;
    public boolean paddingRightSystemWindowInsets;
    public int pendingMenuResId;
    public boolean removeEmbeddedFabElevation;
    public int rightInset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_BottomAppBar;
        api.com.google.android.material.bottomappbar.BottomAppBar.DEF_STYLE_RES = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationLong2;
        api.com.google.android.material.bottomappbar.BottomAppBar.FAB_ALIGNMENT_ANIM_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.bottomappbar.BottomAppBar.FAB_ALIGNMENT_ANIM_EASING_ATTR = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.bottomAppBarStyle;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = api.com.google.android.material.bottomappbar.BottomAppBar.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i6);
                    ((api.androidx.appcompat.widget.Toolbar) self).$init(arg1, arg2, arg3);
                    arg1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).$init();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable = arg1;
                    i7 = 0;
                    o7 = null;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animatingModeChangeCounter = i7;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).pendingMenuResId = i7;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimatingWithFabAlignmentMode = i7;
                    i8 = 1;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached = i8;
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$1.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$1) o0).$init(self);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationListener = o0;
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$2.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$2) o0).$init(self);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabTransformationCallback = o0;
                    o9 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.BottomAppBar;
                    o5 = new int[i7];
                    o0 = o9;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = i6;
                    o0 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    i1 = api.com.google.android.material.R$styleable.BottomAppBar_backgroundTint;
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o9, o0, i1);
                    i2 = api.com.google.android.material.R$styleable.BottomAppBar_navigationIconTint;
                    i2 = ((api.android.content.res.TypedArray) o0).hasValue(i2);
                    i3 = -1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = api.com.google.android.material.R$styleable.BottomAppBar_navigationIconTint;
                    i2 = ((api.android.content.res.TypedArray) o0).getColor(i2, i3);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setNavigationIconTint(i2);
                case 2:
                    i2 = api.com.google.android.material.R$styleable.BottomAppBar_elevation;
                    i2 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i2, i7);
                    i4 = api.com.google.android.material.R$styleable.BottomAppBar_fabCradleMargin;
                    i4 = ((api.android.content.res.TypedArray) o0).getDimensionPixelOffset(i4, i7);
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = api.com.google.android.material.R$styleable.BottomAppBar_fabCradleRoundedCornerRadius;
                    i5 = ((api.android.content.res.TypedArray) o0).getDimensionPixelOffset(i5, i7);
                    i5 = Float.floatToRawIntBits((float) i5);
                    i10 = api.com.google.android.material.R$styleable.BottomAppBar_fabCradleVerticalOffset;
                    i10 = ((api.android.content.res.TypedArray) o0).getDimensionPixelOffset(i10, i7);
                    i10 = Float.floatToRawIntBits((float) i10);
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_fabAlignmentMode;
                    i11 = ((api.android.content.res.TypedArray) o0).getInt(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_fabAnimationMode;
                    i11 = ((api.android.content.res.TypedArray) o0).getInt(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationMode = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_fabAnchorMode;
                    i11 = ((api.android.content.res.TypedArray) o0).getInt(i11, i8);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnchorMode = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_removeEmbeddedFabElevation;
                    i11 = ((api.android.content.res.TypedArray) o0).getBoolean(i11, i8);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).removeEmbeddedFabElevation = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_menuAlignmentMode;
                    i11 = ((api.android.content.res.TypedArray) o0).getInt(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAlignmentMode = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_hideOnScroll;
                    i11 = ((api.android.content.res.TypedArray) o0).getBoolean(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).hideOnScroll = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_paddingBottomSystemWindowInsets;
                    i11 = ((api.android.content.res.TypedArray) o0).getBoolean(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).paddingBottomSystemWindowInsets = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_paddingLeftSystemWindowInsets;
                    i11 = ((api.android.content.res.TypedArray) o0).getBoolean(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).paddingLeftSystemWindowInsets = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_paddingRightSystemWindowInsets;
                    i11 = ((api.android.content.res.TypedArray) o0).getBoolean(i11, i7);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).paddingRightSystemWindowInsets = i11;
                    i11 = api.com.google.android.material.R$styleable.BottomAppBar_fabAlignmentModeEndMargin;
                    i3 = ((api.android.content.res.TypedArray) o0).getDimensionPixelOffset(i11, i3);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin = i3;
                    i3 = api.com.google.android.material.R$styleable.BottomAppBar_addElevationShadow;
                    i3 = ((api.android.content.res.TypedArray) o0).getBoolean(i3, i8);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = ((api.android.view.View) self).getResources();
                    i11 = api.com.google.android.material.R$dimen.mtrl_bottomappbar_fabOffsetEndMode;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i11);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabOffsetEndMode = i0;
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).$init(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i10));
                    o4 = api.com.google.android.material.shape.ShapeAppearanceModel.builder();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o4).setTopEdge(o0);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setShapeAppearanceModel(o0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setShadowCompatibilityMode(i0);
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setShadowCompatibilityMode(i8);
                    ((api.android.view.View) self).setOutlineAmbientShadowColor(i7);
                    ((api.android.view.View) self).setOutlineSpotShadowColor(i7);
                case 5:
                    o0 = api.android.graphics.Paint$Style.FILL;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setPaintStyle(o0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).initializeElevationOverlay(o9);
                    i0 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setElevation(Float.intBitsToFloat(i0));
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o1);
                    api.androidx.core.view.ViewCompat.setBackground(self, arg1);
                    arg1 = api.com.google.android.material.bottomappbar.BottomAppBar$3.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$3) arg1).$init(self);
                    api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(self, arg2, arg3, i6, arg1);
                    return;
            }
        }
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.google.android.material.bottomappbar.BottomAppBar.lambda$onLayout$0(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).menuAnimatingWithFabAlignmentMode;
        return iA0;
    }

    /** access$002(Lcom/google/android/material/bottomappbar/BottomAppBar;Z)Z */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).menuAnimatingWithFabAlignmentMode = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).fabAlignmentMode;
        return iA0;
    }

    /** access$1000(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).leftInset;
        return iA0;
    }

    /** access$1002(Lcom/google/android/material/bottomappbar/BottomAppBar;I)I */
    public static int access$1002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).leftInset = arg2;
        return arg2;
    }

    /** access$1100(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).paddingRightSystemWindowInsets;
        return iA0;
    }

    /** access$1200(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).rightInset;
        return iA0;
    }

    /** access$1202(Lcom/google/android/material/bottomappbar/BottomAppBar;I)I */
    public static int access$1202(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).rightInset = arg2;
        return arg2;
    }

    /** access$1300(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void access$1300(Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).cancelAnimations();
        return;
    }

    /** access$1400(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void access$1400(Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).setCutoutStateAndTranslateFab();
        return;
    }

    /** access$1500(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void access$1500(Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).setActionMenuViewPosition();
        return;
    }

    /** access$1600(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void access$1600(Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).dispatchAnimationStart();
        return;
    }

    /** access$1700(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void access$1700(Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).dispatchAnimationEnd();
        return;
    }

    /** access$1802(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object access$1802(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).modeAnimator = arg2;
        return arg2;
    }

    /** access$1900(Lcom/google/android/material/bottomappbar/BottomAppBar;I)F */
    public static float access$1900(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getFabTranslationX(arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** access$200(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).fabAttached;
        return iA0;
    }

    /** access$2002(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object access$2002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).menuAnimator = arg2;
        return arg2;
    }

    /** access$2100(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$2100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).pendingMenuResId;
        return iA0;
    }

    /** access$2200(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroidx/appcompat/widget/ActionMenuView;IZZ)V */
    public static void access$2200(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).translateActionMenuView(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$2300(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton; */
    public static Object access$2300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).findDependentFab();
        return arg1;
    }

    /** access$2400(Lcom/google/android/material/bottomappbar/BottomAppBar;)F */
    public static float access$2400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getFabTranslationX());
        return Float.intBitsToFloat(iA0);
    }

    /** access$2800(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$2800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getBottomInset();
        return iA0;
    }

    /** access$2900(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$2900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getLeftInset();
        return iA0;
    }

    /** access$300(Lcom/google/android/material/bottomappbar/BottomAppBar;IZ)V */
    public static void access$300(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).maybeAnimateMenuView(arg2, arg3);
        return;
    }

    /** access$3000(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$3000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getRightInset();
        return iA0;
    }

    /** access$3100(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$3100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).fabOffsetEndMode;
        return iA0;
    }

    /** access$3200(Lcom/google/android/material/bottomappbar/BottomAppBar;)Landroid/view/View; */
    public static Object access$3200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).findDependentView();
        return arg1;
    }

    /** access$3300(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroid/view/View;)V */
    public static void access$3300(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.bottomappbar.BottomAppBar.updateFabAnchorGravity(arg1, arg2);
        return;
    }

    /** access$3400(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$3400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).removeEmbeddedFabElevation;
        return iA0;
    }

    /** access$3500(Lcom/google/android/material/bottomappbar/BottomAppBar;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V */
    public static void access$3500(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).addFabAnimationListeners(arg2);
        return;
    }

    /** access$400(Lcom/google/android/material/bottomappbar/BottomAppBar;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).fabAnchorMode;
        return iA0;
    }

    /** access$500(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).materialShapeDrawable;
        return arg1;
    }

    /** access$600(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/google/android/material/bottomappbar/BottomAppBarTopEdgeTreatment; */
    public static Object access$600(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).getTopEdgeTreatment();
        return arg1;
    }

    /** access$700(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).paddingBottomSystemWindowInsets;
        return iA0;
    }

    /** access$802(Lcom/google/android/material/bottomappbar/BottomAppBar;I)I */
    public static int access$802(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).bottomInset = arg2;
        return arg2;
    }

    /** access$900(Lcom/google/android/material/bottomappbar/BottomAppBar;)Z */
    public static int access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).paddingLeftSystemWindowInsets;
        return iA0;
    }

    /** addFabAnimationListeners(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V */
    public static void addFabAnimationListeners(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationListener;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).addOnHideAnimationListener(o0);
        o0 = api.com.google.android.material.bottomappbar.BottomAppBar$9.$allocate();
        ((api.com.google.android.material.bottomappbar.BottomAppBar$9) o0).$init(self);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).addOnShowAnimationListener(o0);
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabTransformationCallback;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).addTransformationCallback(o0);
        return;
    }

    /** cancelAnimations()V */
    public static void cancelAnimations(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).modeAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.Animator) o0).cancel();
                case 4:
                    return;
            }
        }
    }

    /** createFabTranslationXAnimation(ILjava/util/List;)V */
    public static void createFabTranslationXAnimation(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentFab();
        arg1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabTranslationX(arg1));
        i1 = 1;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(arg1);
        oA1 = "translationX";
        oA1 = api.android.animation.ObjectAnimator.ofFloat$2(o0, oA1, o1);
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabAlignmentAnimationDuration();
        l0 = (long) i0;
        ((api.android.animation.ObjectAnimator) oA1).setDuration(l0);
        ((api.java.util.List) arg2).add(oA1);
        return;
    }

    /** createMenuViewTranslationAnimation(IZLjava/util/List;)V */
    public static void createMenuViewTranslationAnimation(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getActionMenuView();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabAlignmentAnimationDuration();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0x3f800000;
                    o5 = new float[i1];
                    ((float[]) o5)[i0] = Float.intBitsToFloat(i4);
                    o6 = "alpha";
                    o5 = api.android.animation.ObjectAnimator.ofFloat$2(o2, o6, o5);
                    i7 = 0x3f4ccccd;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i3));
                    l7 = (long) Float.intBitsToFloat(i7);
                    ((api.android.animation.Animator) o5).setDuration(l7);
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o2).getTranslationX());
                    i8 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getActionMenuViewTranslationX(o2, arg1, arg2);
                    i8 = Float.floatToRawIntBits((float) i8);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i7)));
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i4));
                    if (i7 <= 0) { block = 4; continue; }
                case 3:
                    o4 = new float[i1];
                    i7 = 0;
                    o7 = null;
                    ((float[]) o4)[i0] = Float.intBitsToFloat(i7);
                    o4 = api.android.animation.ObjectAnimator.ofFloat$2(o2, o6, o4);
                    i6 = 0x3e4ccccd;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    l6 = (long) Float.intBitsToFloat(i3);
                    ((api.android.animation.Animator) o4).setDuration(l6);
                    o3 = api.com.google.android.material.bottomappbar.BottomAppBar$7.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$7) o3).$init(self, o2, arg1, arg2);
                    ((api.android.animation.Animator) o4).addListener(o3);
                    oA1 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) oA1).$init();
                    arg2 = 2;
                    oA2 = new api.android.animation.Animator[arg2];
                    ((Object[]) oA2)[i0] = o4;
                    ((Object[]) oA2)[i1] = o5;
                    ((api.android.animation.AnimatorSet) oA1).playSequentially(oA2);
                    ((api.java.util.List) arg3).add(oA1);
                    block = 6; continue;
                case 4:
                    arg1 = Float.floatToRawIntBits(((api.android.view.View) o2).getAlpha());
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i4));
                    if (arg1 >= 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) arg3).add(o5);
                case 6:
                    return;
            }
        }
    }

    /** dispatchAnimationEnd()V */
    public static void dispatchAnimationEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animatingModeChangeCounter;
                    i0 = i0 + -1;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animatingModeChangeCounter = i0;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.bottomappbar.BottomAppBar$AnimationListener.class);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$AnimationListener) o1).onAnimationEnd(self);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** dispatchAnimationStart()V */
    public static void dispatchAnimationStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animatingModeChangeCounter;
                    i1 = i0 + 1;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animatingModeChangeCounter = i1;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.bottomappbar.BottomAppBar$AnimationListener.class);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$AnimationListener) o1).onAnimationStart(self);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** findDependentFab()Lcom/google/android/material/floatingactionbutton/FloatingActionButton; */
    public static Object findDependentFab(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    i1 = (o0 instanceof api.com.google.android.material.floatingactionbutton.FloatingActionButton ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** findDependentView()Landroid/view/View; */
    public static Object findDependentView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).getDependents(self);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i3 = (o2 instanceof api.com.google.android.material.floatingactionbutton.FloatingActionButton ? 1 : 0);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    i3 = (o2 instanceof api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    return o2;
                case 7:
                    return o1;
            }
        }
    }

    /** getActionMenuView()Landroidx/appcompat/widget/ActionMenuView; */
    public static Object getActionMenuView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i2 = (o1 instanceof api.androidx.appcompat.widget.ActionMenuView ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ActionMenuView.class);
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getBottomInset()I */
    public static int getBottomInset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).bottomInset;
        return i0;
    }

    /** getFabAlignmentAnimationDuration()I */
    public static int getFabAlignmentAnimationDuration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.android.view.View) self).getContext();
        i1 = api.com.google.android.material.bottomappbar.BottomAppBar.FAB_ALIGNMENT_ANIM_DURATION_ATTR;
        i2 = 300;
        i0 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, i1, i2);
        return i0;
    }

    /** getFabTranslationX()F */
    public static float getFabTranslationX(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabTranslationX(i0));
        return Float.intBitsToFloat(i0);
    }

    /** getFabTranslationX(I)F */
    public static float getFabTranslationX$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    i1 = 1;
                    if (arg1 != i1) { block = 12; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).leftInset;
                    block = 4; continue;
                case 3:
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).rightInset;
                case 4:
                    i3 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin;
                    i4 = -1;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    if (oA1 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.android.view.View) oA1).getMeasuredWidth();
                    arg1 = arg1 / 2;
                    i3 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin;
                    arg1 = arg1 + i3;
                case 7:
                    i2 = i2 + arg1;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabOffsetEndMode;
                    block = 7; continue;
                case 9:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    arg1 = arg1 / 2;
                    arg1 = arg1 - i2;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i1 = i4;
                case 11:
                    arg1 = arg1 * i1;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    return Float.intBitsToFloat(arg1);
                case 12:
                    arg1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** getFabTranslationY()F */
    public static float getFabTranslationY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnchorMode;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getCradleVerticalOffset());
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i0);
                case 2:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBottomInset();
                    i1 = i1 + i2;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    i1 = i1 - i0;
                    i0 = -i1;
                    i0 = i0 / 2;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getLeftInset()I */
    public static int getLeftInset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).leftInset;
        return i0;
    }

    /** getRightInset()I */
    public static int getRightInset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).rightInset;
        return i0;
    }

    /** getTopEdgeTreatment()Lcom/google/android/material/bottomappbar/BottomAppBarTopEdgeTreatment; */
    public static Object getTopEdgeTreatment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopEdge();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.class);
        return o0;
    }

    /** isFabVisibleOrWillBeShown()Z */
    public static int isFabVisibleOrWillBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentFab();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o0).isOrWillBeShown();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** lambda$onLayout$0(Landroid/view/View;)V */
    public static void lambda$onLayout$0(Object arg1) throws Throwable {
        ((api.android.view.View) arg1).requestLayout();
        return;
    }

    /** maybeAnimateMenuView(IZ)V */
    public static void maybeAnimateMenuView(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimatingWithFabAlignmentMode = i1;
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).pendingMenuResId;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).replaceMenu(arg1);
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.Animator) o0).cancel();
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).isFabVisibleOrWillBeShown();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = i1;
                    arg2 = arg1;
                case 6:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).createMenuViewTranslationAnimation(arg1, arg2, o0);
                    oA1 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) oA1).$init();
                    ((api.android.animation.AnimatorSet) oA1).playTogether$2(o0);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimator = oA1;
                    oA2 = api.com.google.android.material.bottomappbar.BottomAppBar$6.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$6) oA2).$init(self);
                    ((api.android.animation.Animator) oA1).addListener(oA2);
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimator;
                    ((api.android.animation.Animator) oA1).start();
                    return;
            }
        }
    }

    /** maybeAnimateModeChange(I)V */
    public static void maybeAnimateModeChange(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
                    if (i0 == arg1) { block = 9; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).modeAnimator;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.animation.Animator) o0).cancel();
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationMode;
                    i2 = 1;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).createFabTranslationXAnimation(arg1, o0);
                    block = 8; continue;
                case 7:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).createFabDefaultXAnimation(arg1, o0);
                case 8:
                    oA1 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) oA1).$init();
                    ((api.android.animation.AnimatorSet) oA1).playTogether$2(o0);
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.bottomappbar.BottomAppBar.FAB_ALIGNMENT_ANIM_EASING_ATTR;
                    o2 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    o0 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, i1, o2);
                    ((api.android.animation.AnimatorSet) oA1).setInterpolator(o0);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).modeAnimator = oA1;
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$4.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$4) o0).$init(self);
                    ((api.android.animation.Animator) oA1).addListener(o0);
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).modeAnimator;
                    ((api.android.animation.Animator) oA1).start();
                case 9:
                    return;
            }
        }
    }

    /** maybeTintNavigationIcon(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object maybeTintNavigationIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).navigationIconTint;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).navigationIconTint;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** setActionMenuViewPosition()V */
    public static void setActionMenuViewPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getActionMenuView();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimator;
                    if (o1 != null) { block = 5; continue; }
                case 2:
                    i1 = 0x3f800000;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).isFabVisibleOrWillBeShown();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).translateActionMenuView(o0, i1, i1);
                    block = 5; continue;
                case 4:
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).translateActionMenuView(o0, i1, i2);
                case 5:
                    return;
            }
        }
    }

    /** setCutoutStateAndTranslateFab()V */
    public static void setCutoutStateAndTranslateFab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabTranslationX());
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setHorizontalOffset(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).isFabVisibleOrWillBeShown();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnchorMode;
                    i2 = 1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = 0x3f800000;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setInterpolation(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabTranslationY());
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabTranslationX());
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                case 7:
                    return;
            }
        }
    }

    /** translateActionMenuView(Landroidx/appcompat/widget/ActionMenuView;IZ)V */
    public static void translateActionMenuView(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).translateActionMenuView(arg1, arg2, arg3, i0);
        return;
    }

    /** translateActionMenuView(Landroidx/appcompat/widget/ActionMenuView;IZZ)V */
    public static void translateActionMenuView$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$8.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$8) o0).$init(self, arg1, arg2, arg3);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).post(o0);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.Runnable) o0).run();
                case 3:
                    return;
            }
        }
    }

    /** updateFabAnchorGravity(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroid/view/View;)V */
    public static void updateFabAnchorGravity(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.view.View) arg2).getLayoutParams();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i0 = 17;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg2).anchorGravity = i0;
                    iA0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) arg1).fabAnchorMode;
                    i1 = 1;
                    if (iA0 != i1) { block = 2; continue; }
                case 1:
                    i0 = i0 | 48;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg2).anchorGravity = i0;
                case 2:
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg2).anchorGravity;
                    iA0 = iA0 | 80;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg2).anchorGravity = iA0;
                case 4:
                    return;
            }
        }
    }

    /** addAnimationListener(Lcom/google/android/material/bottomappbar/BottomAppBar$AnimationListener;)V */
    public static void addAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners = o0;
                case 2:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** addOnScrollStateChangedListener(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$OnScrollStateChangedListener;)V */
    public static void addOnScrollStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).addOnScrollStateChangedListener(arg1);
        return;
    }

    /** clearOnScrollStateChangedListeners()V */
    public static void clearOnScrollStateChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).clearOnScrollStateChangedListeners();
        return;
    }

    /** createFabDefaultXAnimation(ILjava/util/List;)V */
    public static void createFabDefaultXAnimation(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentFab();
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).isOrWillBeHidden();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).dispatchAnimationStart();
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$5.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$5) o0).$init(self, arg1);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).hide(o0);
                case 4:
                    return;
            }
        }
    }

    /** getActionMenuViewTranslationX(Landroidx/appcompat/widget/ActionMenuView;IZ)I */
    public static int getActionMenuViewTranslationX(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAlignmentMode;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 4; continue; }
                case 1:
                    if (arg2 != i2) { block = 3; continue; }
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg2 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.android.view.View) self).getMeasuredWidth();
                    block = 7; continue;
                case 6:
                    arg3 = i1;
                case 7:
                    i0 = i1;
                case 8:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i2) { block = 15; continue; }
                case 9:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    i3 = (o3 instanceof api.androidx.appcompat.widget.Toolbar$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 10:
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i3 = ((api.androidx.appcompat.app.ActionBar$LayoutParams) o3).gravity;
                    i4 = 0x800007;
                    i3 = i3 & i4;
                    i4 = 0x800003;
                    if (i3 != i4) { block = 14; continue; }
                case 11:
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    i2 = ((api.android.view.View) o2).getLeft();
                    arg3 = api.java.lang.Math.min(arg3, i2);
                    block = 14; continue;
                case 13:
                    i2 = ((api.android.view.View) o2).getRight();
                    arg3 = api.java.lang.Math.max(arg3, i2);
                case 14:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 15:
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.android.view.View) arg1).getRight();
                    block = 18; continue;
                case 17:
                    iA1 = ((api.android.view.View) arg1).getLeft();
                case 18:
                    if (arg2 == 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).rightInset;
                    block = 21; continue;
                case 20:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).leftInset;
                    i0 = -i0;
                case 21:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (o2 != null) { block = 25; continue; }
                case 22:
                    o1 = ((api.android.view.View) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.m3_bottomappbar_horizontal_padding;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelOffset(i2);
                    if (arg2 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    arg2 = -i1;
                    i1 = arg2;
                case 25:
                    iA1 = iA1 + i0;
                    iA1 = iA1 + i1;
                    arg3 = arg3 - iA1;
                    return arg3;
            }
        }
    }

    /** getBackgroundTint()Landroid/content/res/ColorStateList; */
    public static Object getBackgroundTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getTintList();
        return o0;
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        return o0;
    }

    /** getBehavior()Lcom/google/android/material/bottomappbar/BottomAppBar$Behavior; */
    public static Object getBehavior$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).behavior;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.bottomappbar.BottomAppBar$Behavior.$allocate();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar$Behavior) o0).$init();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).behavior = o0;
                case 2:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).behavior;
                    return o0;
            }
        }
    }

    /** getCradleVerticalOffset()F */
    public static float getCradleVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getCradleVerticalOffset());
        return Float.intBitsToFloat(i0);
    }

    /** getFabAlignmentMode()I */
    public static int getFabAlignmentMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
        return i0;
    }

    /** getFabAlignmentModeEndMargin()I */
    public static int getFabAlignmentModeEndMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin;
        return i0;
    }

    /** getFabAnchorMode()I */
    public static int getFabAnchorMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnchorMode;
        return i0;
    }

    /** getFabAnimationMode()I */
    public static int getFabAnimationMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationMode;
        return i0;
    }

    /** getFabCradleMargin()F */
    public static float getFabCradleMargin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getFabCradleMargin());
        return Float.intBitsToFloat(i0);
    }

    /** getFabCradleRoundedCornerRadius()F */
    public static float getFabCradleRoundedCornerRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getFabCradleRoundedCornerRadius());
        return Float.intBitsToFloat(i0);
    }

    /** getHideOnScroll()Z */
    public static int getHideOnScroll(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).hideOnScroll;
        return i0;
    }

    /** getMenuAlignmentMode()I */
    public static int getMenuAlignmentMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAlignmentMode;
        return i0;
    }

    /** isScrolledDown()Z */
    public static int isScrolledDown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).isScrolledDown();
        return i0;
    }

    /** isScrolledUp()Z */
    public static int isScrolledUp(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).isScrolledUp();
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self, o0);
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.ViewGroup) o0).setClipChildren(i1);
                case 2:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).cancelAnimations();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setCutoutStateAndTranslateFab();
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    arg2 = api.androidx.core.view.ViewCompat.isLaidOut(oA1);
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.com.google.android.material.bottomappbar.a.$allocate();
                    ((api.com.google.android.material.bottomappbar.a) oA2).$init(oA1);
                    ((api.android.view.View) oA1).post(oA2);
                case 4:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setActionMenuViewPosition();
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.bottomappbar.BottomAppBar$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.bottomappbar.BottomAppBar$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onRestoreInstanceState(o0);
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$SavedState) arg1).fabAlignmentMode;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode = i0;
                    iA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$SavedState) arg1).fabAttached;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached = iA1;
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.bottomappbar.BottomAppBar$SavedState.$allocate();
        ((api.com.google.android.material.bottomappbar.BottomAppBar$SavedState) o1).$init(o0);
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$SavedState) o1).fabAlignmentMode = i0;
        i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$SavedState) o1).fabAttached = i0;
        return o1;
    }

    /** performHide()V */
    public static void performHide(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).performHide(i0);
        return;
    }

    /** performHide(Z)V */
    public static void performHide$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).slideDown(self, arg1);
        return;
    }

    /** performShow()V */
    public static void performShow(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).performShow(i0);
        return;
    }

    /** performShow(Z)V */
    public static void performShow$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).slideUp(self, arg1);
        return;
    }

    /** removeAnimationListener(Lcom/google/android/material/bottomappbar/BottomAppBar$AnimationListener;)V */
    public static void removeAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).animationListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    return;
            }
        }
    }

    /** removeOnScrollStateChangedListener(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$OnScrollStateChangedListener;)V */
    public static void removeOnScrollStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).removeOnScrollStateChangedListener(arg1);
        return;
    }

    /** replaceMenu(I)V */
    public static void replaceMenu(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).pendingMenuResId = i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
                    ((api.android.view.Menu) o0).clear();
                    ((api.androidx.appcompat.widget.Toolbar) self).inflateMenu(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setBackgroundTint(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
        return;
    }

    /** setCradleVerticalOffset(F)V */
    public static void setCradleVerticalOffset(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getCradleVerticalOffset());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setCradleVerticalOffset(Float.intBitsToFloat(bits1));
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setCutoutStateAndTranslateFab();
                case 2:
                    return;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        bits1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).getShadowRadius();
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShadowOffsetY();
        bits1 = bits1 - i0;
        o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getBehavior();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o0).setAdditionalHiddenOffsetY(self, bits1);
        return;
    }

    /** setFabAlignmentMode(I)V */
    public static void setFabAlignmentMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setFabAlignmentModeAndReplaceMenu(arg1, i0);
        return;
    }

    /** setFabAlignmentModeAndReplaceMenu(II)V */
    public static void setFabAlignmentModeAndReplaceMenu(Object self, int arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).pendingMenuResId = arg2;
        arg2 = 1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAnimatingWithFabAlignmentMode = arg2;
        arg2 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAttached;
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).maybeAnimateMenuView(arg1, arg2);
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).maybeAnimateModeChange(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode = arg1;
        return;
    }

    /** setFabAlignmentModeEndMargin(I)V */
    public static void setFabAlignmentModeEndMargin(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentModeEndMargin = arg1;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setCutoutStateAndTranslateFab();
                case 2:
                    return;
            }
        }
    }

    /** setFabAnchorMode(I)V */
    public static void setFabAnchorMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnchorMode = arg1;
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setCutoutStateAndTranslateFab();
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).findDependentView();
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    api.com.google.android.material.bottomappbar.BottomAppBar.updateFabAnchorGravity(self, oA1);
                    ((api.android.view.View) oA1).requestLayout();
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setFabAnimationMode(I)V */
    public static void setFabAnimationMode(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAnimationMode = arg1;
        return;
    }

    /** setFabCornerSize(F)V */
    public static void setFabCornerSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getFabCornerRadius());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setFabCornerSize(Float.intBitsToFloat(bits1));
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setFabCradleMargin(F)V */
    public static void setFabCradleMargin(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabCradleMargin());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setFabCradleMargin(Float.intBitsToFloat(bits1));
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setFabCradleRoundedCornerRadius(F)V */
    public static void setFabCradleRoundedCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBar) self).getFabCradleRoundedCornerRadius());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setFabCradleRoundedCornerRadius(Float.intBitsToFloat(bits1));
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setFabDiameter(I)Z */
    public static int setFabDiameter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).getFabDiameter());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getTopEdgeTreatment();
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).setFabDiameter(Float.intBitsToFloat(arg1));
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).invalidateSelf();
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** setHideOnScroll(Z)V */
    public static void setHideOnScroll(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar) self).hideOnScroll = arg1;
        return;
    }

    /** setMenuAlignmentMode(I)V */
    public static void setMenuAlignmentMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAlignmentMode;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).menuAlignmentMode = arg1;
                    oA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).getActionMenuView();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).fabAlignmentMode;
                    i1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).isFabVisibleOrWillBeShown();
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).translateActionMenuView(oA1, i0, i1);
                case 3:
                    return;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNavigationIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar) self).maybeTintNavigationIcon(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$setNavigationIcon(arg1);
        return;
    }

    /** setNavigationIconTint(I)V */
    public static void setNavigationIconTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).navigationIconTint = oA1;
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) self).setNavigationIcon(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        return;
    }
}
