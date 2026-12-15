package lowered.com.google.android.material.search;

/** SearchBarAnimationHelper.java (com.google.android.material.search.SearchBarAnimationHelper) */
public final class SearchBarAnimationHelper {
    public static final long COLLAPSE_DURATION_MS = 250L;
    public static final long COLLAPSE_FADE_IN_CHILDREN_DURATION_MS = 100L;
    public static final long EXPAND_DURATION_MS = 300L;
    public static final long EXPAND_FADE_OUT_CHILDREN_DURATION_MS = 75L;
    public static final long ON_LOAD_ANIM_CENTER_VIEW_DEFAULT_FADE_DURATION_MS = 250L;
    public static final long ON_LOAD_ANIM_CENTER_VIEW_DEFAULT_FADE_IN_START_DELAY_MS = 500L;
    public static final long ON_LOAD_ANIM_CENTER_VIEW_DEFAULT_FADE_OUT_START_DELAY_MS = 750L;
    public static final long ON_LOAD_ANIM_SECONDARY_DURATION_MS = 250L;
    public static final long ON_LOAD_ANIM_SECONDARY_START_DELAY_MS = 250L;
    /** Ljava/util/Set; */
    public Object collapseAnimationListeners;
    public boolean collapsing;
    /** Landroid/animation/Animator; */
    public Object defaultCenterViewAnimator;
    /** Ljava/util/Set; */
    public Object expandAnimationListeners;
    public boolean expanding;
    /** Ljava/util/Set; */
    public Object onLoadAnimationCallbacks;
    public boolean onLoadAnimationFadeInEnabled;
    /** Landroid/animation/Animator; */
    public Object runningExpandOrCollapseAnimator;
    /** Landroid/animation/Animator; */
    public Object secondaryViewAnimator;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationCallbacks = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expandAnimationListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapseAnimationListeners = o0;
        i0 = 1;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationFadeInEnabled = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).runningExpandOrCollapseAnimator = o0;
        return;
    }

    /** a(Landroid/view/View;Landroid/animation/ValueAnimator;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.search.SearchBarAnimationHelper.lambda$getFadeOutChildrenAnimator$2(arg1, arg2);
        return;
    }

    /** access$000(Lcom/google/android/material/search/SearchBarAnimationHelper;Lcom/google/android/material/search/SearchBarAnimationHelper$OnLoadAnimationInvocation;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) arg1).dispatchOnLoadAnimation(arg2);
        return;
    }

    /** access$102(Lcom/google/android/material/search/SearchBarAnimationHelper;Z)Z */
    public static int access$102(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) arg1).expanding = arg2;
        return arg2;
    }

    /** access$202(Lcom/google/android/material/search/SearchBarAnimationHelper;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) arg1).runningExpandOrCollapseAnimator = arg2;
        return arg2;
    }

    /** access$302(Lcom/google/android/material/search/SearchBarAnimationHelper;Z)Z */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) arg1).collapsing = arg2;
        return arg2;
    }

    /** b(Lcom/google/android/material/search/SearchBarAnimationHelper;Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) arg1).lambda$startExpandAnimation$0(arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/view/View;Landroid/animation/ValueAnimator;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.google.android.material.search.SearchBarAnimationHelper.lambda$getExpandedViewBackgroundUpdateListener$1(arg1, arg2, arg3);
        return;
    }

    /** dispatchOnLoadAnimation(Lcom/google/android/material/search/SearchBarAnimationHelper$OnLoadAnimationInvocation;)V */
    public static void dispatchOnLoadAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationCallbacks;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.search.SearchBar$OnLoadAnimationCallback.class);
                    ((api.com.google.android.material.search.SearchBarAnimationHelper$OnLoadAnimationInvocation) arg1).invoke(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getCollapseAnimator(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Landroid/animation/Animator; */
    public static Object getCollapseAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        long l0 = 0L;
        arg2 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getExpandCollapseAnimationHelper(arg1, arg2, arg3);
        l0 = 250L;
        arg2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg2).setDuration(l0);
        arg3 = api.com.google.android.material.search.SearchBarAnimationHelper$6.$allocate();
        ((api.com.google.android.material.search.SearchBarAnimationHelper$6) arg3).$init(self, arg1);
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg2).addListener(arg3);
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).getCollapseAnimator();
        return arg1;
    }

    /** getDefaultCenterViewAnimator(Landroid/view/View;)Landroid/animation/Animator; */
    public static Object getDefaultCenterViewAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = new float[i0];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
                    o1 = api.android.animation.ValueAnimator.ofFloat(o1);
                    o2 = new api.android.view.View[] {(api.android.view.View) arg1};
                    o2 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(o2);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(o2);
                    o2 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(o2);
                    i3 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationFadeInEnabled;
                    l4 = 0L;
                    l6 = 250L;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    l8 = l6;
                    block = 3; continue;
                case 2:
                    l8 = l4;
                case 3:
                    ((api.android.animation.ValueAnimator) o1).setDuration(l8);
                    i3 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationFadeInEnabled;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    l4 = 500L;
                case 5:
                    ((api.android.animation.ValueAnimator) o1).setStartDelay(l4);
                    o3 = new float[i0];
                    ((float[]) o3)[0] = Float.intBitsToFloat(1065353216);
                    ((float[]) o3)[1] = Float.intBitsToFloat(0);
                    o3 = api.android.animation.ValueAnimator.ofFloat(o3);
                    arg1 = new api.android.view.View[] {(api.android.view.View) arg1};
                    arg1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(arg1);
                    ((api.android.animation.ValueAnimator) o3).addUpdateListener(arg1);
                    ((api.android.animation.ValueAnimator) o3).setInterpolator(o2);
                    ((api.android.animation.ValueAnimator) o3).setDuration(l6);
                    l4 = 750L;
                    ((api.android.animation.ValueAnimator) o3).setStartDelay(l4);
                    arg1 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) arg1).$init();
                    o0 = new api.android.animation.Animator[i0];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    i1 = 1;
                    ((Object[]) o0)[i1] = o3;
                    ((api.android.animation.AnimatorSet) arg1).playSequentially(o0);
                    return arg1;
            }
        }
    }

    /** getEndAnchoredViews(Landroid/view/View;)Ljava/util/List; */
    public static Object getEndAnchoredViews(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i2 = 0;
                    o2 = null;
                case 2:
                    i3 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i2 >= i3) { block = 9; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i4 = (o3 instanceof api.androidx.appcompat.widget.ActionMenuView ? 1 : 0);
                    if (i4 != 0) { block = 7; continue; }
                case 5:
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i4 = (o3 instanceof api.androidx.appcompat.widget.ActionMenuView ? 1 : 0);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) o1).add(o3);
                case 8:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** getExpandAnimator(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Landroid/animation/Animator; */
    public static Object getExpandAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        long l0 = 0L;
        arg2 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getExpandCollapseAnimationHelper(arg1, arg2, arg3);
        l0 = 300L;
        arg2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg2).setDuration(l0);
        arg3 = api.com.google.android.material.search.SearchBarAnimationHelper$4.$allocate();
        ((api.com.google.android.material.search.SearchBarAnimationHelper$4) arg3).$init(self, arg1);
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg2).addListener(arg3);
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).getExpandAnimator();
        return arg1;
    }

    /** getExpandCollapseAnimationHelper(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object getExpandCollapseAnimationHelper(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ExpandCollapseAnimationHelper.$allocate();
                    ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) o0).$init(arg1, arg2);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getExpandedViewBackgroundUpdateListener(arg1, arg2);
                    arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) o0).setAdditionalUpdateListener(arg1);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.android.view.View) arg3).getTop();
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).setCollapsedViewOffsetY(iA3);
                    arg2 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getEndAnchoredViews(arg2);
                    arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).addEndAnchoredViews(arg2);
                    return arg1;
            }
        }
    }

    /** getExpandedViewBackgroundUpdateListener(Lcom/google/android/material/search/SearchBar;Landroid/view/View;)Landroid/animation/ValueAnimator$AnimatorUpdateListener; */
    public static Object getExpandedViewBackgroundUpdateListener(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg2).getContext();
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.createWithElevationOverlay(o0);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.search.SearchBar) arg1).getCornerSize());
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setCornerSize(Float.intBitsToFloat(i1));
        iA1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg1));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(iA1));
        arg1 = api.com.google.android.material.search.g.$allocate();
        ((api.com.google.android.material.search.g) arg1).$init(o0, arg2);
        return arg1;
    }

    /** getFadeChildren(Lcom/google/android/material/search/SearchBar;)Ljava/util/List; */
    public static Object getFadeChildren(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ViewUtils.getChildren(arg1);
                    o1 = ((api.com.google.android.material.search.SearchBar) arg1).getCenterView();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.search.SearchBar) arg1).getCenterView();
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** getFadeInChildrenAnimator(Lcom/google/android/material/search/SearchBar;)Landroid/animation/Animator; */
    public static Object getFadeInChildrenAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getFadeChildren(arg1);
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        arg1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener(arg1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        l1 = 100L;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        arg1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(arg1);
        return o0;
    }

    /** getFadeOutChildrenAnimator(Lcom/google/android/material/search/SearchBar;Landroid/view/View;)Landroid/animation/Animator; */
    public static Object getFadeOutChildrenAnimator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getFadeChildren(arg1);
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o0)[1] = Float.intBitsToFloat(0);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        arg1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener(arg1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        arg1 = api.com.google.android.material.search.c.$allocate();
        ((api.com.google.android.material.search.c) arg1).$init(arg2);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        lA1 = 75L;
        ((api.android.animation.ValueAnimator) o0).setDuration(lA1);
        arg1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(arg1);
        return o0;
    }

    /** getSecondaryActionMenuItemAnimator(Landroid/view/View;)Landroid/animation/Animator; */
    public static Object getSecondaryActionMenuItemAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        arg1 = new api.android.view.View[] {(api.android.view.View) arg1};
        arg1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(arg1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        arg1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(arg1);
        l1 = 250L;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        return o0;
    }

    /** getSecondaryViewAnimator(Landroid/widget/TextView;Landroid/view/View;)Landroid/animation/Animator; */
    public static Object getSecondaryViewAnimator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    l1 = 250L;
                    ((api.android.animation.AnimatorSet) o0).setStartDelay(l1);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getTextViewAnimator(arg1);
                    ((api.android.animation.AnimatorSet) o0).play(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getSecondaryActionMenuItemAnimator(arg2);
                    ((api.android.animation.AnimatorSet) o0).play(arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** getTextViewAnimator(Landroid/widget/TextView;)Landroid/animation/Animator; */
    public static Object getTextViewAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        i1 = 1;
        o1 = new api.android.view.View[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = arg1;
        arg1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(o1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        arg1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(arg1);
        l1 = 250L;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        return o0;
    }

    /** lambda$getExpandedViewBackgroundUpdateListener$1(Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/view/View;Landroid/animation/ValueAnimator;)V */
    public static void lambda$getExpandedViewBackgroundUpdateListener$1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        iA2 = Float.floatToRawIntBits(((api.android.animation.ValueAnimator) arg3).getAnimatedFraction());
        i0 = 0x3f800000;
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA2));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setInterpolation(Float.intBitsToFloat(iA2));
        api.androidx.core.view.ViewCompat.setBackground(arg2, arg1);
        ((api.android.view.View) arg2).setAlpha(Float.intBitsToFloat(i0));
        return;
    }

    /** lambda$getFadeOutChildrenAnimator$2(Landroid/view/View;Landroid/animation/ValueAnimator;)V */
    public static void lambda$getFadeOutChildrenAnimator$2(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg2 = null;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(iA1));
        return;
    }

    /** lambda$startExpandAnimation$0(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)V */
    public static void lambda$startExpandAnimation$0(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    o1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getFadeOutChildrenAnimator(arg1, arg2);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getExpandAnimator(arg1, arg2, arg3);
                    arg1 = new api.android.animation.Animator[] {(api.android.animation.Animator) o1, (api.android.animation.Animator) arg1};
                    ((api.android.animation.AnimatorSet) o0).playSequentially(arg1);
                    arg1 = api.com.google.android.material.search.SearchBarAnimationHelper$3.$allocate();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper$3) arg1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(arg1);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expandAnimationListeners;
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.android.animation.AnimatorListenerAdapter.class);
                    ((api.android.animation.Animator) o0).addListener(arg2);
                    block = 1; continue;
                case 3:
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    lA1 = 0L;
                    ((api.android.animation.AnimatorSet) o0).setDuration(lA1);
                case 5:
                    ((api.android.animation.AnimatorSet) o0).start();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).runningExpandOrCollapseAnimator = o0;
                    return;
            }
        }
    }

    /** addCollapseAnimationListener(Landroid/animation/AnimatorListenerAdapter;)V */
    public static void addCollapseAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapseAnimationListeners;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** addExpandAnimationListener(Landroid/animation/AnimatorListenerAdapter;)V */
    public static void addExpandAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expandAnimationListeners;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** addOnLoadAnimationCallback(Lcom/google/android/material/search/SearchBar$OnLoadAnimationCallback;)V */
    public static void addOnLoadAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationCallbacks;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** isCollapsing()Z */
    public static int isCollapsing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapsing;
        return i0;
    }

    /** isExpanding()Z */
    public static int isExpanding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expanding;
        return i0;
    }

    /** isOnLoadAnimationFadeInEnabled()Z */
    public static int isOnLoadAnimationFadeInEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationFadeInEnabled;
        return i0;
    }

    /** removeCollapseAnimationListener(Landroid/animation/AnimatorListenerAdapter;)Z */
    public static int removeCollapseAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapseAnimationListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** removeExpandAnimationListener(Landroid/animation/AnimatorListenerAdapter;)Z */
    public static int removeExpandAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expandAnimationListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** removeOnLoadAnimationCallback(Lcom/google/android/material/search/SearchBar$OnLoadAnimationCallback;)Z */
    public static int removeOnLoadAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationCallbacks;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** setOnLoadAnimationFadeInEnabled(Z)V */
    public static void setOnLoadAnimationFadeInEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper) self).onLoadAnimationFadeInEnabled = arg1;
        return;
    }

    /** startCollapseAnimation(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)V */
    public static void startCollapseAnimation(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).isExpanding();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).runningExpandOrCollapseAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.animation.Animator) o0).cancel();
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapsing = i0;
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    arg2 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getCollapseAnimator(arg1, arg2, arg3);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getFadeInChildrenAnimator(arg1);
                    arg1 = new api.android.animation.Animator[] {(api.android.animation.Animator) arg2, (api.android.animation.Animator) arg1};
                    ((api.android.animation.AnimatorSet) o0).playSequentially(arg1);
                    arg1 = api.com.google.android.material.search.SearchBarAnimationHelper$5.$allocate();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper$5) arg1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(arg1);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).collapseAnimationListeners;
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.android.animation.AnimatorListenerAdapter.class);
                    ((api.android.animation.Animator) o0).addListener(arg2);
                    block = 4; continue;
                case 6:
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    lA1 = 0L;
                    ((api.android.animation.AnimatorSet) o0).setDuration(lA1);
                case 8:
                    ((api.android.animation.AnimatorSet) o0).start();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).runningExpandOrCollapseAnimator = o0;
                    return;
            }
        }
    }

    /** startExpandAnimation(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)V */
    public static void startExpandAnimation(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).isCollapsing();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).runningExpandOrCollapseAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.animation.Animator) o0).cancel();
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).expanding = i0;
                    i0 = 4;
                    ((api.android.view.View) arg2).setVisibility(i0);
                    o0 = api.com.google.android.material.search.f.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.com.google.android.material.search.f) o1).$init(o2, o3, o4, o5, i6);
                    ((api.android.view.View) arg2).post(o0);
                    return;
            }
        }
    }

    /** startOnLoadAnimation(Lcom/google/android/material/search/SearchBar;)V */
    public static void startOnLoadAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.search.d.$allocate();
                    ((api.com.google.android.material.search.d) o0).$init();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).dispatchOnLoadAnimation(o0);
                    o0 = ((api.com.google.android.material.search.SearchBar) arg1).getTextView();
                    o1 = ((api.com.google.android.material.search.SearchBar) arg1).getCenterView();
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getSecondaryActionMenuItemView(arg1);
                    o2 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getSecondaryViewAnimator(o0, arg1);
                    o3 = api.com.google.android.material.search.SearchBarAnimationHelper$1.$allocate();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper$1) o3).$init(self);
                    ((api.android.animation.Animator) o2).addListener(o3);
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).secondaryViewAnimator = o2;
                    i3 = 0;
                    o3 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i3));
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i3));
                case 2:
                    iA1 = (o1 instanceof api.com.google.android.material.animation.AnimatableView ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.animation.AnimatableView.class);
                    arg1 = api.com.google.android.material.search.e.$allocate();
                    ((api.com.google.android.material.search.e) arg1).$init(o2);
                    ((api.com.google.android.material.animation.AnimatableView) o1).startAnimation(arg1);
                    block = 7; continue;
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i3));
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) o1).setVisibility(iA1);
                    arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).getDefaultCenterViewAnimator(o1);
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) self).defaultCenterViewAnimator = arg1;
                    o0 = api.com.google.android.material.search.SearchBarAnimationHelper$2.$allocate();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper$2) o0).$init(self, o1, o2);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    ((api.android.animation.Animator) arg1).start();
                    block = 7; continue;
                case 6:
                    ((api.android.animation.Animator) o2).start();
                case 7:
                    return;
            }
        }
    }

    /** stopOnLoadAnimation(Lcom/google/android/material/search/SearchBar;)V */
    public static void stopOnLoadAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).secondaryViewAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).end();
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) self).defaultCenterViewAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.Animator) o0).end();
                case 4:
                    arg1 = ((api.com.google.android.material.search.SearchBar) arg1).getCenterView();
                    i0 = (arg1 instanceof api.com.google.android.material.animation.AnimatableView ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.animation.AnimatableView.class);
                    ((api.com.google.android.material.animation.AnimatableView) o0).stopAnimation();
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                case 8:
                    return;
            }
        }
    }
}
