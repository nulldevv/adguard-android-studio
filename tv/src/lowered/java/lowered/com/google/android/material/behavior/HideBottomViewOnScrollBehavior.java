package lowered.com.google.android.material.behavior;

/** HideBottomViewOnScrollBehavior.java (com.google.android.material.behavior.HideBottomViewOnScrollBehavior) */
public final class HideBottomViewOnScrollBehavior {
    public static final int DEFAULT_ENTER_ANIMATION_DURATION_MS = 225;
    public static final int DEFAULT_EXIT_ANIMATION_DURATION_MS = 175;
    public static final int ENTER_ANIM_DURATION_ATTR = 0;
    public static final int ENTER_EXIT_ANIM_EASING_ATTR = 0;
    public static final int EXIT_ANIM_DURATION_ATTR = 0;
    public static final int STATE_SCROLLED_DOWN = 1;
    public static final int STATE_SCROLLED_UP = 2;
    public int additionalHiddenOffsetY;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object currentAnimator;
    public int currentState;
    public int enterAnimDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object enterAnimInterpolator;
    public int exitAnimDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object exitAnimInterpolator;
    public int height;
    /** Ljava/util/LinkedHashSet; */
    public Object onScrollStateChangedListeners;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.motionDurationLong2;
        api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.ENTER_ANIM_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationMedium4;
        api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.EXIT_ANIM_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.ENTER_EXIT_ANIM_EASING_ATTR = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).height = i0;
        i1 = 2;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState = i1;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).additionalHiddenOffsetY = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).height = iA1;
        iA2 = 2;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState = iA2;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).additionalHiddenOffsetY = iA1;
        return;
    }

    /** access$002(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;Landroid/view/ViewPropertyAnimator;)Landroid/view/ViewPropertyAnimator; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) arg1).currentAnimator = arg2;
        return arg2;
    }

    /** animateChildTo(Landroid/view/View;IJLandroid/animation/TimeInterpolator;)V */
    public static void animateChildTo(Object self, Object arg1, int arg2, long arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.android.view.View) arg1).animate();
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg1 = ((api.android.view.ViewPropertyAnimator) arg1).translationY(Float.intBitsToFloat(arg2));
        arg1 = ((api.android.view.ViewPropertyAnimator) arg1).setInterpolator(arg4);
        arg1 = ((api.android.view.ViewPropertyAnimator) arg1).setDuration(arg3);
        oA2 = api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1.$allocate();
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1) oA2).$init(self);
        arg1 = ((api.android.view.ViewPropertyAnimator) arg1).setListener(oA2);
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentAnimator = arg1;
        return;
    }

    /** updateCurrentState(Landroid/view/View;I)V */
    public static void updateCurrentState(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState = arg2;
                    oA2 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners;
                    oA2 = ((api.java.util.AbstractCollection) oA2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$OnScrollStateChangedListener.class);
                    i1 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState;
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$OnScrollStateChangedListener) o0).onStateChanged(arg1, i1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** addOnScrollStateChangedListener(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$OnScrollStateChangedListener;)V */
    public static void addOnScrollStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** clearOnScrollStateChangedListeners()V */
    public static void clearOnScrollStateChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** isScrolledDown()Z */
    public static int isScrolledDown(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isScrolledUp()Z */
    public static int isScrolledUp(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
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

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg2).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
        i1 = ((api.android.view.View) arg2).getMeasuredHeight();
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        i1 = i1 + i0;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).height = i1;
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.ENTER_ANIM_DURATION_ATTR;
        i2 = 225;
        i0 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, i1, i2);
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).enterAnimDuration = i0;
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.EXIT_ANIM_DURATION_ATTR;
        i2 = 175;
        i0 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, i1, i2);
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).exitAnimDuration = i0;
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.ENTER_EXIT_ANIM_EASING_ATTR;
        o2 = api.com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        o0 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, i1, o2);
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).enterAnimInterpolator = o0;
        o0 = ((api.android.view.View) arg2).getContext();
        o2 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
        o0 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, i1, o2);
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).exitAnimInterpolator = o0;
        iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onLayoutChild(arg1, arg2, arg3);
        return iA1;
    }

    /** onNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 <= 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).slideDown(arg2);
                    block = 4; continue;
                case 2:
                    if (arg5 >= 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).slideUp(arg2);
                case 4:
                    return;
            }
        }
    }

    /** onStartNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 2;
                    if (arg5 != iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** removeOnScrollStateChangedListener(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$OnScrollStateChangedListener;)V */
    public static void removeOnScrollStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).onScrollStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** setAdditionalHiddenOffsetY(Landroid/view/View;I)V */
    public static void setAdditionalHiddenOffsetY(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).additionalHiddenOffsetY = arg2;
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentState;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).height;
                    i0 = i0 + arg2;
                    arg2 = Float.floatToRawIntBits((float) i0);
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(arg2));
                case 2:
                    return;
            }
        }
    }

    /** slideDown(Landroid/view/View;)V */
    public static void slideDown(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).slideDown(arg1, i0);
        return;
    }

    /** slideDown(Landroid/view/View;Z)V */
    public static void slideDown$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).isScrolledDown();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewPropertyAnimator) o0).cancel();
                    ((api.android.view.View) arg1).clearAnimation();
                case 4:
                    i0 = 1;
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).updateCurrentState(arg1, i0);
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).height;
                    i1 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).additionalHiddenOffsetY;
                    i4 = i0 + i1;
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).exitAnimDuration;
                    l5 = (long) arg2;
                    o7 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).exitAnimInterpolator;
                    o2 = self;
                    o3 = arg1;
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o2).animateChildTo(o3, i4, l5, o7);
                    block = 7; continue;
                case 6:
                    arg2 = Float.floatToRawIntBits((float) i4);
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(arg2));
                case 7:
                    return;
            }
        }
    }

    /** slideUp(Landroid/view/View;)V */
    public static void slideUp(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).slideUp(arg1, i0);
        return;
    }

    /** slideUp(Landroid/view/View;Z)V */
    public static void slideUp$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).isScrolledUp();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).currentAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewPropertyAnimator) o0).cancel();
                    ((api.android.view.View) arg1).clearAnimation();
                case 4:
                    i0 = 2;
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).updateCurrentState(arg1, i0);
                    i3 = 0;
                    o3 = null;
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).enterAnimDuration;
                    l4 = (long) arg2;
                    o6 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) self).enterAnimInterpolator;
                    o1 = self;
                    o2 = arg1;
                    ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior) o1).animateChildTo(o2, i3, l4, o6);
                    block = 7; continue;
                case 6:
                    arg2 = Float.floatToRawIntBits((float) i3);
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(arg2));
                case 7:
                    return;
            }
        }
    }
}
