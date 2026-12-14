package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment */
public final class TvDialogDnsProvidersFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/widget/Button; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment$a) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).j = o0;
        return;
    }

    /** r(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsProvidersFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment.t(arg1, arg2, arg3);
        return;
    }

    /** s()Ls1/h; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.h.class);
        return o0;
    }

    /** t(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsProvidersFragment;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.f(arg2, arg3);
        o0 = api.c4.f.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) arg2).s();
        o2 = ((api.s1.h) arg1).s();
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.c4.f.m(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.k;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.h1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    iA2 = api.e.e.N;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).k = arg2;
                    o0 = api.c4.g.a;
                    api.kotlin.jvm.internal.p.c(o1);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).s();
                    o2 = ((api.s1.h) arg2).s();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.g.d(o0, o1, o2, i3, i4, o5);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).k;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.G1.s.$allocate();
                    ((api.G1.s) o0).$init(arg1, self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    return;
            }
        }
    }
}
