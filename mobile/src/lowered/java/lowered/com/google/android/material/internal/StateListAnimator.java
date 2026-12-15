package lowered.com.google.android.material.internal;

/** StateListAnimator.java (com.google.android.material.internal.StateListAnimator) */
public final class StateListAnimator {
    /** Landroid/animation/Animator$AnimatorListener; */
    public Object animationListener;
    /** Lcom/google/android/material/internal/StateListAnimator$Tuple; */
    public Object lastMatch;
    /** Landroid/animation/ValueAnimator; */
    public Object runningAnimator;
    /** Ljava/util/ArrayList; */
    public Object tuples;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.internal.StateListAnimator) self).tuples = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.StateListAnimator) self).lastMatch = o0;
        ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator = o0;
        o0 = api.com.google.android.material.internal.StateListAnimator$1.$allocate();
        ((api.com.google.android.material.internal.StateListAnimator$1) o0).$init(self);
        ((api.com.google.android.material.internal.StateListAnimator) self).animationListener = o0;
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator = o0;
                case 2:
                    return;
            }
        }
    }

    /** start(Lcom/google/android/material/internal/StateListAnimator$Tuple;)V */
    public static void start(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.internal.StateListAnimator$Tuple) arg1).animator;
        ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator = arg1;
        ((api.android.animation.ValueAnimator) arg1).start();
        return;
    }

    /** addState([ILandroid/animation/ValueAnimator;)V */
    public static void addState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.StateListAnimator$Tuple.$allocate();
        ((api.com.google.android.material.internal.StateListAnimator$Tuple) o0).$init(arg1, arg2);
        arg1 = ((api.com.google.android.material.internal.StateListAnimator) self).animationListener;
        ((api.android.animation.Animator) arg2).addListener(arg1);
        arg1 = ((api.com.google.android.material.internal.StateListAnimator) self).tuples;
        ((api.java.util.ArrayList) arg1).add(o0);
        return;
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).end();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.internal.StateListAnimator) self).runningAnimator = o0;
                case 2:
                    return;
            }
        }
    }

    /** setState([I)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.StateListAnimator) self).tuples;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.internal.StateListAnimator) self).tuples;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.internal.StateListAnimator$Tuple.class);
                    o3 = ((api.com.google.android.material.internal.StateListAnimator$Tuple) o2).specs;
                    i3 = api.android.util.StateSet.stateSetMatches(o3, arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    arg1 = ((api.com.google.android.material.internal.StateListAnimator) self).lastMatch;
                    if (o2 != arg1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.internal.StateListAnimator) self).cancel();
                case 10:
                    ((api.com.google.android.material.internal.StateListAnimator) self).lastMatch = o2;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.internal.StateListAnimator) self).start(o2);
                case 12:
                    return;
            }
        }
    }
}
