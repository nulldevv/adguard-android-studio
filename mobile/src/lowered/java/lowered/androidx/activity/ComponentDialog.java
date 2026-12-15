package lowered.androidx.activity;

/** ComponentDialog.kt (androidx.activity.ComponentDialog) */
public final class ComponentDialog {
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object _lifecycleRegistry;
    /** Landroidx/activity/OnBackPressedDispatcher; */
    public Object onBackPressedDispatcher;
    /** Landroidx/savedstate/SavedStateRegistryController; */
    public Object savedStateRegistryController;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.androidx.activity.ComponentDialog) self).$init(arg1, i2, i0, o1);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object context, int themeResId) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.android.app.Dialog) self).$init(context, themeResId);
        context = api.androidx.savedstate.SavedStateRegistryController.Companion;
        context = ((api.androidx.savedstate.SavedStateRegistryController$Companion) context).create(self);
        ((api.androidx.activity.ComponentDialog) self).savedStateRegistryController = context;
        context = api.androidx.activity.OnBackPressedDispatcher.$allocate();
        oA2 = api.androidx.activity.g.$allocate();
        ((api.androidx.activity.g) oA2).$init(self);
        ((api.androidx.activity.OnBackPressedDispatcher) context).$init(oA2);
        ((api.androidx.activity.ComponentDialog) self).onBackPressedDispatcher = context;
        return;
    }

    /** <init>(Landroid/content/Context;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                case 2:
                    ((api.androidx.activity.ComponentDialog) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Landroidx/activity/ComponentDialog;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.activity.ComponentDialog.onBackPressedDispatcher$lambda$1(arg1);
        return;
    }

    /** getLifecycleRegistry()Landroidx/lifecycle/LifecycleRegistry; */
    public static Object getLifecycleRegistry(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentDialog) self)._lifecycleRegistry;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
                    ((api.androidx.activity.ComponentDialog) self)._lifecycleRegistry = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** getOnBackPressedDispatcher$annotations()V */
    public static void getOnBackPressedDispatcher$annotations() throws Throwable {
        return;
    }

    /** onBackPressedDispatcher$lambda$1(Landroidx/activity/ComponentDialog;)V */
    public static void onBackPressedDispatcher$lambda$1(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.android.app.Dialog) arg1).$parent$onBackPressed();
        return;
    }

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addContentView(Object self, Object view, Object params) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        ((api.android.app.Dialog) self).$parent$addContentView(view, params);
        return;
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentDialog) self).getLifecycleRegistry();
        return o0;
    }

    /** getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher; */
    public static Object getOnBackPressedDispatcher(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentDialog) self).onBackPressedDispatcher;
        return o0;
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentDialog) self).savedStateRegistryController;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) o0).getSavedStateRegistry();
        return o0;
    }

    /** initializeViewTreeOwners()V */
    public static void initializeViewTreeOwners(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.app.Dialog) self).getWindow();
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        o0 = ((api.android.view.Window) o0).getDecorView();
        o1 = "window!!.decorView";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.lifecycle.ViewTreeLifecycleOwner.set(o0, self);
        o0 = ((api.android.app.Dialog) self).getWindow();
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.activity.ViewTreeOnBackPressedDispatcherOwner.set(o0, self);
        o0 = ((api.android.app.Dialog) self).getWindow();
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(o0, self);
        return;
    }

    /** onBackPressed()V */
    public static void onBackPressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentDialog) self).onBackPressedDispatcher;
        ((api.androidx.activity.OnBackPressedDispatcher) o0).onBackPressed();
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Dialog) self).$parent$onCreate(savedInstanceState);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.activity.ComponentDialog) self).onBackPressedDispatcher;
                    o1 = api.androidx.activity.f.a(self);
                    o2 = "onBackInvokedDispatcher";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.androidx.activity.OnBackPressedDispatcher) o0).setOnBackInvokedDispatcher(o1);
                case 2:
                    o0 = ((api.androidx.activity.ComponentDialog) self).savedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performRestore(savedInstanceState);
                    savedInstanceState = ((api.androidx.activity.ComponentDialog) self).getLifecycleRegistry();
                    o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                    ((api.androidx.lifecycle.LifecycleRegistry) savedInstanceState).handleLifecycleEvent(o0);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Bundle; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.app.Dialog) self).$parent$onSaveInstanceState();
        o1 = "super.onSaveInstanceState()";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = ((api.androidx.activity.ComponentDialog) self).savedStateRegistryController;
        ((api.androidx.savedstate.SavedStateRegistryController) o1).performSave(o0);
        return o0;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.app.Dialog) self).$parent$onStart();
        o0 = ((api.androidx.activity.ComponentDialog) self).getLifecycleRegistry();
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.activity.ComponentDialog) self).getLifecycleRegistry();
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        i0 = 0;
        o0 = null;
        ((api.androidx.activity.ComponentDialog) self)._lifecycleRegistry = o0;
        ((api.android.app.Dialog) self).$parent$onStop();
        return;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int layoutResID) throws Throwable {
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        ((api.android.app.Dialog) self).$parent$setContentView(layoutResID);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView2(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        ((api.android.app.Dialog) self).$parent$setContentView(view);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView3(Object self, Object view, Object params) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        ((api.android.app.Dialog) self).$parent$setContentView(view, params);
        return;
    }
}
