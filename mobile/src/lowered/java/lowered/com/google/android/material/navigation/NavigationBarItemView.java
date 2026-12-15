package lowered.com.google.android.material.navigation;

/** NavigationBarItemView.java (com.google.android.material.navigation.NavigationBarItemView) */
public abstract class NavigationBarItemView {
    /** Lcom/google/android/material/navigation/NavigationBarItemView$ActiveIndicatorTransform; */
    public static Object ACTIVE_INDICATOR_LABELED_TRANSFORM;
    /** Lcom/google/android/material/navigation/NavigationBarItemView$ActiveIndicatorTransform; */
    public static Object ACTIVE_INDICATOR_UNLABELED_TRANSFORM;
    /** [I */
    public static int[] CHECKED_STATE_SET;
    public static final int INVALID_ITEM_POSITION = -1;
    /** Landroid/animation/ValueAnimator; */
    public Object activeIndicatorAnimator;
    public int activeIndicatorDesiredHeight;
    public int activeIndicatorDesiredWidth;
    public boolean activeIndicatorEnabled;
    public int activeIndicatorMarginHorizontal;
    public float activeIndicatorProgress;
    public boolean activeIndicatorResizeable;
    /** Lcom/google/android/material/navigation/NavigationBarItemView$ActiveIndicatorTransform; */
    public Object activeIndicatorTransform;
    /** Landroid/view/View; */
    public Object activeIndicatorView;
    /** Lcom/google/android/material/badge/BadgeDrawable; */
    public Object badgeDrawable;
    /** Landroid/widget/ImageView; */
    public Object icon;
    /** Landroid/widget/FrameLayout; */
    public Object iconContainer;
    /** Landroid/content/res/ColorStateList; */
    public Object iconTint;
    public boolean initialized;
    public boolean isShifting;
    /** Landroid/graphics/drawable/Drawable; */
    public Object itemBackground;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object itemData;
    public int itemPaddingBottom;
    public int itemPaddingTop;
    public int itemPosition;
    /** Landroid/content/res/ColorStateList; */
    public Object itemRippleColor;
    /** Landroid/view/ViewGroup; */
    public Object labelGroup;
    public int labelVisibilityMode;
    /** Landroid/widget/TextView; */
    public Object largeLabel;
    /** Landroid/graphics/drawable/Drawable; */
    public Object originalIconDrawable;
    public float scaleDownFactor;
    public float scaleUpFactor;
    public float shiftAmount;
    /** Landroid/widget/TextView; */
    public Object smallLabel;
    /** Landroid/graphics/drawable/Drawable; */
    public Object wrappedIconDrawable;

