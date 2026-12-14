package lowered.com.google.android.material.animation;

/** com.google.android.material.animation.AnimatorSetCompat */
public final class AnimatorSetCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** playTogether(Landroid/animation/AnimatorSet;Ljava/util/List;)V */
    public static void playTogether(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.List) arg2).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.android.animation.Animator.class);
                    l6 = ((api.android.animation.Animator) o5).getStartDelay();
                    l8 = ((api.android.animation.Animator) o5).getDuration();
                    l6 = l6 + l8;
                    l1 = api.java.lang.Math.max(l1, l6);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    o0 = new int[] {i3, i3};
                    o0 = api.android.animation.ValueAnimator.ofInt(o0);
                    ((api.android.animation.Animator) o0).setDuration(l1);
                    ((api.java.util.List) arg2).add(i3, o0);
                    ((api.android.animation.AnimatorSet) arg1).playTogether$2(arg2);
                    return;
            }
        }
    }
}
