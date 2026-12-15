package lowered.N4;

/** RVFastScroller.kt (N4.N$c) */
public final class RVFastScroller$c {
    public boolean canceled;
    /** LN4/N; */
    public Object b;

    /** <init>(LN4/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.RVFastScroller$c) self).b = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object animation) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "animation";
        api.kotlin.jvm.internal.Intrinsics.g(animation, o0);
        iA1 = 1;
        ((api.N4.RVFastScroller$c) self).canceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object animation) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "animation";
                    api.kotlin.jvm.internal.Intrinsics.g(animation, o0);
                    iA1 = ((api.N4.RVFastScroller$c) self).canceled;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.N4.RVFastScroller$c) self).canceled = i0;
                    return;
                case 2:
                    animation = ((api.N4.RVFastScroller$c) self).b;
                    animation = api.N4.RVFastScroller.d(animation);
                    animation = ((api.android.animation.ValueAnimator) animation).getAnimatedValue();
                    o1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.Intrinsics.e(animation, o1);
                    animation = bridge.Runtime.cast(animation, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) animation).floatValue());
                    i1 = 0;
                    o1 = null;
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    animation = ((api.N4.RVFastScroller$c) self).b;
                    api.N4.RVFastScroller.g(animation, i0);
                    animation = ((api.N4.RVFastScroller$c) self).b;
                    api.N4.RVFastScroller.i(animation, i0);
                    block = 5; continue;
                case 4:
                    animation = ((api.N4.RVFastScroller$c) self).b;
                    i0 = 2;
                    api.N4.RVFastScroller.g(animation, i0);
                    animation = ((api.N4.RVFastScroller$c) self).b;
                    api.N4.RVFastScroller.e(animation);
                case 5:
                    return;
            }
        }
    }
}
