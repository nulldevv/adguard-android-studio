package lowered.androidx.lifecycle;

/** androidx.lifecycle.LegacySavedStateHandleController */
public final class LegacySavedStateHandleController {
    /** Landroidx/lifecycle/LegacySavedStateHandleController; */
    public static Object INSTANCE;
    public static final String TAG_SAVED_STATE_HANDLE_CONTROLLER = "androidx.lifecycle.savedstate.vm.tag";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.LegacySavedStateHandleController.$allocate();
        ((api.androidx.lifecycle.LegacySavedStateHandleController) o0).$init();
        api.androidx.lifecycle.LegacySavedStateHandleController.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** attachHandleIfNeeded(Landroidx/lifecycle/ViewModel;Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V */
    public static void attachHandleIfNeeded(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "viewModel";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "registry";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "lifecycle";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "androidx.lifecycle.savedstate.vm.tag";
                    arg1 = ((api.androidx.lifecycle.ViewModel) arg1).getTag(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.SavedStateHandleController.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.SavedStateHandleController) arg1).isAttached();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.lifecycle.SavedStateHandleController) arg1).attachToLifecycle(arg2, arg3);
                    arg1 = api.androidx.lifecycle.LegacySavedStateHandleController.INSTANCE;
                    ((api.androidx.lifecycle.LegacySavedStateHandleController) arg1).tryToAddRecreator(arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** create(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController; */
    public static Object create(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "registry";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "lifecycle";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        api.kotlin.jvm.internal.p.d(arg3);
        o0 = ((api.androidx.savedstate.SavedStateRegistry) arg1).consumeRestoredStateForKey(arg3);
        o1 = api.androidx.lifecycle.SavedStateHandle.Companion;
        arg4 = ((api.androidx.lifecycle.SavedStateHandle$Companion) o1).createHandle(o0, arg4);
        o0 = api.androidx.lifecycle.SavedStateHandleController.$allocate();
        ((api.androidx.lifecycle.SavedStateHandleController) o0).$init(arg3, arg4);
        ((api.androidx.lifecycle.SavedStateHandleController) o0).attachToLifecycle(arg1, arg2);
        arg3 = api.androidx.lifecycle.LegacySavedStateHandleController.INSTANCE;
        ((api.androidx.lifecycle.LegacySavedStateHandleController) arg3).tryToAddRecreator(arg1, arg2);
        return o0;
    }

    /** tryToAddRecreator(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V */
    public static void tryToAddRecreator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg2).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i0 = ((api.androidx.lifecycle.Lifecycle$State) o0).isAtLeast(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1.$allocate();
                    ((api.androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1) o0).$init(arg2, arg1);
                    ((api.androidx.lifecycle.Lifecycle) arg2).addObserver(o0);
                    block = 5; continue;
                case 4:
                    arg2 = api.androidx.lifecycle.LegacySavedStateHandleController$OnRecreation.class;
                    ((api.androidx.savedstate.SavedStateRegistry) arg1).runOnNextRecreation(arg2);
                case 5:
                    return;
            }
        }
    }
}
