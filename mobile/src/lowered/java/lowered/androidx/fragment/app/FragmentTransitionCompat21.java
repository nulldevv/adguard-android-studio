package lowered.androidx.fragment.app;

/** FragmentTransitionCompat21.java (androidx.fragment.app.FragmentTransitionCompat21) */
public final class FragmentTransitionCompat21 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransitionImpl) self).$init();
        return;
    }

    /** hasSimpleTarget(Landroid/transition/Transition;)Z */
    public static int hasSimpleTarget(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.transition.Transition) arg1).getTargetIds();
                    i0 = api.androidx.fragment.app.FragmentTransitionImpl.isNullOrEmpty(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.transition.Transition) arg1).getTargetNames();
                    i0 = api.androidx.fragment.app.FragmentTransitionImpl.isNullOrEmpty(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.android.transition.Transition) arg1).getTargetTypes();
                    iA0 = api.androidx.fragment.app.FragmentTransitionImpl.isNullOrEmpty(arg1);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** addTarget(Ljava/lang/Object;Landroid/view/View;)V */
    public static void addTarget(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    ((api.android.transition.Transition) arg1).addTarget(arg2);
                case 2:
                    return;
            }
        }
    }

    /** addTargets(Ljava/lang/Object;Ljava/util/ArrayList;)V */
    public static void addTargets(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.android.transition.TransitionSet ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.TransitionSet.class);
                    i0 = ((api.android.transition.TransitionSet) arg1).getTransitionCount();
                case 4:
                    if (i1 >= i0) { block = 11; continue; }
                case 5:
                    o2 = ((api.android.transition.TransitionSet) arg1).getTransitionAt(i1);
                    ((api.androidx.fragment.app.FragmentTransitionCompat21) self).addTargets(o2, arg2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i0 = api.androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget(arg1);
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    o0 = ((api.android.transition.Transition) arg1).getTargets();
                    i0 = api.androidx.fragment.app.FragmentTransitionImpl.isNullOrEmpty(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    i0 = ((api.java.util.ArrayList) arg2).size();
                case 9:
                    if (i1 >= i0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.ArrayList) arg2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.transition.Transition) arg1).addTarget(o2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** beginDelayedTransition(Landroid/view/ViewGroup;Ljava/lang/Object;)V */
    public static void beginDelayedTransition(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.android.transition.Transition.class);
        api.android.transition.TransitionManager.beginDelayedTransition(arg1, arg2);
        return;
    }

    /** canHandle(Ljava/lang/Object;)Z */
    public static int canHandle(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.android.transition.Transition ? 1 : 0);
        return iA1;
    }

    /** cloneTransition(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object cloneTransition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    arg1 = ((api.android.transition.Transition) arg1).$clone();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** mergeTransitionsInSequence(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object mergeTransitionsInSequence(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    arg2 = bridge.Runtime.cast(arg2, api.android.transition.Transition.class);
                    arg3 = bridge.Runtime.cast(arg3, api.android.transition.Transition.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    o0 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) o0).$init();
                    arg1 = ((api.android.transition.TransitionSet) o0).addTransition(arg1);
                    arg1 = ((api.android.transition.TransitionSet) arg1).addTransition(arg2);
                    iA2 = 1;
                    arg1 = ((api.android.transition.TransitionSet) arg1).setOrdering(iA2);
                    block = 8; continue;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg1 = arg2;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    if (arg3 == null) { block = 12; continue; }
                case 9:
                    arg2 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) arg2).$init();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    ((api.android.transition.TransitionSet) arg2).addTransition(arg1);
                case 11:
                    ((api.android.transition.TransitionSet) arg2).addTransition(arg3);
                    return arg2;
                case 12:
                    return arg1;
            }
        }
    }

    /** mergeTransitionsTogether(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object mergeTransitionsTogether(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) o0).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    ((api.android.transition.TransitionSet) o0).addTransition(arg1);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.android.transition.Transition.class);
                    ((api.android.transition.TransitionSet) o0).addTransition(arg2);
                case 4:
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.android.transition.Transition.class);
                    ((api.android.transition.TransitionSet) o0).addTransition(arg3);
                case 6:
                    return o0;
            }
        }
    }

    /** removeTarget(Ljava/lang/Object;Landroid/view/View;)V */
    public static void removeTarget(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    ((api.android.transition.Transition) arg1).removeTarget(arg2);
                case 2:
                    return;
            }
        }
    }

    /** replaceTargets(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void replaceTargets(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    i0 = (arg1 instanceof api.android.transition.TransitionSet ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.TransitionSet.class);
                    i0 = ((api.android.transition.TransitionSet) arg1).getTransitionCount();
                case 2:
                    if (i1 >= i0) { block = 16; continue; }
                case 3:
                    o2 = ((api.android.transition.TransitionSet) arg1).getTransitionAt(i1);
                    ((api.androidx.fragment.app.FragmentTransitionCompat21) self).replaceTargets(o2, arg2, arg3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i0 = api.androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget(arg1);
                    if (i0 != 0) { block = 16; continue; }
                case 5:
                    o0 = ((api.android.transition.Transition) arg1).getTargets();
                    if (o0 == null) { block = 16; continue; }
                case 6:
                    i2 = ((api.java.util.List) o0).size();
                    i3 = ((api.java.util.ArrayList) arg2).size();
                    if (i2 != i3) { block = 16; continue; }
                case 7:
                    i0 = ((api.java.util.List) o0).containsAll(arg2);
                    if (i0 == 0) { block = 16; continue; }
                case 8:
                    if (arg3 != null) { block = 10; continue; }
                case 9:
                    i0 = i1;
                    block = 11; continue;
                case 10:
                    i0 = ((api.java.util.ArrayList) arg3).size();
                case 11:
                    if (i1 >= i0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.ArrayList) arg3).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.transition.Transition) arg1).addTarget(o2);
                    i1 = i1 + 1;
                    block = 11; continue;
                case 13:
                    iA3 = ((api.java.util.ArrayList) arg2).size();
                    iA3 = iA3 + -1;
                case 14:
                    if (iA3 < 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.java.util.ArrayList) arg2).get(iA3);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.transition.Transition) arg1).removeTarget(o0);
                    iA3 = iA3 + -1;
                    block = 14; continue;
                case 16:
                    return;
            }
        }
    }

    /** scheduleHideFragmentView(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V */
    public static void scheduleHideFragmentView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
        o0 = api.androidx.fragment.app.FragmentTransitionCompat21$2.$allocate();
        ((api.androidx.fragment.app.FragmentTransitionCompat21$2) o0).$init(self, arg2, arg3);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return;
    }

    /** scheduleRemoveTargets(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V */
    public static void scheduleRemoveTargets(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = arg1;
        o0 = bridge.Runtime.cast(o0, api.android.transition.Transition.class);
        o9 = api.androidx.fragment.app.FragmentTransitionCompat21$3.$allocate();
        o1 = o9;
        o2 = self;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        o7 = arg6;
        o8 = arg7;
        ((api.androidx.fragment.app.FragmentTransitionCompat21$3) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        ((api.android.transition.Transition) o0).addListener(o9);
        return;
    }

    /** setEpicenter(Ljava/lang/Object;Landroid/graphics/Rect;)V */
    public static void setEpicenter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    o0 = api.androidx.fragment.app.FragmentTransitionCompat21$5.$allocate();
                    ((api.androidx.fragment.app.FragmentTransitionCompat21$5) o0).$init(self, arg2);
                    ((api.android.transition.Transition) arg1).setEpicenterCallback(o0);
                case 2:
                    return;
            }
        }
    }

    /** setEpicenter(Ljava/lang/Object;Landroid/view/View;)V */
    public static void setEpicenter$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.fragment.app.FragmentTransitionImpl) self).getBoundsOnScreen(arg2, o0);
                    arg2 = api.androidx.fragment.app.FragmentTransitionCompat21$1.$allocate();
                    ((api.androidx.fragment.app.FragmentTransitionCompat21$1) arg2).$init(self, o0);
                    ((api.android.transition.Transition) arg1).setEpicenterCallback(arg2);
                case 2:
                    return;
            }
        }
    }

    /** setListenerForTransitionEnd(Landroidx/fragment/app/Fragment;Ljava/lang/Object;Landroidx/core/os/CancellationSignal;Ljava/lang/Runnable;)V */
    public static void setListenerForTransitionEnd(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.android.transition.Transition.class);
        arg1 = api.androidx.fragment.app.FragmentTransitionCompat21$4.$allocate();
        ((api.androidx.fragment.app.FragmentTransitionCompat21$4) arg1).$init(self, arg4);
        ((api.android.transition.Transition) arg2).addListener(arg1);
        return;
    }

    /** setSharedElementTargets(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V */
    public static void setSharedElementTargets(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.TransitionSet.class);
                    o0 = ((api.android.transition.Transition) arg1).getTargets();
                    ((api.java.util.List) o0).clear();
                    i1 = ((api.java.util.ArrayList) arg3).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.ArrayList) arg3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    api.androidx.fragment.app.FragmentTransitionImpl.bfsAddViewChildren(o0, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) o0).add(arg2);
                    ((api.java.util.ArrayList) arg3).add(arg2);
                    ((api.androidx.fragment.app.FragmentTransitionCompat21) self).addTargets(arg1, arg3);
                    return;
            }
        }
    }

    /** swapSharedElementTargets(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void swapSharedElementTargets(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.TransitionSet.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.transition.Transition) arg1).getTargets();
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.android.transition.Transition) arg1).getTargets();
                    ((api.java.util.List) o0).addAll(arg3);
                    ((api.androidx.fragment.app.FragmentTransitionCompat21) self).replaceTargets(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** wrapTransitionInSet(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object wrapTransitionInSet(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) o0).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.android.transition.Transition.class);
                    ((api.android.transition.TransitionSet) o0).addTransition(arg1);
                    return o0;
            }
        }
    }
}
