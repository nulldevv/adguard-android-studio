package lowered.com.google.android.material.floatingactionbutton;

/** BaseMotionStrategy.java (com.google.android.material.floatingactionbutton.BaseMotionStrategy) */
public final class BaseMotionStrategy {
    /** Landroid/content/Context; */
    public Object context;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object defaultMotionSpec;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public Object fab;
    /** Ljava/util/ArrayList; */
    public Object listeners;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object motionSpec;
    /** Lcom/google/android/material/floatingactionbutton/AnimatorTracker; */
    public Object tracker;

    /** <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/AnimatorTracker;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).listeners = o0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab = arg1;
        arg1 = ((api.android.view.View) arg1).getContext();
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).context = arg1;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).tracker = arg2;
        return;
    }

    /** access$000(Lcom/google/android/material/floatingactionbutton/BaseMotionStrategy;)Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) arg1).fab;
        return arg1;
    }

    /** addAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).listeners;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** createAnimator()Landroid/animation/AnimatorSet; */
    public static Object createAnimator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).getCurrentMotionSpec();
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).createAnimator(o0);
        return o0;
    }

    /** createAnimator(Lcom/google/android/material/animation/MotionSpec;)Landroid/animation/AnimatorSet; */
    public static Object createAnimator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = "opacity";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.android.view.View.ALPHA;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 2:
                    o1 = "scale";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.android.view.View.SCALE_Y;
                    o2 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o2);
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.android.view.View.SCALE_X;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 4:
                    o1 = "width";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.WIDTH;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 6:
                    o1 = "height";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.HEIGHT;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 8:
                    o1 = "paddingStart";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_START;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 10:
                    o1 = "paddingEnd";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.PADDING_END;
                    o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(o1);
                case 12:
                    o1 = "labelOpacity";
                    i2 = ((api.com.google.android.material.animation.MotionSpec) arg1).hasPropertyValues(o1);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).fab;
                    o3 = api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1.$allocate();
                    o4 = api.java.lang.Float.class;
                    o5 = "LABEL_OPACITY_PROPERTY";
                    ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) o3).$init(self, o4, o5);
                    arg1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getAnimator(o1, o2, o3);
                    ((api.java.util.List) o0).add(arg1);
                case 14:
                    arg1 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) arg1).$init();
                    api.com.google.android.material.animation.AnimatorSetCompat.playTogether(arg1, o0);
                    return arg1;
            }
        }
    }

    /** getCurrentMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getCurrentMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).motionSpec;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).defaultMotionSpec;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).context;
                    i1 = ((api.com.google.android.material.floatingactionbutton.MotionStrategy) self).getDefaultMotionSpecResource();
                    o0 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, i1);
                    ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).defaultMotionSpec = o0;
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).defaultMotionSpec;
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.animation.MotionSpec.class);
                    return o0;
            }
        }
    }

    /** getListeners()Ljava/util/List; */
    public static Object getListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).listeners;
        return o0;
    }

    /** getMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).motionSpec;
        return o0;
    }

    /** onAnimationCancel()V */
    public static void onAnimationCancel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).tracker;
        ((api.com.google.android.material.floatingactionbutton.AnimatorTracker) o0).clear();
        return;
    }

    /** onAnimationEnd()V */
    public static void onAnimationEnd(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).tracker;
        ((api.com.google.android.material.floatingactionbutton.AnimatorTracker) o0).clear();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).tracker;
        ((api.com.google.android.material.floatingactionbutton.AnimatorTracker) o0).onNextAnimationStart(arg1);
        return;
    }

    /** removeAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).listeners;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** setMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setMotionSpec(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).motionSpec = arg1;
        return;
    }
}
