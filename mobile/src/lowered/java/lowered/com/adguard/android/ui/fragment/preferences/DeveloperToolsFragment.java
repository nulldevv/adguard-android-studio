package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment */
public final class DeveloperToolsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a; */
    public static Object u;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** Le7/g; */
    public Object p;
    /** Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow; */
    public Object q;
    /** LO2/l; */
    public Object r;
    /** LN4/Q; */
    public Object s;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.u = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a0.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a0) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b0) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c0) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o4 = api.I2.s.class;
        o4 = api.kotlin.jvm.internal.H.b(o4);
        o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d0) o5).$init(o2);
        o6 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e0) o6).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o4, o5, o6, o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f0) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g0) o2).$init(self);
        o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h0) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.N2.b.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i0) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Z) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).n = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$X.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$X) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).o = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Y) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).p = o0;
        o0 = api.com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.$allocate();
        o1 = api.p2.b$b.i;
        ((api.com.adguard.android.ui.preferences.catalog.flows.FileExportFlow) o0).$init(self, o1);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).q = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LI2/s$b;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).N(arg2);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).s;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lp0/a; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).Q();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).q;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).t;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LI2/s; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).R();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V */
    public static void I(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).T();
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LN4/Q;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).s = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).U(arg2, arg3);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).V(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).W(arg2);
        return;
    }

    /** Q()Lp0/a; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.a.class);
        return o0;
    }

    /** S(Le7/g;)LN2/a; */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.e7.g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.N2.a.class);
        return arg1;
    }

    /** U(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object U(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U) o3).$init(arg2, self);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        arg1 = api.N4.K.c(o0, i1, o2, o3, i4, o5);
        return arg1;
    }

    /** N(LI2/s$b;)Ljava/util/List; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    o8 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o9 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i0 = api.e.l.tz;
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$p) o1).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o9).$init(o6, i0, o1);
                    o10 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i0 = api.e.l.gz;
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$z) o1).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o10).$init(o6, i0, o1);
                    o11 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i0 = api.e.l.nz;
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$A) o1).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o11).$init(o6, i0, o1);
                    o12 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).p();
                    i3 = api.e.l.vz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$C) o5).$init(o6);
                    o0 = o12;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o13 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).a();
                    i3 = api.e.l.ez;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$D) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$E) o5).$init(o6);
                    o0 = o13;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o14 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).n();
                    i3 = api.e.l.uz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$F) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$G) o5).$init(o6);
                    o0 = o14;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o15 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).c();
                    i3 = api.e.l.fz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g) o5).$init(o7, o6, o8);
                    o0 = o15;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o16 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).e();
                    i3 = api.e.l.jz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i) o5).$init(o6);
                    o0 = o16;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o17 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).d();
                    i3 = api.e.l.iz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$j) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$k) o5).$init(o6);
                    o0 = o17;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o18 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).f();
                    i3 = api.e.l.kz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$l) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$m) o5).$init(o6);
                    o0 = o18;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o19 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).i();
                    i3 = api.e.l.oz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$n) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$o) o5).$init(o7, o6);
                    o0 = o19;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o20 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).g();
                    i3 = api.e.l.wz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$q) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$r) o5).$init(o7, o6);
                    o0 = o20;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b.$allocate();
                    i0 = api.e.l.rz;
                    o1 = ((api.I2.s$b) arg1).k();
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s) o2).$init(o6, o8, o7);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b) o5).$init(o6, i0, o1, o2);
                    o8 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i0 = api.e.l.lz;
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$t) o1).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o8).$init(o6, i0, o1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e.$allocate();
                    i0 = ((api.I2.s$b) arg1).q();
                    i1 = api.e.l.hz;
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$u) o2).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e) o4).$init(o6, i0, i1, o2);
                    o21 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.s$b) arg1).m();
                    i3 = api.e.l.sz;
                    o7 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$v) o7).$init(o6);
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$w) o1).$init(o6);
                    o0 = o21;
                    o22 = o1;
                    o1 = self;
                    o23 = o4;
                    o4 = o7;
                    o7 = o5;
                    o5 = o22;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i1 = api.e.l.pz;
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$x) o2).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o0).$init(o6, i1, o2);
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i2 = api.e.l.mz;
                    o3 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$y) o3).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o1).$init(o6, i2, o3);
                    i2 = 18;
                    o2 = new api.N4.S[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o9;
                    i3 = 1;
                    ((Object[]) o2)[i3] = o10;
                    i3 = 2;
                    ((Object[]) o2)[i3] = o11;
                    i3 = 3;
                    ((Object[]) o2)[i3] = o12;
                    i3 = 4;
                    ((Object[]) o2)[i3] = o13;
                    i3 = 5;
                    ((Object[]) o2)[i3] = o14;
                    i3 = 6;
                    ((Object[]) o2)[i3] = o15;
                    i3 = 7;
                    ((Object[]) o2)[i3] = o16;
                    i3 = 8;
                    ((Object[]) o2)[i3] = o17;
                    i3 = 9;
                    ((Object[]) o2)[i3] = o18;
                    i3 = 10;
                    ((Object[]) o2)[i3] = o19;
                    i3 = 11;
                    ((Object[]) o2)[i3] = o20;
                    i3 = 12;
                    ((Object[]) o2)[i3] = o7;
                    i3 = 13;
                    ((Object[]) o2)[i3] = o8;
                    i3 = 14;
                    ((Object[]) o2)[i3] = o23;
                    i3 = 15;
                    ((Object[]) o2)[i3] = o21;
                    i3 = 16;
                    ((Object[]) o2)[i3] = o0;
                    i0 = 17;
                    ((Object[]) o2)[i0] = o1;
                    o0 = api.f7.q.p(o2);
                    return o0;
            }
        }
    }

    /** O()Ll4/c; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).p;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.c.class);
        return o0;
    }

    /** P()LN2/b; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.N2.b.class);
        return o0;
    }

    /** R()LI2/s; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.s.class);
        return o0;
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    i0 = ((api.N2.b) o0).j0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    o0 = ((api.N2.b) o0).L();
                    i1 = ((api.O2.j) o0).b();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.O2.j) o0).a();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    o0 = ((api.O2.j) o0).a();
                    api.kotlin.jvm.internal.p.d(o0);
                    o4 = ((api.O2.c) o0).f();
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$R.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$R) o5).$init(self);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    api.b2.x.l(o1, o2, o3, o4, o5, o6);
                    return;
                case 7:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).r;
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.O2.j) o0).e();
                    i1 = (o1 instanceof api.O2.k$l ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.O2.j) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$S.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$S) o5).$init(self);
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.b2.x.l(o1, o2, o3, o4, o5, o6);
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).r = o0;
                case 13:
                    return;
            }
        }
    }

    /** V(Ljava/lang/String;Landroid/view/View;)V */
    public static void V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$V.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$V) o4).$init(self, arg2);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$W.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$W) o5).$init(self);
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = arg2;
                    o3 = arg1;
                    api.B2.b.d(o0, o1, o2, o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** W(Landroid/view/View;)V */
    public static void W(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = arg1;
                    api.B2.b.b(o0, o1, o2, i3, i4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(arg1, arg2, arg3);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = -1;
                    if (arg2 == i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (arg3 == null) { block = 14; continue; }
                case 5:
                    o3 = ((api.android.content.Intent) arg3).getData();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    arg2 = 1910;
                    if (arg1 == arg2) { block = 11; continue; }
                case 8:
                    arg2 = 2610;
                    if (arg1 == arg2) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$N.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$N) o4).$init(self);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    api.b2.x.l(o0, o1, o2, o3, o4, o5);
                    block = 14; continue;
                case 11:
                    oA1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$H.$allocate();
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$H) oA1).$init(oA2);
                    arg3 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$I) arg3).$init(self);
                    o0 = api.e7.k.NONE;
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$J.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$J) o2).$init(arg3);
                    arg3 = api.e7.h.a(o0, o2);
                    o0 = api.N2.a.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$K.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$K) o2).$init(arg3);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$L.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$L) o4).$init(oA2, arg3);
                    oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o0, o2, o4, oA1);
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).O();
                    o5 = ((api.l4.c) oA2).e(o3);
                    if (o5 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.S(oA1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$M.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$M) o4).$init(self);
                    o0 = self;
                    api.b2.x.k(o0, o1, o2, o3, o4, o5);
                case 14:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.O2.l.e;
                    arg1 = ((api.O2.l$a) o0).a(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).r = arg1;
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.B0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).s = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = "grantResults";
                    api.kotlin.jvm.internal.p.g(arg3, arg2);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    iA2 = 1910;
                    if (arg1 == iA2) { block = 7; continue; }
                case 5:
                    iA2 = 2610;
                    if (arg1 == iA2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o8 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$O.$allocate();
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).R();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$O) o8).$init(arg2);
                    i4 = 2610;
                    i5 = 1910;
                    o0 = self;
                    o2 = self;
                    i6 = arg1;
                    o7 = arg3;
                    api.b2.x.h(o0, o1, o2, o3, i4, i5, i6, o7, o8);
                case 8:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).R();
        ((api.I2.s) o0).l();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).T();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    o0 = ((api.N2.b) o0).L();
                    o1 = ((api.O2.j) o0).c();
                    o2 = ((api.O2.j) o0).a();
                    i3 = ((api.O2.j) o0).b();
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.O2.l.$allocate();
                    o0 = ((api.O2.j) o0).d();
                    o4 = ((api.O2.c) o2).f();
                    o2 = ((api.O2.c) o2).d();
                    ((api.O2.l) o3).$init(o0, o1, o4, o2);
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).r;
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    ((api.O2.l) o3).e(arg1);
                case 7:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.U7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).t = arg2;
                    iA2 = api.e.f.m2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.V5;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg2).i(o1, o0);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).R();
                    arg2 = ((api.I2.s) arg2).k();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$P.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$P) o2).$init(self, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$T.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$T) arg1).$init(o2);
                    ((api.g5.l) arg2).observe(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.j.a(arg2);
                    o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Q) o0).$init(self);
                    ((api.M5.b) arg1).i(arg2, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    arg1 = ((api.N2.b) arg1).L();
                    arg1 = ((api.O2.j) arg1).a();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).P();
                    ((api.M5.b) arg1).j();
                case 2:
                    return;
            }
        }
    }
}
