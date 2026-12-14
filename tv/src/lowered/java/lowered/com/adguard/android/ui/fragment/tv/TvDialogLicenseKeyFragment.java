package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment */
public final class TvDialogLicenseKeyFragment {
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public Object m;
    /** LF4/a; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$i) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$j) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.x.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).j = o0;
        o0 = api.f4.e.$allocate();
        ((api.f4.e) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).k = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).l;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getTrimmedText();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).x(arg2);
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment.B(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).m;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).l;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)LF4/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).n;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V */
    public static void w(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).D(arg2, arg3);
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).z();
        o0 = ((api.b2.x) o0).c();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$b) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$e) o3).$init(o2);
        ((api.c4.h) o0).observe(o1, o3);
        return;
    }

    /** C()LF4/a; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.F4.b.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.F4.b) o0).$init(o1);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.Ready;
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$f) o2).$init(self);
        o0 = ((api.F4.b) o0).a(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress;
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$g) o3).$init(self);
        o0 = ((api.F4.b) o0).a(o2, o3);
        o0 = ((api.F4.b) o0).c(o1);
        return o0;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V */
    public static void D(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(arg2, i0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).requestFocus();
                case 2:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).l;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.y;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).k;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.f4.e) arg2).g(o0);
                    iA2 = api.e.e.K0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getEditTextView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.android.text.InputFilter$AllCaps.$allocate();
                    ((api.android.text.InputFilter$AllCaps) o1).$init();
                    i2 = 1;
                    o2 = new api.android.text.InputFilter[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o1;
                    ((api.android.widget.TextView) o0).setFilters(o2);
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$c) o0).$init(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).setEndIconClickListener(o0);
                    api.kotlin.jvm.internal.p.c(arg2);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$d) o0).$init(self);
                    api.T3.b.a(arg2, o0);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).l = arg2;
                    iA2 = api.e.e.a0;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.class);
                    arg2 = api.G1.x.$allocate();
                    ((api.G1.x) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).m = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).C();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).n = arg1;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).A();
                    return;
            }
        }
    }

    /** x(Ljava/lang/String;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).y(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).n;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress;
                    ((api.F4.a) o0).a(o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).z();
                    ((api.b2.x) o0).b(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).m;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) arg1).k();
                case 7:
                    return;
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).l;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    i0 = api.e.j.S0;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).D(arg1, i0);
                case 10:
                    return;
            }
        }
    }

    /** y(Ljava/lang/String;)Z */
    public static int y(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.V7.o.y(arg1);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = " ";
                    iA1 = api.V7.o.P(arg1, o4, i2, i0, o3);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    return i1;
            }
        }
    }

    /** z()Lb2/x; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.x.class);
        return o0;
    }
}
