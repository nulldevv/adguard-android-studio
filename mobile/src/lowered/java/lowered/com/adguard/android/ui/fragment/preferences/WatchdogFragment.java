package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.WatchdogFragment */
public final class WatchdogFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$a; */
    public static Object r;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object o;
    /** LA2/b; */
    public Object p;
    public boolean q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.WatchdogFragment.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;)Z */
    public static int B(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) arg1).q;
        return iA0;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;)La1/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) arg1).G();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;)V */
    public static void D(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) arg1).H();
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;Ljava/lang/String;)Le7/n; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) arg1).K(arg2);
        return arg1;
    }

    /** G()La1/a; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.a.class);
        return o0;
    }

    /** F()Lo/a; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o.a.class);
        return o0;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.g5.k.a;
                    o3 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$b) o3).$init(o0);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = o2;
                    o2 = o3;
                    o3 = o6;
                    api.g5.k.i(o0, o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o14 = api.A2.a.$allocate();
                    i1 = api.e.l.Hs;
                    o2 = ((api.android.content.Context) o0).getText(i1);
                    i1 = api.e.l.Ds;
                    o3 = ((api.android.content.Context) o0).getText(i1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$d) o4).$init(self);
                    o5 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$e.e;
                    o6 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$f) o6).$init(self);
                    i12 = 736;
                    i13 = 0;
                    o13 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 1;
                    i11 = 0;
                    o11 = null;
                    o1 = o14;
                    ((api.A2.a) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, i10, i11, i12, o13);
                    o0 = api.f7.q.e(o14);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = api.A2.b.$allocate();
                    ((api.A2.b) o2).$init(o1, o0);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).p = o2;
                    return;
            }
        }
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).G();
                    i0 = ((api.a1.a) o0).P2();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).q;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$g) o1).$init(self, arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(i0, o1);
                    return;
            }
        }
    }

    /** K(Ljava/lang/String;)Le7/n; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i1 = api.N8.o.y(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.e7.n.$allocate();
                    o1 = api.java.lang.Boolean.TRUE;
                    ((api.e7.n) arg1).$init(o1, o0);
                    block = 9; continue;
                case 3:
                    arg1 = api.N8.o.m(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o1 = api.e7.n.$allocate();
                    i2 = 10;
                    i3 = 0;
                    o3 = null;
                    if (i2 > iA1) { block = 7; continue; }
                case 5:
                    i2 = 301;
                    if (iA1 >= i2) { block = 7; continue; }
                case 6:
                    i3 = 1;
                case 7:
                    o2 = api.java.lang.Boolean.valueOf(i3);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.e7.n) o1).$init(o2, arg1);
                    arg1 = o1;
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.e7.n.$allocate();
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.e7.n) arg1).$init(o1, o0);
                case 11:
                    return arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.Q1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).p = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).F();
                    i0 = ((api.o.a) o0).a();
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).q = i0;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).J(o0);
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).p;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.b) o0).c();
                case 4:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.U9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).o = arg2;
        iA2 = api.e.f.q7;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).G();
        iA2 = ((api.a1.a) arg2).I1();
        arg2 = api.java.lang.String.valueOf(iA2);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setText(arg2);
        api.kotlin.jvm.internal.p.d(arg1);
        arg2 = api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment$c) arg2).$init(self, arg1);
        ((api.p5.c) arg1).k(arg2);
        ((api.com.adguard.android.ui.fragment.preferences.WatchdogFragment) self).I();
        return;
    }
}
