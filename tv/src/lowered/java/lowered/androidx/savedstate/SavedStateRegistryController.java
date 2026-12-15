package lowered.androidx.savedstate;

/** SavedStateRegistryController.kt (androidx.savedstate.SavedStateRegistryController) */
public final class SavedStateRegistryController {
    /** Landroidx/savedstate/SavedStateRegistryController$Companion; */
    public static Object Companion;
    public boolean attached;
    /** Landroidx/savedstate/SavedStateRegistryOwner; */
    public Object owner;
    /** Landroidx/savedstate/SavedStateRegistry; */
    public Object savedStateRegistry;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.savedstate.SavedStateRegistryController$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.savedstate.SavedStateRegistryController$Companion) o0).$init(o1);
        api.androidx.savedstate.SavedStateRegistryController.Companion = o0;
        return;
    }

    /** <init>(Landroidx/savedstate/SavedStateRegistryOwner;)V */
    public static void initialize(Object self, Object owner) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.savedstate.SavedStateRegistryController) self).owner = owner;
        owner = api.androidx.savedstate.SavedStateRegistry.$allocate();
        ((api.androidx.savedstate.SavedStateRegistry) owner).$init();
        ((api.androidx.savedstate.SavedStateRegistryController) self).savedStateRegistry = owner;
        return;
    }

    /** <init>(Landroidx/savedstate/SavedStateRegistryOwner;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.savedstate.SavedStateRegistryController) self).$init(arg1);
        return;
    }

    /** create(Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/savedstate/SavedStateRegistryController; */
    public static Object create(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.savedstate.SavedStateRegistryController.Companion;
        arg1 = ((api.androidx.savedstate.SavedStateRegistryController$Companion) o0).create(arg1);
        return arg1;
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) self).savedStateRegistry;
        return o0;
    }

    /** performAttach()V */
    public static void performAttach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.savedstate.SavedStateRegistryController) self).owner;
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
                    o1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.savedstate.Recreator.$allocate();
                    o2 = ((api.androidx.savedstate.SavedStateRegistryController) self).owner;
                    ((api.androidx.savedstate.Recreator) o1).$init(o2);
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(o1);
                    o1 = ((api.androidx.savedstate.SavedStateRegistryController) self).savedStateRegistry;
                    ((api.androidx.savedstate.SavedStateRegistry) o1).performAttach(o0);
                    i0 = 1;
                    ((api.androidx.savedstate.SavedStateRegistryController) self).attached = i0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Restarter must be created only during owner\'s initialization stage";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performRestore(Landroid/os/Bundle;)V */
    public static void performRestore(Object self, Object savedState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.savedstate.SavedStateRegistryController) self).attached;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.savedstate.SavedStateRegistryController) self).performAttach();
                case 2:
                    o0 = ((api.androidx.savedstate.SavedStateRegistryController) self).owner;
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
                    o1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i1 = ((api.androidx.lifecycle.Lifecycle$State) o1).isAtLeast(o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.savedstate.SavedStateRegistryController) self).savedStateRegistry;
                    ((api.androidx.savedstate.SavedStateRegistry) o0).performRestore(savedState);
                    return;
                case 4:
                    savedState = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) savedState).$init();
                    o1 = "performRestore cannot be called when owner is ";
                    ((api.java.lang.StringBuilder) savedState).append(o1);
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    ((api.java.lang.StringBuilder) savedState).append$2(o0);
                    savedState = ((api.java.lang.StringBuilder) savedState).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    savedState = ((api.java.lang.Object) savedState).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(savedState);
                    throw (Throwable) o0;
            }
        }
    }

    /** performSave(Landroid/os/Bundle;)V */
    public static void performSave(Object self, Object outBundle) throws Throwable {
        Object o0 = null;
        o0 = "outBundle";
        api.kotlin.jvm.internal.Intrinsics.f(outBundle, o0);
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) self).savedStateRegistry;
        ((api.androidx.savedstate.SavedStateRegistry) o0).performSave(outBundle);
        return;
    }
}
