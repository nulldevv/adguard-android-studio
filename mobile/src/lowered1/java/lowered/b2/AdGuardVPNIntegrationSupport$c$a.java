package lowered.b2;

/** AdGuardVPNIntegrationSupport.kt (b2.a$c$a) */
public final class AdGuardVPNIntegrationSupport$c$a {
    /** Lb2/a$c$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.b2.AdGuardVPNIntegrationSupport$c$a.$allocate();
        ((api.b2.AdGuardVPNIntegrationSupport$c$a) o0).$init();
        api.b2.AdGuardVPNIntegrationSupport$c$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.b2.AdGuardVPNIntegrationSupport$c$a.c(arg1, arg2);
        return;
    }

    /** c(Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        iA1 = api.e.f.V5;
        arg2 = ((api.android.view.View) arg1).findViewById(iA1);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        i0 = api.e.e.U1;
        ((api.android.widget.ImageView) arg2).setImageResource(i0);
        iA1 = api.e.f.z9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA1);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        i0 = api.e.l.d1;
        ((api.android.widget.TextView) arg2).setText(i0);
        iA1 = api.e.f.m9;
        arg1 = ((api.android.view.View) arg1).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
        iA1 = api.e.l.a1;
        ((api.android.widget.TextView) arg1).setText(iA1);
        return;
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.b2.e.$allocate();
        ((api.b2.e) o0).$init();
        ((api.D4.ViewConfiguration$s) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.b2.AdGuardVPNIntegrationSupport$c$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
