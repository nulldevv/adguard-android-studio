package lowered.com.adguard.android.ui.fragment.tv.auth;

/** com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment */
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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$e) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.q.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        ((api.G3.b) arg1).dismiss();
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
        iA3 = api.e.f.B;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).s();
        ((api.b2.q) o0).h();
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
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).s();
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
                    i3 = (o1 instanceof api.P1.b ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.P1.b.class);
                case 5:
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = api.P1.b.All;
                case 7:
                    ((api.b2.q) o0).k(o2);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.e1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.e.i1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).s();
        o0 = ((api.b2.q) o0).j();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$b) o2).$init(arg1, self, arg2);
        arg1 = api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$c) arg1).$init(o2);
        ((api.c4.h) o0).observe(o1, arg1);
        return;
    }

    /** s()Lb2/q; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.q.class);
        return o0;
    }
}
