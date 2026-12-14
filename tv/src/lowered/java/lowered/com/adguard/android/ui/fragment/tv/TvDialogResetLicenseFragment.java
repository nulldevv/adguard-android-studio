package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment */
public final class TvDialogResetLicenseFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$d) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.D.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        ((api.G3.b) arg1).n();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.G3.b) arg1).n();
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogResetLicenseFragment;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        arg4 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg4);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) arg1).u();
        ((api.b2.D) arg1).c();
        o0 = api.d4.a.a;
        api.kotlin.jvm.internal.p.c(arg2);
        api.kotlin.jvm.internal.p.c(arg3);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg2;
        o2 = arg3;
        api.d4.a.o(o0, o1, o2, o3, i4, o5);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.f0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.c1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    i0 = api.e.e.Z;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    i1 = api.e.e.R;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).l = o1;
                    i1 = api.e.e.X;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).k = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).l;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.G1.F.$allocate();
                    ((api.G1.F) o1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o1);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).k;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.G1.G.$allocate();
                    ((api.G1.G) o1).$init(self, o0, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o1);
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).u();
                    arg1 = ((api.b2.D) arg1).b();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$a) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment$b) o1).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o1);
                    return;
            }
        }
    }

    /** u()Lb2/D; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogResetLicenseFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.D.class);
        return o0;
    }
}
