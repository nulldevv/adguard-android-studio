package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment */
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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$e) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.g.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.m;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.h1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).r();
                    arg2 = ((api.b2.g) arg2).a();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$b) o1).$init(arg1);
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment$c) arg1).$init(o1);
                    ((api.c4.h) arg2).observe(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).r();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = "tv-adguard-vpn-download-url";
                    arg2 = ((api.android.os.BaseBundle) arg2).getString(o0);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.b2.g) arg1).b(arg2);
                    return;
            }
        }
    }

    /** r()Lb2/g; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAdGuardVpnQrFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.g.class);
        return o0;
    }
}
