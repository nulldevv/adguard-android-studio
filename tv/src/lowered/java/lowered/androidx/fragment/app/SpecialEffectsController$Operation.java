package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController$Operation) */
public final class SpecialEffectsController$Operation {
    /** Ljava/util/List; */
    public Object completionListeners;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public Object finalState;
    /** Landroidx/fragment/app/Fragment; */
    public Object fragment;
    public boolean isCanceled;
    public boolean isComplete;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact; */
    public Object lifecycleImpact;
    /** Ljava/util/Set; */
    public Object specialEffectsSignals;

    /** <init>(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/Fragment;Landroidx/core/os/CancellationSignal;)V */
    public static void initialize(Object self, Object finalState, Object lifecycleImpact, Object fragment, Object cancellationSignal) throws Throwable {
        Object o0 = null;
        o0 = "finalState";
        api.kotlin.jvm.internal.Intrinsics.f(finalState, o0);
        o0 = "lifecycleImpact";
        api.kotlin.jvm.internal.Intrinsics.f(lifecycleImpact, o0);
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.Intrinsics.f(cancellationSignal, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState = finalState;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact = lifecycleImpact;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment = fragment;
        finalState = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) finalState).$init();
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).completionListeners = finalState;
        finalState = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) finalState).$init();
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals = finalState;
        finalState = api.androidx.fragment.app.v.$allocate();
        ((api.androidx.fragment.app.v) finalState).$init(self);
        ((api.androidx.core.os.CancellationSignal) cancellationSignal).setOnCancelListener(finalState);
        return;
    }

    /** _init_$lambda$0(Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void _init_$lambda$0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg1).cancel();
        return;
    }

    /** a(Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.fragment.app.SpecialEffectsController$Operation._init_$lambda$0(arg1);
        return;
    }

    /** addCompletionListener(Ljava/lang/Runnable;)V */
    public static void addCompletionListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).completionListeners;
        ((api.java.util.List) o0).add(listener);
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isCanceled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isCanceled = i0;
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).complete();
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals;
                    o0 = api.n6.q.c1(o0);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.os.CancellationSignal.class);
                    ((api.androidx.core.os.CancellationSignal) o1).cancel();
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** complete()V */
    public static void complete(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isComplete;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SpecialEffectsController: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " has called complete.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 4:
                    i0 = 1;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isComplete = i0;
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).completionListeners;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Runnable.class);
                    ((api.java.lang.Runnable) o1).run();
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** completeSpecialEffect(Landroidx/core/os/CancellationSignal;)V */
    public static void completeSpecialEffect(Object self, Object signal) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "signal";
                    api.kotlin.jvm.internal.Intrinsics.f(signal, o0);
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals;
                    iA1 = ((api.java.util.Set) o0).remove(signal);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    signal = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals;
                    iA1 = ((api.java.util.Set) signal).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).complete();
                case 3:
                    return;
            }
        }
    }

    /** getFinalState()Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object getFinalState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
        return o0;
    }

    /** getFragment()Landroidx/fragment/app/Fragment; */
    public static Object getFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment;
        return o0;
    }

    /** getLifecycleImpact()Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact; */
    public static Object getLifecycleImpact(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact;
        return o0;
    }

    /** isCanceled()Z */
    public static int isCanceled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isCanceled;
        return i0;
    }

    /** isComplete()Z */
    public static int isComplete(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).isComplete;
        return i0;
    }

    /** markStartedSpecialEffect(Landroidx/core/os/CancellationSignal;)V */
    public static void markStartedSpecialEffect(Object self, Object signal) throws Throwable {
        Object o0 = null;
        o0 = "signal";
        api.kotlin.jvm.internal.Intrinsics.f(signal, o0);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).onStart();
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).specialEffectsSignals;
        ((api.java.util.Set) o0).add(signal);
        return;
    }

    /** mergeWith(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;)V */
    public static void mergeWith(Object self, Object finalState, Object lifecycleImpact) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "finalState";
                    api.kotlin.jvm.internal.Intrinsics.f(finalState, o0);
                    o0 = "lifecycleImpact";
                    api.kotlin.jvm.internal.Intrinsics.f(lifecycleImpact, o0);
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$WhenMappings.$EnumSwitchMapping$0;
                    iA2 = ((api.java.lang.Enum) lifecycleImpact).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    o1 = "SpecialEffectsController: For fragment ";
                    o2 = "FragmentManager";
                    i3 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 1:
                    o0 = " mFinalState = ";
                    if (iA2 == i3) { block = 8; continue; }
                case 2:
                    i4 = 3;
                    if (iA2 == i4) { block = 4; continue; }
                case 3:
                    block = 15; continue;
                case 4:
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
                    o4 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
                    if (lifecycleImpact == o4) { block = 15; continue; }
                case 5:
                    iA2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    lifecycleImpact = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) lifecycleImpact).$init();
                    ((api.java.lang.StringBuilder) lifecycleImpact).append(o1);
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment;
                    ((api.java.lang.StringBuilder) lifecycleImpact).append$2(o1);
                    ((api.java.lang.StringBuilder) lifecycleImpact).append(o0);
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
                    ((api.java.lang.StringBuilder) lifecycleImpact).append$2(o0);
                    o0 = " -> ";
                    ((api.java.lang.StringBuilder) lifecycleImpact).append(o0);
                    ((api.java.lang.StringBuilder) lifecycleImpact).append$2(finalState);
                    i0 = 46;
                    ((api.java.lang.StringBuilder) lifecycleImpact).append$2(i0);
                    lifecycleImpact = ((api.java.lang.StringBuilder) lifecycleImpact).$toString();
                    api.android.util.Log.v(o2, lifecycleImpact);
                case 7:
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState = finalState;
                    block = 15; continue;
                case 8:
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    finalState = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) finalState).$init();
                    ((api.java.lang.StringBuilder) finalState).append(o1);
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment;
                    ((api.java.lang.StringBuilder) finalState).append$2(lifecycleImpact);
                    ((api.java.lang.StringBuilder) finalState).append(o0);
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
                    ((api.java.lang.StringBuilder) finalState).append$2(lifecycleImpact);
                    lifecycleImpact = " -> REMOVED. mLifecycleImpact  = ";
                    ((api.java.lang.StringBuilder) finalState).append(lifecycleImpact);
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact;
                    ((api.java.lang.StringBuilder) finalState).append$2(lifecycleImpact);
                    lifecycleImpact = " to REMOVING.";
                    ((api.java.lang.StringBuilder) finalState).append(lifecycleImpact);
                    finalState = ((api.java.lang.StringBuilder) finalState).$toString();
                    api.android.util.Log.v(o2, finalState);
                case 10:
                    finalState = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState = finalState;
                    finalState = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact = finalState;
                    block = 15; continue;
                case 11:
                    finalState = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
                    lifecycleImpact = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
                    if (finalState != lifecycleImpact) { block = 15; continue; }
                case 12:
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    finalState = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) finalState).$init();
                    ((api.java.lang.StringBuilder) finalState).append(o1);
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment;
                    ((api.java.lang.StringBuilder) finalState).append$2(lifecycleImpact);
                    lifecycleImpact = " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ";
                    ((api.java.lang.StringBuilder) finalState).append(lifecycleImpact);
                    lifecycleImpact = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact;
                    ((api.java.lang.StringBuilder) finalState).append$2(lifecycleImpact);
                    lifecycleImpact = " to ADDING.";
                    ((api.java.lang.StringBuilder) finalState).append(lifecycleImpact);
                    finalState = ((api.java.lang.StringBuilder) finalState).$toString();
                    api.android.util.Log.v(o2, finalState);
                case 14:
                    finalState = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState = finalState;
                    finalState = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact = finalState;
                case 15:
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        return;
    }

    /** setFinalState(Landroidx/fragment/app/SpecialEffectsController$Operation$State;)V */
    public static void setFinalState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState = arg1;
        return;
    }

    /** setLifecycleImpact(Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;)V */
    public static void setLifecycleImpact(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.java.lang.System.identityHashCode(self);
        o0 = api.java.lang.Integer.toHexString(i0);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Operation {";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "} {finalState = ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).finalState;
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = " lifecycleImpact = ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).lifecycleImpact;
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = " fragment = ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).fragment;
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        i0 = 125;
        ((api.java.lang.StringBuilder) o1).append$2(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
