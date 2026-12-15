package lowered.com.adguard.android.ui.fragment.protection.dns;

/** AutomaticDnsFragment.kt (com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) */
public final class AutomaticDnsFragment$b {
    /** Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object j;
    /** Landroid/widget/Button; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object m;
    /** Landroid/view/View; */
    public Object n;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;LL2/a$d;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b.e(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(arg1);
        ((api.L2.AutomaticDnsViewModel) arg1).r();
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;LL2/a$d;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.L2.AutomaticDnsViewModel$d) arg2).g();
        arg2 = ((api.L2.AutomaticDnsViewModel$d) arg2).b();
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.F(arg1, o0, arg2, arg3);
        return;
    }

    /** c(LC5/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o5 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o5);
                    o5 = ((api.C5.OptionalHolder) arg1).a();
                    o5 = bridge.Runtime.cast(o5, api.L2.AutomaticDnsViewModel$d.class);
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.G(o6, o5);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b$a.a;
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o7)[i6];
                    o7 = "$outboundProxy";
                    o8 = "$system";
                    i9 = 0;
                    o9 = null;
                    if (i6 == i4) { block = 8; continue; }
                case 3:
                    if (i6 == i2) { block = 7; continue; }
                case 4:
                    i10 = 3;
                    if (i6 == i10) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o8);
                    i8 = api.e.e.M0;
                    api.p5.StartImage$a.a(o6, i8, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i7 = api.e.e.K0;
                    api.p5.StartImage$a.a(o6, i7, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote2(o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    i7 = api.e.l.p3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote(i7);
                    block = 9; continue;
                case 7:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o8);
                    i8 = api.e.e.K0;
                    api.p5.StartImage$a.a(o6, i8, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    o8 = ((api.L2.AutomaticDnsViewModel$d) o5).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setStartIconTintByColorStrategy(o8);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i7 = api.e.e.M0;
                    api.p5.StartImage$a.a(o6, i7, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    i7 = api.e.l.p3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote(i7);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote2(o9);
                    block = 9; continue;
                case 8:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o8);
                    i8 = api.e.e.M0;
                    api.p5.StartImage$a.a(o6, i8, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i7 = api.e.e.M0;
                    api.p5.StartImage$a.a(o6, i7, i3, i2, o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote2(o9);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleNote2(o9);
                case 9:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).k;
                    i7 = ((api.L2.AutomaticDnsViewModel$d) o5).i();
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    i7 = api.e.l.o3;
                    block = 12; continue;
                case 11:
                    i7 = api.e.l.n3;
                case 12:
                    ((api.android.widget.TextView) o6).setText(i7);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).k;
                    i7 = ((api.L2.AutomaticDnsViewModel$d) o5).i();
                    i7 = i7 ^ i4;
                    ((api.android.view.View) o6).setEnabled(i7);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).k;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    o8 = api.h2.c.$allocate();
                    ((api.h2.c) o8).$init(o7);
                    ((api.android.view.View) o6).setOnClickListener(o8);
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    o8 = api.h2.d.$allocate();
                    ((api.h2.d) o8).$init(o7, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o6).setOnClickListener(o8);
                    o6 = ((api.L2.AutomaticDnsViewModel$d) o5).k();
                    i7 = (o6 instanceof api.L2.AutomaticDnsViewModel$e$b ? 1 : 0);
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    i7 = api.e.l.w3;
                    o6 = ((api.androidx.fragment.app.Fragment) o6).getString(i7);
                    block = 16; continue;
                case 14:
                    i7 = (o6 instanceof api.L2.AutomaticDnsViewModel$e$a ? 1 : 0);
                    if (i7 == 0) { block = 22; continue; }
                case 15:
                    o6 = bridge.Runtime.cast(o6, api.L2.AutomaticDnsViewModel$e$a.class);
                    o7 = ((api.L2.AutomaticDnsViewModel$e$a) o6).a();
                    i14 = 62;
                    i15 = 0;
                    o15 = null;
                    o8 = "\n";
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o6 = api.f7.q.u0(o7, o8, o9, o10, i11, o12, o13, i14, o15);
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    o7 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).i;
                    o8 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    i9 = api.e.l.x3;
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o8, i9, o10, o11, i12, o13);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o7).setMiddleSummary(o6);
                    o6 = ((api.L2.AutomaticDnsViewModel$d) o5).g();
                    i6 = ((api.java.util.Collection) o6).isEmpty();
                    i6 = i6 ^ i4;
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    o7 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    i8 = api.e.l.q3;
                    o9 = ((api.L2.AutomaticDnsViewModel$d) o5).g();
                    i16 = 62;
                    i17 = 0;
                    o17 = null;
                    o10 = "\n";
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o5 = api.f7.q.u0(o9, o10, o11, o12, i13, o14, o15, i16, o17);
                    o9 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    i11 = 4;
                    i10 = 0;
                    o10 = null;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o7, i8, o9, o10, i11, o12);
                    block = 19; continue;
                case 18:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    i7 = api.e.l.r3;
                    o8 = new api.java.lang.Object[i3];
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                case 19:
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o6).setMiddleSummary(o5);
                    o7 = api.h5.Animation.a;
                    o8 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).l;
                    o5 = "$progress";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o5);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).m;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).k;
                    o9 = new api.android.view.View[i2];
                    ((Object[]) o9)[i3] = o5;
                    ((Object[]) o9)[i4] = o6;
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    i10 = 0;
                    o10 = null;
                    api.h5.Animation.q(o7, o8, o9, o10, i11, o12);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).n;
                    api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.E(o2, o3, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.B(o1);
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 21:
                    return;
                case 22:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
