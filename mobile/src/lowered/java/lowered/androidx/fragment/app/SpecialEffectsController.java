package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController) */
public abstract class SpecialEffectsController {
    /** Landroidx/fragment/app/SpecialEffectsController$Companion; */
    public static Object Companion;
    /** Landroid/view/ViewGroup; */
    public Object container;
    public boolean isContainerPostponed;
    public boolean operationDirectionIsPop;
    /** Ljava/util/List; */
    public Object pendingOperations;
    /** Ljava/util/List; */
    public Object runningOperations;

    /** executeOperations(Ljava/util/List;Z)V */
    public abstract void executeOperations(Object operations, boolean isPop);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.SpecialEffectsController$Companion) o0).$init(o1);
        api.androidx.fragment.app.SpecialEffectsController.Companion = o0;
        return;
    }

    /** <init>(Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object container) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.fragment.app.SpecialEffectsController) self).container = container;
        container = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) container).$init();
        ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations = container;
        container = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) container).$init();
        ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations = container;
        return;
    }

    /** a(Landroidx/fragment/app/SpecialEffectsController;Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.SpecialEffectsController.enqueue$lambda$4$lambda$2(arg1, arg2);
        return;
    }

    /** b(Landroidx/fragment/app/SpecialEffectsController;Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.SpecialEffectsController.enqueue$lambda$4$lambda$3(arg1, arg2);
        return;
    }

    /** enqueue(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/FragmentStateManager;)V */
    public static void enqueue(Object self, Object finalState, Object lifecycleImpact, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.os.CancellationSignal.$allocate();
                        ((api.androidx.core.os.CancellationSignal) o1).$init();
                        o2 = ((api.androidx.fragment.app.FragmentStateManager) arg3).getFragment();
                        o3 = "fragmentStateManager.fragment";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                        o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).findPendingOperation(o2);
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).mergeWith(finalState, lifecycleImpact);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    finalState = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o2 = api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation.$allocate();
                        ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) o2).$init(finalState, lifecycleImpact, arg3, o1);
                        finalState = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        ((api.java.util.List) finalState).add(o2);
                        finalState = api.androidx.fragment.app.t.$allocate();
                        ((api.androidx.fragment.app.t) finalState).$init(self, o2);
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).addCompletionListener(finalState);
                        finalState = api.androidx.fragment.app.u.$allocate();
                        ((api.androidx.fragment.app.u) finalState).$init(self, o2);
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).addCompletionListener(finalState);
                        finalState = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) finalState;
            }
        }
    }

    /** enqueue$lambda$4$lambda$2(Landroidx/fragment/app/SpecialEffectsController;Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;)V */
    public static void enqueue$lambda$4$lambda$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController) arg1).pendingOperations;
                    iA0 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg2).getFinalState();
                    arg2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg2).getFragment();
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).mView;
                    o0 = "operation.fragment.mView";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) arg1).applyState(arg2);
                case 2:
                    return;
            }
        }
    }

    /** enqueue$lambda$4$lambda$3(Landroidx/fragment/app/SpecialEffectsController;Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;)V */
    public static void enqueue$lambda$4$lambda$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$operation";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.androidx.fragment.app.SpecialEffectsController) arg1).pendingOperations;
        ((api.java.util.List) o0).remove(arg2);
        arg1 = ((api.androidx.fragment.app.SpecialEffectsController) arg1).runningOperations;
        ((api.java.util.List) arg1).remove(arg2);
        return;
    }

    /** findPendingOperation(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/SpecialEffectsController$Operation; */
    public static Object findPendingOperation(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o3 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).getFragment();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, fragment);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).isCanceled();
                    if (i2 != 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    return o1;
            }
        }
    }

    /** findRunningOperation(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/SpecialEffectsController$Operation; */
    public static Object findRunningOperation(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o3 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).getFragment();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, fragment);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).isCanceled();
                    if (i2 != 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    return o1;
            }
        }
    }

    /** getOrCreateController(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/SpecialEffectsController; */
    public static Object getOrCreateController(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController.Companion;
        arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Companion) o0).getOrCreateController(arg1, arg2);
        return arg1;
    }

    /** getOrCreateController(Landroid/view/ViewGroup;Landroidx/fragment/app/SpecialEffectsControllerFactory;)Landroidx/fragment/app/SpecialEffectsController; */
    public static Object getOrCreateController$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController.Companion;
        arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Companion) o0).getOrCreateController2(arg1, arg2);
        return arg1;
    }

    /** updateFinalState()V */
    public static void updateFinalState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getLifecycleImpact();
                    o3 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                    if (o2 != o3) { block = 1; continue; }
                case 3:
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o2).requireView();
                    o3 = "fragment.requireView()";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
                    i2 = ((api.android.view.View) o2).getVisibility();
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o3).from(i2);
                    o3 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.NONE;
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).mergeWith(o2, o3);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** enqueueAdd(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/FragmentStateManager;)V */
    public static void enqueueAdd(Object self, Object finalState, Object fragmentStateManager) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "finalState";
                    api.kotlin.jvm.internal.Intrinsics.g(finalState, o0);
                    o0 = "fragmentStateManager";
                    api.kotlin.jvm.internal.Intrinsics.g(fragmentStateManager, o0);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SpecialEffectsController: Enqueuing add operation for fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) fragmentStateManager).getFragment();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).enqueue(finalState, o0, fragmentStateManager);
                    return;
            }
        }
    }

    /** enqueueHide(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void enqueueHide(Object self, Object fragmentStateManager) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragmentStateManager";
                    api.kotlin.jvm.internal.Intrinsics.g(fragmentStateManager, o0);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SpecialEffectsController: Enqueuing hide operation for fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) fragmentStateManager).getFragment();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE;
                    o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.NONE;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).enqueue(o0, o1, fragmentStateManager);
                    return;
            }
        }
    }

    /** enqueueRemove(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void enqueueRemove(Object self, Object fragmentStateManager) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragmentStateManager";
                    api.kotlin.jvm.internal.Intrinsics.g(fragmentStateManager, o0);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SpecialEffectsController: Enqueuing remove operation for fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) fragmentStateManager).getFragment();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
                    o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).enqueue(o0, o1, fragmentStateManager);
                    return;
            }
        }
    }

    /** enqueueShow(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void enqueueShow(Object self, Object fragmentStateManager) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragmentStateManager";
                    api.kotlin.jvm.internal.Intrinsics.g(fragmentStateManager, o0);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SpecialEffectsController: Enqueuing show operation for fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) fragmentStateManager).getFragment();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                    o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.NONE;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).enqueue(o0, o1, fragmentStateManager);
                    return;
            }
        }
    }

    /** executePendingOperations()V */
    public static void executePendingOperations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.SpecialEffectsController) self).isContainerPostponed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).container;
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.SpecialEffectsController) self).forceCompleteAllOperations();
                    ((api.androidx.fragment.app.SpecialEffectsController) self).operationDirectionIsPop = i1;
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        i2 = ((api.java.util.Collection) o2).isEmpty();
                        i2 = i2 ^ 1;
                        if (i2 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                        o2 = api.f7.q.b1(o2);
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                        ((api.java.util.List) o3).clear();
                        o2 = ((api.java.util.List) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        i4 = 2;
                        if (i3 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                        if (i4 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o4 = "FragmentManager";
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "SpecialEffectsController: Cancelling operation ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.android.util.Log.v(o4, o5);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o1 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o3).cancel();
                        i4 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o3).isComplete();
                        if (i4 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                        ((api.java.util.List) o4).add(o3);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) self).updateFinalState();
                        o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        o2 = api.f7.q.b1(o2);
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        ((api.java.util.List) o3).clear();
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                        ((api.java.util.List) o3).addAll(o2);
                        i3 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                        if (i3 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o3 = "FragmentManager";
                        o5 = "SpecialEffectsController: Executing pending operations";
                        api.android.util.Log.v(o3, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.java.util.List) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.java.util.Iterator) o3).hasNext();
                        if (i5 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        o5 = ((api.java.util.Iterator) o3).next();
                        o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o5).onStart();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        i3 = ((api.androidx.fragment.app.SpecialEffectsController) self).operationDirectionIsPop;
                        ((api.androidx.fragment.app.SpecialEffectsController) self).executeOperations(o2, i3);
                        ((api.androidx.fragment.app.SpecialEffectsController) self).operationDirectionIsPop = i1;
                        i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                        if (i1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        o1 = "FragmentManager";
                        o2 = "SpecialEffectsController: Finished executing pending operations";
                        api.android.util.Log.v(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(o0);
                    return;
                case 22:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** forceCompleteAllOperations()V */
    public static void forceCompleteAllOperations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "FragmentManager";
                    o2 = "SpecialEffectsController: Forcing all operations to complete";
                    api.android.util.Log.v(o1, o2);
                case 2:
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController) self).container;
                    i1 = api.androidx.core.view.ViewCompat.isAttachedToWindow(o1);
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) self).updateFinalState();
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        o3 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).onStart();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).runningOperations;
                        o3 = api.f7.q.b1(o3);
                        o3 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        i5 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                        if (i5 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o5 = "";
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Container ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o6 = ((api.androidx.fragment.app.SpecialEffectsController) self).container;
                        ((api.java.lang.StringBuilder) o5).append$2(o6);
                        o6 = " is not attached to window. ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o6 = "FragmentManager";
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "SpecialEffectsController: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o5 = "Cancelling running operation ";
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        ((api.java.lang.StringBuilder) o7).append$2(o4);
                        o5 = ((api.java.lang.StringBuilder) o7).$toString();
                        api.android.util.Log.v(o6, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).cancel();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        o3 = api.f7.q.b1(o3);
                        o3 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        i5 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                        if (i5 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        if (i1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        o5 = "";
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Container ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o6 = ((api.androidx.fragment.app.SpecialEffectsController) self).container;
                        ((api.java.lang.StringBuilder) o5).append$2(o6);
                        o6 = " is not attached to window. ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    try {
                        o6 = "FragmentManager";
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "SpecialEffectsController: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o5 = "Cancelling pending operation ";
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        ((api.java.lang.StringBuilder) o7).append$2(o4);
                        o5 = ((api.java.lang.StringBuilder) o7).$toString();
                        api.android.util.Log.v(o6, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).cancel();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 23:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 24:
                    bridge.Runtime.unlock(o2);
                    return;
                case 25:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** forcePostponedExecutePendingOperations()V */
    public static void forcePostponedExecutePendingOperations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.SpecialEffectsController) self).isContainerPostponed;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "FragmentManager";
                    o1 = "SpecialEffectsController: Forcing postponed operations";
                    api.android.util.Log.v(o0, o1);
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).isContainerPostponed = i0;
                    ((api.androidx.fragment.app.SpecialEffectsController) self).executePendingOperations();
                case 4:
                    return;
            }
        }
    }

    /** getAwaitingCompletionLifecycleImpact(Landroidx/fragment/app/FragmentStateManager;)Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact; */
    public static Object getAwaitingCompletionLifecycleImpact(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragmentStateManager";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) arg1).getFragment();
                    o0 = "fragmentStateManager.fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).findPendingOperation(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o0).getLifecycleImpact();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController) self).findRunningOperation(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg1).getLifecycleImpact();
                case 5:
                    iA1 = -1;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    i2 = iA1;
                    block = 8; continue;
                case 7:
                    o2 = api.androidx.fragment.app.SpecialEffectsController$WhenMappings.$EnumSwitchMapping$0;
                    i3 = ((api.java.lang.Enum) o0).ordinal();
                    i2 = ((int[]) o2)[i3];
                case 8:
                    if (i2 == iA1) { block = 11; continue; }
                case 9:
                    iA1 = 1;
                    if (i2 == iA1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = o1;
                case 12:
                    return o0;
            }
        }
    }

    /** getContainer()Landroid/view/ViewGroup; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).container;
        return o0;
    }

    /** markPostponedState()V */
    public static void markPostponedState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) self).updateFinalState();
                        o1 = ((api.androidx.fragment.app.SpecialEffectsController) self).pendingOperations;
                        i2 = ((api.java.util.List) o1).size();
                        o1 = ((api.java.util.List) o1).listIterator(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.ListIterator) o1).hasPrevious();
                        i3 = 0;
                        o3 = null;
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.ListIterator) o1).previous();
                        o4 = o2;
                        o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        o5 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
                        o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFragment();
                        o6 = ((api.androidx.fragment.app.Fragment) o6).mView;
                        o7 = "operation.fragment.mView";
                        api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                        o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o5).asOperationState(o6);
                        o4 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFinalState();
                        o6 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                        if (o4 != o6) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (o5 == o6) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o2 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                        if (o2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o3 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).getFragment();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        if (o3 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i1 = ((api.androidx.fragment.app.Fragment) o3).isPostponed();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) self).isContainerPostponed = i1;
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o0);
                    return;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** updateOperationDirection(Z)V */
    public static void updateOperationDirection(Object self, int isPop) throws Throwable {
        ((api.androidx.fragment.app.SpecialEffectsController) self).operationDirectionIsPop = isPop;
        return;
    }
}
