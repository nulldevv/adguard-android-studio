package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) */
public final class AppRulesFragment$e$a {
    /** Ljava/util/List; */
    public Object e;
    /** LC5/a; */
    public Object i;
    public String j;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object k;
    /** LX4/a; */
    public Object l;
    public int m;
    /** Ly4/b; */
    public Object n;

    /** <init>(Ljava/util/List;LC5/a;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;ILy4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).n = arg7;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(LC5/a;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = "$openedHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg7);
                    arg7 = "$setMiddleIcon";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg7);
                    arg7 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg7);
                    arg7 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg7);
                    arg7 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg7);
                    arg7 = "$inGroupApps";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, arg7);
                    arg7 = ((api.C5.Holder) arg1).a();
                    arg7 = bridge.Runtime.cast(arg7, api.java.lang.Boolean.class);
                    iA6 = ((api.java.lang.Boolean) arg7).booleanValue();
                    o0 = ((api.C5.Holder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = i0 ^ 1;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) arg1).b(o0);
                    arg1 = ((api.C5.Holder) arg1).a();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    iA0 = 0;
                    arg1 = null;
                    iA1 = 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA6 = api.e.e.h0;
                    api.p5.MiddleImage$a.a(arg3, iA6, i0, iA1, arg1);
                    iA0 = ((api.java.util.List) arg6).size();
                    ((api.N4.RecyclerAdapter$b) arg4).m(arg5, iA0);
                    block = 3; continue;
                case 2:
                    iA6 = api.e.e.k0;
                    api.p5.MiddleImage$a.a(arg3, iA6, i0, iA1, arg1);
                    ((api.N4.RecyclerAdapter$b) arg4).d(arg5, arg6);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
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
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$b) o3).$init(arg2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).e;
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i4 = 0;
                    o4 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f) o0).k();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).k;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).l;
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.D(o5);
                    o0 = api.X4.ViewColorStrategyExtensions.c(o5, o0, o6);
                    api.p5.StartImage$a.b(arg2, o0, i4, i2, o1);
                    block = 4; continue;
                case 3:
                    i0 = api.e.e.e0;
                    api.p5.StartImage$a.a(arg2, i0, i4, i2, o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).i;
                    o0 = ((api.C5.Holder) o0).a();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setMiddleTitle2(o0);
                    i0 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, i0, i4, i2, o1);
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).k;
                    i2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).m;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).n;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$a) o0).$init(o1, i2, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg2).setEndIconClickListener(o0);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).i;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).e;
                    o0 = api.i2.f.$allocate();
                    o1 = o0;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg1;
                    ((api.i2.f) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
