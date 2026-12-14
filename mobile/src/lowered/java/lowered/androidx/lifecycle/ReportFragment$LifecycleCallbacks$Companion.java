package lowered.androidx.lifecycle;

/** androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion */
public final class ReportFragment$LifecycleCallbacks$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion) self).$init();
        return;
    }

    /** registerIn(Landroid/app/Activity;)V */
    public static void registerIn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.lifecycle.ReportFragment$LifecycleCallbacks.$allocate();
        ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks) o0).$init();
        api.androidx.lifecycle.g.a(arg1, o0);
        return;
    }
}
