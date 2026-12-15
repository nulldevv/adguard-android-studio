package lowered.androidx.savedstate;

/** SavedStateRegistry.kt (androidx.savedstate.SavedStateRegistry) */
public final class SavedStateRegistry {
    /** Landroidx/savedstate/SavedStateRegistry$Companion; */
    public static Object Companion;
    public static final String SAVED_COMPONENTS_KEY = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    public boolean attached;
    /** Landroidx/arch/core/internal/SafeIterableMap; */
    public Object components;
    public boolean isAllowingSavingState;
    public boolean isRestored;
    /** Landroidx/savedstate/Recreator$SavedStateProvider; */
    public Object recreatorProvider;
    /** Landroid/os/Bundle; */
    public Object restoredState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.savedstate.SavedStateRegistry$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.savedstate.SavedStateRegistry$Companion) o0).$init(o1);
        api.androidx.savedstate.SavedStateRegistry.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap) o0).$init();
        ((api.androidx.savedstate.SavedStateRegistry) self).components = o0;
        i0 = 1;
        ((api.androidx.savedstate.SavedStateRegistry) self).isAllowingSavingState = i0;
        return;
    }

    /** a(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.savedstate.SavedStateRegistry.performAttach$lambda$4(arg1, arg2, arg3);
        return;
    }

    /** performAttach$lambda$4(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void performAttach$lambda$4(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg2);
                    arg2 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                    if (arg3 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    ((api.androidx.savedstate.SavedStateRegistry) arg1).isAllowingSavingState = iA1;
                    block = 4; continue;
                case 2:
                    arg2 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                    if (arg3 != arg2) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg2 = null;
                    ((api.androidx.savedstate.SavedStateRegistry) arg1).isAllowingSavingState = iA1;
                case 4:
                    return;
            }
        }
    }

    /** consumeRestoredStateForKey(Ljava/lang/String;)Landroid/os/Bundle; */
    public static Object consumeRestoredStateForKey(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    i0 = ((api.androidx.savedstate.SavedStateRegistry) self).isRestored;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) self).restoredState;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.os.Bundle) o0).getBundle(key);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o2 = ((api.androidx.savedstate.SavedStateRegistry) self).restoredState;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.android.os.Bundle) o2).remove(key);
                case 7:
                    key = ((api.androidx.savedstate.SavedStateRegistry) self).restoredState;
                    if (key == null) { block = 10; continue; }
                case 8:
                    iA1 = ((api.android.os.BaseBundle) key).isEmpty();
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.androidx.savedstate.SavedStateRegistry) self).restoredState = o1;
                case 11:
                    return o0;
                case 12:
                    return o1;
                case 13:
                    key = api.java.lang.IllegalStateException.$allocate();
                    o0 = "You can consumeRestoredStateForKey only after super.onCreate of corresponding component";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) key).$init(o0);
                    throw (Throwable) key;
            }
        }
    }

    /** getSavedStateProvider(Ljava/lang/String;)Landroidx/savedstate/SavedStateRegistry$SavedStateProvider; */
    public static Object getSavedStateProvider(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) self).components;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = "components";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.savedstate.SavedStateRegistry$SavedStateProvider.class);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, key);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return o1;
            }
        }
    }

    /** isAllowingSavingState$savedstate_release()Z */
    public static int isAllowingSavingState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.savedstate.SavedStateRegistry) self).isAllowingSavingState;
        return i0;
    }

    /** isRestored()Z */
    public static int isRestored(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.savedstate.SavedStateRegistry) self).isRestored;
        return i0;
    }

    /** performAttach$savedstate_release(Landroidx/lifecycle/Lifecycle;)V */
    public static void performAttach(Object self, Object lifecycle) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lifecycle";
                    api.kotlin.jvm.internal.Intrinsics.f(lifecycle, o0);
                    i0 = ((api.androidx.savedstate.SavedStateRegistry) self).attached;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.savedstate.a.$allocate();
                    ((api.androidx.savedstate.a) o0).$init(self);
                    ((api.androidx.lifecycle.Lifecycle) lifecycle).addObserver(o0);
                    ((api.androidx.savedstate.SavedStateRegistry) self).attached = i1;
                    return;
                case 2:
                    lifecycle = api.java.lang.IllegalStateException.$allocate();
                    o0 = "SavedStateRegistry was already attached.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) lifecycle).$init(o0);
                    throw (Throwable) lifecycle;
            }
        }
    }

    /** performRestore$savedstate_release(Landroid/os/Bundle;)V */
    public static void performRestore(Object self, Object savedState) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.savedstate.SavedStateRegistry) self).attached;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.savedstate.SavedStateRegistry) self).isRestored;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    if (savedState == null) { block = 4; continue; }
                case 3:
                    o0 = "androidx.lifecycle.BundlableSavedStateRegistry.key";
                    savedState = ((api.android.os.Bundle) savedState).getBundle(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    savedState = null;
                case 5:
                    ((api.androidx.savedstate.SavedStateRegistry) self).restoredState = savedState;
                    ((api.androidx.savedstate.SavedStateRegistry) self).isRestored = i1;
                    return;
                case 6:
                    savedState = api.java.lang.IllegalStateException.$allocate();
                    o0 = "SavedStateRegistry was already restored.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) savedState).$init(o0);
                    throw (Throwable) savedState;
                case 7:
                    savedState = api.java.lang.IllegalStateException.$allocate();
                    o0 = "You must call performAttach() before calling performRestore(Bundle).";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) savedState).$init(o0);
                    throw (Throwable) savedState;
            }
        }
    }

    /** performSave(Landroid/os/Bundle;)V */
    public static void performSave(Object self, Object outBundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outBundle";
                    api.kotlin.jvm.internal.Intrinsics.f(outBundle, o0);
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.savedstate.SavedStateRegistry) self).restoredState;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.os.Bundle) o0).putAll(o1);
                case 2:
                    o1 = ((api.androidx.savedstate.SavedStateRegistry) self).components;
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).iteratorWithAdditions();
                    o2 = "this.components.iteratorWithAdditions()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.savedstate.SavedStateRegistry$SavedStateProvider.class);
                    o2 = ((api.androidx.savedstate.SavedStateRegistry$SavedStateProvider) o2).saveState();
                    ((api.android.os.Bundle) o0).putBundle(o3, o2);
                    block = 3; continue;
                case 5:
                    i1 = ((api.android.os.BaseBundle) o0).isEmpty();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = "androidx.lifecycle.BundlableSavedStateRegistry.key";
                    ((api.android.os.Bundle) outBundle).putBundle(o1, o0);
                case 7:
                    return;
            }
        }
    }

    /** registerSavedStateProvider(Ljava/lang/String;Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;)V */
    public static void registerSavedStateProvider(Object self, Object arg1, Object provider) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "provider";
                    api.kotlin.jvm.internal.Intrinsics.f(provider, o0);
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) self).components;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).putIfAbsent(arg1, provider);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.savedstate.SavedStateRegistry$SavedStateProvider.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    provider = "SavedStateProvider with the given key is already registered";
                    provider = ((api.java.lang.Object) provider).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(provider);
                    throw (Throwable) arg1;
            }
        }
    }

    /** runOnNextRecreation(Ljava/lang/Class;)V */
    public static void runOnNextRecreation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.androidx.savedstate.SavedStateRegistry) self).isAllowingSavingState;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) self).recreatorProvider;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.savedstate.Recreator$SavedStateProvider.$allocate();
                    ((api.androidx.savedstate.Recreator$SavedStateProvider) o0).$init(self);
                case 3:
                    ((api.androidx.savedstate.SavedStateRegistry) self).recreatorProvider = o0;
                    i0 = 0;
                    o0 = null;
                case 4:
                    try {
                        ((api.java.lang.Class) arg1).getDeclaredConstructor(o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    o0 = ((api.androidx.savedstate.SavedStateRegistry) self).recreatorProvider;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o1 = "clazz.name";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    ((api.androidx.savedstate.Recreator$SavedStateProvider) o0).add(arg1);
                case 7:
                    return;
                case 8:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " must have default constructor in order to be automatically recreated";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Can not perform this action after onSaveInstanceState";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setAllowingSavingState$savedstate_release(Z)V */
    public static void setIsAllowingSavingState(Object self, int arg1) throws Throwable {
        ((api.androidx.savedstate.SavedStateRegistry) self).isAllowingSavingState = arg1;
        return;
    }

    /** unregisterSavedStateProvider(Ljava/lang/String;)V */
    public static void unregisterSavedStateProvider(Object self, Object key) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = ((api.androidx.savedstate.SavedStateRegistry) self).components;
        ((api.androidx.arch.core.internal.SafeIterableMap) o0).remove(key);
        return;
    }
}
