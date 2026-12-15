package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAdGuardVpnQrFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) */
public final class TvDialogAdGuardVpnQrFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAdGuardVpnQrFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$e) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogAdGuardVpnQrViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).j = o0;
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.m;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.h1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.ImageView.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).getVm();
                    savedInstanceState = ((api.b2.TvDialogAdGuardVpnQrViewModel) savedInstanceState).a();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$b) o1).$init(view);
                    view = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$c) view).$init(o1);
                    ((api.c4.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).getVm();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "tv-adguard-vpn-download-url";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o0);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    savedInstanceState = null;
                case 3:
                    ((api.b2.TvDialogAdGuardVpnQrViewModel) view).b(savedInstanceState);
                    return;
            }
        }
    }

    /** r()Lb2/g; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAdGuardVpnQrViewModel.class);
        return o0;
    }
}
