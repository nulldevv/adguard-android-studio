package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.ExtensionsFragment */
public final class ExtensionsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$c; */
    public static Object w;
    /** Lo2/u; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** Le7/g; */
    public Object p;
    /** Le7/g; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** LN4/Q; */
    public Object s;
    /** LA2/b; */
    public Object t;
    /** Ljava/util/ArrayList; */
    public Object u;
    /** Ljava/util/HashMap; */
    public Object v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$c) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.j) self).$init();
        o7 = api.o2.u.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$g) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.u) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).m = o7;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$y.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$y) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$z) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).o = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$A) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).p = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$B) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).q = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$C) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$D) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$E) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.w.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$F) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$G) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).r = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).u = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).v = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.p0(arg1, arg2);
        return;
    }

    /** C(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.m0(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V */
    public static void D(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.t0(arg1, arg2, arg3, arg4);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LN4/Q; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).s;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Lo2/u; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).m;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).b0(arg2);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/lang/String;)LC/d$a; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).d0(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;LC/a;)Ljava/lang/CharSequence; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).g0(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Ljava/util/HashMap; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).v;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)Lm3/N; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).h0();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LA2/b; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).t;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LI2/w; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).i0();
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;ILandroid/os/Bundle;)V */
    public static void N(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).j0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LW1/q;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).k0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LI2/u$b;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).l0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LN4/Q;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).s = arg2;
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/widget/ImageView;Z)V */
    public static void S(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).n0(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Ljava/util/List;)V */
    public static void T(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).o0(arg2, arg3);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object U(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).q0(arg2, arg3);
        return arg1;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;LC5/b;)V */
    public static void V(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).r0(arg2, arg3);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V */
    public static void W(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).s0(arg2, arg3, arg4, arg5);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).w0(arg2, arg3, arg4);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String; */
    public static Object Y(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).x0(arg2);
        return arg1;
    }

    /** Z(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LC/d$a;)Ljava/lang/String; */
    public static Object Z(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).y0(arg2);
        return arg1;
    }

    /** e0()LD1/h; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).p;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** f0()LF5/f; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.f.class);
        return o0;
    }

    /** g0(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence; */
    public static Object g0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    i1 = api.e.l.oi;
                    o2 = ((api.C.a) arg2).d();
                    o2 = ((api.C.c) o2).o();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = api.e.l.qi;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getString(i2);
                    block = 4; continue;
                case 3:
                    i2 = api.e.l.pi;
                    block = 2; continue;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o2);
                    o1 = ((api.C.a) arg2).d();
                    o1 = ((api.C.c) o1).k();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    api.x3.u.a(o0);
                    i1 = api.e.l.Bi;
                    o1 = ((api.android.content.Context) arg1).getString(i1);
                    o2 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    i2 = api.e.b.s;
                    o1 = api.g.o.c(o1, arg1, i2);
                    ((api.android.text.SpannableStringBuilder) o0).append(o1);
                case 6:
                    i1 = api.e.l.Uh;
                    o2 = ((api.C.a) arg2).d();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).f0();
                    o2 = ((api.C.c) o2).f(o3);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o2);
                    i1 = api.e.l.ui;
                    o2 = ((api.C.a) arg2).d();
                    o2 = ((api.C.c) o2).n();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o2);
                    i1 = api.e.l.ti;
                    l2 = ((api.C.a) arg2).c();
                    i4 = 4;
                    o2 = api.android.text.format.DateUtils.formatDateTime(arg1, l2, i4);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o2);
                    i1 = api.e.l.Oh;
                    o2 = ((api.C.a) arg2).d();
                    o3 = ((api.C.c) o2).e();
                    i2 = 0;
                    o2 = null;
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o3 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o3);
                    i1 = api.e.l.ci;
                    arg2 = ((api.C.a) arg2).d();
                    o3 = ((api.C.c) arg2).i();
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o2 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                case 11:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).a0(o0, arg1, i1, o2);
                    arg1 = api.android.text.SpannableString.valueOf(arg1);
                    return arg1;
            }
        }
    }

    /** h0()Lm3/N; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.N.class);
        return o0;
    }

    /** m0(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;)V */
    public static void m0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        o0 = api.g5.k.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg2).e0();
        o2 = ((api.D1.h) arg1).N();
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.g5.k.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** p0(LL4/b;Landroid/view/View;)V */
    public static void p0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.L4.b) arg1).show();
        return;
    }

    /** r0(Landroid/view/View;LC5/b;)V */
    public static void r0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o26 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = ((api.C5.b) arg2).a();
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.I2.w$b.class);
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (o7 != null) { block = 2; continue; }
                case 1:
                    i2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(o6, i0, o1, i2, o1);
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$p) o8).$init(o6);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) o6).t;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.t7.a) o8).invoke();
                    return;
                case 4:
                    o13 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$q) o13).$init(o6);
                    o12 = api.A2.a.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i4 = api.e.l.Z5;
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o15 = o1;
                    block = 7; continue;
                case 6:
                    o2 = ((api.android.content.Context) o2).getString(i4);
                    o15 = o2;
                case 7:
                    o18 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$r.e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$s) o2).$init(o7);
                    i25 = 480;
                    i26 = 0;
                    o26 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = -1;
                    o14 = o12;
                    o19 = o2;
                    ((api.A2.a) o14).$init(o15, o16, o17, o18, o19, o20, o21, i22, i23, i24, i25, o26);
                    o15 = api.A2.a.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i3 = api.e.l.T6;
                    o4 = new api.java.lang.Object[i0];
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    o10 = o1;
                    block = 10; continue;
                case 9:
                    o1 = api.java.util.Arrays.copyOf(o4, i0);
                    o1 = ((api.android.content.Context) o2).getString(i3, o1);
                    i2 = 63;
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i2);
                    block = 8; continue;
                case 10:
                    i1 = api.e.l.Q6;
                    o2 = new api.java.lang.Object[i0];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o11 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o0, i1, o2, o3, i4, o5);
                    o14 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$t) o14).$init(o7);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i0 = 0;
                    o0 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o15;
                    o1 = o12;
                    o12 = o13;
                    o2 = o15;
                    o15 = o0;
                    ((api.A2.a) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o0 = new api.A2.a[] {(api.A2.a) o1, (api.A2.a) o2};
                    o0 = api.f7.q.p(o0);
                    o1 = api.A2.b.$allocate();
                    o2 = arg1;
                    ((api.A2.b) o1).$init(o2, o0);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) o6).t = o1;
                    ((api.t7.a) o8).invoke();
                    return;
            }
        }
    }

    /** s0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V */
    public static void s0(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    arg4 = api.x3.v.e(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg1).getContext();
                    oA2 = ((api.android.content.Context) o0).getString(arg2);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(oA2, o0);
                    oA2 = api.g.o.a(oA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleTitle(oA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleSummary(arg4);
                    oA2 = api.W1.A0.$allocate();
                    ((api.W1.A0) oA2).$init(arg1, arg4, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(oA2);
                    oA2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$u) oA2).$init(arg1, arg4, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleIconClickListener(oA2);
                    oA2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$v) oA2).$init(arg1, arg4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setEndIconClickListener(oA2);
                    block = 4; continue;
                case 3:
                    arg2 = 1;
                    arg3 = 0;
                    oA3 = null;
                    iA4 = 0;
                    arg4 = null;
                    api.W4.r.b(arg1, iA4, arg2, oA3);
                case 4:
                    return;
            }
        }
    }

    /** t0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V */
    public static void t0(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        arg4 = "$this_setUpUrlViewOrHide";
        api.kotlin.jvm.internal.p.g(arg1, arg4);
        arg4 = "$url";
        api.kotlin.jvm.internal.p.g(arg2, arg4);
        arg4 = api.g5.a.a;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.g5.a) arg4).a(o0, arg1, arg2, arg3);
        return;
    }

    /** v0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ljava/lang/String;Landroid/view/View;ILjava/lang/Object;)V */
    public static void v0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) arg1).u0(arg2, arg3);
                    return;
            }
        }
    }

    /** a0(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder; */
    public static Object a0(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 6; continue; }
                case 1:
                    i0 = api.N8.o.y(arg4);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = api.N8.o.y(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.x3.u.a(arg1);
                    api.x3.u.a(o0);
                case 5:
                    oA3 = ((api.android.content.Context) arg2).getString(arg3);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(oA3, o0);
                    i0 = api.e.b.r;
                    arg2 = api.g.o.b(oA3, arg2, i0);
                    arg2 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    oA3 = "append(...)";
                    api.kotlin.jvm.internal.p.f(arg2, oA3);
                    arg2 = api.x3.u.a(arg2);
                    ((api.android.text.SpannableStringBuilder) arg2).append(arg4);
                case 6:
                    return arg1;
            }
        }
    }

    /** b0(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.l.li;
                    i1 = api.e.b.E;
                    i1 = api.y3.c.a(arg1, i1);
                    i2 = 0;
                    o2 = null;
                    o1 = api.y3.c.c(i1, i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o0 = api.y3.k.a(arg1, i0, o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.e.l.mi;
                    o0 = ((api.android.content.Context) arg1).getString(i0);
                    arg1 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(o0, arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).c0();
        return o0;
    }

    /** c0()Lz/e; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.ExtensionsScreen;
        return o0;
    }

    /** d0(Ljava/lang/String;)LC/d$a; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).h0();
                    o1 = ((api.m3.N) o1).getBackground();
                    o2 = api.C.d$a.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    i3 = 1;
                    o4 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o4)[i3] = o2;
                    o9 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$h) o9).$init(self, arg1);
                    i10 = 240;
                    i11 = 0;
                    o11 = null;
                    l2 = 30000L;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    arg1 = api.m3.h.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
                    arg1 = bridge.Runtime.cast(arg1, api.C.d$a.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.C.d$a$a.a;
                case 2:
                    return arg1;
            }
        }
    }

    /** i0()LI2/w; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.w.class);
        return o0;
    }

    /** j0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$f.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.v$e.Userstyle;
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.I2.v$e.Userscript;
                case 6:
                    i0 = api.e.f.r;
                    o1 = "extension_type";
                    arg1 = api.e7.t.a(o1, arg1);
                    arg1 = new api.e7.n[] {(api.e7.n) arg1};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                    ((api.Z4.k) self).o(i0, arg1);
                case 7:
                    return;
            }
        }
    }

    /** k0(LW1/q;)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.W1.q) arg1).a();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).u0(arg1, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
        o0 = api.W1.q.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        ((api.m3.e) arg1).d(o0);
        return;
    }

    /** l0(LI2/u$b;)V */
    public static void l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    i0 = api.e.l.vi;
                    o0 = ((api.a5.b) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    i1 = api.e.l.Af;
                    o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$i) o2).$init(self, arg1);
                    o0 = ((api.a5.e) o0).D(i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    ((api.a5.b) o0).y();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.H.b(arg1);
                    ((api.m3.e) o0).d(arg1);
                    return;
            }
        }
    }

    /** n0(Landroid/widget/ImageView;Z)V */
    public static void n0(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.o2;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.p2;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                case 3:
                    return;
            }
        }
    }

    /** o0(Landroid/view/View;Ljava/util/List;)V */
    public static void o0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.d;
        o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n) o1).$init(arg1, self, arg2);
        arg2 = api.L4.f.a(arg1, i0, o1);
        o0 = api.W1.z0.$allocate();
        ((api.W1.z0) o0).$init(arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.w1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).s = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).u;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    api.m3.e$a.c(o1, o2, i3, i4, o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).t;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).t = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).i0();
        ((api.I2.p) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).u;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$j) o5).$init(self);
                    o1 = api.W1.q.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i2 = 1;
                    i3 = 1;
                    i4 = 1;
                    o0 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg2).add(o0);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).u;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).A();
                    o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$k) o5).$init(self);
                    o1 = api.I2.u$b.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    o0 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg2).add(o0);
                    iA2 = api.e.f.m2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o8 = arg2;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    iA2 = api.e.f.V5;
                    arg2 = ((api.android.view.View) o8).findViewById(iA2);
                    o5 = arg2;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    iA2 = api.e.f.A6;
                    arg2 = ((api.android.view.View) o8).findViewById(iA2);
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    iA2 = api.e.f.i7;
                    arg2 = ((api.android.view.View) o8).findViewById(iA2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    iA2 = api.e.f.E3;
                    arg2 = ((api.android.view.View) o8).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.W1.y0.$allocate();
                    ((api.W1.y0) o0).$init(arg1, self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    arg2 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.l2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = api.f7.q.e(o0);
                    o0 = api.e7.t.a(arg2, o0);
                    o0 = api.f7.L.e(o0);
                    i1 = api.e.f.V5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i6 = api.e.f.m9;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    i7 = api.e.f.A6;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o6, (api.java.lang.Integer) o7};
                    o1 = api.f7.q.p(o1);
                    arg2 = api.e7.t.a(arg2, o1);
                    arg2 = api.f7.L.e(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o8).i(o0, arg2);
                    iA2 = api.e.f.U7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o6 = arg2;
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView.class);
                    iA2 = api.e.f.u7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o7 = arg2;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).i0();
                    arg2 = ((api.I2.w) arg2).m();
                    o9 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    o10 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l.$allocate();
                    o0 = o10;
                    o1 = self;
                    o2 = arg1;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$m) arg1).$init(o10);
                    ((api.g5.l) arg2).observe(o9, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment) self).i0();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, o0, iA2, o0);
                    return;
            }
        }
    }

    /** q0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object q0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** u0(Ljava/lang/String;Landroid/view/View;)V */
    public static void u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w) o4).$init(arg1, self, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Import an extension dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = arg2;
                    api.C4.i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** w0(Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V */
    public static void w0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x) o4).$init(arg2, o0, arg1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset extensions to defaults";
                    i2 = 0;
                    o2 = null;
                    o3 = arg3;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** x0(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String; */
    public static Object x0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$f.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    o1 = "getString(...)";
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.Rh;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.Qh;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.Sh;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                case 7:
                    return arg1;
            }
        }
    }

    /** y0(LC/d$a;)Ljava/lang/String; */
    public static Object y0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.C.d$a$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 2:
                    o0 = api.C.d$a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.ai;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    block = 8; continue;
                case 4:
                    o0 = api.C.d$a$d.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.Ai;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    block = 8; continue;
                case 6:
                    o0 = api.C.d$a$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    iA1 = api.e.l.wi;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
