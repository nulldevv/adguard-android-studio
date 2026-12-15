package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogRenewFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) */
public final class TvDialogRenewFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public Object checkLicenseButton;
    /** LY3/a; */
    public Object snack;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogRenewViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).j = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) arg1).getVm();
        ((api.b2.TvDialogRenewViewModel) arg1).g();
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).snack;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.Y3.SnackbarWrapper) o1).a();
                case 4:
                    o1 = api.X3.Snack.$allocate();
                    ((api.X3.Snack) o1).$init(o0);
                    i0 = api.e.j.d2;
                    o0 = ((api.X3.AbstractSnackBuilder) o1).q(i0);
                    o0 = bridge.Runtime.cast(o0, api.X3.SnackMessageBuilder.class);
                    i1 = api.e.d.l;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.X3.SnackMessageBuilder$a.a(o0, i1, i2, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    i1 = 48;
                    o0 = ((api.X3.AbstractSnackBuilder) o0).o(i1);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    o1 = api.X3.WidthStrategy$c.a;
                    o0 = ((api.X3.AbstractSnackBuilder) o0).u(o1);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    o0 = ((api.X3.AbstractSnackBuilder) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Y3.DefaultSnackbarWrapper.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.Y3.SnackbarWrapper) o0).b();
                    o4 = o0;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).snack = o4;
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment.A(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) arg1).checkLicenseButton;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)LY3/a; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) arg1).snack;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V */
    public static void v(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) arg1).y();
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V */
    public static void w(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) arg1).B();
        return;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.c4.Navigation.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "navigate to tv about license";
                    i4 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(o2, i4);
                    o2 = api.m6.Unit.a;
                    i7 = 24;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0x4000000;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).checkLicenseButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.D;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).snack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Y3.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).snack = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroy();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).getVm();
                    ((api.b2.TvDialogRenewViewModel) savedInstanceState).k();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).z(view);
                    iA2 = api.e.e.S;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).checkLicenseButton = view;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.G1.E.$allocate();
                    ((api.G1.E) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    return;
            }
        }
    }

    /** x()Lb2/s; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogRenewViewModel.class);
        return o0;
    }

    /** z(Landroid/view/View;)V */
    public static void z(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.e.i1;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        i1 = api.e.e.e1;
        view = ((api.android.view.View) view).findViewById(i1);
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment) self).getVm();
        o1 = ((api.b2.TvDialogRenewViewModel) o1).getConfigurationLiveData();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$a) o3).$init(self, o0, view);
        view = api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRenewFragment$b) view).$init(o3);
        ((api.c4.RealTimeLiveData) o1).observe(o2, view);
        return;
    }
}
