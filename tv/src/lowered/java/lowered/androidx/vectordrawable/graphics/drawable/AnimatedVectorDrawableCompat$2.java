package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2 */
public final class AnimatedVectorDrawableCompat$2 {
    /** Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat; */
    public Object this$0;

    /** <init>(Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.util.ArrayList.$allocate();
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) self).this$0;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).mAnimationCallbacks;
                    ((api.java.util.ArrayList) arg1).$init(o0);
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.class);
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) self).this$0;
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o2).onAnimationEnd(o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.util.ArrayList.$allocate();
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) self).this$0;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).mAnimationCallbacks;
                    ((api.java.util.ArrayList) arg1).$init(o0);
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.class);
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) self).this$0;
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o2).onAnimationStart(o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
