package lowered.androidx.fragment.app;

/** FragmentViewLifecycleOwner.java (androidx.fragment.app.FragmentViewLifecycleOwner) */
public final class FragmentViewLifecycleOwner {
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public Object mDefaultFactory;
    /** Landroidx/fragment/app/Fragment; */
    public Object mFragment;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object mLifecycleRegistry;
    /** Ljava/lang/Runnable; */
    public Object mRestoreViewSavedStateRunnable;
    /** Landroidx/savedstate/SavedStateRegistryController; */
    public Object mSavedStateRegistryController;
    /** Landroidx/lifecycle/ViewModelStore; */
    public Object mViewModelStore;

    /** <init>(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/ViewModelStore;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry = o0;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mSavedStateRegistryController = o0;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment = arg1;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mViewModelStore = arg2;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mRestoreViewSavedStateRunnable = arg3;
        return;
    }

    /** getDefaultViewModelCreationExtras()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object getDefaultViewModelCreationExtras(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).requireContext();
                    o0 = ((api.android.content.Context) o0).getApplicationContext();
                case 1:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.android.app.Application ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Application.class);
                    block = 6; continue;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o1 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).$init();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o2 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o2, o0);
                case 8:
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
                    o2 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, o2);
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, self);
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getArguments();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.DEFAULT_ARGS_KEY;
                    o2 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getArguments();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, o2);
                case 10:
                    return o1;
            }
        }
    }

    /** getDefaultViewModelProviderFactory()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object getDefaultViewModelProviderFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getDefaultViewModelProviderFactory();
                    o1 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mDefaultFactory;
                    i1 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mDefaultFactory = o0;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mDefaultFactory;
                    if (o0 != null) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).requireContext();
                    o0 = ((api.android.content.Context) o0).getApplicationContext();
                case 4:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    i1 = (o0 instanceof api.android.app.Application ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Application.class);
                    block = 9; continue;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 4; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    o1 = api.androidx.lifecycle.SavedStateViewModelFactory.$allocate();
                    o2 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o2).getArguments();
                    ((api.androidx.lifecycle.SavedStateViewModelFactory) o1).$init(o0, o2, o3);
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mDefaultFactory = o1;
                case 10:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mDefaultFactory;
                    return o0;
            }
        }
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).initialize();
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry;
        return o0;
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).initialize();
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mSavedStateRegistryController;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) o0).getSavedStateRegistry();
        return o0;
    }

    /** getViewModelStore()Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).initialize();
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mViewModelStore;
        return o0;
    }

    /** handleLifecycleEvent(Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void handleLifecycleEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(arg1);
        return;
    }

    /** initialize()V */
    public static void initialize$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry = o0;
                    o0 = api.androidx.savedstate.SavedStateRegistryController.create(self);
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mSavedStateRegistryController = o0;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performAttach();
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mRestoreViewSavedStateRunnable;
                    ((api.java.lang.Runnable) o0).run();
                case 2:
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** performRestore(Landroid/os/Bundle;)V */
    public static void performRestore(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mSavedStateRegistryController;
        ((api.androidx.savedstate.SavedStateRegistryController) o0).performRestore(arg1);
        return;
    }

    /** performSave(Landroid/os/Bundle;)V */
    public static void performSave(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mSavedStateRegistryController;
        ((api.androidx.savedstate.SavedStateRegistryController) o0).performSave(arg1);
        return;
    }

    /** setCurrentState(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void setCurrentState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) self).mLifecycleRegistry;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(arg1);
        return;
    }
}
