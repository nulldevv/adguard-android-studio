package lowered.androidx.navigation;

/** NavBackStackEntry.kt (androidx.navigation.NavBackStackEntry) */
public final class NavBackStackEntry {
    /** Landroidx/navigation/NavBackStackEntry$Companion; */
    public static Object Companion;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object _lifecycle;
    /** Landroid/content/Context; */
    public Object context;
    /** Lm6/g; */
    public Object defaultFactory;
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public Object defaultViewModelProviderFactory;
    /** Landroidx/navigation/NavDestination; */
    public Object destination;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object hostLifecycleState;
    public String id;
    /** Landroid/os/Bundle; */
    public Object immutableArgs;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object maxLifecycle;
    /** Landroid/os/Bundle; */
    public Object savedState;
    /** Lm6/g; */
    public Object savedStateHandle;
    public boolean savedStateRegistryAttached;
    /** Landroidx/savedstate/SavedStateRegistryController; */
    public Object savedStateRegistryController;
    /** Landroidx/navigation/NavViewModelStoreProvider; */
    public Object viewModelStoreProvider;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavBackStackEntry$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavBackStackEntry$Companion) o0).$init(o1);
        api.androidx.navigation.NavBackStackEntry.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object context, Object destination, Object immutableArgs, Object hostLifecycleState, Object viewModelStoreProvider, Object id, Object savedState) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavBackStackEntry) self).context = context;
        ((api.androidx.navigation.NavBackStackEntry) self).destination = destination;
        ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs = immutableArgs;
        ((api.androidx.navigation.NavBackStackEntry) self).hostLifecycleState = hostLifecycleState;
        ((api.androidx.navigation.NavBackStackEntry) self).viewModelStoreProvider = viewModelStoreProvider;
        ((api.androidx.navigation.NavBackStackEntry) self).id = id;
        ((api.androidx.navigation.NavBackStackEntry) self).savedState = savedState;
        context = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        ((api.androidx.lifecycle.LifecycleRegistry) context).$init(self);
        ((api.androidx.navigation.NavBackStackEntry) self)._lifecycle = context;
        context = api.androidx.savedstate.SavedStateRegistryController.Companion;
        context = ((api.androidx.savedstate.SavedStateRegistryController$Companion) context).create(self);
        ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryController = context;
        context = api.androidx.navigation.NavBackStackEntry$defaultFactory$2.$allocate();
        ((api.androidx.navigation.NavBackStackEntry$defaultFactory$2) context).$init(self);
        context = api.m6.h.a(context);
        ((api.androidx.navigation.NavBackStackEntry) self).defaultFactory = context;
        context = api.androidx.navigation.NavBackStackEntry$savedStateHandle$2.$allocate();
        ((api.androidx.navigation.NavBackStackEntry$savedStateHandle$2) context).$init(self);
        context = api.m6.h.a(context);
        ((api.androidx.navigation.NavBackStackEntry) self).savedStateHandle = context;
        context = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
        ((api.androidx.navigation.NavBackStackEntry) self).maxLifecycle = context;
        context = ((api.androidx.navigation.NavBackStackEntry) self).getDefaultFactory();
        ((api.androidx.navigation.NavBackStackEntry) self).defaultViewModelProviderFactory = context;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg3;
                case 3:
                    i0 = arg8 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg4;
                case 6:
                    i0 = arg8 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg5;
                case 9:
                    i0 = arg8 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.java.util.UUID.randomUUID();
                    o0 = ((api.java.util.UUID) o0).$toString();
                    o2 = "randomUUID().toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o8 = o0;
                    block = 12; continue;
                case 11:
                    o8 = arg6;
                case 12:
                    i0 = arg8 & 64;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o9 = o1;
                    block = 15; continue;
                case 14:
                    o9 = arg7;
                case 15:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    ((api.androidx.navigation.NavBackStackEntry) o2).$init(o3, o4, o5, o6, o7, o8, o9);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.androidx.navigation.NavBackStackEntry) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** <init>(Landroidx/navigation/NavBackStackEntry;Landroid/os/Bundle;)V */
    public static void initialize$4(Object self, Object entry, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "entry";
        api.kotlin.jvm.internal.Intrinsics.f(entry, o0);
        o2 = ((api.androidx.navigation.NavBackStackEntry) entry).context;
        o3 = ((api.androidx.navigation.NavBackStackEntry) entry).destination;
        o5 = ((api.androidx.navigation.NavBackStackEntry) entry).hostLifecycleState;
        o6 = ((api.androidx.navigation.NavBackStackEntry) entry).viewModelStoreProvider;
        o7 = ((api.androidx.navigation.NavBackStackEntry) entry).id;
        o8 = ((api.androidx.navigation.NavBackStackEntry) entry).savedState;
        o1 = self;
        o4 = arguments;
        ((api.androidx.navigation.NavBackStackEntry) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        arguments = ((api.androidx.navigation.NavBackStackEntry) entry).hostLifecycleState;
        ((api.androidx.navigation.NavBackStackEntry) self).hostLifecycleState = arguments;
        entry = ((api.androidx.navigation.NavBackStackEntry) entry).maxLifecycle;
        ((api.androidx.navigation.NavBackStackEntry) self).setMaxLifecycle(entry);
        return;
    }

    /** <init>(Landroidx/navigation/NavBackStackEntry;Landroid/os/Bundle;ILkotlin/jvm/internal/h;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.navigation.NavBackStackEntry) arg1).getArguments();
                case 2:
                    ((api.androidx.navigation.NavBackStackEntry) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** access$getContext$p(Landroidx/navigation/NavBackStackEntry;)Landroid/content/Context; */
    public static Object access$getContext$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).context;
        return arg1;
    }

    /** access$getSavedStateRegistryAttached$p(Landroidx/navigation/NavBackStackEntry;)Z */
    public static int access$getSavedStateRegistryAttached$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.navigation.NavBackStackEntry) arg1).savedStateRegistryAttached;
        return iA0;
    }

    /** getDefaultFactory()Landroidx/lifecycle/SavedStateViewModelFactory; */
    public static Object getDefaultFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).defaultFactory;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.SavedStateViewModelFactory.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (other == null) { block = 20; continue; }
                case 1:
                    i1 = (other instanceof api.androidx.navigation.NavBackStackEntry ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).id;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) other).id;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 20; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).destination;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) other).destination;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 20; continue; }
                case 5:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).getLifecycle();
                    o2 = ((api.androidx.navigation.NavBackStackEntry) other).getLifecycle();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 20; continue; }
                case 6:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).getSavedStateRegistry();
                    o2 = ((api.androidx.navigation.NavBackStackEntry) other).getSavedStateRegistry();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 20; continue; }
                case 7:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) other).immutableArgs;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 19; continue; }
                case 8:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    if (o1 == null) { block = 20; continue; }
                case 9:
                    o1 = ((api.android.os.BaseBundle) o1).keySet();
                    if (o1 == null) { block = 20; continue; }
                case 10:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    o3 = ((api.android.os.BaseBundle) o3).get(o2);
                    o4 = ((api.androidx.navigation.NavBackStackEntry) other).immutableArgs;
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    o2 = ((api.android.os.BaseBundle) o4).get(o2);
                    block = 17; continue;
                case 16:
                    i2 = 0;
                    o2 = null;
                case 17:
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o3, o2);
                    if (i2 != 0) { block = 13; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i0 = 1;
                case 20:
                    return i0;
            }
        }
    }

    /** getArguments()Landroid/os/Bundle; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    ((api.android.os.Bundle) o0).$init(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** getDefaultViewModelCreationExtras()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object getDefaultViewModelCreationExtras(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).$init(o2, i1, o2);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).context;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.content.Context) o1).getApplicationContext();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    i3 = (o1 instanceof api.android.app.Application ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.android.app.Application.class);
                case 5:
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o1 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, o2);
                case 7:
                    o1 = api.androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, self);
                    o1 = api.androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, self);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).getArguments();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = api.androidx.lifecycle.SavedStateHandleSupport.DEFAULT_ARGS_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o2, o1);
                case 9:
                    return o0;
            }
        }
    }

    /** getDefaultViewModelProviderFactory()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object getDefaultViewModelProviderFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).defaultViewModelProviderFactory;
        return o0;
    }

    /** getDestination()Landroidx/navigation/NavDestination; */
    public static Object getDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).destination;
        return o0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).id;
        return o0;
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self)._lifecycle;
        return o0;
    }

    /** getMaxLifecycle()Landroidx/lifecycle/Lifecycle$State; */
    public static Object getMaxLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).maxLifecycle;
        return o0;
    }

    /** getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle; */
    public static Object getSavedStateHandle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateHandle;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.SavedStateHandle.class);
        return o0;
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryController;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) o0).getSavedStateRegistry();
        return o0;
    }

    /** getViewModelStore()Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryAttached;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).viewModelStoreProvider;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).id;
                    o0 = ((api.androidx.navigation.NavViewModelStoreProvider) o0).getViewModelStore(o1);
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot access the NavBackStackEntry\'s ViewModels after the NavBackStackEntry is destroyed.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot access the NavBackStackEntry\'s ViewModels until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** handleLifecycleEvent(Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void handleLifecycleEvent(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.f(event, o0);
        event = ((api.androidx.lifecycle.Lifecycle$Event) event).getTargetState();
        ((api.androidx.navigation.NavBackStackEntry) self).hostLifecycleState = event;
        ((api.androidx.navigation.NavBackStackEntry) self).updateState();
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).id;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).destination;
                    i1 = ((api.androidx.navigation.NavDestination) o1).$hashCode();
                    i0 = i0 + i1;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    if (o1 == null) { block = 8; continue; }
                case 1:
                    o1 = ((api.android.os.BaseBundle) o1).keySet();
                    if (o1 == null) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i0 = i0 * 31;
                    o3 = ((api.androidx.navigation.NavBackStackEntry) self).immutableArgs;
                    o2 = ((api.android.os.BaseBundle) o3).get(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    i0 = i0 + i2;
                    block = 3; continue;
                case 8:
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).getLifecycle();
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).getSavedStateRegistry();
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** saveState(Landroid/os/Bundle;)V */
    public static void saveState(Object self, Object outBundle) throws Throwable {
        Object o0 = null;
        o0 = "outBundle";
        api.kotlin.jvm.internal.Intrinsics.f(outBundle, o0);
        o0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryController;
        ((api.androidx.savedstate.SavedStateRegistryController) o0).performSave(outBundle);
        return;
    }

    /** setDestination(Landroidx/navigation/NavDestination;)V */
    public static void setDestination(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.navigation.NavBackStackEntry) self).destination = arg1;
        return;
    }

    /** setMaxLifecycle(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void setMaxLifecycle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "maxState";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.navigation.NavBackStackEntry) self).maxLifecycle = arg1;
        ((api.androidx.navigation.NavBackStackEntry) self).updateState();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.androidx.navigation.NavBackStackEntry.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        i2 = 40;
        ((api.java.lang.StringBuilder) o1).append$2(i2);
        o2 = ((api.androidx.navigation.NavBackStackEntry) self).id;
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = 41;
        ((api.java.lang.StringBuilder) o1).append$2(i2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " destination=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.navigation.NavBackStackEntry) self).destination;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o1 = "sb.toString()";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** updateState()V */
    public static void updateState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryAttached;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performAttach();
                    i0 = 1;
                    ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryAttached = i0;
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).viewModelStoreProvider;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    api.androidx.lifecycle.SavedStateHandleSupport.enableSavedStateHandles(self);
                case 3:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).savedStateRegistryController;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).savedState;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performRestore(o1);
                case 4:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self).hostLifecycleState;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).maxLifecycle;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self)._lifecycle;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).hostLifecycleState;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(o1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) self)._lifecycle;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) self).maxLifecycle;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(o1);
                case 7:
                    return;
            }
        }
    }
}
