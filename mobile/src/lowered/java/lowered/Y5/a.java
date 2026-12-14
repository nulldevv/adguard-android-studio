package lowered.Y5;

/** Y5.a */
public final class a {
    /** Ljava/util/Set; */
    public Object e;
    /** Ljava/util/Set; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.animation.ValueAnimator) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.Y5.a) self).e = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.Y5.a) self).i = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y5.a) self).i;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator$AnimatorListener) o1).onAnimationCancel(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** addListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).i;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V */
    public static void addUpdateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).e;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y5.a) self).i;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator$AnimatorListener) o1).onAnimationEnd(self, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y5.a) self).i;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator$AnimatorListener) o1).onAnimationRepeat(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Z)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y5.a) self).i;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator$AnimatorListener) o1).onAnimationStart(self, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y5.a) self).e;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.animation.ValueAnimator$AnimatorUpdateListener.class);
                    ((api.android.animation.ValueAnimator$AnimatorUpdateListener) o1).onAnimationUpdate(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getStartDelay()J */
    public static long getStartDelay(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "LottieAnimator does not support getStartDelay.";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** removeAllListeners()V */
    public static void removeAllListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).i;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** removeAllUpdateListeners()V */
    public static void removeAllUpdateListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).e;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** removeListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).i;
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }

    /** removeUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V */
    public static void removeUpdateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y5.a) self).e;
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }

    /** setDuration(J)Landroid/animation/Animator; */
    public static Object setDuration(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Y5.a) self).setDuration(arg1);
        return oA1;
    }

    /** setDuration(J)Landroid/animation/ValueAnimator; */
    public static Object setDuration$2(Object self, long arg1) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "LottieAnimator does not support setDuration.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
        throw (Throwable) oA1;
    }

    /** setInterpolator(Landroid/animation/TimeInterpolator;)V */
    public static void setInterpolator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "LottieAnimator does not support setInterpolator.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setStartDelay(J)V */
    public static void setStartDelay(Object self, long arg1) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "LottieAnimator does not support setStartDelay.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
        throw (Throwable) oA1;
    }
}
