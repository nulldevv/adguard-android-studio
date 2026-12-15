package lowered.androidx.lifecycle;

/** ProcessLifecycleOwner.kt (androidx.lifecycle.ProcessLifecycleOwner$Companion) */
public final class ProcessLifecycleOwner$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ProcessLifecycleOwner$Companion) self).$init();
        return;
    }

    /** getTIMEOUT_MS$lifecycle_process_release$annotations()V */
    public static void getTIMEOUT_MS$lifecycle_process_release$annotations() throws Throwable {
        return;
    }

    /** get()Landroidx/lifecycle/LifecycleOwner; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.access$getNewInstance$cp();
        return o0;
    }

    /** init$lifecycle_process_release(Landroid/content/Context;)V */
    public static void init(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.access$getNewInstance$cp();
        ((api.androidx.lifecycle.ProcessLifecycleOwner) o0).attach(context);
        return;
    }
}
