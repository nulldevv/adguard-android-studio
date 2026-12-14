package lowered.N4;

/** N4.N$c */
public final class N$c {
    public boolean a;
    /** LN4/N; */
    public Object b;

    /** <init>(LN4/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.N$c) self).b = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "animation";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = 1;
        ((api.N4.N$c) self).a = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "animation";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = ((api.N4.N$c) self).a;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.N4.N$c) self).a = i0;
                    return;
                case 2:
                    arg1 = ((api.N4.N$c) self).b;
                    arg1 = api.N4.N.d(arg1);
                    arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
                    o1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i1 = 0;
                    o1 = null;
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.N4.N$c) self).b;
                    api.N4.N.g(arg1, i0);
                    arg1 = ((api.N4.N$c) self).b;
                    api.N4.N.i(arg1, i0);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.N4.N$c) self).b;
                    i0 = 2;
                    api.N4.N.g(arg1, i0);
                    arg1 = ((api.N4.N$c) self).b;
                    api.N4.N.e(arg1);
                case 5:
                    return;
            }
        }
    }
}
