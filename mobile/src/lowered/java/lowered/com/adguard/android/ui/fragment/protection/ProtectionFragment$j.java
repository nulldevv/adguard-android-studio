package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment$j) */
public final class ProtectionFragment$j {
    /** Lcom/adguard/android/ui/fragment/protection/ProtectionFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j.e(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "$integrationViewConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a) arg1).d();
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** e(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.s0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).R();
        o0 = api.x3.BundleExtensions.i(o0, o1);
        api.com.adguard.android.ui.fragment.protection.ProtectionFragment.I(arg1, iA1, o0);
        return;
    }

    /** c(LI2/U$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I2.ProtectionViewModel$b) arg1).getIntegrationInfo();
                    i1 = (o0 instanceof api.e3.IntegrationInfo$f ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$g ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$e.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$e) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$d) o0).$init(o1, o2);
                    block = 18; continue;
                case 6:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$h ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$f.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$f) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e) o0).$init(o1, o2);
                    block = 18; continue;
                case 10:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$a ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$a.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g) o1).$init(o2, o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$a) o0).$init(o1);
                    block = 18; continue;
                case 12:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$c ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$b.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$h.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$h) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$b) o0).$init(o1, o2);
                    block = 18; continue;
                case 14:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$d ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$c.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$i.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$i) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$c) o0).$init(o1, o2);
                    block = 18; continue;
                case 16:
                    i0 = (o0 instanceof api.e3.IntegrationInfo$i ? 1 : 0);
                    if (i0 == 0) { block = 50; continue; }
                case 17:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$j.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$j) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e) o0).$init(o1, o2);
                case 18:
                    i1 = ((api.I2.ProtectionViewModel$b) arg1).getSecurityRelatedFeaturesAllowed();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 23; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.A(o1);
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    api.W4.VisibilityExtensions.c(o1);
                case 21:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.B(o1);
                    if (o1 == null) { block = 27; continue; }
                case 22:
                    api.W4.VisibilityExtensions.c(o1);
                    block = 27; continue;
                case 23:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.A(o1);
                    i4 = 1;
                    if (o1 == null) { block = 25; continue; }
                case 24:
                    api.W4.VisibilityExtensions.b(o1, i3, i4, o2);
                case 25:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.B(o1);
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    api.W4.VisibilityExtensions.b(o1, i3, i4, o2);
                case 27:
                    i1 = ((api.I2.ProtectionViewModel$b) arg1).getAdGuardVpnPromotionAllowed();
                    i4 = 8;
                    if (i1 == 0) { block = 33; continue; }
                case 28:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.y(o1);
                    if (o1 == null) { block = 30; continue; }
                case 29:
                    i5 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a) o0).e();
                    i6 = 2;
                    api.p5.StartImage$a.a(o1, i5, i3, i6, o2);
                    i5 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a) o0).a();
                    api.p5.EndImage$a.a(o1, i5, i3, i6, o2);
                    i2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a) o0).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o1).setMiddleNote(i2);
                    i2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a) o0).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o1).setMiddleNoteColorByAttr(i2);
                    o2 = api.d2.b.$allocate();
                    ((api.d2.b) o2).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).setOnClickListener(o2);
                case 30:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.z(o0);
                    if (o0 != null) { block = 32; continue; }
                case 31:
                    block = 39; continue;
                case 32:
                    ((api.android.view.View) o0).setVisibility(i3);
                    block = 39; continue;
                case 33:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.y(o0);
                    if (o0 != null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    ((api.android.view.View) o0).setVisibility(i4);
                case 36:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.z(o0);
                    if (o0 != null) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    ((api.android.view.View) o0).setVisibility(i4);
                case 39:
                    i0 = ((api.I2.ProtectionViewModel$b) arg1).getFullFunctionalityAvailable();
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.FullFunctionalityAvailable;
                    block = 42; continue;
                case 41:
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.FullFunctionalityUnavailable;
                case 42:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.F(o1);
                    if (o1 == null) { block = 44; continue; }
                case 43:
                    ((api.J5.StateBox) o1).a(o0);
                case 44:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i;
                    i2 = ((api.I2.ProtectionViewModel$b) arg1).getShowProtectionLevelBadge();
                    api.com.adguard.android.ui.fragment.protection.ProtectionFragment.N(o0, o1, i2);
                    o5 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i;
                    i7 = api.e.f.T0;
                    i8 = api.e.f.o0;
                    o10 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$a) o10).$init(o5);
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = api.Z4.NavigationFragment.m(o5, o6, i7, i8, o9, o10, i11, o12);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.H(o1);
                    i2 = ((api.I2.ProtectionViewModel) o2).getAnnoyanceBlockingEnabled();
                    o5 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b) o5).$init(arg1, o1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).u(i2, o5);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i;
                    i8 = api.e.f.a;
                    i9 = api.e.f.l0;
                    o11 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$c) o11).$init(o0);
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = o0;
                    o1 = api.Z4.NavigationFragment.m(o6, o7, i8, i9, o10, o11, i12, o13);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    api.com.adguard.android.ui.fragment.protection.ProtectionFragment.J(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.x(o0);
                    if (o0 != null) { block = 46; continue; }
                case 45:
                    block = 49; continue;
                case 46:
                    i1 = ((api.I2.ProtectionViewModel$b) arg1).getDisableYoutubePlayer();
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    i3 = i4;
                case 48:
                    ((api.android.view.View) o0).setVisibility(i3);
                case 49:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).i;
                    i1 = api.e.f.w7;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j$d) o1).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) o0).setEndIconClickListener(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    o2 = api.d2.c.$allocate();
                    ((api.d2.c) o2).$init(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).e;
                    i1 = ((api.I2.ProtectionViewModel$b) arg1).getUsageAccessGiven();
                    arg1 = ((api.I2.ProtectionViewModel$b) arg1).getPrivacyUrl();
                    api.com.adguard.android.ui.fragment.protection.ProtectionFragment.K(o0, i1, arg1);
                    return;
                case 50:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.ProtectionViewModel$b.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
