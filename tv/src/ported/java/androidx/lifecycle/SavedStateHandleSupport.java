package androidx.lifecycle;

/** SavedStateHandleSupport.kt */
public final class SavedStateHandleSupport {
    public static final androidx.lifecycle.viewmodel.CreationExtras$Key DEFAULT_ARGS_KEY;
    private static final String SAVED_STATE_KEY = "androidx.lifecycle.internal.SavedStateHandlesProvider";
    public static final androidx.lifecycle.viewmodel.CreationExtras$Key SAVED_STATE_REGISTRY_OWNER_KEY;
    private static final String VIEWMODEL_KEY = "androidx.lifecycle.internal.SavedStateHandlesVM";
    public static final androidx.lifecycle.viewmodel.CreationExtras$Key VIEW_MODEL_STORE_OWNER_KEY;

    private SavedStateHandleSupport() {}

    static {
        androidx.lifecycle.SavedStateHandleSupport$SAVED_STATE_REGISTRY_OWNER_KEY$1 item = new androidx.lifecycle.SavedStateHandleSupport$SAVED_STATE_REGISTRY_OWNER_KEY$1();
        SAVED_STATE_REGISTRY_OWNER_KEY = item;
        androidx.lifecycle.SavedStateHandleSupport$VIEW_MODEL_STORE_OWNER_KEY$1 item2 = new androidx.lifecycle.SavedStateHandleSupport$VIEW_MODEL_STORE_OWNER_KEY$1();
        VIEW_MODEL_STORE_OWNER_KEY = item2;
        androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1 item3 = new androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1();
        DEFAULT_ARGS_KEY = item3;
    }

