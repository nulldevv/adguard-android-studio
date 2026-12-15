package lowered.androidx.lifecycle;

/** LegacySavedStateHandleController.kt (androidx.lifecycle.LegacySavedStateHandleController$OnRecreation) */
public final class LegacySavedStateHandleController$OnRecreation {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onRecreated(Landroidx/savedstate/SavedStateRegistryOwner;)V */
    public static void onRecreated(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
                    i0 = (owner instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = owner;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ViewModelStoreOwner.class);
                    o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) o0).getViewModelStore();
                    o1 = ((api.androidx.savedstate.SavedStateRegistryOwner) owner).getSavedStateRegistry();
                    o2 = ((api.androidx.lifecycle.ViewModelStore) o0).keys();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.androidx.lifecycle.ViewModelStore) o0).get(o3);
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o4 = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
                    api.androidx.lifecycle.LegacySavedStateHandleController.attachHandleIfNeeded(o3, o1, o4);
                    block = 2; continue;
                case 4:
                    owner = ((api.androidx.lifecycle.ViewModelStore) o0).keys();
                    iA1 = ((api.java.util.Collection) owner).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    owner = api.androidx.lifecycle.LegacySavedStateHandleController$OnRecreation.class;
                    ((api.androidx.savedstate.SavedStateRegistry) o1).runOnNextRecreation(owner);
                case 6:
                    return;
                case 7:
                    owner = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) owner).$init(o0);
                    throw (Throwable) owner;
            }
        }
    }
}
