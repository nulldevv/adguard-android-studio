package lowered.com.adguard.android.ui.fragment.tv.protection;

/** com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment */
public final class TvDnsProtectionFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Lm6/g; */
    public Object l;
    /** Ljava/util/ArrayList; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.e) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$h) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$i) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.v.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).k = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$f) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).l = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).m = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)Lb2/v; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).s();
        return arg1;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;LF1/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).u(arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;LF1/b;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).v(arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V */
    public static void p(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).w(arg2, arg3);
        return;
    }

    /** q()Lp2/e; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** r()LB4/f; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.f.class);
        return o0;
    }

    /** u(LF1/a;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv-add-dns-server";
        i2 = 1;
        ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
        o1 = ((api.F1.a) arg1).b();
        o2 = "tv-add-dns-server-name";
        ((api.android.os.BaseBundle) o0).putString(o2, o1);
        o1 = "tv-add-server-address";
        arg1 = ((api.F1.a) arg1).a();
        ((api.android.os.BaseBundle) o0).putString(o1, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).x(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).q();
        o0 = api.F1.a.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        ((api.p2.e) arg1).e(o0);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)V */
    public static void y(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) arg1).x(arg2, arg3);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.R;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).q();
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).m;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).s();
        ((api.b2.v) o0).i();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).m;
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).q();
        o6 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$b) o6).$init(self);
        o2 = api.F1.a.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        i3 = 1;
        i4 = 1;
        i5 = 1;
        o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).m;
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).q();
        o6 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$c) o6).$init(self);
        o2 = api.F1.b.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).t(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).s();
        ((api.b2.v) arg1).i();
        return;
    }

    /** s()Lb2/v; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.v.class);
        return o0;
    }

    /** t(Landroid/view/View;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        i0 = api.e.e.q1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o3 = o0;
        o3 = bridge.Runtime.cast(o3, api.android.widget.ScrollView.class);
        i0 = api.e.e.e1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o2 = o0;
        o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.e.I;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o5 = o0;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        i0 = api.e.e.p0;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o6 = o0;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).s();
        o0 = ((api.b2.v) o0).g();
        o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(o8, o1);
        o9 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a.$allocate();
        o1 = o9;
        o4 = arg1;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) o1).$init(o2, o3, o4, o5, o6, o7);
        arg1 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$d) arg1).$init(o9);
        ((api.c4.h) o0).observe(o8, arg1);
        return;
    }

    /** v(LF1/b;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv-add-dns-server";
        i2 = 1;
        ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).s();
        arg1 = ((api.F1.b) arg1).a();
        arg1 = ((api.b2.v) o1).f(arg1);
        o1 = "tv-add-server-address";
        ((api.android.os.BaseBundle) o0).putString(o1, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).x(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).q();
        o0 = api.F1.b.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        ((api.p2.e) arg1).e(o0);
        return;
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.b2.v$c$a ? 1 : 0);
                    o1 = ")";
                    o2 = " (";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.b2.v$c$a.class);
                    o0 = ((api.b2.v$c$a) arg2).a();
                    o0 = ((api.L2.b) o0).b();
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.b2.v$c$a) arg2).a();
                    arg2 = ((api.L2.b) arg2).c();
                    iA2 = api.F1.c.a(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 2:
                    i0 = (arg2 instanceof api.b2.v$c$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.b2.v$c$b.class);
                    o0 = ((api.b2.v$c$b) arg2).a();
                    o3 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment) self).r();
                    o0 = ((api.L2.a) o0).e(o3);
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.b2.v$c$b) arg2).b();
                    arg2 = ((api.L2.b) arg2).c();
                    iA2 = api.F1.c.a(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 4:
                    o0 = api.b2.v$c$c.a;
                    iA2 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.j.a3;
                    arg2 = ((api.android.content.Context) arg2).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                case 6:
                    i1 = api.e.j.Z2;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.f.f(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(arg2);
                    return;
                case 7:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Landroid/os/Bundle;Landroid/view/View;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o2, o0);
                    i3 = api.e.g.n;
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    o0 = "dns_servers_list";
                    i4 = 0;
                    o4 = null;
                    o5 = arg1;
                    o6 = arg2;
                    api.G3.d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }
}
