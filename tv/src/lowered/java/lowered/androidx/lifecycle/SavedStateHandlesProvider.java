package lowered.androidx.lifecycle;

/** SavedStateHandleSupport.kt (androidx.lifecycle.SavedStateHandlesProvider) */
public final class SavedStateHandlesProvider {
    public boolean restored;
    /** Landroid/os/Bundle; */
    public Object restoredState;
    /** Landroidx/savedstate/SavedStateRegistry; */
    public Object savedStateRegistry;
    /** Lm6/g; */
    public Object viewModel;

    /** <init>(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/ViewModelStoreOwner;)V */
    public static void initialize(Object self, Object savedStateRegistry, Object viewModelStoreOwner) throws Throwable {
        Object o0 = null;
        o0 = "savedStateRegistry";
        api.kotlin.jvm.internal.Intrinsics.f(savedStateRegistry, o0);
        o0 = "viewModelStoreOwner";
        api.kotlin.jvm.internal.Intrinsics.f(viewModelStoreOwner, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.SavedStateHandlesProvider) self).savedStateRegistry = savedStateRegistry;
        savedStateRegistry = api.androidx.lifecycle.SavedStateHandlesProvider$viewModel$2.$allocate();
        ((api.androidx.lifecycle.SavedStateHandlesProvider$viewModel$2) savedStateRegistry).$init(viewModelStoreOwner);
        savedStateRegistry = api.m6.h.a(savedStateRegistry);
        ((api.androidx.lifecycle.SavedStateHandlesProvider) self).viewModel = savedStateRegistry;
        return;
    }

    /** getViewModel()Landroidx/lifecycle/SavedStateHandlesVM; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).viewModel;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.SavedStateHandlesVM.class);
        return o0;
    }

    /** consumeRestoredStateForKey(Ljava/lang/String;)Landroid/os/Bundle; */
    public static Object consumeRestoredStateForKey(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).performRestore();
                    o0 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) o0).getBundle(key);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.android.os.Bundle) o2).remove(key);
                case 5:
                    key = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState;
                    if (key == null) { block = 8; continue; }
                case 6:
                    iA1 = ((api.android.os.BaseBundle) key).isEmpty();
                    i2 = 1;
                    if (iA1 != i2) { block = 8; continue; }
                case 7:
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState = o1;
                case 8:
                    return o0;
            }
        }
    }

    /** performRestore()V */
    public static void performRestore(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restored;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).savedStateRegistry;
                    o1 = "androidx.lifecycle.internal.SavedStateHandlesProvider";
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) o0).consumeRestoredStateForKey(o1);
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    ((api.android.os.Bundle) o1).putAll(o2);
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.os.Bundle) o1).putAll(o0);
                case 5:
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState = o1;
                    i0 = 1;
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restored = i0;
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).getViewModel();
                case 6:
                    return;
            }
        }
    }

    /** saveState()Landroid/os/Bundle; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restoredState;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.os.Bundle) o0).putAll(o1);
                case 2:
                    o1 = ((api.androidx.lifecycle.SavedStateHandlesProvider) self).getViewModel();
                    o1 = ((api.androidx.lifecycle.SavedStateHandlesVM) o1).getHandles();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.SavedStateHandle.class);
                    o2 = ((api.androidx.lifecycle.SavedStateHandle) o2).savedStateProvider();
                    o2 = ((api.androidx.savedstate.SavedStateRegistry$SavedStateProvider) o2).saveState();
                    o4 = api.android.os.Bundle.EMPTY;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i4 != 0) { block = 3; continue; }
                case 5:
                    ((api.android.os.Bundle) o0).putBundle(o3, o2);
                    block = 3; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.lifecycle.SavedStateHandlesProvider) self).restored = i1;
                    return o0;
            }
        }
    }
}