    public static final androidx.lifecycle.SavedStateHandle createSavedStateHandle(androidx.lifecycle.viewmodel.CreationExtras creationExtras) {
        kotlin.jvm.internal.p.f((Object) creationExtras, "<this>");
        androidx.lifecycle.viewmodel.CreationExtras$Key key = androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
        Object object = creationExtras.get(key);
        androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) object;
        if (savedStateRegistryOwner == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            throw illegalArgumentException;
        }
        androidx.lifecycle.viewmodel.CreationExtras$Key key2 = androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
        Object object2 = creationExtras.get(key2);
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = (androidx.lifecycle.ViewModelStoreOwner) object2;
        if (viewModelStoreOwner == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            throw illegalArgumentException2;
        }
        androidx.lifecycle.viewmodel.CreationExtras$Key key3 = androidx.lifecycle.SavedStateHandleSupport.DEFAULT_ARGS_KEY;
        Object object3 = creationExtras.get(key3);
        android.os.Bundle bundle = (android.os.Bundle) object3;
        androidx.lifecycle.viewmodel.CreationExtras$Key key4 = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY;
        Object object4 = creationExtras.get(key4);
        String text = (String) object4;
        if (text == null) {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            throw illegalArgumentException3;
        }
        return androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(savedStateRegistryOwner, viewModelStoreOwner, text, bundle);
    }

    private static final androidx.lifecycle.SavedStateHandle createSavedStateHandle(androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner, androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner, String text, android.os.Bundle bundle) {
        androidx.lifecycle.SavedStateHandlesProvider savedStateHandlesProvider = androidx.lifecycle.SavedStateHandleSupport.getSavedStateHandlesProvider(savedStateRegistryOwner);
        androidx.lifecycle.SavedStateHandlesVM savedStateHandlesVM = androidx.lifecycle.SavedStateHandleSupport.getSavedStateHandlesVM(viewModelStoreOwner);
        java.util.Map map = savedStateHandlesVM.getHandles();
        Object object = map.get((Object) text);
        androidx.lifecycle.SavedStateHandle savedStateHandle = (androidx.lifecycle.SavedStateHandle) object;
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        androidx.lifecycle.SavedStateHandle$Companion companion = androidx.lifecycle.SavedStateHandle.Companion;
        android.os.Bundle bundle2 = savedStateHandlesProvider.consumeRestoredStateForKey(text);
        androidx.lifecycle.SavedStateHandle savedStateHandle2 = companion.createHandle(bundle2, bundle);
        java.util.Map map2 = savedStateHandlesVM.getHandles();
        map2.put((Object) text, (Object) savedStateHandle2);
        return savedStateHandle2;
    }

    public static final void enableSavedStateHandles(androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner) {
        kotlin.jvm.internal.p.f((Object) savedStateRegistryOwner, "<this>");
        androidx.lifecycle.Lifecycle lifecycle = ((androidx.lifecycle.LifecycleOwner) savedStateRegistryOwner).getLifecycle();
        androidx.lifecycle.Lifecycle$State state = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.INITIALIZED;
        if (state == state2) {
            androidx.savedstate.SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
            androidx.savedstate.SavedStateRegistry$SavedStateProvider savedStateProvider = savedStateRegistry.getSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider");
            if (savedStateProvider != null) {
                return;
            }
            androidx.savedstate.SavedStateRegistry savedStateRegistry2 = savedStateRegistryOwner.getSavedStateRegistry();
            androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = (androidx.lifecycle.ViewModelStoreOwner) savedStateRegistryOwner;
            androidx.lifecycle.SavedStateHandlesProvider savedStateHandlesProvider = new androidx.lifecycle.SavedStateHandlesProvider(savedStateRegistry2, viewModelStoreOwner);
            androidx.savedstate.SavedStateRegistry savedStateRegistry3 = savedStateRegistryOwner.getSavedStateRegistry();
            savedStateRegistry3.registerSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) savedStateHandlesProvider);
            androidx.lifecycle.Lifecycle lifecycle2 = ((androidx.lifecycle.LifecycleOwner) savedStateRegistryOwner).getLifecycle();
            androidx.lifecycle.SavedStateHandleAttacher savedStateHandleAttacher = new androidx.lifecycle.SavedStateHandleAttacher(savedStateHandlesProvider);
            lifecycle2.addObserver((androidx.lifecycle.LifecycleObserver) savedStateHandleAttacher);
            return;
        }
        androidx.lifecycle.Lifecycle$State state3 = androidx.lifecycle.Lifecycle$State.CREATED;
        if (state != state3) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        androidx.savedstate.SavedStateRegistry savedStateRegistry4 = savedStateRegistryOwner.getSavedStateRegistry();
        androidx.savedstate.SavedStateRegistry$SavedStateProvider savedStateProvider2 = savedStateRegistry4.getSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider");
        if (savedStateProvider2 != null) {
            return;
        }
        androidx.savedstate.SavedStateRegistry savedStateRegistry5 = savedStateRegistryOwner.getSavedStateRegistry();
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner2 = (androidx.lifecycle.ViewModelStoreOwner) savedStateRegistryOwner;
        androidx.lifecycle.SavedStateHandlesProvider savedStateHandlesProvider2 = new androidx.lifecycle.SavedStateHandlesProvider(savedStateRegistry5, viewModelStoreOwner2);
        androidx.savedstate.SavedStateRegistry savedStateRegistry6 = savedStateRegistryOwner.getSavedStateRegistry();
        savedStateRegistry6.registerSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider", (androidx.savedstate.SavedStateRegistry$SavedStateProvider) savedStateHandlesProvider2);
        androidx.lifecycle.Lifecycle lifecycle3 = ((androidx.lifecycle.LifecycleOwner) savedStateRegistryOwner).getLifecycle();
        androidx.lifecycle.SavedStateHandleAttacher savedStateHandleAttacher2 = new androidx.lifecycle.SavedStateHandleAttacher(savedStateHandlesProvider2);
        lifecycle3.addObserver((androidx.lifecycle.LifecycleObserver) savedStateHandleAttacher2);
    }

    public static final androidx.lifecycle.SavedStateHandlesProvider getSavedStateHandlesProvider(androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner) {
        kotlin.jvm.internal.p.f((Object) savedStateRegistryOwner, "<this>");
        androidx.savedstate.SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
        androidx.savedstate.SavedStateRegistry$SavedStateProvider savedStateProvider = savedStateRegistry.getSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider");
        boolean flag = savedStateProvider instanceof androidx.lifecycle.SavedStateHandlesProvider;
        if (!flag) {
            if (0 == 0) {
                IllegalStateException illegalStateException = new IllegalStateException("enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call");
                throw illegalStateException;
            }
            return null;
        }
        androidx.lifecycle.SavedStateHandlesProvider savedStateHandlesProvider = (androidx.lifecycle.SavedStateHandlesProvider) savedStateProvider;
        if (savedStateHandlesProvider == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call");
            throw illegalStateException2;
        }
        return savedStateHandlesProvider;
    }

    public static final androidx.lifecycle.SavedStateHandlesVM getSavedStateHandlesVM(androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner) {
        kotlin.jvm.internal.p.f((Object) viewModelStoreOwner, "<this>");
        androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder();
        androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1 item = androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1.INSTANCE;
        Class type = androidx.lifecycle.SavedStateHandlesVM.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        initializerViewModelFactoryBuilder.addInitializer(kClass, (kotlin.jvm.functions.Function1) item);
        androidx.lifecycle.ViewModelProvider$Factory factory = initializerViewModelFactoryBuilder.build();
        androidx.lifecycle.ViewModelProvider viewModelProvider = new androidx.lifecycle.ViewModelProvider(viewModelStoreOwner, factory);
        androidx.lifecycle.ViewModel viewModel = viewModelProvider.get("androidx.lifecycle.internal.SavedStateHandlesVM", type);
        return (androidx.lifecycle.SavedStateHandlesVM) viewModel;
    }
}
