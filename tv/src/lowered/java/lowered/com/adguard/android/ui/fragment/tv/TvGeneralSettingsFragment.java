package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment */
public final class TvGeneralSettingsFragment {
    /** Lm6/g; */
    public Object e;
    /** Lm6/g; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).e = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$f) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).i = o0;
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment.k(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment.l(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment.j(arg1, arg2);
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)LM2/s; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) arg1).g();
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)LU0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) arg1).h();
        return arg1;
    }

    /** h()LU0/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).e;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.a.class);
        return o0;
    }

    /** j(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        api.kotlin.jvm.internal.p.c(arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) arg1).n(arg2);
        return;
    }

    /** k(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        api.kotlin.jvm.internal.p.c(arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) arg1).m(arg2);
        return;
    }

    /** l(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        api.kotlin.jvm.internal.p.c(arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) arg1).o(arg2);
        return;
    }

    /** g()LM2/s; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).i;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M2.s.class);
        return o0;
    }

    /** i(Lcom/adguard/android/storage/LogLevel;)I */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.j.o3;
                    block = 5; continue;
                case 3:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.j.p3;
                case 5:
                    return iA1;
            }
        }
    }

    /** m(Landroid/view/View;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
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
                    i3 = api.e.g.f;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "Advanced";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = arg1;
                    api.G3.d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** n(Landroid/view/View;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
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
                    i3 = api.e.g.i;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "Clear statistics";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = arg1;
                    api.G3.d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** o(Landroid/view/View;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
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
                    i3 = api.e.g.p;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "Logging level";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = arg1;
                    api.G3.d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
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
        iA3 = api.e.f.S;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = api.e.j.q3;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).h();
                    o1 = ((api.U0.a) o1).F();
                    i4 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).i(o1);
                    i1 = 0;
                    o1 = null;
                    o5 = new api.java.lang.Object[i1];
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.f.f(o3, i4, o5, o6, i7, o8);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i5 = 4;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.f.f(o1, i2, o3, o4, i5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(o1);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.H;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).h();
        i0 = ((api.U0.a) o0).i0();
        o1 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$d) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) arg2).k(i0, o1);
        i0 = api.e.e.d0;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).h();
        i1 = ((api.U0.a) o1).f();
        o2 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$b) o2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).k(i1, o2);
        i0 = api.e.e.D1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).h();
        i1 = ((api.U0.a) o1).m();
        o2 = api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$c) o2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o0).k(i1, o2);
        i0 = api.e.e.U;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o1 = api.G1.K.$allocate();
        ((api.G1.K) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o1);
        i0 = api.e.e.A;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o1 = api.G1.L.$allocate();
        ((api.G1.L) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o1);
        i0 = api.e.e.R0;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o0 = api.G1.M.$allocate();
        ((api.G1.M) o0).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment) self).j = arg1;
        ((api.android.view.View) arg2).requestFocus();
        return;
    }
}
