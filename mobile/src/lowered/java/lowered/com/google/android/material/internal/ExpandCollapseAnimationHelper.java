package lowered.com.google.android.material.internal;

/** ExpandCollapseAnimationHelper.java (com.google.android.material.internal.ExpandCollapseAnimationHelper) */
public final class ExpandCollapseAnimationHelper {
    /** Landroid/animation/ValueAnimator$AnimatorUpdateListener; */
    public Object additionalUpdateListener;
    /** Landroid/view/View; */
    public Object collapsedView;
    public int collapsedViewOffsetY;
    public long duration;
    /** Ljava/util/List; */
    public Object endAnchoredViews;
    /** Landroid/view/View; */
    public Object expandedView;
    public int expandedViewOffsetY;
    /** Ljava/util/List; */
    public Object listeners;

    /** <init>(Landroid/view/View;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedView = arg1;
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).listeners = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).endAnchoredViews = arg1;
        return;
    }

    /** a(Lcom/google/android/material/internal/ExpandCollapseAnimationHelper;Landroid/graphics/Rect;Landroid/animation/ValueAnimator;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).lambda$getExpandCollapseAnimator$0(arg2, arg3);
        return;
    }

    /** access$000(Lcom/google/android/material/internal/ExpandCollapseAnimationHelper;)Landroid/view/View; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) arg1).expandedView;
        return arg1;
    }

    /** addListeners(Landroid/animation/Animator;Ljava/util/List;)V */
    public static void addListeners(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.animation.AnimatorListenerAdapter.class);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getAnimatorSet(Z)Landroid/animation/AnimatorSet; */
    public static Object getAnimatorSet(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) o0).$init();
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).getExpandCollapseAnimator(arg1);
        o2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).getExpandedViewChildrenAlphaAnimator(arg1);
        oA1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).getEndAnchoredViewsTranslateAnimator(arg1);
        oA1 = new api.android.animation.Animator[] {(api.android.animation.Animator) o1, (api.android.animation.Animator) o2, (api.android.animation.Animator) oA1};
        ((api.android.animation.AnimatorSet) o0).playTogether(oA1);
        return o0;
    }

    /** getEndAnchoredViewsTranslateAnimator(Z)Landroid/animation/Animator; */
    public static Object getEndAnchoredViewsTranslateAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView;
        i0 = ((api.android.view.View) o0).getLeft();
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedView;
        i1 = ((api.android.view.View) o1).getLeft();
        i0 = i0 - i1;
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedView;
        i1 = ((api.android.view.View) o1).getRight();
        o2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView;
        i2 = ((api.android.view.View) o2).getRight();
        i1 = i1 - i2;
        i0 = i0 + i1;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        i2 = 1;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        o0 = api.android.animation.ValueAnimator.ofFloat(o1);
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).endAnchoredViews;
        o1 = api.com.google.android.material.internal.MultiViewUpdateListener.translationXListener(o1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
        l1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).duration;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
        ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
        return o0;
    }

    /** getExpandCollapseAnimator(Z)Landroid/animation/Animator; */
    public static Object getExpandCollapseAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedView;
                    i1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedViewOffsetY;
                    o0 = api.com.google.android.material.internal.ViewUtils.calculateRectFromBounds(o0, i1);
                    o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView;
                    i2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedViewOffsetY;
                    o1 = api.com.google.android.material.internal.ViewUtils.calculateRectFromBounds(o1, i2);
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init(o0);
                    o3 = api.com.google.android.material.internal.RectEvaluator.$allocate();
                    ((api.com.google.android.material.internal.RectEvaluator) o3).$init(o2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o0 = api.android.animation.ValueAnimator.ofObject(o3, o0);
                    o1 = api.com.google.android.material.internal.a.$allocate();
                    ((api.com.google.android.material.internal.a) o1).$init(self, o2);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).additionalUpdateListener;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                case 2:
                    l1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).duration;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    return o0;
            }
        }
    }

    /** getExpandedViewChildrenAlphaAnimator(Z)Landroid/animation/Animator; */
    public static Object getExpandedViewChildrenAlphaAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l2 = 0L;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView;
        o0 = api.com.google.android.material.internal.ViewUtils.getChildren(o0);
        i1 = 2;
        o1 = new float[i1];
        ((float[]) o1)[0] = Float.intBitsToFloat(0);
        ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
        o1 = api.android.animation.ValueAnimator.ofFloat(o1);
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener(o0);
        ((api.android.animation.ValueAnimator) o1).addUpdateListener(o0);
        l2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).duration;
        ((api.android.animation.ValueAnimator) o1).setDuration(l2);
        o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o0);
        ((api.android.animation.ValueAnimator) o1).setInterpolator(oA1);
        return o1;
    }

    /** lambda$getExpandCollapseAnimator$0(Landroid/graphics/Rect;Landroid/animation/ValueAnimator;)V */
    public static void lambda$getExpandCollapseAnimator$0(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedView;
        api.com.google.android.material.internal.ViewUtils.setBoundsFromRect(arg2, arg1);
        return;
    }

    /** addEndAnchoredViews(Ljava/util/Collection;)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object addEndAnchoredViews(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).endAnchoredViews;
        ((api.java.util.List) o0).addAll(arg1);
        return self;
    }

    /** addEndAnchoredViews([Landroid/view/View;)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object addEndAnchoredViews$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).endAnchoredViews;
        api.java.util.Collections.addAll(o0, arg1);
        return self;
    }

    /** addListener(Landroid/animation/AnimatorListenerAdapter;)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).listeners;
        ((api.java.util.List) o0).add(arg1);
        return self;
    }

    /** getCollapseAnimator()Landroid/animation/Animator; */
    public static Object getCollapseAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).getAnimatorSet(i0);
        o1 = api.com.google.android.material.internal.ExpandCollapseAnimationHelper$2.$allocate();
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$2) o1).$init(self);
        ((api.android.animation.Animator) o0).addListener(o1);
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).listeners;
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).addListeners(o0, o1);
        return o0;
    }

    /** getExpandAnimator()Landroid/animation/Animator; */
    public static Object getExpandAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).getAnimatorSet(i0);
        o1 = api.com.google.android.material.internal.ExpandCollapseAnimationHelper$1.$allocate();
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$1) o1).$init(self);
        ((api.android.animation.Animator) o0).addListener(o1);
        o1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).listeners;
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).addListeners(o0, o1);
        return o0;
    }

    /** setAdditionalUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object setAdditionalUpdateListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).additionalUpdateListener = arg1;
        return self;
    }

    /** setCollapsedViewOffsetY(I)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object setCollapsedViewOffsetY(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).collapsedViewOffsetY = arg1;
        return self;
    }

    /** setDuration(J)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object setDuration(Object self, long arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).duration = arg1;
        return self;
    }

    /** setExpandedViewOffsetY(I)Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public static Object setExpandedViewOffsetY(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper) self).expandedViewOffsetY = arg1;
        return self;
    }
}
