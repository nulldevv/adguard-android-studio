package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment */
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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$e) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.u.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) arg1).s();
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
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.k0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.h1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = "license_key";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.c4.g.a;
                    api.kotlin.jvm.internal.p.c(o1);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).s();
                    o2 = ((api.b2.u) arg2).c(arg1);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.g.d(o0, o1, o2, i3, i4, o5);
                    return;
                case 5:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).s();
                    arg1 = ((api.b2.u) arg1).e();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$b) o0).$init(o1, self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment$c) o1).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).s();
                    ((api.b2.u) arg1).f();
                    return;
            }
        }
    }

    /** s()Lb2/u; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.u.class);
        return o0;
    }
}
