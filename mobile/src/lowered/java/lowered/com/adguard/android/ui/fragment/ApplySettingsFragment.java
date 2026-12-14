package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.ApplySettingsFragment */
public final class ApplySettingsFragment {
    /** Lcom/adguard/android/ui/fragment/ApplySettingsFragment$b; */
    public static Object q;
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;
    /** Le7/g; */
    public Object m;
    /** LC5/b; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;
    public boolean p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.m) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).k = o0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$q) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$r) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$s) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.j.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$t) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$u) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).l = o0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).m = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).o = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void A(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).P();
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).Q(arg2);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LF5/f; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).R();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LC5/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).n;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;Landroid/content/Context;)Ljava/lang/String; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).S(arg2, arg3);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LI2/j; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).T();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LP1/a;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).U(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LC5/b;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).n = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V */
    public static void I(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).Z(arg2, arg3, arg4, arg5);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).a0();
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void K(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).b0();
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).c0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).d0(arg2);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).e0(arg2);
        return arg1;
    }

    /** R()LF5/f; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.f.class);
        return o0;
    }

    /** W(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lj/b;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        arg5 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg5);
        arg5 = "$dataToApply";
        api.kotlin.jvm.internal.p.g(arg2, arg5);
        arg5 = "$recyclerView";
        api.kotlin.jvm.internal.p.g(arg3, arg5);
        arg5 = "$preloader";
        api.kotlin.jvm.internal.p.g(arg4, arg5);
        arg5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).T();
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).n;
        ((api.I2.j) arg5).g(arg2, arg1);
        o0 = api.h5.a.a;
        iA0 = 1;
        o1 = new api.android.view.View[iA0];
        iA0 = 0;
        arg1 = null;
        ((Object[]) o1)[iA0] = arg3;
        o3 = new api.android.view.View[] {(api.android.view.View) arg4};
        i6 = 16;
        i7 = 0;
        o7 = null;
        i2 = 1;
        i4 = 1;
        i5 = 0;
        o5 = null;
        api.h5.a.r(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).P();
        return;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$l) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Invalid \'apply settings\' configuration";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** w()Lm3/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lj/b;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.W(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.X(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z */
    public static int z(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).O(arg2);
        return iA0;
    }

    /** O([LI2/j$c;)Z */
    public static int O(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).p;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o1 = api.g5.k.a;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.SplashActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.k.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.android.app.Activity) o0).finish();
                    block = 4; continue;
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.h(self);
                case 4:
                    return;
            }
        }
    }

    /** Q(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                case 8:
                    return arg1;
            }
        }
    }

    /** S(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;Landroid/content/Context;)Ljava/lang/String; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.N2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.L2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.M2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                case 7:
                    api.kotlin.jvm.internal.p.d(arg1);
                    return arg1;
            }
        }
    }

    /** T()LI2/j; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.j.class);
        return o0;
    }

    /** U(LP1/a;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).T();
        arg1 = ((api.P1.a) arg1).a();
        ((api.I2.j) o0).n(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).w();
        o0 = api.P1.a.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        ((api.m3.e) arg1).d(o0);
        return;
    }

    /** V(Lj/b;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V */
    public static void V(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.h1;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.P1.b.$allocate();
                    ((api.P1.b) o1).$init(self, arg1, arg3, arg4);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    iA1 = api.e.f.K1;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.P1.c.$allocate();
                    ((api.P1.c) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 4:
                    return;
            }
        }
    }

    /** Y(Landroidx/recyclerview/widget/RecyclerView;LI2/j$f;)LN4/Q; */
    public static Object Y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k) o0).$init(arg1, self, arg2);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** Z(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V */
    public static void Z(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.h5.a.a;
        i1 = 2;
        o2 = new api.android.view.View[i1];
        i1 = 0;
        o1 = null;
        ((Object[]) o2)[i1] = arg2;
        i1 = 1;
        ((Object[]) o2)[i1] = arg3;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg1;
        api.h5.a.q(o0, o1, o2, o3, i4, o5);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).Y(arg2, arg4);
        arg4 = ((api.I2.j$f) arg4).e();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).V(arg4, arg3, arg2, arg1);
        return;
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$m) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Failed to activate license during settings apply";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c0(Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void c0(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Choice for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " on \'apply settings\' screen";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o8 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$n.$allocate();
                    o2 = o8;
                    i3 = arg4;
                    o4 = arg2;
                    o5 = arg1;
                    o6 = arg3;
                    o7 = arg6;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$n) o2).$init(i3, o4, o5, o6, o7);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = arg5;
                    o4 = o8;
                    api.C4.l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** d0(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** e0(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                case 3:
                    if (iA1 == i0) { block = 12; continue; }
                case 4:
                    i0 = 1;
                    if (iA1 == i0) { block = 11; continue; }
                case 5:
                    i0 = 2;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.Ultimate;
                    block = 13; continue;
                case 11:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.High;
                    block = 13; continue;
                case 12:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.None;
                case 13:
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
        iA3 = api.e.g.k0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).w();
        o1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).o;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).o;
                    o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).w();
                    o5 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$h) o5).$init(self);
                    o1 = api.P1.a.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i2 = 1;
                    i3 = 1;
                    i4 = 1;
                    o0 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg2).add(o0);
                    iA2 = api.e.f.x7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    i1 = api.e.f.J1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    o2 = "navigate to onboarding";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.os.BaseBundle) o1).getBoolean(o2);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).p = i1;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.os.Bundle) o1).remove(o2);
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).T();
                    o1 = ((api.I2.j) o1).l();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$i) o3).$init(self, arg2, o0, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$j) arg1).$init(o3);
                    ((api.g5.l) o1).observe(o2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).T();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.I2.j.o(arg1, o0, iA2, o0);
                    return;
            }
        }
    }
}
