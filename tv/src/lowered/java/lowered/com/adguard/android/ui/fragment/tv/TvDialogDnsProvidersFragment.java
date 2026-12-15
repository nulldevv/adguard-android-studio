package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsProvidersFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) */
public final class TvDialogDnsProvidersFragment {
    /** Lm6/g; */
    public Object links;
    /** Landroid/widget/Button; */
    public Object button;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment$a) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).links = o0;
        return;
    }

    /** r(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsProvidersFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment.t(arg1, arg2, arg3);
        return;
    }

    /** s()Ls1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).links;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.Links.class);
        return o0;
    }

    /** t(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsProvidersFragment;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        o0 = api.c4.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) arg2).getLinks();
        o2 = ((api.s1.Links) arg1).s();
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.c4.Navigation.m(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).button;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.k;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.h1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o1 = savedInstanceState;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    iA2 = api.e.e.N;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).button = savedInstanceState;
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).getLinks();
                    o2 = ((api.s1.Links) savedInstanceState).s();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment) self).button;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.G1.s.$allocate();
                    ((api.G1.s) o0).$init(view, self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    return;
            }
        }
    }
}
