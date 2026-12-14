package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a */
public final class DevOnlyFragment$g$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$editInput";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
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
                    arg2 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment.J(arg2);
                    arg2 = ((api.v.a) arg2).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setText(arg2);
                    o0 = arg3;
                case 5:
                    ((api.kotlin.jvm.internal.G) arg1).e = o0;
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a) self).i;
        o2 = api.W1.g0.$allocate();
        ((api.W1.g0) o2).$init(o0, o1);
        ((api.D4.s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.s.class);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