    /** getItemLayoutResId()I */
    public abstract int getItemLayoutResId();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.navigation.NavigationBarItemView.CHECKED_STATE_SET = o0;
        o0 = api.com.google.android.material.navigation.NavigationBarItemView$ActiveIndicatorTransform.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.navigation.NavigationBarItemView$ActiveIndicatorTransform) o0).$init(o1);
        api.com.google.android.material.navigation.NavigationBarItemView.ACTIVE_INDICATOR_LABELED_TRANSFORM = o0;
        o0 = api.com.google.android.material.navigation.NavigationBarItemView$ActiveIndicatorUnlabeledTransform.$allocate();
        ((api.com.google.android.material.navigation.NavigationBarItemView$ActiveIndicatorUnlabeledTransform) o0).$init(o1);
        api.com.google.android.material.navigation.NavigationBarItemView.ACTIVE_INDICATOR_UNLABELED_TRANSFORM = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$init(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).initialized = i0;
                    i1 = -1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPosition = i1;
                    o1 = api.com.google.android.material.navigation.NavigationBarItemView.ACTIVE_INDICATOR_LABELED_TRANSFORM;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorTransform = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorProgress = Float.intBitsToFloat(i1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorEnabled = i0;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredWidth = i0;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredHeight = i0;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorResizeable = i0;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorMarginHorizontal = i0;
                    arg1 = api.android.view.LayoutInflater.from(arg1);
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getItemLayoutResId();
                    i1 = 1;
                    ((api.android.view.LayoutInflater) arg1).inflate(i0, self, i1);
                    iA1 = api.com.google.android.material.R$id.navigation_bar_item_icon_container;
                    arg1 = ((api.android.view.View) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconContainer = arg1;
                    iA1 = api.com.google.android.material.R$id.navigation_bar_item_active_indicator_view;
                    arg1 = ((api.android.view.View) self).findViewById(iA1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView = arg1;
                    iA1 = api.com.google.android.material.R$id.navigation_bar_item_icon_view;
                    arg1 = ((api.android.view.View) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon = arg1;
                    i0 = api.com.google.android.material.R$id.navigation_bar_item_labels_group;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup = o0;
                    i2 = api.com.google.android.material.R$id.navigation_bar_item_small_label_view;
                    o2 = ((api.android.view.View) self).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel = o2;
                    i3 = api.com.google.android.material.R$id.navigation_bar_item_large_label_view;
                    o3 = ((api.android.view.View) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel = o3;
                    i4 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getItemBackgroundResId();
                    ((api.android.view.View) self).setBackgroundResource(i4);
                    o4 = ((api.android.view.View) self).getResources();
                    i5 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getItemDefaultMarginResId();
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop = i4;
                    i0 = ((api.android.view.View) o0).getPaddingBottom();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom = i0;
                    i0 = 2;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o2, i0);
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o3, i0);
                    ((api.android.view.View) self).setFocusable(i1);
                    i0 = Float.floatToRawIntBits(((api.android.widget.TextView) o2).getTextSize());
                    i1 = Float.floatToRawIntBits(((api.android.widget.TextView) o3).getTextSize());
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).calculateTextScaleFactors(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.navigation.NavigationBarItemView$1.$allocate();
                    ((api.com.google.android.material.navigation.NavigationBarItemView$1) o0).$init(self);
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                case 2:
                    return;
            }
        }
    }

    /** access$200(Lcom/google/android/material/navigation/NavigationBarItemView;)Landroid/widget/ImageView; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationBarItemView) arg1).icon;
        return arg1;
    }

    /** access$300(Lcom/google/android/material/navigation/NavigationBarItemView;Landroid/view/View;)V */
    public static void access$300(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) arg1).tryUpdateBadgeBounds(arg2);
        return;
    }

    /** access$400(Lcom/google/android/material/navigation/NavigationBarItemView;I)V */
    public static void access$400(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) arg1).updateActiveIndicatorLayoutParams(arg2);
        return;
    }

    /** access$500(Lcom/google/android/material/navigation/NavigationBarItemView;FF)V */
    public static void access$500(Object arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        ((api.com.google.android.material.navigation.NavigationBarItemView) arg1).setActiveIndicatorProgress(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** calculateTextScaleFactors(FF)V */
    public static void calculateTextScaleFactors(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).shiftAmount = Float.intBitsToFloat(i0);
        i0 = 0x3f800000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleUpFactor = Float.intBitsToFloat(i1);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleDownFactor = Float.intBitsToFloat(bits1);
        return;
    }

    /** createItemBackgroundCompat(Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable; */
    public static Object createItemBackgroundCompat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg1 = api.com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(arg1);
        o0 = api.android.graphics.drawable.RippleDrawable.$allocate();
        i1 = 0;
        o1 = null;
        ((api.android.graphics.drawable.RippleDrawable) o0).$init(arg1, o1, o1);
        return o0;
    }

    /** getCustomParentForBadge(Landroid/view/View;)Landroid/widget/FrameLayout; */
    public static Object getCustomParentForBadge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    iA1 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) o0).getParent();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout.class);
                case 3:
                    return o1;
            }
        }
    }

    /** getIconOrContainer()Landroid/view/View; */
    public static Object getIconOrContainer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                case 3:
                    return o0;
            }
        }
    }

    /** getItemVisiblePosition()I */
    public static int getItemVisiblePosition(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = ((api.android.view.ViewGroup) o0).indexOfChild(self);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    i5 = (o4 instanceof api.com.google.android.material.navigation.NavigationBarItemView ? 1 : 0);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.android.view.View) o4).getVisibility();
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    i3 = i3 + 1;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i3;
            }
        }
    }

    /** getSuggestedIconHeight()I */
    public static int getSuggestedIconHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumHeight();
                    i0 = i0 / 2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).topMargin;
                    i1 = api.java.lang.Math.max(i0, i1);
                    o2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    i2 = ((api.android.view.View) o2).getMeasuredWidth();
                    i1 = i1 + i2;
                    i1 = i1 + i0;
                    return i1;
            }
        }
    }

    /** getSuggestedIconWidth()I */
    public static int getSuggestedIconWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumWidth();
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    i1 = ((api.com.google.android.material.badge.BadgeDrawable) o1).getHorizontalOffset();
                    i0 = i0 - i1;
                case 3:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i2 = ((api.android.widget.FrameLayout$LayoutParams) o1).leftMargin;
                    i2 = api.java.lang.Math.max(i0, i2);
                    o3 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    i3 = ((api.android.view.View) o3).getMeasuredWidth();
                    i2 = i2 + i3;
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).rightMargin;
                    i0 = api.java.lang.Math.max(i0, i1);
                    i2 = i2 + i0;
                    return i2;
            }
        }
    }

    /** hasBadge()Z */
    public static int hasBadge(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isActiveIndicatorResizeableAndUnlabeled()Z */
    public static int isActiveIndicatorResizeableAndUnlabeled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorResizeable;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelVisibilityMode;
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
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

    /** maybeAnimateActiveIndicatorToProgress(F)V */
    public static void maybeAnimateActiveIndicatorToProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorEnabled;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).initialized;
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(self);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator = o0;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorProgress);
                    i1 = 2;
                    o1 = new float[i1];
                    i2 = 0;
                    o2 = null;
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((float[]) o1)[i0] = Float.intBitsToFloat(bits1);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator = o0;
                    o1 = api.com.google.android.material.navigation.NavigationBarItemView$3.$allocate();
                    ((api.com.google.android.material.navigation.NavigationBarItemView$3) o1).$init(self, Float.intBitsToFloat(bits1));
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator;
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    o2 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    o0 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, i1, o2);
                    ((api.android.animation.ValueAnimator) oA1).setInterpolator(o0);
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator;
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.motionDurationLong2;
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$integer.material_motion_duration_long_1;
                    i2 = ((api.android.content.res.Resources) o2).getInteger(i3);
                    i0 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, i1, i2);
                    l0 = (long) i0;
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
                case 7:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setActiveIndicatorProgress(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** refreshChecked()V */
    public static void refreshChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isChecked();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setChecked(i0);
                case 2:
                    return;
            }
        }
    }

    /** refreshItemBackground()V */
    public static void refreshItemBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemBackground;
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemRippleColor;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 8; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getActiveIndicatorDrawable();
                    i4 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorEnabled;
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getActiveIndicatorDrawable();
                    if (o4 == null) { block = 6; continue; }
                case 3:
                    o4 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconContainer;
                    if (o4 == null) { block = 6; continue; }
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o3 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    o4 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemRippleColor;
                    o4 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(o4);
                    ((api.android.graphics.drawable.RippleDrawable) o3).$init(o4, o2, o1);
                    i1 = 0;
                    o1 = null;
                    o2 = o3;
                    i3 = i1;
                    block = 8; continue;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemRippleColor;
                    o0 = api.com.google.android.material.navigation.NavigationBarItemView.createItemBackgroundCompat(o0);
                case 8:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconContainer;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.setBackground(o1, o2);
                case 10:
                    api.androidx.core.view.ViewCompat.setBackground(self, o0);
                    ((api.android.view.View) self).setDefaultFocusHighlightEnabled(i3);
                    return;
            }
        }
    }

    /** setActiveIndicatorProgress(FF)V */
    public static void setActiveIndicatorProgress(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorTransform;
                    ((api.com.google.android.material.navigation.NavigationBarItemView$ActiveIndicatorTransform) o1).updateForProgress(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), o0);
                case 2:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorProgress = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** setTextAppearanceWithoutFontScaling(Landroid/widget/TextView;I)V */
    public static void setTextAppearanceWithoutFontScaling(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(arg1, arg2);
                    o0 = ((api.android.view.View) arg1).getContext();
                    i1 = 0;
                    o1 = null;
                    arg2 = api.com.google.android.material.resources.MaterialResources.getUnscaledTextSize(o0, arg2, i1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.android.widget.TextView) arg1).setTextSize(i1, Float.intBitsToFloat(arg2));
                case 2:
                    return;
            }
        }
    }

    /** setViewScaleValues(Landroid/view/View;FFI)V */
    public static void setViewScaleValues(Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(bits1));
        ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(bits2));
        ((api.android.view.View) arg1).setVisibility(arg4);
        return;
    }

    /** setViewTopMarginAndGravity(Landroid/view/View;II)V */
    public static void setViewTopMarginAndGravity(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
        ((api.android.widget.FrameLayout$LayoutParams) o0).topMargin = arg2;
        ((api.android.widget.FrameLayout$LayoutParams) o0).bottomMargin = arg2;
        ((api.android.widget.FrameLayout$LayoutParams) o0).gravity = arg3;
        ((api.android.view.View) arg1).setLayoutParams(o0);
        return;
    }

    /** tryAttachBadgeToAnchor(Landroid/view/View;)V */
    public static void tryAttachBadgeToAnchor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).hasBadge();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.ViewGroup) self).setClipChildren(i0);
                    ((api.android.view.ViewGroup) self).setClipToPadding(i0);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getCustomParentForBadge(arg1);
                    api.com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(o0, arg1, o1);
                case 4:
                    return;
            }
        }
    }

    /** tryRemoveBadgeFromAnchor(Landroid/view/View;)V */
    public static void tryRemoveBadgeFromAnchor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).hasBadge();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.android.view.ViewGroup) self).setClipChildren(i0);
                    ((api.android.view.ViewGroup) self).setClipToPadding(i0);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    api.com.google.android.material.badge.BadgeUtils.detachBadgeDrawable(o0, arg1);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable = arg1;
                    return;
            }
        }
    }

    /** tryUpdateBadgeBounds(Landroid/view/View;)V */
    public static void tryUpdateBadgeBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).hasBadge();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getCustomParentForBadge(arg1);
                    api.com.google.android.material.badge.BadgeUtils.setBadgeDrawableBounds(o0, arg1, o1);
                    return;
            }
        }
    }

    /** updateActiveIndicatorLayoutParams(I)V */
    public static void updateActiveIndicatorLayoutParams(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredWidth;
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorMarginHorizontal;
                    i1 = i1 * 2;
                    arg1 = arg1 - i1;
                    arg1 = api.java.lang.Math.min(i0, arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).isActiveIndicatorResizeableAndUnlabeled();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = arg1;
                    block = 5; continue;
                case 4:
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredHeight;
                case 5:
                    ((api.android.widget.FrameLayout$LayoutParams) o0).height = i1;
                    ((api.android.widget.FrameLayout$LayoutParams) o0).width = arg1;
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    ((api.android.view.View) oA1).setLayoutParams(o0);
                    return;
            }
        }
    }

    /** updateActiveIndicatorTransform()V */
    public static void updateActiveIndicatorTransform(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).isActiveIndicatorResizeableAndUnlabeled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.navigation.NavigationBarItemView.ACTIVE_INDICATOR_UNLABELED_TRANSFORM;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorTransform = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.navigation.NavigationBarItemView.ACTIVE_INDICATOR_LABELED_TRANSFORM;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorTransform = o0;
                case 3:
                    return;
            }
        }
    }

    /** updateViewPaddingBottom(Landroid/view/View;I)V */
    public static void updateViewPaddingBottom(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) arg1).getPaddingLeft();
        i1 = ((api.android.view.View) arg1).getPaddingTop();
        i2 = ((api.android.view.View) arg1).getPaddingRight();
        ((api.android.view.View) arg1).setPadding(i0, i1, i2, arg2);
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).removeBadge();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorProgress = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).initialized = i0;
        return;
    }

    /** dispatchTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconContainer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorEnabled;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).dispatchTouchEvent(arg1);
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$dispatchTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** getActiveIndicatorDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getActiveIndicatorDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.android.view.View) o0).getBackground();
                    return o0;
            }
        }
    }

    /** getBadge()Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getBadge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
        return o0;
    }

    /** getItemBackgroundResId()I */
    public static int getItemBackgroundResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$drawable.mtrl_navigation_bar_item_background;
        return i0;
    }

    /** getItemData()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItemData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
        return o0;
    }

    /** getItemDefaultMarginResId()I */
    public static int getItemDefaultMarginResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$dimen.mtrl_navigation_bar_item_default_margin;
        return i0;
    }

    /** getItemPosition()I */
    public static int getItemPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPosition;
        return i0;
    }

    /** getSuggestedMinimumHeight()I */
    public static int getSuggestedMinimumHeight(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
        o0 = ((api.android.view.View) o0).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
        i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getSuggestedIconHeight();
        i2 = ((api.android.widget.FrameLayout$LayoutParams) o0).topMargin;
        i1 = i1 + i2;
        o2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
        i2 = ((api.android.view.View) o2).getMeasuredHeight();
        i1 = i1 + i2;
        i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).bottomMargin;
        i1 = i1 + i0;
        return i1;
    }

    /** getSuggestedMinimumWidth()I */
    public static int getSuggestedMinimumWidth(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
        o0 = ((api.android.view.View) o0).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
        i1 = ((api.android.widget.FrameLayout$LayoutParams) o0).leftMargin;
        o2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
        i2 = ((api.android.view.View) o2).getMeasuredWidth();
        i1 = i1 + i2;
        i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).rightMargin;
        i1 = i1 + i0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getSuggestedIconWidth();
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuItemImpl;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData = arg1;
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isCheckable();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setCheckable(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isChecked();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setChecked(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isEnabled();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setEnabled(arg2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getIcon();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setIcon(oA2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTitle();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setTitle(oA2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getItemId();
                    ((api.android.view.View) self).setId(arg2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getContentDescription();
                    arg2 = api.android.text.TextUtils.isEmpty(oA2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getContentDescription();
                    ((api.android.view.View) self).setContentDescription(oA2);
                case 2:
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTooltipText();
                    arg2 = api.android.text.TextUtils.isEmpty(oA2);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTooltipText();
                    block = 5; continue;
                case 4:
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTitle();
                case 5:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, oA2);
                    iA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isVisible();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 8;
                case 8:
                    ((api.android.view.View) self).setVisibility(iA1);
                    iA1 = 1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).initialized = iA1;
                    return;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 1;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.navigation.NavigationBarItemView.CHECKED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    return oA1;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getTitle();
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    o1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getContentDescription();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getContentDescription();
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) o0).getContentDescription();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setContentDescription(o0);
                case 5:
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getItemVisiblePosition();
                    i4 = 0;
                    o4 = null;
                    i5 = ((api.android.view.View) self).isSelected();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i3 = 1;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i0, i1, i2, i3, i4, i5);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionItemInfo(o0);
                    i0 = ((api.android.view.View) self).isSelected();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClickable(i0);
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).removeAction(o0);
                case 7:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.item_view_role_description;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setRoleDescription(o0);
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null;
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        oA2 = api.com.google.android.material.navigation.NavigationBarItemView$2.$allocate();
        ((api.com.google.android.material.navigation.NavigationBarItemView$2) oA2).$init(self, arg1);
        ((api.android.view.View) self).post(oA2);
        return;
    }

    /** prefersCondensedTitle()Z */
    public static int prefersCondensedTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** removeBadge()V */
    public static void removeBadge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).tryRemoveBadgeFromAnchor(o0);
        return;
    }

    /** setActiveIndicatorDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setActiveIndicatorDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) o0).setBackgroundDrawable(arg1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshItemBackground();
                    return;
            }
        }
    }

    /** setActiveIndicatorEnabled(Z)V */
    public static void setActiveIndicatorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorEnabled = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshItemBackground();
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorView;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                case 4:
                    ((api.android.view.View) o0).setVisibility(arg1);
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    return;
            }
        }
    }

    /** setActiveIndicatorHeight(I)V */
    public static void setActiveIndicatorHeight(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredHeight = arg1;
        arg1 = ((api.android.view.View) self).getWidth();
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).updateActiveIndicatorLayoutParams(arg1);
        return;
    }

    /** setActiveIndicatorMarginHorizontal(I)V */
    public static void setActiveIndicatorMarginHorizontal(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorMarginHorizontal = arg1;
        arg1 = ((api.android.view.View) self).getWidth();
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).updateActiveIndicatorLayoutParams(arg1);
        return;
    }

    /** setActiveIndicatorResizeable(Z)V */
    public static void setActiveIndicatorResizeable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorResizeable = arg1;
        return;
    }

    /** setActiveIndicatorWidth(I)V */
    public static void setActiveIndicatorWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).activeIndicatorDesiredWidth = arg1;
        arg1 = ((api.android.view.View) self).getWidth();
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).updateActiveIndicatorLayoutParams(arg1);
        return;
    }

    /** setBadge(Lcom/google/android/material/badge/BadgeDrawable;)V */
    public static void setBadge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).hasBadge();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = "NavigationBar";
                    o1 = "Multiple badges shouldn\'t be attached to one item.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).tryRemoveBadgeFromAnchor(o0);
                case 5:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).badgeDrawable = arg1;
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).tryAttachBadgeToAnchor(arg1);
                case 7:
                    return;
            }
        }
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).refreshDrawableState();
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    i1 = ((api.android.view.View) o0).getWidth();
                    i2 = 2;
                    i1 = i1 / i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setPivotX(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    i1 = ((api.android.widget.TextView) o0).getBaseline();
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setPivotY(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    i1 = ((api.android.view.View) o0).getWidth();
                    i1 = i1 / i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setPivotX(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    i1 = ((api.android.widget.TextView) o0).getBaseline();
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setPivotY(Float.intBitsToFloat(i1));
                    i0 = 0x3f800000;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i0;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).maybeAnimateActiveIndicatorToProgress(Float.intBitsToFloat(i1));
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelVisibilityMode;
                    i3 = -1;
                    i4 = 17;
                    i5 = 49;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    if (i1 == i3) { block = 16; continue; }
                case 4:
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    i3 = 1;
                    if (i1 == i3) { block = 9; continue; }
                case 6:
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    block = 24; continue;
                case 8:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o0, i1, i4);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.view.View) o0).setVisibility(i1);
                    block = 24; continue;
                case 9:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o1, i2);
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).shiftAmount);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o1, i2, i5);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), i7);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleUpFactor);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), i6);
                    block = 24; continue;
                case 11:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o1, i2, i5);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleDownFactor);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), i6);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), i7);
                    block = 24; continue;
                case 12:
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o0, i1, i5);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o0, i1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.view.View) o0).setVisibility(i7);
                    block = 15; continue;
                case 14:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o0, i1, i4);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o0, i7);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.view.View) o0).setVisibility(i6);
                case 15:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.view.View) o0).setVisibility(i6);
                    block = 24; continue;
                case 16:
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).isShifting;
                    if (i1 == 0) { block = 21; continue; }
                case 17:
                    if (arg1 == 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o0, i1, i5);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o0, i1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.view.View) o0).setVisibility(i7);
                    block = 20; continue;
                case 19:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o0, i1, i4);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o0, i7);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.view.View) o0).setVisibility(i6);
                case 20:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.view.View) o0).setVisibility(i6);
                    block = 24; continue;
                case 21:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelGroup;
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom;
                    api.com.google.android.material.navigation.NavigationBarItemView.updateViewPaddingBottom(o1, i2);
                    if (arg1 == 0) { block = 23; continue; }
                case 22:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).shiftAmount);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o1, i2, i5);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), i7);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleUpFactor);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), i6);
                    block = 24; continue;
                case 23:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).getIconOrContainer();
                    i2 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewTopMarginAndGravity(o1, i2, i5);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.navigation.NavigationBarItemView) self).scaleDownFactor);
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), i6);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    api.com.google.android.material.navigation.NavigationBarItemView.setViewScaleValues(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), i7);
                case 24:
                    ((api.android.view.View) self).refreshDrawableState();
                    ((api.android.view.View) self).setSelected(arg1);
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setEnabled(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.widget.TextView) o0).setEnabled(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.widget.TextView) o0).setEnabled(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    ((api.android.view.View) o0).setEnabled(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.view.View) self).getContext();
                    i0 = 1002;
                    oA1 = api.androidx.core.view.PointerIconCompat.getSystemIcon(oA1, i0);
                    api.androidx.core.view.ViewCompat.setPointerIcon(self, oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    api.androidx.core.view.ViewCompat.setPointerIcon(self, oA1);
                case 3:
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).originalIconDrawable;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).originalIconDrawable = arg1;
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) o0).newDrawable();
                case 6:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).wrappedIconDrawable = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconTint;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                case 8:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                    return;
            }
        }
    }

    /** setIconSize(I)V */
    public static void setIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
        o0 = ((api.android.view.View) o0).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
        ((api.android.widget.FrameLayout$LayoutParams) o0).width = arg1;
        ((api.android.widget.FrameLayout$LayoutParams) o0).height = arg1;
        oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).icon;
        ((api.android.view.View) oA1).setLayoutParams(o0);
        return;
    }

    /** setIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).iconTint = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).wrappedIconDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).wrappedIconDrawable;
                    ((api.android.graphics.drawable.Drawable) arg1).invalidateSelf();
                case 3:
                    return;
            }
        }
    }

    /** setItemBackground(I)V */
    public static void setItemBackground(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).setItemBackground(oA1);
                    return;
            }
        }
    }

    /** setItemBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setItemBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable();
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemBackground = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshItemBackground();
                    return;
            }
        }
    }

    /** setItemPaddingBottom(I)V */
    public static void setItemPaddingBottom(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingBottom = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshChecked();
                case 2:
                    return;
            }
        }
    }

    /** setItemPaddingTop(I)V */
    public static void setItemPaddingTop(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPaddingTop = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshChecked();
                case 2:
                    return;
            }
        }
    }

    /** setItemPosition(I)V */
    public static void setItemPosition(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemPosition = arg1;
        return;
    }

    /** setItemRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemRippleColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemRippleColor = arg1;
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshItemBackground();
        return;
    }

    /** setLabelVisibilityMode(I)V */
    public static void setLabelVisibilityMode(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelVisibilityMode;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).labelVisibilityMode = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).updateActiveIndicatorTransform();
                    arg1 = ((api.android.view.View) self).getWidth();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).updateActiveIndicatorLayoutParams(arg1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshChecked();
                case 2:
                    return;
            }
        }
    }

    /** setShifting(Z)V */
    public static void setShifting(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).isShifting;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).isShifting = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) self).refreshChecked();
                case 2:
                    return;
            }
        }
    }

    /** setShortcut(ZC)V */
    public static void setShortcut(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** setTextAppearanceActive(I)V */
    public static void setTextAppearanceActive(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
        api.com.google.android.material.navigation.NavigationBarItemView.setTextAppearanceWithoutFontScaling(o0, arg1);
        oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
        arg1 = Float.floatToRawIntBits(((api.android.widget.TextView) oA1).getTextSize());
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
        i0 = Float.floatToRawIntBits(((api.android.widget.TextView) o0).getTextSize());
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).calculateTextScaleFactors(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
        oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
        o0 = ((api.android.widget.TextView) oA1).getTypeface();
        i1 = 1;
        ((api.android.widget.TextView) oA1).setTypeface(o0, i1);
        return;
    }

    /** setTextAppearanceInactive(I)V */
    public static void setTextAppearanceInactive(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
        api.com.google.android.material.navigation.NavigationBarItemView.setTextAppearanceWithoutFontScaling(o0, arg1);
        oA1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
        arg1 = Float.floatToRawIntBits(((api.android.widget.TextView) oA1).getTextSize());
        o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
        i0 = Float.floatToRawIntBits(((api.android.widget.TextView) o0).getTextSize());
        ((api.com.google.android.material.navigation.NavigationBarItemView) self).calculateTextScaleFactors(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
        return;
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).smallLabel;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).largeLabel;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getContentDescription();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).setContentDescription(arg1);
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getTooltipText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarItemView) self).itemData;
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTooltipText();
                case 7:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, arg1);
                    return;
            }
        }
    }

    /** showsIcon()Z */
    public static int showsIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
