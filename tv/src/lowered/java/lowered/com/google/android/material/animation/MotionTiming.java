package lowered.com.google.android.material.animation;

/** MotionTiming.java (com.google.android.material.animation.MotionTiming) */
public final class MotionTiming {
    public long delay;
    public long duration;
    /** Landroid/animation/TimeInterpolator; */
    public Object interpolator;
    public int repeatCount;
    public int repeatMode;

    /** <init>(JJ)V */
    public static void initialize(Object self, long arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.animation.MotionTiming) self).interpolator = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.animation.MotionTiming) self).repeatCount = i0;
        i0 = 1;
        ((api.com.google.android.material.animation.MotionTiming) self).repeatMode = i0;
        ((api.com.google.android.material.animation.MotionTiming) self).delay = arg1;
        ((api.com.google.android.material.animation.MotionTiming) self).duration = arg2;
        return;
    }

    /** <init>(JJLandroid/animation/TimeInterpolator;)V */
    public static void initialize$2(Object self, long arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.animation.MotionTiming) self).repeatCount = i0;
        i0 = 1;
        ((api.com.google.android.material.animation.MotionTiming) self).repeatMode = i0;
        ((api.com.google.android.material.animation.MotionTiming) self).delay = arg1;
        ((api.com.google.android.material.animation.MotionTiming) self).duration = arg2;
        ((api.com.google.android.material.animation.MotionTiming) self).interpolator = arg3;
        return;
    }

    /** createFromAnimator(Landroid/animation/ValueAnimator;)Lcom/google/android/material/animation/MotionTiming; */
    public static Object createFromAnimator(Object arg1) throws Throwable {
        Object o0 = null, o5 = null, o6 = null;
        int i0 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        o6 = api.com.google.android.material.animation.MotionTiming.$allocate();
        l1 = ((api.android.animation.ValueAnimator) arg1).getStartDelay();
        l3 = ((api.android.animation.ValueAnimator) arg1).getDuration();
        o5 = api.com.google.android.material.animation.MotionTiming.getInterpolatorCompat(arg1);
        o0 = o6;
        ((api.com.google.android.material.animation.MotionTiming) o0).$init(l1, l3, o5);
        i0 = ((api.android.animation.ValueAnimator) arg1).getRepeatCount();
        ((api.com.google.android.material.animation.MotionTiming) o6).repeatCount = i0;
        iA0 = ((api.android.animation.ValueAnimator) arg1).getRepeatMode();
        ((api.com.google.android.material.animation.MotionTiming) o6).repeatMode = iA0;
        return o6;
    }

    /** getInterpolatorCompat(Landroid/animation/ValueAnimator;)Landroid/animation/TimeInterpolator; */
    public static Object getInterpolatorCompat(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.animation.ValueAnimator) arg1).getInterpolator();
                    i0 = (arg1 instanceof api.android.view.animation.AccelerateDecelerateInterpolator ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.view.animation.AccelerateInterpolator ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.android.view.animation.DecelerateInterpolator ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    return arg1;
            }
        }
    }

    /** apply(Landroid/animation/Animator;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.google.android.material.animation.MotionTiming) self).getDelay();
                    ((api.android.animation.Animator) arg1).setStartDelay(l0);
                    l0 = ((api.com.google.android.material.animation.MotionTiming) self).getDuration();
                    ((api.android.animation.Animator) arg1).setDuration(l0);
                    o0 = ((api.com.google.android.material.animation.MotionTiming) self).getInterpolator();
                    ((api.android.animation.Animator) arg1).setInterpolator(o0);
                    i0 = (arg1 instanceof api.android.animation.ValueAnimator ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.animation.ValueAnimator.class);
                    i0 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatCount();
                    ((api.android.animation.ValueAnimator) arg1).setRepeatCount(i0);
                    i0 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatMode();
                    ((api.android.animation.ValueAnimator) arg1).setRepeatMode(i0);
                case 2:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.animation.MotionTiming ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.animation.MotionTiming.class);
                    l2 = ((api.com.google.android.material.animation.MotionTiming) self).getDelay();
                    l4 = ((api.com.google.android.material.animation.MotionTiming) arg1).getDelay();
                    i0 = Long.compare(l2, l4);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    l2 = ((api.com.google.android.material.animation.MotionTiming) self).getDuration();
                    l4 = ((api.com.google.android.material.animation.MotionTiming) arg1).getDuration();
                    i0 = Long.compare(l2, l4);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatCount();
                    i2 = ((api.com.google.android.material.animation.MotionTiming) arg1).getRepeatCount();
                    if (i0 == i2) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    i0 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatMode();
                    i2 = ((api.com.google.android.material.animation.MotionTiming) arg1).getRepeatMode();
                    if (i0 == i2) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.com.google.android.material.animation.MotionTiming) self).getInterpolator();
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    arg1 = ((api.com.google.android.material.animation.MotionTiming) arg1).getInterpolator();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getDelay()J */
    public static long getDelay(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.android.material.animation.MotionTiming) self).delay;
        return l0;
    }

    /** getDuration()J */
    public static long getDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.android.material.animation.MotionTiming) self).duration;
        return l0;
    }

    /** getInterpolator()Landroid/animation/TimeInterpolator; */
    public static Object getInterpolator(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.animation.MotionTiming) self).interpolator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                case 3:
                    return o0;
            }
        }
    }

    /** getRepeatCount()I */
    public static int getRepeatCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.animation.MotionTiming) self).repeatCount;
        return i0;
    }

    /** getRepeatMode()I */
    public static int getRepeatMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.animation.MotionTiming) self).repeatMode;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        l0 = ((api.com.google.android.material.animation.MotionTiming) self).getDelay();
        l2 = ((api.com.google.android.material.animation.MotionTiming) self).getDelay();
        i4 = 32;
        l2 = l2 >>> i4;
        l0 = l0 ^ l2;
        i0 = (int) l0;
        i0 = i0 * 31;
        l1 = ((api.com.google.android.material.animation.MotionTiming) self).getDuration();
        l5 = ((api.com.google.android.material.animation.MotionTiming) self).getDuration();
        l3 = l5 >>> i4;
        l1 = l1 ^ l3;
        i1 = (int) l1;
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.google.android.material.animation.MotionTiming) self).getInterpolator();
        o1 = ((api.java.lang.Object) o1).$getClass();
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatCount();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatMode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 10;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 123;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " delay: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.com.google.android.material.animation.MotionTiming) self).getDelay();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = " duration: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.com.google.android.material.animation.MotionTiming) self).getDuration();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = " interpolator: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.google.android.material.animation.MotionTiming) self).getInterpolator();
        o1 = ((api.java.lang.Object) o1).$getClass();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " repeatCount: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatCount();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = " repeatMode: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.animation.MotionTiming) self).getRepeatMode();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "}\n";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
