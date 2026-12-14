package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvHomeFragment */
public final class TvHomeFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$k) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$l) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.w.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).k = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)LB4/f; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).s();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).l;
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)Lb2/w; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).t();
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).u(arg2);
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;I)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).v(arg2);
        return;
    }

    /** s()LB4/f; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.f.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) o0).d();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.T;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
        ((api.b2.w) o0).t();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
        ((api.b2.w) o0).u();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
        ((api.b2.w) o0).s();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) arg2).$init(self, arg1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) o0).$init(self, arg1);
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).l = o0;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    arg1 = ((api.b2.w) arg1).o();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$d) o2).$init(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) arg2).$init(o2);
                    ((api.c4.h) arg1).observe(o0, arg2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    arg1 = ((api.b2.w) arg1).l();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.e(arg2, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$e) o0).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o2).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).l;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    arg2 = ((api.b2.w) arg2).k();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).e(arg2);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    arg1 = ((api.b2.w) arg1).m();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.e(arg2, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$f) o0).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o2).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    ((api.b2.w) arg1).r();
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    arg1 = ((api.b2.w) arg1).p();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.e(arg2, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$g) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o1).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o1);
                    return;
            }
        }
    }

    /** t()Lb2/w; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.w.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c4.f.a;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "expired_type_key";
                    ((api.android.os.Bundle) o3).putSerializable(o2, arg1);
                    arg1 = api.m6.E.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.f.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    ((api.b2.w) arg1).w();
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) arg1).finish();
                case 2:
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).t();
                    i0 = ((api.b2.w) o0).j();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o3, o0);
                    o7 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).m();
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "Stale integration update";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = arg1;
                    api.G3.d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }
}
