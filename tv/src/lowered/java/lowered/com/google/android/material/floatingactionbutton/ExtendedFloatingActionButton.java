package lowered.com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) */
public final class ExtendedFloatingActionButton {
    public static final int ANIM_STATE_HIDING = 1;
    public static final int ANIM_STATE_NONE = 0;
    public static final int ANIM_STATE_SHOWING = 2;
    public static final int DEF_STYLE_RES = 0;
    public static final int EXTEND = 3;
    public static final int EXTEND_STRATEGY_AUTO = 0;
    public static final int EXTEND_STRATEGY_MATCH_PARENT = 2;
    public static final int EXTEND_STRATEGY_WRAP_CONTENT = 1;
    /** Landroid/util/Property; */
    public static Object HEIGHT;
    public static final int HIDE = 1;
    /** Landroid/util/Property; */
    public static Object PADDING_END;
    /** Landroid/util/Property; */
    public static Object PADDING_START;
    public static final int SHOW = 0;
    public static final int SHRINK = 2;
    /** Landroid/util/Property; */
    public static Object WIDTH;
    public int animState;
    public boolean animateShowBeforeLayout;
    /** Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public Object behavior;
    /** Lcom/google/android/material/floatingactionbutton/AnimatorTracker; */
    public Object changeVisibilityTracker;
    public int collapsedSize;
    /** Lcom/google/android/material/floatingactionbutton/MotionStrategy; */
    public Object extendStrategy;
    public int extendStrategyType;
    public int extendedPaddingEnd;
    public int extendedPaddingStart;
    /** Lcom/google/android/material/floatingactionbutton/MotionStrategy; */
    public Object hideStrategy;
    public boolean isExtended;
    public boolean isTransforming;
    public int originalHeight;
    /** Landroid/content/res/ColorStateList; */
    public Object originalTextCsl;
    public int originalWidth;
    /** Lcom/google/android/material/floatingactionbutton/MotionStrategy; */
    public Object showStrategy;
    /** Lcom/google/android/material/floatingactionbutton/MotionStrategy; */
    public Object shrinkStrategy;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.DEF_STYLE_RES = i0;
        o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$6.$allocate();
        o1 = "width";
        o2 = api.java.lang.Float.class;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$6) o0).$init(o2, o1);
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.WIDTH = o0;
        o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$7.$allocate();
        o1 = "height";
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$7) o0).$init(o2, o1);
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.HEIGHT = o0;
        o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$8.$allocate();
        o1 = "paddingStart";
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$8) o0).$init(o2, o1);
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_START = o0;
        o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$9.$allocate();
        o1 = "paddingEnd";
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$9) o0).$init(o2, o1);
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_END = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.extendedFloatingActionButtonStyle;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i15 = 0;
        o0 = self;
        o7 = arg2;
        i8 = arg3;
        i9 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.DEF_STYLE_RES;
        o1 = arg1;
        o1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(o1, o7, i8, i9);
        ((api.com.google.android.material.button.MaterialButton) o0).$init(o1, o7, i8);
        i10 = 0;
        o10 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).animState = i10;
        o1 = api.com.google.android.material.floatingactionbutton.AnimatorTracker.$allocate();
        ((api.com.google.android.material.floatingactionbutton.AnimatorTracker) o1).$init();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).changeVisibilityTracker = o1;
        o11 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy.$allocate();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) o11).$init(o0, o1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).showStrategy = o11;
        o12 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy.$allocate();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) o12).$init(o0, o1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).hideStrategy = o12;
        i13 = 1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).isExtended = i13;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).isTransforming = i10;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).animateShowBeforeLayout = i10;
        o14 = ((api.android.view.View) self).getContext();
        o1 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior.$allocate();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) o1).$init(o14, o7);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).behavior = o1;
        o3 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton;
        o6 = new int[i10];
        o1 = o14;
        o2 = arg2;
        i4 = arg3;
        i5 = i9;
        o1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
        i2 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_showMotionSpec;
        o2 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(o14, o1, i2);
        i3 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_hideMotionSpec;
        o3 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(o14, o1, i3);
        i4 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_extendMotionSpec;
        o4 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(o14, o1, i4);
        i5 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_shrinkMotionSpec;
        o5 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(o14, o1, i5);
        i6 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_collapsedSize;
        i15 = -1;
        i6 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(i6, i15);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).collapsedSize = i6;
        i6 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_extendStrategy;
        i6 = ((api.android.content.res.TypedArray) o1).getInt(i6, i13);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).extendStrategyType = i6;
        i15 = api.androidx.core.view.ViewCompat.getPaddingStart(self);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).extendedPaddingStart = i15;
        i15 = api.androidx.core.view.ViewCompat.getPaddingEnd(self);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).extendedPaddingEnd = i15;
        o15 = api.com.google.android.material.floatingactionbutton.AnimatorTracker.$allocate();
        ((api.com.google.android.material.floatingactionbutton.AnimatorTracker) o15).$init();
        o10 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy.$allocate();
        o6 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).getSizeFromExtendStrategyType(i6);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) o10).$init(o0, o15, o6, i13);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).extendStrategy = o10;
        o6 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy.$allocate();
        o13 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$1.$allocate();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$1) o13).$init(o0);
        i7 = 0;
        o7 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) o6).$init(o0, o15, o13, i7);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o0).shrinkStrategy = o6;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o11).setMotionSpec(o2);
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o12).setMotionSpec(o3);
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o10).setMotionSpec(o4);
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o6).setMotionSpec(o5);
        ((api.android.content.res.TypedArray) o1).recycle();
        o1 = api.com.google.android.material.shape.ShapeAppearanceModel.PILL;
        o2 = arg2;
        o1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o14, o2, i8, i9, o1);
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).build();
        ((api.com.google.android.material.button.MaterialButton) o0).setShapeAppearanceModel(o1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).saveOriginalTextCsl();
        return;
    }

    /** access$000(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).extendedPaddingStart;
        return iA0;
    }

    /** access$100(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).extendedPaddingEnd;
        return iA0;
    }

    /** access$200(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalHeight;
        return iA0;
    }

    /** access$202(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I */
    public static int access$202(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalHeight = arg2;
        return arg2;
    }

    /** access$300(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalWidth;
        return iA0;
    }

    /** access$302(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalWidth = arg2;
        return arg2;
    }

    /** access$400(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void access$400(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).performMotion(arg2, arg3);
        return;
    }

    /** access$500(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).isExtended;
        return iA0;
    }

    /** access$502(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Z)Z */
    public static int access$502(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).isExtended = arg2;
        return arg2;
    }

    /** access$602(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Z)Z */
    public static int access$602(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).isTransforming = arg2;
        return arg2;
    }

    /** access$702(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I */
    public static int access$702(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).animState = arg2;
        return arg2;
    }

    /** access$800(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).isOrWillBeShown();
        return iA0;
    }

    /** access$900(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).isOrWillBeHidden();
        return iA0;
    }

    /** getSizeFromExtendStrategyType(I)Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$Size; */
    public static Object getSizeFromExtendStrategyType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$2.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$2) o0).$init(self);
                    o1 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$3.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$3) o1).$init(self, o0);
                    o2 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$4.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$4) o2).$init(self, o1, o0);
                    i3 = 1;
                    if (arg1 == i3) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    return o1;
                case 4:
                    return o0;
            }
        }
    }

    /** isOrWillBeHidden()Z */
    public static int isOrWillBeHidden(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animState;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animState;
                    i3 = 2;
                    if (i0 == i3) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** isOrWillBeShown()Z */
    public static int isOrWillBeShown(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animState;
                    i3 = 2;
                    if (i0 != i3) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animState;
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** performMotion(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void performMotion(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    i1 = 1;
                    if (arg1 == i1) { block = 7; continue; }
                case 2:
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i1 = 3;
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
                    block = 9; continue;
                case 5:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown strategy type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(oA1);
                    throw (Throwable) arg2;
                case 6:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
                    block = 9; continue;
                case 7:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).hideStrategy;
                    block = 9; continue;
                case 8:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).showStrategy;
                case 9:
                    i2 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o1).shouldCancel();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shouldAnimateVisibilityChange();
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o1).performNow();
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o1).onChange(arg2);
                    return;
                case 13:
                    if (arg1 != i0) { block = 17; continue; }
                case 14:
                    oA1 = ((api.android.view.View) self).getLayoutParams();
                    if (oA1 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.android.view.ViewGroup$LayoutParams) oA1).width;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).originalWidth = i0;
                    arg1 = ((api.android.view.ViewGroup$LayoutParams) oA1).height;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).originalHeight = arg1;
                    block = 17; continue;
                case 16:
                    arg1 = ((api.android.view.View) self).getWidth();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).originalWidth = arg1;
                    arg1 = ((api.android.view.View) self).getHeight();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).originalHeight = arg1;
                case 17:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.view.View) self).measure(arg1, arg1);
                    oA1 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o1).createAnimator();
                    o0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) o0).$init(self, o1, arg2);
                    ((api.android.animation.Animator) oA1).addListener(o0);
                    arg2 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o1).getListeners();
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 18:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator) oA1).addListener(o0);
                    block = 18; continue;
                case 20:
                    ((api.android.animation.Animator) oA1).start();
                    return;
            }
        }
    }

    /** saveOriginalTextCsl()V */
    public static void saveOriginalTextCsl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.TextView) self).getTextColors();
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).originalTextCsl = o0;
        return;
    }

    /** shouldAnimateVisibilityChange()Z */
    public static int shouldAnimateVisibilityChange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isOrWillBeShown();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animateShowBeforeLayout;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** addOnExtendAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnExtendAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).addAnimationListener(arg1);
        return;
    }

    /** addOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).hideStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).addAnimationListener(arg1);
        return;
    }

    /** addOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).showStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).addAnimationListener(arg1);
        return;
    }

    /** addOnShrinkAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnShrinkAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).addAnimationListener(arg1);
        return;
    }

    /** extend()V */
    public static void extend(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 3;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, o1);
        return;
    }

    /** extend(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void extend$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, arg1);
        return;
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).behavior;
        return o0;
    }

    /** getCollapsedPadding()I */
    public static int getCollapsedPadding(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).getCollapsedSize();
        i1 = ((api.com.google.android.material.button.MaterialButton) self).getIconSize();
        i0 = i0 - i1;
        i0 = i0 / 2;
        return i0;
    }

    /** getCollapsedSize()I */
    public static int getCollapsedSize(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).collapsedSize;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getPaddingStart(self);
                    i1 = api.androidx.core.view.ViewCompat.getPaddingEnd(self);
                    i0 = api.java.lang.Math.min(i0, i1);
                    i0 = i0 * 2;
                    i1 = ((api.com.google.android.material.button.MaterialButton) self).getIconSize();
                    i0 = i0 + i1;
                case 2:
                    return i0;
            }
        }
    }

    /** getExtendMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getExtendMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
        o0 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).getMotionSpec();
        return o0;
    }

    /** getHideMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getHideMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).hideStrategy;
        o0 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).getMotionSpec();
        return o0;
    }

    /** getShowMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShowMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).showStrategy;
        o0 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).getMotionSpec();
        return o0;
    }

    /** getShrinkMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShrinkMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
        o0 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).getMotionSpec();
        return o0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, o1);
        return;
    }

    /** hide(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void hide$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, arg1);
        return;
    }

    /** isExtended()Z */
    public static int isExtended(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.button.MaterialButton) self).$parent$onAttachedToWindow();
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) self).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).getIcon();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended = i0;
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).performNow();
                case 4:
                    return;
            }
        }
    }

    /** removeOnExtendAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnExtendAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).removeAnimationListener(arg1);
        return;
    }

    /** removeOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).hideStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).removeAnimationListener(arg1);
        return;
    }

    /** removeOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).showStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).removeAnimationListener(arg1);
        return;
    }

    /** removeOnShrinkAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnShrinkAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).removeAnimationListener(arg1);
        return;
    }

    /** setAnimateShowBeforeLayout(Z)V */
    public static void setAnimateShowBeforeLayout(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).animateShowBeforeLayout = arg1;
        return;
    }

    /** setExtendMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setExtendMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).setMotionSpec(arg1);
        return;
    }

    /** setExtendMotionSpecResource(I)V */
    public static void setExtendMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).setExtendMotionSpec(oA1);
        return;
    }

    /** setExtended(Z)V */
    public static void setExtended(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendStrategy;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
                case 5:
                    i0 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) oA1).shouldCancel();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) oA1).performNow();
                    return;
            }
        }
    }

    /** setHideMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setHideMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).hideStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).setMotionSpec(arg1);
        return;
    }

    /** setHideMotionSpecResource(I)V */
    public static void setHideMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).setHideMotionSpec(oA1);
        return;
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setPadding(arg1, arg2, arg3, arg4);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isTransforming;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.view.ViewCompat.getPaddingStart(self);
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendedPaddingStart = arg1;
                    arg1 = api.androidx.core.view.ViewCompat.getPaddingEnd(self);
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendedPaddingEnd = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setPaddingRelative(IIII)V */
    public static void setPaddingRelative(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setPaddingRelative(arg1, arg2, arg3, arg4);
                    arg2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isExtended;
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).isTransforming;
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendedPaddingStart = arg1;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).extendedPaddingEnd = arg3;
                case 3:
                    return;
            }
        }
    }

    /** setShowMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShowMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).showStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).setMotionSpec(arg1);
        return;
    }

    /** setShowMotionSpecResource(I)V */
    public static void setShowMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).setShowMotionSpec(oA1);
        return;
    }

    /** setShrinkMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShrinkMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).shrinkStrategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).setMotionSpec(arg1);
        return;
    }

    /** setShrinkMotionSpecResource(I)V */
    public static void setShrinkMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).setShrinkMotionSpec(oA1);
        return;
    }

    /** setTextColor(I)V */
    public static void setTextColor(Object self, int arg1) throws Throwable {
        ((api.android.widget.TextView) self).$parent$setTextColor(arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).saveOriginalTextCsl();
        return;
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTextColor$2(Object self, Object arg1) throws Throwable {
        ((api.android.widget.TextView) self).$parent$setTextColor(arg1);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).saveOriginalTextCsl();
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, o1);
        return;
    }

    /** show(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void show$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, arg1);
        return;
    }

    /** shrink()V */
    public static void shrink(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, o1);
        return;
    }

    /** shrink(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void shrink$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) self).performMotion(i0, arg1);
        return;
    }

    /** silentlyUpdateTextColor(Landroid/content/res/ColorStateList;)V */
    public static void silentlyUpdateTextColor(Object self, Object arg1) throws Throwable {
        ((api.android.widget.TextView) self).$parent$setTextColor(arg1);
        return;
    }
}
