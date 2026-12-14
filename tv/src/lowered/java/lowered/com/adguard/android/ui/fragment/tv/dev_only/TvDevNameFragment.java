package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment */
public final class TvDevNameFragment {
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object l;
    /** Landroid/widget/Button; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).j = o0;
        o0 = api.f4.e.$allocate();
        ((api.f4.e) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).k = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment.u(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;)Landroid/widget/Button; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) arg1).m;
        return arg1;
    }

    /** t()Lt/a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t.a.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) arg1).t();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) arg1).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    ((api.t.a) arg2).e(o0);
                    ((api.G3.b) arg1).n();
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).l;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.P;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).k;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.f4.e) arg2).g(o0);
                    iA2 = api.e.e.F0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).l = arg2;
                    iA2 = api.e.e.N;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).m = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).l;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).t();
                    arg2 = ((api.t.a) arg2).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setText(arg2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    api.T3.j.e(o0, l1, i3, i4, o5);
                case 3:
                    arg2 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment$a) arg2).$init(self);
                    api.T3.b.a(arg1, arg2);
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment) self).m;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg2 = api.I1.b.$allocate();
                    ((api.I1.b) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 6:
                    return;
            }
        }
    }
}
