package lowered.androidx.lifecycle;

/** androidx.lifecycle.LegacySavedStateHandleController$OnRecreation */
public final class LegacySavedStateHandleController$OnRecreation {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onRecreated(Landroidx/savedstate/SavedStateRegistryOwner;)V */
    public static void onRecreated(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ViewModelStoreOwner.class);
                    o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) o0).getViewModelStore();
                    o1 = ((api.androidx.savedstate.SavedStateRegistryOwner) arg1).getSavedStateRegistry();
                    o2 = ((api.androidx.lifecycle.ViewModelStore) o0).keys();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.androidx.lifecycle.ViewModelStore) o0).get(o3);
                    api.kotlin.jvm.internal.p.c(o3);
                    o4 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    api.androidx.lifecycle.LegacySavedStateHandleController.attachHandleIfNeeded(o3, o1, o4);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.lifecycle.ViewModelStore) o0).keys();
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.lifecycle.LegacySavedStateHandleController$OnRecreation.class;
                    ((api.androidx.savedstate.SavedStateRegistry) o1).runOnNextRecreation(arg1);
                case 6:
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
