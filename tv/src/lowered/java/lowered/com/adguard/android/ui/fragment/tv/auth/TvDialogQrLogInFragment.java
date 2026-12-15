package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvDialogQrLogInFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) */
public final class TvDialogQrLogInFragment {
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$e) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogQrLogInViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;)V */
    public static void r(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).dismiss();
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
        iA3 = api.e.f.B;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).getVm();
        ((api.b2.TvDialogQrLogInViewModel) o0).h();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).getVm();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = "STRATEGY_KEY";
                    o1 = ((api.android.os.Bundle) o1).getSerializable(o3);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    i3 = (o1 instanceof api.P1.LoginStrategy ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.P1.LoginStrategy.class);
                case 5:
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = api.P1.LoginStrategy.All;
                case 7:
                    ((api.b2.TvDialogQrLogInViewModel) o0).k(o2);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.e1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.e.i1;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.android.widget.ImageView.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).getVm();
        o0 = ((api.b2.TvDialogQrLogInViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$b) o2).$init(view, self, savedInstanceState);
        view = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$c) view).$init(o2);
        ((api.c4.RealTimeLiveData) o0).observe(o1, view);
        return;
    }

    /** s()Lb2/q; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogQrLogInViewModel.class);
        return o0;
    }
}
