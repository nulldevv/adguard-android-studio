package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogUpgradeLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) */
public final class TvDialogUpgradeLicenseFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$e) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogUpgradeLicenseViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;)Lb2/u; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) arg1).getVm();
        return arg1;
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
        iA3 = api.e.f.k0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.h1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    o1 = view;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = "license_key";
                    view = ((api.android.os.BaseBundle) view).getString(savedInstanceState);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    if (view == null) { block = 5; continue; }
                case 4:
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).getVm();
                    o2 = ((api.b2.TvDialogUpgradeLicenseViewModel) savedInstanceState).c(view);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                    return;
                case 5:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).getVm();
                    view = ((api.b2.TvDialogUpgradeLicenseViewModel) view).e();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$b) o0).$init(o1, self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$c) o1).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).getVm();
                    ((api.b2.TvDialogUpgradeLicenseViewModel) view).f();
                    return;
            }
        }
    }

    /** s()Lb2/u; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogUpgradeLicenseViewModel.class);
        return o0;
    }
}
