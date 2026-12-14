package lowered.com.adguard.android.ui.fragment.preferences.network;

/** com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a */
public final class RoutingModeFragment$f$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    public int i;

    /** <init>(Lkotlin/jvm/internal/G;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;ILandroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;ILandroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    iA3 = (arg3 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    block = 3; continue;
                case 2:
                    arg3 = o0;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    oA1 = api.java.lang.String.valueOf(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setText(oA1);
                    o0 = arg3;
                case 5:
                    ((api.kotlin.jvm.internal.G) arg1).e = o0;
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a) self).e;
        i1 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a) self).i;
        o2 = api.Y1.d.$allocate();
        ((api.Y1.d) o2).$init(o0, i1);
        ((api.D4.s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.s.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
