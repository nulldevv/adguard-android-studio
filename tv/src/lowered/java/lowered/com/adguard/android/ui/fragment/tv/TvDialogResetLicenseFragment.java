package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogResetLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) */
public final class TvDialogResetLicenseFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object confirmButton;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object cancelButton;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvResetLicenseViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment.w(arg1, arg2, arg3, arg4);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment.v(arg1, arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;)V */
    public static void t(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg4);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) arg1).getVm();
        ((api.b2.TvResetLicenseViewModel) arg1).c();
        o0 = api.d4.Animation.a;
        api.kotlin.jvm.internal.Intrinsics.c(arg2);
        api.kotlin.jvm.internal.Intrinsics.c(arg3);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg2;
        o2 = arg3;
        api.d4.Animation.o(o0, o1, o2, o3, i4, o5);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).confirmButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.f0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.c1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    i0 = api.e.e.Z;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    i1 = api.e.e.R;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).cancelButton = o1;
                    i1 = api.e.e.X;
                    view = ((api.android.view.View) view).findViewById(i1);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).confirmButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).cancelButton;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o1 = api.G1.F.$allocate();
                    ((api.G1.F) o1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(o1);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).confirmButton;
                    if (view == null) { block = 4; continue; }
                case 3:
                    o1 = api.G1.G.$allocate();
                    ((api.G1.G) o1).$init(self, o0, savedInstanceState);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(o1);
                case 4:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).getVm();
                    view = ((api.b2.TvResetLicenseViewModel) view).b();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$a) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$b) o1).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    return;
            }
        }
    }

    /** u()Lb2/D; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvResetLicenseViewModel.class);
        return o0;
    }
}
