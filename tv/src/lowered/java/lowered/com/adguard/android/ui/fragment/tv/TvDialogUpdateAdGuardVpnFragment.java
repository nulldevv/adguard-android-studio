package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogUpdateAdGuardVpnFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogUpdateAdGuardVpnFragment) */
public final class TvDialogUpdateAdGuardVpnFragment {
    /** Landroid/view/View; */
    public Object update;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.TvDialogFragment) self).$init();
        return;
    }

    /** r(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogUpdateAdGuardVpnFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogUpdateAdGuardVpnFragment.s(arg1, arg2, arg3);
        return;
    }

    /** s(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogUpdateAdGuardVpnFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    arg3 = "com.adguard.vpn";
                    arg1 = ((api.android.content.pm.PackageManager) arg1).getLaunchIntentForPackage(arg3);
                    ((api.G3.TvDialogFragment) arg2).dismiss();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) arg2).startActivity(arg1);
                case 4:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpdateAdGuardVpnFragment) self).update;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.w;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.X1;
        view = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = api.G1.I.$allocate();
        ((api.G1.I) savedInstanceState).$init(view, self);
        ((api.android.view.View) view).setOnClickListener(savedInstanceState);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpdateAdGuardVpnFragment) self).update = view;
        return;
    }
}
