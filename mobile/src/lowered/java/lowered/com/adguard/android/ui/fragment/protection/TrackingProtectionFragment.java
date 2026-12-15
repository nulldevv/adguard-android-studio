package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) */
public final class TrackingProtectionFragment {
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a; */
    public static Object r;
    /** Ljava/util/regex/Pattern; */
    public static Object s;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object assistant;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.r = o0;
        o0 = api.android.util.Patterns.DOMAIN_NAME;
        o0 = ((api.java.util.regex.Pattern) o0).pattern();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "^(?:(?i:http|https|rtsp|ftp)://)?";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "$";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$O.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$O) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$P) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$Q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$R.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$R) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.TrackingProtectionViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$S.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$S) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$T.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$T) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).n = o0;
        return;
    }

    /** B(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.f0(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.e0(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;LI2/b0$a;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).X(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;LI2/b0$a;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).Y(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LN4/Q; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).assistant;
        return arg1;
    }

    /** G()Ljava/util/regex/Pattern; */
    public static Object G() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.s;
        return o0;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LD1/h; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).getLinks();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).b0(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).c0(arg2, arg3);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).recyclerView;
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LA2/b; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LI2/b0; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).getVm();
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;[IILandroid/os/Bundle;)V */
    public static void N(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LN4/Q;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).assistant = arg2;
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/widget/ImageView;Z)V */
    public static void P(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).g0(arg2, arg3);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).h0(arg2, arg3);
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/content/Context;LC5/b;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).i0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V */
    public static void S(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).j0(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void T(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).k0(arg2, arg3);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).l0(arg2, arg3);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).m0(arg2, arg3);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V */
    public static void W(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).n0(arg2, arg3);
        return;
    }

    /** a0()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** e0(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** f0(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V */
    public static void f0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg3);
        arg2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg2).getLinks();
        arg3 = "screen_tracking_protection";
        o2 = ((api.D1.Links) arg2).R(arg3);
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o3 = arg1;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** h0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object h0(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** X(Ljava/util/List;LI2/b0$a;)V */
    public static void X(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o11 = arg1;
                    o12 = arg2;
                    i0 = ((api.I2.TrackingProtectionViewModel$a) arg2).z();
                    o13 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h.$allocate();
                    i1 = api.e.l.EC;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) o0).$init(i1);
                    ((api.java.util.List) o11).add(o0);
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.CB;
                    i3 = api.e.l.BB;
                    o1 = ((api.p1.FilterWithMeta) o0).c();
                    i4 = ((api.p1.FilterMeta) o1).a();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$j) o6).$init(o10, o0);
                    o0 = o7;
                    o1 = self;
                    o5 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                case 2:
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).b();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.mD;
                    i3 = api.e.l.lD;
                    o1 = ((api.p1.FilterWithMeta) o0).c();
                    i4 = ((api.p1.FilterMeta) o1).a();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$s) o6).$init(o10, o0);
                    o0 = o7;
                    o1 = self;
                    o5 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                case 4:
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.LC;
                    i3 = api.e.l.KC;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).o();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$y) o6).$init(o10);
                    o0 = o7;
                    o1 = self;
                    o5 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o8 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e.$allocate();
                    i2 = api.e.l.jD;
                    i3 = api.e.l.iD;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getLinks();
                    o1 = "tracking_protection_screen";
                    o0 = ((api.D1.Links) o0).t(o1);
                    o4 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getLinks();
                    o1 = ((api.D1.Links) o4).P(o1);
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
                    i5 = ((api.I2.TrackingProtectionViewModel$a) arg2).x();
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$z) o7).$init(o10);
                    o0 = o8;
                    o1 = self;
                    o6 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e) o0).$init(o1, i2, i3, o4, i5, o6, o7);
                    ((api.java.util.List) o11).add(o8);
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).q();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f.$allocate();
                    i2 = api.e.l.WC;
                    i3 = api.e.l.VC;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f) o1).$init(o10, i2, i3, o0);
                    ((api.java.util.List) o11).add(o1);
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h.$allocate();
                    i1 = api.e.l.kD;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) o0).$init(i1);
                    ((api.java.util.List) o11).add(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b.$allocate();
                    i2 = api.e.l.hD;
                    i3 = api.e.l.gD;
                    i0 = api.e.l.fD;
                    o4 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.I2.TrackingProtectionViewModel$a) arg2).y();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i6 = ((api.I2.TrackingProtectionViewModel$a) arg2).w();
                    o8 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$A) o8).$init(o10);
                    o9 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$B) o9).$init(o10, o12);
                    o0 = o14;
                    o1 = self;
                    o7 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b) o0).$init(o1, i2, i3, o4, o5, i6, o7, o8, o9);
                    ((api.java.util.List) o11).add(o14);
                    o14 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b.$allocate();
                    i2 = api.e.l.eD;
                    i3 = api.e.l.dD;
                    i0 = api.e.l.cD;
                    o4 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.I2.TrackingProtectionViewModel$a) arg2).k();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i6 = ((api.I2.TrackingProtectionViewModel$a) arg2).v();
                    o8 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$C) o8).$init(o10);
                    o9 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$D) o9).$init(o10, o12);
                    o0 = o14;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b) o0).$init(o1, i2, i3, o4, o5, i6, o7, o8, o9);
                    ((api.java.util.List) o11).add(o14);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.DC;
                    i3 = api.e.l.CC;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).i();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$k) o6).$init(o10);
                    o0 = o7;
                    o5 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.BC;
                    i3 = api.e.l.AC;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).j();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$l) o6).$init(o10);
                    o0 = o7;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h.$allocate();
                    i1 = api.e.l.FB;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) o0).$init(i1);
                    ((api.java.util.List) o11).add(o0);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.EB;
                    i3 = api.e.l.DB;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).e();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$m) o6).$init(o10);
                    o0 = o7;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.AB;
                    i3 = api.e.l.zB;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).d();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$n) o6).$init(o10);
                    o0 = o7;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.yB;
                    i3 = api.e.l.xB;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).c();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$o) o6).$init(o10);
                    o0 = o7;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h.$allocate();
                    i1 = api.e.l.UC;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) o0).$init(i1);
                    ((api.java.util.List) o11).add(o0);
                    i6 = api.e.l.JC;
                    i7 = api.e.l.IC;
                    i0 = api.e.l.HC;
                    o8 = api.java.lang.Integer.valueOf(i0);
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).g();
                    i1 = api.N8.o.y(o0);
                    i14 = 0;
                    o14 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = api.e.l.FC;
                    o2 = new api.java.lang.Object[i14];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                case 8:
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i9 = ((api.I2.TrackingProtectionViewModel$a) arg2).n();
                    o15 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$p) o15).$init(o10);
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$q) o4).$init(o10, o12);
                    o3 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b.$allocate();
                    o0 = o3;
                    o1 = self;
                    i2 = i6;
                    o6 = o3;
                    i3 = i7;
                    o16 = o4;
                    o4 = o8;
                    o8 = o6;
                    i6 = i9;
                    o7 = o13;
                    o9 = o8;
                    o8 = o15;
                    o15 = o9;
                    o9 = o16;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b) o0).$init(o1, i2, i3, o4, o5, i6, o7, o8, o9);
                    ((api.java.util.List) o11).add(o15);
                    i6 = api.e.l.PC;
                    i7 = api.e.l.OC;
                    i0 = api.e.l.NC;
                    o8 = api.java.lang.Integer.valueOf(i0);
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).h();
                    i1 = api.N8.o.y(o0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = api.e.l.MC;
                    o2 = new api.java.lang.Object[i14];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                case 10:
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i9 = ((api.I2.TrackingProtectionViewModel$a) arg2).p();
                    o15 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$r) o15).$init(o10);
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$t) o4).$init(o10, o12);
                    o3 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b.$allocate();
                    o0 = o3;
                    o1 = self;
                    i2 = i6;
                    o6 = o3;
                    i3 = i7;
                    o16 = o4;
                    o4 = o8;
                    o8 = o6;
                    i6 = i9;
                    o7 = o13;
                    o9 = o8;
                    o8 = o15;
                    o15 = o9;
                    o9 = o16;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b) o0).$init(o1, i2, i3, o4, o5, i6, o7, o8, o9);
                    ((api.java.util.List) o11).add(o15);
                    o15 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b.$allocate();
                    i2 = api.e.l.TC;
                    i3 = api.e.l.SC;
                    i0 = api.e.l.RC;
                    o4 = api.java.lang.Integer.valueOf(i0);
                    o0 = ((api.I2.TrackingProtectionViewModel$a) arg2).f();
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i6 = ((api.I2.TrackingProtectionViewModel$a) arg2).m();
                    o8 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$u) o8).$init(o10);
                    o9 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$v) o9).$init(o10, o12);
                    o0 = o15;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b) o0).$init(o1, i2, i3, o4, o5, i6, o7, o8, o9);
                    ((api.java.util.List) o11).add(o15);
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d.$allocate();
                    i2 = api.e.l.bD;
                    i3 = api.e.l.aD;
                    i4 = ((api.I2.TrackingProtectionViewModel$a) arg2).t();
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$w) o6).$init(o10);
                    o0 = o7;
                    o5 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    ((api.java.util.List) o11).add(o7);
                    o15 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c.$allocate();
                    i2 = api.e.l.ZC;
                    i3 = api.e.l.YC;
                    o0 = new api.java.lang.Object[i14];
                    o5 = api.java.util.Arrays.copyOf(o0, i14);
                    i6 = ((api.I2.TrackingProtectionViewModel$a) arg2).r();
                    i7 = api.e.f.C0;
                    o9 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$x) o9).$init(o10);
                    i4 = 0;
                    o4 = null;
                    o0 = o15;
                    o8 = o13;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c) o0).$init(o1, i2, i3, o4, o5, i6, i7, o8, o9);
                    ((api.java.util.List) o11).add(o15);
                    return;
            }
        }
    }

    /** Y(Ljava/util/List;LI2/b0$a;)V */
    public static void Y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h.$allocate();
                    i1 = api.e.l.XC;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g.$allocate();
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.Standard;
                    o2 = ((api.I2.TrackingProtectionViewModel$a) arg2).u();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o2 != o1) { block = 2; continue; }
                case 1:
                    i2 = i4;
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    o5 = ((api.I2.TrackingProtectionViewModel$a) arg2).s();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g) o0).$init(self, o1, i2, o5);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g.$allocate();
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    o2 = ((api.I2.TrackingProtectionViewModel$a) arg2).u();
                    if (o2 != o1) { block = 5; continue; }
                case 4:
                    i2 = i4;
                    block = 6; continue;
                case 5:
                    i2 = i3;
                case 6:
                    o5 = ((api.I2.TrackingProtectionViewModel$a) arg2).s();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g) o0).$init(self, o1, i2, o5);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g.$allocate();
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    o2 = ((api.I2.TrackingProtectionViewModel$a) arg2).u();
                    if (o2 != o1) { block = 8; continue; }
                case 7:
                    i2 = i4;
                    block = 9; continue;
                case 8:
                    i2 = i3;
                case 9:
                    o5 = ((api.I2.TrackingProtectionViewModel$a) arg2).s();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g) o0).$init(self, o1, i2, o5);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g.$allocate();
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
                    o2 = ((api.I2.TrackingProtectionViewModel$a) arg2).u();
                    if (o2 != o1) { block = 11; continue; }
                case 10:
                    i3 = i4;
                case 11:
                    arg2 = ((api.I2.TrackingProtectionViewModel$a) arg2).s();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g) o0).$init(self, o1, i3, arg2);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }

    /** Z()Lz/e; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.TrackingProtectionScreen;
        return o0;
    }

    /** b0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object b0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$i.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 1:
                    i1 = 2;
                    i2 = 63;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (iA1 == i1) { block = 10; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 == i1) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.pB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 14; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = api.e.b.G;
                    iA1 = api.y3.ColorExtensions.a(arg2, iA1);
                    arg1 = api.y3.ColorExtensions.c(iA1, i4);
                    i1 = api.e.l.vB;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.java.util.Arrays.copyOf(arg1, i0);
                    arg1 = ((api.android.content.Context) arg2).getString(i1, arg1);
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i2);
                case 9:
                    arg1 = o3;
                    block = 14; continue;
                case 10:
                    iA1 = api.e.b.E;
                    iA1 = api.y3.ColorExtensions.a(arg2, iA1);
                    arg1 = api.y3.ColorExtensions.c(iA1, i4);
                    i1 = api.e.l.rB;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    block = 9; continue;
                case 12:
                    arg1 = api.java.util.Arrays.copyOf(arg1, i0);
                    arg1 = ((api.android.content.Context) arg2).getString(i1, arg1);
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i2);
                    block = 9; continue;
                case 13:
                    iA1 = api.e.l.tB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                case 14:
                    return arg1;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).Z();
        return o0;
    }

    /** c0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String; */
    public static Object c0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$i.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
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
                    iA1 = api.e.l.qB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = api.e.l.wB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.sB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.uB;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** d0()LI2/b0; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.TrackingProtectionViewModel.class);
        return o0;
    }

    /** g0(Landroid/widget/ImageView;Z)V */
    public static void g0(Object self, Object trackingProtectionIcon, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.e2;
                    ((api.android.widget.ImageView) trackingProtectionIcon).setImageResource(enabled);
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.f2;
                    ((api.android.widget.ImageView) trackingProtectionIcon).setImageResource(enabled);
                case 3:
                    return;
            }
        }
    }

    /** i0(Landroid/content/Context;LC5/b;)V */
    public static void i0(Object self, Object context, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null;
        int i3 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = context;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) o0).transitiveWarningHandler;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$H) o7).$init(o1, o0);
                    o2 = api.A2.TransitiveWarningBundle.$allocate();
                    i3 = api.e.l.HB;
                    o4 = ((api.android.content.Context) o1).getText(i3);
                    i3 = api.e.l.GB;
                    o5 = ((api.android.content.Context) o1).getText(i3);
                    o8 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$I.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$I) o8).$init(o1);
                    i14 = 736;
                    i15 = 0;
                    o15 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    o6 = o7;
                    ((api.A2.TransitiveWarningBundle) o3).$init(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13, i14, o15);
                    o1 = api.f7.q.e(o2);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o2, o1);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** j0(ILandroid/view/View;)V */
    public static void j0(Object self, int currentValue, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$J.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$J) o4).$init(currentValue, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "First-party cookies TTL";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** k0(Ljava/lang/String;Landroid/view/View;)V */
    public static void k0(Object self, Object currentValue, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$K.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$K) o4).$init(currentValue, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Hide Referer";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** l0(Ljava/lang/String;Landroid/view/View;)V */
    public static void l0(Object self, Object currentValue, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L) o4).$init(self, currentValue);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Hide User-Agent";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** m0(Ljava/lang/String;Landroid/view/View;)V */
    public static void m0(Object self, Object currentValue, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M) o4).$init(currentValue, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Mask IP Address";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** n0(ILandroid/view/View;)V */
    public static void n0(Object self, int currentValue, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N) o4).$init(currentValue, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Third-party cookies TTL";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.j2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).assistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i2 = api.e.f.m2;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).o();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                case 8:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getVm();
        ((api.I2.TrackingProtectionViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    savedInstanceState = ((api.androidx.navigation.NavController) savedInstanceState).getPreviousBackStackEntry();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    savedInstanceState = ((api.androidx.navigation.NavBackStackEntry) savedInstanceState).getSavedStateHandle();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    savedInstanceState = ((api.androidx.lifecycle.SavedStateHandle) savedInstanceState).get(o1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.os.Parcelable.class);
                    o8 = savedInstanceState;
                    block = 5; continue;
                case 4:
                    o8 = o0;
                case 5:
                    iA2 = api.e.f.x7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o6 = savedInstanceState;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).recyclerView = savedInstanceState;
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o7 = savedInstanceState;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    iA2 = api.e.f.n6;
                    savedInstanceState = ((api.android.view.View) o7).findViewById(iA2);
                    i1 = api.e.f.D9;
                    o1 = ((api.android.view.View) o7).findViewById(i1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    i1 = api.e.f.A6;
                    o1 = ((api.android.view.View) o7).findViewById(i1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    o1 = ((api.com.adguard.android.ui.fragment.BackButtonFragment) self).getBackButton();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = api.d2.d.$allocate();
                    ((api.d2.d) o2).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                case 7:
                    if (savedInstanceState == null) { block = 9; continue; }
                case 8:
                    o1 = api.d2.e.$allocate();
                    ((api.d2.e) o1).$init(view, self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o1);
                case 9:
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(savedInstanceState, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.D9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i9 = api.e.f.m9;
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i10 = api.e.f.A6;
                    o10 = api.java.lang.Integer.valueOf(i10);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o9, (api.java.lang.Integer) o10};
                    o2 = api.f7.q.p(o2);
                    savedInstanceState = api.e7.Tuples$t.a(savedInstanceState, o2);
                    savedInstanceState = api.f7.L.e(savedInstanceState);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o7).i(o1, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getVm();
                    savedInstanceState = ((api.I2.TrackingProtectionViewModel) savedInstanceState).getConfigurationLiveData();
                    o9 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o1);
                    o10 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E.$allocate();
                    o1 = o10;
                    o2 = self;
                    o3 = view;
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    view = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$F) view).$init(o10);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o9, view);
                    view = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getVm();
                    ((api.I2.TrackingProtectionViewModel) view).g();
                    view = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) self).getVm();
                    iA2 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o1 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                case 4:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                    return i0;
            }
        }
    }
}
