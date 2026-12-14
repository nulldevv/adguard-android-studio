package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment */
public final class TvDialogPurchaseFragment {
    /** Lm6/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public Object k;
    /** LY3/a; */
    public Object l;
    /** Landroid/widget/ImageView; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$d) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.p.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).j = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).y();
        ((api.b2.p) arg1).f();
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment.B(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).k;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)LY3/a; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).l;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V */
    public static void v(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).z();
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V */
    public static void w(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).C();
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;Ljava/lang/String;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) arg1).D(arg2);
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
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
                    o0 = api.c4.f.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "navigate to tv about license";
                    i4 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(o2, i4);
                    o2 = api.m6.E.a;
                    i7 = 24;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0x4000000;
                    api.c4.f.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).y();
        o0 = ((api.b2.p) o0).g();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$a) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$b) o3).$init(o2);
        ((api.c4.h) o0).observe(o1, o3);
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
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
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).l;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.Y3.b) o1).a();
                case 4:
                    o1 = api.X3.g.$allocate();
                    ((api.X3.g) o1).$init(o0);
                    i0 = api.e.j.d2;
                    o0 = ((api.X3.b) o1).q(i0);
                    o0 = bridge.Runtime.cast(o0, api.X3.h.class);
                    i1 = api.e.d.l;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.X3.h$a.a(o0, i1, i2, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.X3.g.class);
                    i1 = 48;
                    o0 = ((api.X3.b) o0).o(i1);
                    o0 = bridge.Runtime.cast(o0, api.X3.g.class);
                    o1 = api.X3.i$c.a;
                    o0 = ((api.X3.b) o0).u(o1);
                    o0 = bridge.Runtime.cast(o0, api.X3.g.class);
                    o0 = ((api.X3.b) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Y3.a.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.Y3.b) o0).b();
                    o4 = o0;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).l = o4;
                    return;
            }
        }
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o9 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) o0).m;
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.c4.g.a;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o4 = o9;
                    o5 = arg1;
                    api.c4.g.d(o3, o4, o5, i6, i7, o8);
                    o10 = api.d4.a.a;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) o0).n;
                    o11 = new api.android.view.View[i2];
                    ((Object[]) o11)[i1] = o3;
                    o13 = new api.android.view.View[i2];
                    ((Object[]) o13)[i1] = o9;
                    i16 = 26;
                    i17 = 0;
                    o17 = null;
                    i12 = 0;
                    o12 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    api.d4.a.p(o10, o11, i12, o13, i14, o15, i16, o17);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.A;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Y3.b) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).l = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroy();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.i1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).m = arg2;
                    iA2 = api.e.e.c1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).n = arg2;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).A();
                    iA2 = api.e.e.S;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).k = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.G1.z.$allocate();
                    ((api.G1.z) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    return;
            }
        }
    }

    /** y()Lb2/p; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.p.class);
        return o0;
    }
}
