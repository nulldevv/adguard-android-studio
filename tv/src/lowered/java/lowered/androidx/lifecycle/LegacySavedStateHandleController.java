package lowered.androidx.lifecycle;

/** LegacySavedStateHandleController.kt (androidx.lifecycle.LegacySavedStateHandleController) */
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
    public static void attachHandleIfNeeded(Object viewModel, Object registry, Object lifecycle) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "viewModel";
                    api.kotlin.jvm.internal.Intrinsics.f(viewModel, o0);
                    o0 = "registry";
                    api.kotlin.jvm.internal.Intrinsics.f(registry, o0);
                    o0 = "lifecycle";
                    api.kotlin.jvm.internal.Intrinsics.f(lifecycle, o0);
                    o0 = "androidx.lifecycle.savedstate.vm.tag";
                    viewModel = ((api.androidx.lifecycle.ViewModel) viewModel).getTag(o0);
                    viewModel = bridge.Runtime.cast(viewModel, api.androidx.lifecycle.SavedStateHandleController.class);
                    if (viewModel == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.SavedStateHandleController) viewModel).isAttached();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.lifecycle.SavedStateHandleController) viewModel).attachToLifecycle(registry, lifecycle);
                    viewModel = api.androidx.lifecycle.LegacySavedStateHandleController.INSTANCE;
                    ((api.androidx.lifecycle.LegacySavedStateHandleController) viewModel).tryToAddRecreator(registry, lifecycle);
                case 3:
                    return;
            }
        }
    }

    /** create(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController; */
    public static Object create(Object registry, Object lifecycle, Object key, Object defaultArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "registry";
        api.kotlin.jvm.internal.Intrinsics.f(registry, o0);
        o0 = "lifecycle";
        api.kotlin.jvm.internal.Intrinsics.f(lifecycle, o0);
        api.kotlin.jvm.internal.Intrinsics.c(key);
        o0 = ((api.androidx.savedstate.SavedStateRegistry) registry).consumeRestoredStateForKey(key);
        o1 = api.androidx.lifecycle.SavedStateHandle.Companion;
        defaultArgs = ((api.androidx.lifecycle.SavedStateHandle$Companion) o1).createHandle(o0, defaultArgs);
        o0 = api.androidx.lifecycle.SavedStateHandleController.$allocate();
        ((api.androidx.lifecycle.SavedStateHandleController) o0).$init(key, defaultArgs);
        ((api.androidx.lifecycle.SavedStateHandleController) o0).attachToLifecycle(registry, lifecycle);
        key = api.androidx.lifecycle.LegacySavedStateHandleController.INSTANCE;
        ((api.androidx.lifecycle.LegacySavedStateHandleController) key).tryToAddRecreator(registry, lifecycle);
        return o0;
    }

    /** tryToAddRecreator(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V */
    public static void tryToAddRecreator(Object self, Object registry, Object lifecycle) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.Lifecycle) lifecycle).getCurrentState();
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
                    ((api.androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1) o0).$init(lifecycle, registry);
                    ((api.androidx.lifecycle.Lifecycle) lifecycle).addObserver(o0);
                    block = 5; continue;
                case 4:
                    lifecycle = api.androidx.lifecycle.LegacySavedStateHandleController$OnRecreation.class;
                    ((api.androidx.savedstate.SavedStateRegistry) registry).runOnNextRecreation(lifecycle);
                case 5:
                    return;
            }
        }
    }
}
