package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvShareLogsFragment */
public final class TvShareLogsFragment {
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).j = o0;
        o0 = api.f4.e.$allocate();
        ((api.f4.e) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).k = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;Z)V */
    public static void n(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment.t(arg1, arg2, arg3);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment.u(arg1, arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) arg1).n;
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)Landroid/widget/Button; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) arg1).l;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;Z)V */
    public static void t(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.f.g(arg1);
                case 2:
                    return;
            }
        }
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        api.kotlin.jvm.internal.p.c(arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) arg1).v(arg2);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).r();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.h0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).k;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.f4.e) arg2).g(o0);
                    iA2 = api.e.e.r1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).l = arg2;
                    iA2 = api.e.e.u0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m = arg2;
                    iA2 = api.e.e.V0;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).n = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$a) arg2).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEndIconClickListener(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$b) arg2).$init(self);
                    api.T3.b.a(arg1, arg2);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).n;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) arg2).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEndIconClickListener(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$d) arg2).$init(self);
                    api.T3.b.a(arg1, arg2);
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).l;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg2 = api.G1.O.$allocate();
                    ((api.G1.O) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnFocusChangeListener(arg2);
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).l;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg2 = api.G1.P.$allocate();
                    ((api.G1.P) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 8:
                    return;
            }
        }
    }

    /** r()Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
        return o0;
    }

    /** s()Lcom/adguard/android/management/SupportManager; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.SupportManager.class);
        return o0;
    }

    /** v(Landroid/view/View;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    o2 = "";
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = o2;
                case 5:
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).n;
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).getTrimmedText();
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    i3 = ((api.java.lang.CharSequence) o0).length();
                    i4 = 1;
                    if (i3 != 0) { block = 15; continue; }
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    i0 = api.e.j.b4;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(i0, i4);
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) arg1).requestFocus();
                case 14:
                    return;
                case 15:
                    i3 = api.A2.u.f(o0);
                    if (i3 != 0) { block = 21; continue; }
                case 16:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    i0 = api.e.j.a4;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(i0, i4);
                case 18:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    ((api.android.view.View) arg1).requestFocus();
                case 20:
                    return;
                case 21:
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).m;
                    if (o3 == null) { block = 23; continue; }
                case 22:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).m();
                case 23:
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment) self).s();
                    o5 = api.com.adguard.android.management.SupportManager$FeedbackType.BugReport;
                    ((api.com.adguard.android.management.SupportManager) o3).j(o0, o2, i4, o5);
                    api.com.adguard.mobile.multikit.common.ui.extension.f.h(self);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o2, o0);
                    i3 = api.e.g.u;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "share logs result";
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
}
