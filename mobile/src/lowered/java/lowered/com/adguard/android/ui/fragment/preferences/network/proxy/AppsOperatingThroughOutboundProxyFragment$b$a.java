package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) */
public final class AppsOperatingThroughOutboundProxyFragment$b$a {
    public String e;
    public String i;
    public boolean j;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment; */
    public Object k;
    /** LC5/a; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** LC5/a; */
    public Object n;
    /** LX4/a; */
    public Object o;
    public int p;

    /** <init>(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;LC5/a;Ljava/util/List;LC5/a;LX4/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).p = arg9;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lkotlin/jvm/functions/Function1;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(LC5/a;Lkotlin/jvm/functions/Function1;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "$openedHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg6);
                    arg6 = "$setMiddleIcon";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
                    arg6 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg6);
                    arg6 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg6);
                    arg6 = "$inGroupApps";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg6);
                    arg6 = ((api.C5.Holder) arg1).a();
                    arg6 = bridge.Runtime.cast(arg6, api.java.lang.Boolean.class);
                    iA5 = ((api.java.lang.Boolean) arg6).booleanValue();
                    o0 = ((api.C5.Holder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = i0 ^ 1;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) arg1).b(o0);
                    arg1 = ((api.C5.Holder) arg1).a();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.util.List) arg5).size();
                    ((api.N4.RecyclerAdapter$b) arg3).m(arg4, iA0);
                    block = 3; continue;
                case 2:
                    ((api.N4.RecyclerAdapter$b) arg3).d(arg4, arg5);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).t(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setSwitchTalkback(o0);
                    i0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).j;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).k;
                    i4 = api.e.l.Vf;
                    o5 = new api.java.lang.Object[i1];
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setMiddleNote(o0);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b) o5).$init(arg2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).l;
                    o0 = ((api.C5.Holder) o0).a();
                    ((api.kotlin.jvm.functions.Function1) o5).invoke(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).m;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d.class);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d) o4).l();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 4; continue;
                case 6:
                    o0 = api.f7.q.Q0(o3);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).k;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).o;
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.D(o3);
                    o0 = ((api.x5.MemCache) o3).i(o0);
                    o0 = bridge.Runtime.cast(o0, api.E5.Icon.class);
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.E5.Icon) o0).a();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.X4.ViewColorStrategyExtensions.f(o0, o4);
                    block = 11; continue;
                case 10:
                    o0 = o2;
                case 11:
                    i3 = 2;
                    api.p5.StartImage$a.b(arg2, o0, i1, i3, o2);
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).n;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).n;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).k;
                    i4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).p;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$a) o1).$init(o2, o3, i4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).u(i0, o1);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).l;
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).m;
                    o0 = api.a2.b.$allocate();
                    o3 = o0;
                    o6 = arg3;
                    o7 = arg1;
                    ((api.a2.b) o3).$init(o4, o5, o6, o7, o8);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).o;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
