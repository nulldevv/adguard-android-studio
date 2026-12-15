package lowered.androidx.transition;

/** TransitionSet.java (androidx.transition.TransitionSet) */
public final class TransitionSet {
    public static final int FLAG_CHANGE_EPICENTER = 8;
    public static final int FLAG_CHANGE_INTERPOLATOR = 1;
    public static final int FLAG_CHANGE_PATH_MOTION = 4;
    public static final int FLAG_CHANGE_PROPAGATION = 2;
    public static final int ORDERING_SEQUENTIAL = 1;
    public static int ORDERING_TOGETHER;
    public int mChangeFlags;
    public int mCurrentListeners;
    public boolean mPlayTogether;
    public boolean mStarted;
    /** Ljava/util/ArrayList; */
    public Object mTransitions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.transition.Transition) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.transition.TransitionSet) self).mTransitions = o0;
        i0 = 1;
        ((api.androidx.transition.TransitionSet) self).mPlayTogether = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.TransitionSet) self).mStarted = i0;
        ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        ((api.androidx.transition.Transition) self).$init(arg1, arg2);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.transition.TransitionSet) self).mTransitions = o0;
        i0 = 1;
        ((api.androidx.transition.TransitionSet) self).mPlayTogether = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.TransitionSet) self).mStarted = i0;
        ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
        o1 = api.androidx.transition.Styleable.TRANSITION_SET;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.res.XmlResourceParser.class);
        o1 = "transitionOrdering";
        iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o1, i0, i0);
        ((api.androidx.transition.TransitionSet) self).setOrdering(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** addTransitionInternal(Landroidx/transition/Transition;)V */
    public static void addTransitionInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
        ((api.java.util.ArrayList) o0).add(arg1);
        ((api.androidx.transition.Transition) arg1).mParent = self;
        return;
    }

    /** setupStartEndListeners()V */
    public static void setupStartEndListeners(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.TransitionSet$TransitionSetListener.$allocate();
                    ((api.androidx.transition.TransitionSet$TransitionSetListener) o0).$init(self);
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).addListener(o0);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    ((api.androidx.transition.TransitionSet) self).mCurrentListeners = i0;
                    return;
            }
        }
    }

    /** addListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition; */
    public static Object addListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).addListener(arg1);
        return arg1;
    }

    /** addListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/TransitionSet; */
    public static Object addListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.Transition) self).$parent$addListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
        return arg1;
    }

    /** addTarget(I)Landroidx/transition/Transition; */
    public static Object addTarget(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.transition.TransitionSet) self).addTarget(arg1);
        return oA1;
    }

    /** addTarget(Landroid/view/View;)Landroidx/transition/Transition; */
    public static Object addTarget$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).addTarget(arg1);
        return arg1;
    }

    /** addTarget(Ljava/lang/Class;)Landroidx/transition/Transition; */
    public static Object addTarget$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).addTarget$2(arg1);
        return arg1;
    }

    /** addTarget(Ljava/lang/String;)Landroidx/transition/Transition; */
    public static Object addTarget$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).addTarget$3(arg1);
        return arg1;
    }

    /** addTarget(I)Landroidx/transition/TransitionSet; */
    public static Object addTarget$5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).addTarget(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.androidx.transition.Transition) self).$parent$addTarget(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.transition.TransitionSet.class);
                    return oA1;
            }
        }
    }

    /** addTarget(Landroid/view/View;)Landroidx/transition/TransitionSet; */
    public static Object addTarget$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).addTarget(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$addTarget(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** addTarget(Ljava/lang/Class;)Landroidx/transition/TransitionSet; */
    public static Object addTarget$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).addTarget$3(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$addTarget$2(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** addTarget(Ljava/lang/String;)Landroidx/transition/TransitionSet; */
    public static Object addTarget$8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).addTarget$2(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$addTarget$3(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** addTransition(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet; */
    public static Object addTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.TransitionSet) self).addTransitionInternal(arg1);
                    l0 = ((api.androidx.transition.Transition) self).mDuration;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Transition) arg1).setDuration(l0);
                case 2:
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.transition.Transition) self).getInterpolator();
                    ((api.androidx.transition.Transition) arg1).setInterpolator(o0);
                case 4:
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.transition.Transition) self).getPropagation();
                    ((api.androidx.transition.Transition) arg1).setPropagation(o0);
                case 6:
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.transition.Transition) self).getPathMotion();
                    ((api.androidx.transition.Transition) arg1).setPathMotion(o0);
                case 8:
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.transition.Transition) self).getEpicenterCallback();
                    ((api.androidx.transition.Transition) arg1).setEpicenterCallback(o0);
                case 10:
                    return self;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$cancel();
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).cancel();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i0 = ((api.androidx.transition.Transition) self).isValidTarget(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    o2 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i2 = ((api.androidx.transition.Transition) o1).isValidTarget(o2);
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    ((api.androidx.transition.Transition) o1).captureEndValues(arg1);
                    o2 = ((api.androidx.transition.TransitionValues) arg1).mTargetedTransitions;
                    ((api.java.util.ArrayList) o2).add(o1);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** capturePropagationValues(Landroidx/transition/TransitionValues;)V */
    public static void capturePropagationValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$capturePropagationValues(arg1);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).capturePropagationValues(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i0 = ((api.androidx.transition.Transition) self).isValidTarget(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    o2 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i2 = ((api.androidx.transition.Transition) o1).isValidTarget(o2);
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    ((api.androidx.transition.Transition) o1).captureStartValues(arg1);
                    o2 = ((api.androidx.transition.TransitionValues) arg1).mTargetedTransitions;
                    ((api.java.util.ArrayList) o2).add(o1);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** clone()Landroidx/transition/Transition; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).$parent$$clone();
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.TransitionSet.class);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.transition.TransitionSet) o0).mTransitions = o1;
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.transition.Transition.class);
                    o3 = ((api.androidx.transition.Transition) o3).$clone();
                    ((api.androidx.transition.TransitionSet) o0).addTransitionInternal(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionSet) self).$clone();
        return o0;
    }

    /** createAnimators(Landroid/view/ViewGroup;Landroidx/transition/TransitionValuesMaps;Landroidx/transition/TransitionValuesMaps;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void createAnimators(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = ((api.androidx.transition.Transition) self).getStartDelay();
                    o3 = ((api.androidx.transition.TransitionSet) o0).mTransitions;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i3) { block = 9; continue; }
                case 2:
                    o5 = ((api.androidx.transition.TransitionSet) o0).mTransitions;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.androidx.transition.Transition.class);
                    l7 = 0L;
                    i5 = Long.compare(l1, l7);
                    if (i5 <= 0) { block = 8; continue; }
                case 3:
                    i5 = ((api.androidx.transition.TransitionSet) o0).mPlayTogether;
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    if (i4 != 0) { block = 8; continue; }
                case 5:
                    l9 = ((api.androidx.transition.Transition) o6).getStartDelay();
                    i5 = Long.compare(l9, l7);
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    l9 = l9 + l1;
                    ((api.androidx.transition.Transition) o6).setStartDelay(l9);
                    block = 8; continue;
                case 7:
                    ((api.androidx.transition.Transition) o6).setStartDelay(l1);
                case 8:
                    o7 = arg1;
                    o8 = arg2;
                    o9 = arg3;
                    o10 = arg4;
                    o11 = arg5;
                    ((api.androidx.transition.Transition) o6).createAnimators(o7, o8, o9, o10, o11);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** excludeTarget(IZ)Landroidx/transition/Transition; */
    public static Object excludeTarget(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).excludeTarget(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.androidx.transition.Transition) self).$parent$excludeTarget(arg1, arg2);
                    return oA1;
            }
        }
    }

    /** excludeTarget(Landroid/view/View;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).excludeTarget$3(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$excludeTarget(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** excludeTarget(Ljava/lang/Class;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).excludeTarget$2(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$excludeTarget$2(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** excludeTarget(Ljava/lang/String;Z)Landroidx/transition/Transition; */
    public static Object excludeTarget$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).excludeTarget(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$excludeTarget$3(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** forceToEnd(Landroid/view/ViewGroup;)V */
    public static void forceToEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$forceToEnd(arg1);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).forceToEnd(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrdering()I */
    public static int getOrdering(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.transition.TransitionSet) self).mPlayTogether;
        i0 = i0 ^ 1;
        return i0;
    }

    /** getTransitionAt(I)Landroidx/transition/Transition; */
    public static Object getTransitionAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.transition.Transition.class);
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getTransitionCount()I */
    public static int getTransitionCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** pause(Landroid/view/View;)V */
    public static void pause(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$pause(arg1);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).pause(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/Transition; */
    public static Object removeListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).removeListener(arg1);
        return arg1;
    }

    /** removeListener(Landroidx/transition/Transition$TransitionListener;)Landroidx/transition/TransitionSet; */
    public static Object removeListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.Transition) self).$parent$removeListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
        return arg1;
    }

    /** removeTarget(I)Landroidx/transition/Transition; */
    public static Object removeTarget(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.transition.TransitionSet) self).removeTarget(arg1);
        return oA1;
    }

    /** removeTarget(Landroid/view/View;)Landroidx/transition/Transition; */
    public static Object removeTarget$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).removeTarget(arg1);
        return arg1;
    }

    /** removeTarget(Ljava/lang/Class;)Landroidx/transition/Transition; */
    public static Object removeTarget$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).removeTarget$2(arg1);
        return arg1;
    }

    /** removeTarget(Ljava/lang/String;)Landroidx/transition/Transition; */
    public static Object removeTarget$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).removeTarget$3(arg1);
        return arg1;
    }

    /** removeTarget(I)Landroidx/transition/TransitionSet; */
    public static Object removeTarget$5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).removeTarget(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.androidx.transition.Transition) self).$parent$removeTarget(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.transition.TransitionSet.class);
                    return oA1;
            }
        }
    }

    /** removeTarget(Landroid/view/View;)Landroidx/transition/TransitionSet; */
    public static Object removeTarget$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).removeTarget(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$removeTarget(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** removeTarget(Ljava/lang/Class;)Landroidx/transition/TransitionSet; */
    public static Object removeTarget$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).removeTarget$2(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$removeTarget$2(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** removeTarget(Ljava/lang/String;)Landroidx/transition/TransitionSet; */
    public static Object removeTarget$8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).removeTarget$3(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$removeTarget$3(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** removeTransition(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet; */
    public static Object removeTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
        ((api.java.util.ArrayList) o0).remove(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.Transition) arg1).mParent = o0;
        return self;
    }

    /** resume(Landroid/view/View;)V */
    public static void resume(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$resume(arg1);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).resume(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** runAnimators()V */
    public static void runAnimators(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Transition) self).start();
                    ((api.androidx.transition.Transition) self).end();
                    return;
                case 2:
                    ((api.androidx.transition.TransitionSet) self).setupStartEndListeners();
                    i0 = ((api.androidx.transition.TransitionSet) self).mPlayTogether;
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i2 = i0 + -1;
                    o1 = ((api.java.util.ArrayList) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    o3 = api.androidx.transition.TransitionSet$1.$allocate();
                    ((api.androidx.transition.TransitionSet$1) o3).$init(self, o2);
                    ((api.androidx.transition.Transition) o1).addListener(o3);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.Transition.class);
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    ((api.androidx.transition.Transition) o0).runAnimators();
                    block = 11; continue;
                case 8:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).runAnimators();
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** setCanRemoveViews(Z)V */
    public static void setCanRemoveViews(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$setCanRemoveViews(arg1);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).setCanRemoveViews(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setDuration(J)Landroidx/transition/Transition; */
    public static Object setDuration(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.transition.TransitionSet) self).setDuration(arg1);
        return oA1;
    }

    /** setDuration(J)Landroidx/transition/TransitionSet; */
    public static Object setDuration$2(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$setDuration(arg1);
                    l0 = ((api.androidx.transition.Transition) self).mDuration;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).setDuration(arg1);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return self;
            }
        }
    }

    /** setEpicenterCallback(Landroidx/transition/Transition$EpicenterCallback;)V */
    public static void setEpicenterCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$setEpicenterCallback(arg1);
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 | 8;
                    ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).setEpicenterCallback(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setInterpolator(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition; */
    public static Object setInterpolator(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.TransitionSet) self).setInterpolator(arg1);
        return arg1;
    }

    /** setInterpolator(Landroid/animation/TimeInterpolator;)Landroidx/transition/TransitionSet; */
    public static Object setInterpolator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 | 1;
                    ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).setInterpolator(arg1);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.transition.Transition) self).$parent$setInterpolator(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionSet.class);
                    return arg1;
            }
        }
    }

    /** setOrdering(I)Landroidx/transition/TransitionSet; */
    public static Object setOrdering(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.transition.TransitionSet) self).mPlayTogether = arg1;
                    block = 5; continue;
                case 3:
                    o0 = api.android.util.AndroidRuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid parameter for TransitionSet ordering: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.util.AndroidRuntimeException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    ((api.androidx.transition.TransitionSet) self).mPlayTogether = i0;
                case 5:
                    return self;
            }
        }
    }

    /** setPathMotion(Landroidx/transition/PathMotion;)V */
    public static void setPathMotion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$setPathMotion(arg1);
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 | 4;
                    ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).setPathMotion(arg1);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setPropagation(Landroidx/transition/TransitionPropagation;)V */
    public static void setPropagation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$parent$setPropagation(arg1);
                    i0 = ((api.androidx.transition.TransitionSet) self).mChangeFlags;
                    i0 = i0 | 2;
                    ((api.androidx.transition.TransitionSet) self).mChangeFlags = i0;
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).setPropagation(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setStartDelay(J)Landroidx/transition/Transition; */
    public static Object setStartDelay(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.transition.TransitionSet) self).setStartDelay(arg1);
        return oA1;
    }

    /** setStartDelay(J)Landroidx/transition/TransitionSet; */
    public static Object setStartDelay$2(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.transition.Transition) self).$parent$setStartDelay(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.transition.TransitionSet.class);
        return oA1;
    }

    /** toString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object $toString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Transition) self).$parent$$toString(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "\n";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.transition.TransitionSet) self).mTransitions;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.Transition.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    o4 = "  ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o0 = ((api.androidx.transition.Transition) o0).$toString(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
