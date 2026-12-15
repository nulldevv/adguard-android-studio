package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) */
public final class AppRulesFragment$b$a {
    public boolean e;
    /** Ljava/util/List; */
    public Object i;
    /** LC5/b; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object k;
    public String l;
    /** LI2/B$g; */
    public Object m;
    /** LX4/a; */
    public Object n;
    public int o;

    /** <init>(ZLjava/util/List;LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;LI2/B$g;LX4/a;I)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).o = arg8;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(ZLcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/view/View;)V */
    public static void a(int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(ZLcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/view/View;)V */
    public static void c(int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(arg2);
                    ((api.I2.FirewallAppRulesViewModel) oA0).j(arg3);
                    block = 3; continue;
                case 2:
                    oA0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(arg2);
                    ((api.I2.FirewallAppRulesViewModel) oA0).q(arg3);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDIIIIII;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$c) o0).$init(arg2);
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).e;
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).i;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g.class);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g) o2).j();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.Q0(o1);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).n;
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.D(o4);
                    o0 = api.X4.ViewColorStrategyExtensions.c(o4, o0, o5);
                    api.p5.StartImage$a.b(arg2, o0, i3, i2, o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).j;
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$a.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$a) o4).$init(arg3, arg1, o5);
                    ((api.C5.OptionalHolder) o0).e(o4);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).k;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).l;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).m;
                    api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.M(arg1, arg2, arg3, o0);
                    iA1 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, iA1, i3, i2, o1);
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$b.$allocate();
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).k;
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).o;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$b) arg1).$init(arg3, i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) arg2).setEndIconClickListener(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).k;
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).o;
                    o1 = api.i2.c.$allocate();
                    ((api.i2.c) o1).$init(iA1, arg3, i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
