package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentActivity$HostCallbacks */
public final class FragmentActivity$HostCallbacks {
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentHostCallback) self).$init(arg1);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void addMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addMenuProvider(arg1);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;)V */
    public static void addMenuProvider$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addMenuProvider(arg1, arg2);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V */
    public static void addMenuProvider$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addMenuProvider(arg1, arg2, arg3);
        return;
    }

    /** addOnConfigurationChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnConfigurationChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addOnConfigurationChangedListener(arg1);
        return;
    }

    /** addOnMultiWindowModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnMultiWindowModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addOnMultiWindowModeChangedListener(arg1);
        return;
    }

    /** addOnPictureInPictureModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnPictureInPictureModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addOnPictureInPictureModeChangedListener(arg1);
        return;
    }

    /** addOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public static void addOnTrimMemoryListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).addOnTrimMemoryListener(arg1);
        return;
    }

    /** getActivityResultRegistry()Landroidx/activity/result/ActivityResultRegistry; */
    public static Object getActivityResultRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.androidx.activity.ComponentActivity) o0).getActivityResultRegistry();
        return o0;
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.androidx.fragment.app.FragmentActivity) o0).mFragmentLifecycleRegistry;
        return o0;
    }

    /** getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher; */
    public static Object getOnBackPressedDispatcher(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.androidx.activity.ComponentActivity) o0).getOnBackPressedDispatcher();
        return o0;
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.androidx.activity.ComponentActivity) o0).getSavedStateRegistry();
        return o0;
    }

    /** getViewModelStore()Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.androidx.activity.ComponentActivity) o0).getViewModelStore();
        return o0;
    }

    /** invalidateMenu()V */
    public static void invalidateMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).invalidateMenu();
        return;
    }

    /** onAttachFragment(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onAttachFragment(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.fragment.app.FragmentActivity) arg1).onAttachFragment(arg2);
        return;
    }

    /** onDump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void onDump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.fragment.app.FragmentActivity) o0).dump(arg1, arg2, arg3, arg4);
        return;
    }

    /** onFindViewById(I)Landroid/view/View; */
    public static Object onFindViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        oA1 = ((api.android.app.Activity) o0).findViewById(arg1);
        return oA1;
    }

    /** onGetHost()Landroidx/fragment/app/FragmentActivity; */
    public static Object onGetHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        return o0;
    }

    /** onGetHost()Ljava/lang/Object; */
    public static Object onGetHost$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).onGetHost();
        return o0;
    }

    /** onGetLayoutInflater()Landroid/view/LayoutInflater; */
    public static Object onGetLayoutInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.android.app.Activity) o0).getLayoutInflater();
        o1 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        o0 = ((api.android.view.LayoutInflater) o0).cloneInContext(o1);
        return o0;
    }

    /** onGetWindowAnimations()I */
    public static int onGetWindowAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.view.Window) o0).getAttributes();
                    i0 = ((api.android.view.WindowManager$LayoutParams) o0).windowAnimations;
                case 3:
                    return i0;
            }
        }
    }

    /** onHasView()Z */
    public static int onHasView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.Window) o0).peekDecorView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** onHasWindowAnimations()Z */
    public static int onHasWindowAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
                    o0 = ((api.android.app.Activity) o0).getWindow();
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

    /** onShouldSaveFragmentState(Landroidx/fragment/app/Fragment;)Z */
    public static int onShouldSaveFragmentState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        iA1 = ((api.android.app.Activity) arg1).isFinishing();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** onShouldShowRequestPermissionRationale(Ljava/lang/String;)Z */
    public static int onShouldShowRequestPermissionRationale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        iA1 = api.androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(o0, arg1);
        return iA1;
    }

    /** onSupportInvalidateOptionsMenu()V */
    public static void onSupportInvalidateOptionsMenu(Object self) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).invalidateMenu();
        return;
    }

    /** removeMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void removeMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).removeMenuProvider(arg1);
        return;
    }

    /** removeOnConfigurationChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnConfigurationChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).removeOnConfigurationChangedListener(arg1);
        return;
    }

    /** removeOnMultiWindowModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnMultiWindowModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).removeOnMultiWindowModeChangedListener(arg1);
        return;
    }

    /** removeOnPictureInPictureModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnPictureInPictureModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).removeOnPictureInPictureModeChangedListener(arg1);
        return;
    }

    /** removeOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnTrimMemoryListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) self).this$0;
        ((api.androidx.activity.ComponentActivity) o0).removeOnTrimMemoryListener(arg1);
        return;
    }
}
