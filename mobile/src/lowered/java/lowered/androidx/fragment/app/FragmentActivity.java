package lowered.androidx.fragment.app;

/** FragmentActivity.java (androidx.fragment.app.FragmentActivity) */
public final class FragmentActivity {
    public static final String LIFECYCLE_TAG = "android:support:lifecycle";
    public boolean mCreated;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object mFragmentLifecycleRegistry;
    /** Landroidx/fragment/app/FragmentController; */
    public Object mFragments;
    public boolean mResumed;
    public boolean mStopped;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.activity.ComponentActivity) self).$init();
        o0 = api.androidx.fragment.app.FragmentActivity$HostCallbacks.$allocate();
        ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) o0).$init(self);
        o0 = api.androidx.fragment.app.FragmentController.createController(o0);
        ((api.androidx.fragment.app.FragmentActivity) self).mFragments = o0;
        o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
        ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry = o0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentActivity) self).mStopped = i0;
        ((api.androidx.fragment.app.FragmentActivity) self).init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.activity.ComponentActivity) self).$init(arg1);
        oA1 = api.androidx.fragment.app.FragmentActivity$HostCallbacks.$allocate();
        ((api.androidx.fragment.app.FragmentActivity$HostCallbacks) oA1).$init(self);
        oA1 = api.androidx.fragment.app.FragmentController.createController(oA1);
        ((api.androidx.fragment.app.FragmentActivity) self).mFragments = oA1;
        oA1 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        ((api.androidx.lifecycle.LifecycleRegistry) oA1).$init(self);
        ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry = oA1;
        arg1 = 1;
        ((api.androidx.fragment.app.FragmentActivity) self).mStopped = arg1;
        ((api.androidx.fragment.app.FragmentActivity) self).init();
        return;
    }

    /** init()V */
    public static void init(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).getSavedStateRegistry();
        o1 = api.androidx.fragment.app.j.$allocate();
        ((api.androidx.fragment.app.j) o1).$init(self);
        o2 = "android:support:lifecycle";
        ((api.androidx.savedstate.SavedStateRegistry) o0).registerSavedStateProvider(o2, o1);
        o0 = api.androidx.fragment.app.k.$allocate();
        ((api.androidx.fragment.app.k) o0).$init(self);
        ((api.androidx.activity.ComponentActivity) self).addOnConfigurationChangedListener(o0);
        o0 = api.androidx.fragment.app.l.$allocate();
        ((api.androidx.fragment.app.l) o0).$init(self);
        ((api.androidx.activity.ComponentActivity) self).addOnNewIntentListener(o0);
        o0 = api.androidx.fragment.app.m.$allocate();
        ((api.androidx.fragment.app.m) o0).$init(self);
        ((api.androidx.activity.ComponentActivity) self).addOnContextAvailableListener(o0);
        return;
    }

    /** lambda$init$0()Landroid/os/Bundle; */
    public static Object lambda$init$0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).markFragmentsCreated();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        return o0;
    }

    /** lambda$init$1(Landroid/content/res/Configuration;)V */
    public static void lambda$init$1(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) arg1).noteStateNotSaved();
        return;
    }

    /** lambda$init$2(Landroid/content/Intent;)V */
    public static void lambda$init$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) arg1).noteStateNotSaved();
        return;
    }

    /** lambda$init$3(Landroid/content/Context;)V */
    public static void lambda$init$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentController) arg1).attachHost(o0);
        return;
    }

    /** m(Landroidx/fragment/app/FragmentActivity;Landroid/content/Context;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity) arg1).lambda$init$3(arg2);
        return;
    }

    /** markState(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle$State;)Z */
    public static int markState(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).getFragments();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o2 = ((api.androidx.fragment.app.Fragment) o1).getHost();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.fragment.app.Fragment) o1).getChildFragmentManager();
                    i2 = api.androidx.fragment.app.FragmentActivity.markState(o2, arg2);
                    i0 = i0 | i2;
                case 6:
                    o2 = ((api.androidx.fragment.app.Fragment) o1).mViewLifecycleOwner;
                    i3 = 1;
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o2).getLifecycle();
                    o2 = ((api.androidx.lifecycle.Lifecycle) o2).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i2 = ((api.androidx.lifecycle.Lifecycle$State) o2).isAtLeast(o4);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.fragment.app.Fragment) o1).mViewLifecycleOwner;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).setCurrentState(arg2);
                    i0 = i3;
                case 9:
                    o2 = ((api.androidx.fragment.app.Fragment) o1).mLifecycleRegistry;
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry) o2).getCurrentState();
                    o4 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i2 = ((api.androidx.lifecycle.Lifecycle$State) o2).isAtLeast(o4);
                    if (i2 == 0) { block = 1; continue; }
                case 10:
                    o0 = ((api.androidx.fragment.app.Fragment) o1).mLifecycleRegistry;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(arg2);
                    i0 = i3;
                    block = 1; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** n(Landroidx/fragment/app/FragmentActivity;Landroid/content/res/Configuration;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity) arg1).lambda$init$1(arg2);
        return;
    }

    /** o(Landroidx/fragment/app/FragmentActivity;)Landroid/os/Bundle; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentActivity) arg1).lambda$init$0();
        return arg1;
    }

    /** p(Landroidx/fragment/app/FragmentActivity;Landroid/content/Intent;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity) arg1).lambda$init$2(arg2);
        return;
    }

    /** dispatchFragmentsOnCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object dispatchFragmentsOnCreateView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        arg1 = ((api.androidx.fragment.app.FragmentController) o0).onCreateView(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$dump(arg1, arg2, arg3, arg4);
                    i0 = ((api.androidx.core.app.ComponentActivity) self).shouldDumpInternalState(arg4);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "Local FragmentActivity ";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = api.java.lang.System.identityHashCode(self);
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = " State:";
                    ((api.java.io.PrintWriter) arg3).println(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "  ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o1 = "mCreated=";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    i1 = ((api.androidx.fragment.app.FragmentActivity) self).mCreated;
                    ((api.java.io.PrintWriter) arg3).print$2(i1);
                    o1 = " mResumed=";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    i1 = ((api.androidx.fragment.app.FragmentActivity) self).mResumed;
                    ((api.java.io.PrintWriter) arg3).print$2(i1);
                    o1 = " mStopped=";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    i1 = ((api.androidx.fragment.app.FragmentActivity) self).mStopped;
                    ((api.java.io.PrintWriter) arg3).print$2(i1);
                    o1 = ((api.android.app.Activity) self).getApplication();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.androidx.loader.app.LoaderManager.getInstance(self);
                    ((api.androidx.loader.app.LoaderManager) o1).dump(o0, arg2, arg3, arg4);
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    o0 = ((api.androidx.fragment.app.FragmentController) o0).getSupportFragmentManager();
                    ((api.androidx.fragment.app.FragmentManager) o0).dump(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getSupportFragmentManager()Landroidx/fragment/app/FragmentManager; */
    public static Object getSupportFragmentManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        o0 = ((api.androidx.fragment.app.FragmentController) o0).getSupportFragmentManager();
        return o0;
    }

    /** getSupportLoaderManager()Landroidx/loader/app/LoaderManager; */
    public static Object getSupportLoaderManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.app.LoaderManager.getInstance(self);
        return o0;
    }

    /** markFragmentsCreated()V */
    public static void markFragmentsCreated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i0 = api.androidx.fragment.app.FragmentActivity.markState(o0, o1);
                    if (i0 != 0) { block = 0; continue; }
                case 1:
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).noteStateNotSaved();
        ((api.androidx.activity.ComponentActivity) self).$parent$onActivityResult(arg1, arg2, arg3);
        return;
    }

    /** onAttachFragment(Landroidx/fragment/app/Fragment;)V */
    public static void onAttachFragment(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentActivity) self).$parent$onCreate(arg1);
        arg1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        ((api.androidx.lifecycle.LifecycleRegistry) arg1).handleLifecycleEvent(o0);
        arg1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) arg1).dispatchCreate();
        return;
    }

    /** onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).dispatchFragmentsOnCreateView(arg1, arg2, arg3, arg4);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.app.Activity) self).$parent$onCreateView(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    return o0;
            }
        }
    }

    /** onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).dispatchFragmentsOnCreateView(o0, arg1, arg2, arg3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.app.Activity) self).$parent$onCreateView(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    return o0;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.app.Activity) self).$parent$onDestroy();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).dispatchDestroy();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        return;
    }

    /** onMenuItemSelected(ILandroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.ComponentActivity) self).$parent$onMenuItemSelected(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    i0 = 6;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    arg1 = ((api.androidx.fragment.app.FragmentController) oA1).dispatchContextItemSelected(arg2);
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.android.app.Activity) self).$parent$onPause();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).mResumed = i0;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).dispatchPause();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        return;
    }

    /** onPostResume()V */
    public static void onPostResume(Object self) throws Throwable {
        ((api.android.app.Activity) self).$parent$onPostResume();
        ((api.androidx.fragment.app.FragmentActivity) self).onResumeFragments();
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).noteStateNotSaved();
        ((api.androidx.activity.ComponentActivity) self).$parent$onRequestPermissionsResult(arg1, arg2, arg3);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).noteStateNotSaved();
        ((api.android.app.Activity) self).$parent$onResume();
        i0 = 1;
        ((api.androidx.fragment.app.FragmentActivity) self).mResumed = i0;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).execPendingActions();
        return;
    }

    /** onResumeFragments()V */
    public static void onResumeFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).dispatchResume();
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    ((api.androidx.fragment.app.FragmentController) o0).noteStateNotSaved();
                    ((api.android.app.Activity) self).$parent$onStart();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentActivity) self).mStopped = i0;
                    i0 = ((api.androidx.fragment.app.FragmentActivity) self).mCreated;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentActivity) self).mCreated = i0;
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    ((api.androidx.fragment.app.FragmentController) o0).dispatchActivityCreated();
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    ((api.androidx.fragment.app.FragmentController) o0).execPendingActions();
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
                    ((api.androidx.fragment.app.FragmentController) o0).dispatchStart();
                    return;
            }
        }
    }

    /** onStateNotSaved()V */
    public static void onStateNotSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).noteStateNotSaved();
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.android.app.Activity) self).$parent$onStop();
        i0 = 1;
        ((api.androidx.fragment.app.FragmentActivity) self).mStopped = i0;
        ((api.androidx.fragment.app.FragmentActivity) self).markFragmentsCreated();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragments;
        ((api.androidx.fragment.app.FragmentController) o0).dispatchStop();
        o0 = ((api.androidx.fragment.app.FragmentActivity) self).mFragmentLifecycleRegistry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        return;
    }

    /** setEnterSharedElementCallback(Landroidx/core/app/SharedElementCallback;)V */
    public static void setEnterSharedElementCallback(Object self, Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat.setEnterSharedElementCallback(self, arg1);
        return;
    }

    /** setExitSharedElementCallback(Landroidx/core/app/SharedElementCallback;)V */
    public static void setExitSharedElementCallback(Object self, Object arg1) throws Throwable {
        api.androidx.core.app.ActivityCompat.setExitSharedElementCallback(self, arg1);
        return;
    }

    /** startActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;I)V */
    public static void startActivityFromFragment(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).startActivityFromFragment(arg1, arg2, arg3, o0);
        return;
    }

    /** startActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void startActivityFromFragment$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    api.androidx.core.app.ActivityCompat.startActivityForResult(self, arg2, i0, arg4);
                    return;
                case 2:
                    ((api.androidx.fragment.app.Fragment) arg1).startActivityForResult(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** startIntentSenderFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void startIntentSenderFromFragment(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o8 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i3 = arg3;
                    if (i3 != i0) { block = 2; continue; }
                case 1:
                    o1 = self;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    i5 = arg5;
                    i6 = arg6;
                    i7 = arg7;
                    o8 = arg8;
                    api.androidx.core.app.ActivityCompat.startIntentSenderForResult(o1, o2, i3, o4, i5, i6, i7, o8);
                    return;
                case 2:
                    ((api.androidx.fragment.app.Fragment) arg1).startIntentSenderForResult(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
                    return;
            }
        }
    }

    /** supportFinishAfterTransition()V */
    public static void supportFinishAfterTransition(Object self) throws Throwable {
        api.androidx.core.app.ActivityCompat.finishAfterTransition(self);
        return;
    }

    /** supportInvalidateOptionsMenu()V */
    public static void supportInvalidateOptionsMenu(Object self) throws Throwable {
        ((api.androidx.activity.ComponentActivity) self).invalidateMenu();
        return;
    }

    /** supportPostponeEnterTransition()V */
    public static void supportPostponeEnterTransition(Object self) throws Throwable {
        api.androidx.core.app.ActivityCompat.postponeEnterTransition(self);
        return;
    }

    /** supportStartPostponedEnterTransition()V */
    public static void supportStartPostponedEnterTransition(Object self) throws Throwable {
        api.androidx.core.app.ActivityCompat.startPostponedEnterTransition(self);
        return;
    }

    /** validateRequestPermissionsRequestCode(I)V */
    public static void validateRequestPermissionsRequestCode(Object self, int arg1) throws Throwable {
        return;
    }
}
