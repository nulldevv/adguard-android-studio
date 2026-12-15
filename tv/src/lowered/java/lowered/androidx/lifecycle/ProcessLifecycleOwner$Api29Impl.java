package lowered.androidx.lifecycle;

/** ProcessLifecycleOwner.kt (androidx.lifecycle.ProcessLifecycleOwner$Api29Impl) */
public final class ProcessLifecycleOwner$Api29Impl {
    /** Landroidx/lifecycle/ProcessLifecycleOwner$Api29Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner$Api29Impl.$allocate();
        ((api.androidx.lifecycle.ProcessLifecycleOwner$Api29Impl) o0).$init();
        api.androidx.lifecycle.ProcessLifecycleOwner$Api29Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** registerActivityLifecycleCallbacks(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V */
    public static void registerActivityLifecycleCallbacks(Object activity, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        ((api.android.app.Activity) activity).registerActivityLifecycleCallbacks(callback);
        return;
    }
}
