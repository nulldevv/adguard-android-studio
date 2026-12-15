package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment) */
public final class HomeFragment {
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object l;
    /** Le7/g; */
    public Object configurations;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object appStoreDetector;
    /** Le7/g; */
    public Object localizationManager;
    /** Le7/g; */
    public Object localization;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object protectionConfigIconsWrapper;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public Object protectionsStatusViewsWrapper;
    /** Landroid/widget/ImageView; */
    public Object update;
    /** Landroid/widget/ImageView; */
    public Object developerTools;
    /** LN4/Q; */
    public Object assistant;
    /** Lx5/t; */
    public Object taskAutomaticQueue;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object notificationPermissionLauncher;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$J.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.HomeFragment$J) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$Q) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$R.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$R) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.HomeFragment$S.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$S) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.HomeViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.HomeFragment$T.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$T) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.HomeFragment$U.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$U) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).l = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$K) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).configurations = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$L) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$M.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$M) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).settingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$N) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).appStoreDetector = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$O.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$O) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).localizationManager = o0;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$P) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/HomeFragment;)LN4/Q; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).assistant;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/a; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getConfigurations();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).developerTools;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/h; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getLinks();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/HomeFragment;)LF5/f; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getLocalization();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/HomeFragment;)Lp0/a; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/HomeFragment;)Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).protectionConfigIconsWrapper;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/HomeFragment;)Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).protectionsStatusViewsWrapper;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/HomeFragment;)Lx5/t; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).taskAutomaticQueue;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).update;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getVm();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/HomeFragment;ILandroid/os/Bundle;)V */
    public static void L(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/HomeFragment;[IILandroid/os/Bundle;)V */
    public static void M(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$j;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).m0(arg2);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void O(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).o0();
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$k;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).q0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void Q(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).r0();
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).s0(arg2);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/Q;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).assistant = arg2;
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;)Ljava/lang/Object; */
    public static Object T(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).t0(arg2);
        return arg1;
    }

    /** U(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q; */
    public static Object U(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).v0(arg2, arg3, arg4);
        return arg1;
    }

    /** V(Lcom/adguard/android/ui/fragment/HomeFragment;Li/c;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).x0(arg2);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).y0(arg2);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).z0(arg2);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/r; */
    public static Object Y(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).E0(arg2);
        return arg1;
    }

    /** Z(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/n; */
    public static Object Z(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).F0(arg2);
        return arg1;
    }

    /** a0(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/model/Card;)Ls2/n; */
    public static Object a0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).G0(arg2);
        return arg1;
    }

    /** e0()LD1/a; */
    public static Object getConfigurations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).configurations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Configurations.class);
        return o0;
    }

    /** g0()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** h0()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** i0()Lp0/a; */
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** j0()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** p0(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ljava/lang/Boolean;)V */
    public static void p0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    iA2 = ((api.java.lang.Boolean) arg3).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 1:
                    arg3 = "android.permission.POST_NOTIFICATIONS";
                    iA2 = ((api.androidx.fragment.app.Fragment) arg1).shouldShowRequestPermissionRationale(arg3);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).n0(arg2);
                case 3:
                    return;
            }
        }
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ljava/lang/Boolean;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment.p0(arg1, arg2, arg3);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/app/Activity;II)I */
    public static int y(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).b0(arg2, arg3, arg4);
        return iA0;
    }

    /** z(Lcom/adguard/android/ui/fragment/HomeFragment;)LY2/c; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).getAppStoreDetector();
        return arg1;
    }

    /** z0(Landroid/view/View;)V */
    public static void z0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$E) o2).$init(o0, sourceView, self);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** A0(LI2/G$i$a$c;)V */
    public static void A0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$F) o2).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** B0(LI2/G$i$b;)V */
    public static void B0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$G) o2).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** C0(LI2/G$i$c;)V */
    public static void C0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$H) o2).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** D0(LI2/G$i$d;)V */
    public static void D0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$I) o2).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** E0(LI2/G$g;)Ls2/r; */
    public static Object E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$g$f$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.s2.StoryArgs$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$g$f$a.class);
                    l1 = ((api.I2.HomeViewModel$g$f) arg1).c();
                    ((api.s2.StoryArgs$a) o0).$init(l1);
                    block = 9; continue;
                case 2:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$g$f$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.s2.StoryArgs$d.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$g$f$c.class);
                    l1 = ((api.I2.HomeViewModel$g$f) arg1).c();
                    ((api.s2.StoryArgs$d) o0).$init(l1);
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$g$f$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.s2.StoryArgs$c.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$g$f$b.class);
                    l1 = ((api.I2.HomeViewModel$g$f) arg1).c();
                    ((api.s2.StoryArgs$c) o0).$init(l1);
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$g$g ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.s2.StoryArgs$e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$g$g.class);
                    arg1 = ((api.I2.HomeViewModel$g$g) arg1).c();
                    ((api.s2.StoryArgs$e) o0).$init(arg1);
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return o0;
            }
        }
    }

    /** F0(LI2/G$g;)Ls2/n; */
    public static Object F0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I2.HomeViewModel$g) arg1).getCard();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).G0(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** G0(Lcom/adguard/android/model/Card;)Ls2/n; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$n.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 2:
                    arg1 = api.s2.StoriesStrategy.StatisticsSavedData;
                    block = 9; continue;
                case 3:
                    arg1 = api.s2.StoriesStrategy.StatisticsTrackersBlocked;
                    block = 9; continue;
                case 4:
                    arg1 = api.s2.StoriesStrategy.StatisticsAdsBlocked;
                    block = 9; continue;
                case 5:
                    arg1 = api.s2.StoriesStrategy.WatchVideosAdFree;
                    block = 9; continue;
                case 6:
                    arg1 = api.s2.StoriesStrategy.MorePrivacyTools;
                    block = 9; continue;
                case 7:
                    arg1 = api.s2.StoriesStrategy.UnlockAdvancedFeatures;
                    block = 9; continue;
                case 8:
                    arg1 = api.s2.StoriesStrategy.BackgroundWork;
                case 9:
                    return arg1;
            }
        }
    }

    /** b0(Landroid/app/Activity;II)I */
    public static int b0(Object self, Object activity, int cardCount, int recyclerWidth) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.b.n;
                    i0 = api.y3.DimensionExtensions.d(activity, i0);
                    i1 = api.e.b.m;
                    iA1 = api.y3.DimensionExtensions.d(activity, i1);
                    i1 = cardCount + 1;
                    i1 = i1 * i0;
                    i1 = recyclerWidth - i1;
                    i1 = i1 / cardCount;
                    i2 = 0;
                    o2 = null;
                    i3 = recyclerWidth;
                case 1:
                    if (i2 >= cardCount) { block = 3; continue; }
                case 2:
                    i4 = iA1 + i0;
                    i3 = i3 - i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    i3 = i3 + i0;
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = i0 * 3;
                    recyclerWidth = recyclerWidth - iA1;
                    recyclerWidth = recyclerWidth / 2;
                    i1 = recyclerWidth - i0;
                case 6:
                    return i1;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).f0();
        return o0;
    }

    /** c0(Lz1/i;)Lcom/adguard/android/ui/fragment/HomeFragment$e; */
    public static Object c0(Object self, Object channel) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getSettingsManager();
                    o0 = ((api.a1.SettingsManager) o0).getTheme();
                    o1 = api.com.adguard.android.storage.Theme.SystemDynamic;
                    i2 = 4;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                    if (o0 != o1) { block = 9; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$n.b;
                    iA1 = ((api.java.lang.Enum) channel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i5) { block = 8; continue; }
                case 2:
                    if (iA1 == i4) { block = 7; continue; }
                case 3:
                    if (iA1 == i3) { block = 7; continue; }
                case 4:
                    if (iA1 != i2) { block = 6; continue; }
                case 5:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$b.$allocate();
                    i0 = api.e.e.x;
                    i1 = api.e.e.y;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$b) channel).$init(i0, i1);
                    block = 17; continue;
                case 6:
                    channel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) channel).$init();
                    throw (Throwable) channel;
                case 7:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$b.$allocate();
                    i0 = api.e.e.s;
                    i1 = api.e.e.t;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$b) channel).$init(i0, i1);
                    block = 17; continue;
                case 8:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$b.$allocate();
                    i0 = api.e.e.u;
                    i1 = api.e.e.v;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$b) channel).$init(i0, i1);
                    block = 17; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$n.b;
                    iA1 = ((api.java.lang.Enum) channel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i5) { block = 16; continue; }
                case 10:
                    if (iA1 == i4) { block = 15; continue; }
                case 11:
                    if (iA1 == i3) { block = 15; continue; }
                case 12:
                    if (iA1 != i2) { block = 14; continue; }
                case 13:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$a.$allocate();
                    i0 = api.e.e.w;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$a) channel).$init(i0);
                    block = 17; continue;
                case 14:
                    channel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) channel).$init();
                    throw (Throwable) channel;
                case 15:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$a.$allocate();
                    i0 = api.e.e.r;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$a) channel).$init(i0);
                    block = 17; continue;
                case 16:
                    channel = api.com.adguard.android.ui.fragment.HomeFragment$e$a.$allocate();
                    i0 = api.e.e.q;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$e$a) channel).$init(i0);
                case 17:
                    return channel;
            }
        }
    }

    /** d0()LY2/c; */
    public static Object getAppStoreDetector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).appStoreDetector;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y2.AppStoreDetector.class);
        return o0;
    }

    /** f0()Lz/e; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.HomeScreen;
        return o0;
    }

    /** k0()LI2/G; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).l;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.HomeViewModel.class);
        return o0;
    }

    /** l0(Landroid/os/Bundle;)V */
    public static void l0(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = ((api.android.app.Activity) savedInstanceState).getIntent();
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    savedInstanceState = null;
                case 5:
                    if (savedInstanceState != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i0 = 0;
                    o0 = null;
                    o1 = "start_protection";
                    i0 = ((api.android.content.Intent) savedInstanceState).getBooleanExtra(o1, i0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    ((api.I2.HomeViewModel) o0).L0();
                case 9:
                    ((api.android.content.Intent) savedInstanceState).removeExtra(o1);
                    return;
            }
        }
    }

    /** m0(Lcom/adguard/android/ui/fragment/HomeFragment$j;)V */
    public static void m0(Object self, Object expiredStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$j$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(expiredStrategy, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    expiredStrategy = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b.License;
                    block = 4; continue;
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$j$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(expiredStrategy, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 3:
                    expiredStrategy = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b.Trial;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    i0 = ((api.I2.HomeViewModel) o0).getPromoScreenShown();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).o0();
                    block = 9; continue;
                case 6:
                    i1 = 1;
                    if (i0 != i1) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    i0 = ((api.I2.HomeViewModel) o0).getExpiredLicenseOrTrialScreenShown();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o1 = api.g5.Navigation.a;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    o0 = "expired_type_key";
                    ((api.android.os.Bundle) o4).putSerializable(o0, expiredStrategy);
                    expiredStrategy = ((api.com.adguard.android.ui.fragment.HomeFragment) self).f0();
                    api.x3.BundleExtensions.i(o4, expiredStrategy);
                    expiredStrategy = api.e7.Unit.a;
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.class;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                case 9:
                    return;
                case 10:
                    expiredStrategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) expiredStrategy).$init();
                    throw (Throwable) expiredStrategy;
            }
        }
    }

    /** n0(Landroid/view/View;)V */
    public static void n0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) view).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        i2 = 0;
        o2 = null;
        o2 = new api.e7.Tuples$n[i2];
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$o) o3).$init(view);
        ((api.g5.Navigation) o0).o(o1, o2, o3);
        return;
    }

    /** o0()V */
    public static void o0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        o2 = "promo_shown";
        i4 = 1;
        ((api.android.os.BaseBundle) o3).putBoolean(o2, i4);
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).f0();
        api.x3.BundleExtensions.i(o3, o2);
        o2 = api.e7.Unit.a;
        i7 = 56;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    iA3 = 123;
                    if (requestCode == iA3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    requestCode = -1;
                    iA3 = 1;
                    if (resultCode == requestCode) { block = 6; continue; }
                case 3:
                    if (resultCode == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    l0 = 0L;
                    resultCode = 0;
                    oA2 = null;
                    api.I2.HomeViewModel.p0(oA1, l0, iA3, oA2);
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getBus();
                    oA2 = api.J.CheckHttpsCaEvent.a;
                    o0 = api.J.CheckHttpsCaEvent.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) oA1).a(o0, oA2);
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    ((api.I2.HomeViewModel) oA1).q0(iA3);
                case 7:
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
        iA3 = api.e.g.V0;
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
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).assistant = o0;
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).notificationPermissionLauncher = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.x5.TaskAutomaticQueue) o1).d();
                case 2:
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).protectionsStatusViewsWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o0).w();
                case 4:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        ((api.I2.HomeViewModel) o0).r0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        ((api.I2.HomeViewModel) o0).t0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        ((api.I2.HomeViewModel) o0).v0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        ((api.I2.HomeViewModel) o0).s0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        ((api.I2.HomeViewModel) o0).m0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).f0();
        ((api.I2.HomeViewModel) o0).u0(o1);
        ((api.com.adguard.android.ui.fragment.HomeFragment) self).r0();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        o0 = ((api.I2.HomeViewModel) o0).getQueueDialogsHandler();
        ((api.I2.HomeViewModel$j) o0).l();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = api.androidx.activity.result.contract.ActivityResultContracts$RequestPermission.$allocate();
                    ((api.androidx.activity.result.contract.ActivityResultContracts$RequestPermission) o0).$init();
                    o1 = api.P1.l.$allocate();
                    ((api.P1.l) o1).$init(self, view);
                    o0 = ((api.androidx.fragment.app.Fragment) self).registerForActivityResult(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).notificationPermissionLauncher = o0;
                    i0 = api.e.f.x7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).w0(view);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).u0();
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o1).$init(self, view);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).protectionsStatusViewsWrapper = o1;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o1).$init(self, view);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).protectionConfigIconsWrapper = o1;
                    i5 = api.e.f.L9;
                    i6 = api.e.f.P;
                    o8 = api.com.adguard.android.ui.fragment.HomeFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$p) o8).$init(self);
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = self;
                    o4 = view;
                    o1 = api.Z4.NavigationFragment.m(o3, o4, i5, i6, o7, o8, i9, o10);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).update = o1;
                    i5 = api.e.f.R2;
                    i6 = api.e.f.t4;
                    i9 = 12;
                    i8 = 0;
                    o8 = null;
                    o1 = api.Z4.NavigationFragment.m(o3, o4, i5, i6, o7, o8, i9, o10);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).developerTools = o1;
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o1).setEnabled(i3);
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    o1 = ((api.I2.HomeViewModel) o1).getIntegrationStateLiveData();
                    o4 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o5 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o6 = api.com.adguard.android.ui.fragment.HomeFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$q) o6).$init(self);
                    o7 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o7).$init(o6);
                    ((api.g5.RealTimeLiveData) o1).observe(o4, o7);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    o1 = ((api.I2.HomeViewModel) o1).getCardViewConfigurationLiveData();
                    o4 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o6 = api.com.adguard.android.ui.fragment.HomeFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$r) o6).$init(self, o2, view, o0);
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o0).$init(o6);
                    ((api.g5.RealTimeLiveData) o1).observe(o4, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    o0 = ((api.I2.HomeViewModel) o0).getProtectionIconsConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$s) o2).$init(self);
                    o4 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o4).$init(o2);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, o4);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).protectionsStatusViewsWrapper;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    o1 = ((api.I2.HomeViewModel) o1).I();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o0).p(view, o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    o0 = ((api.I2.HomeViewModel) o0).getProtectionConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$t) o2).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) view).$init(o2);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, view);
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    view = ((api.I2.HomeViewModel) view).getHttpsFilteringStateLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$u) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = api.x5.TaskAutomaticQueue.$allocate();
                    ((api.x5.TaskAutomaticQueue) view).$init();
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue = view;
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    view = ((api.I2.HomeViewModel) view).getQueueDialogsHandler();
                    view = ((api.I2.HomeViewModel$j) view).getDialogConfigurationsLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$v) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    view = ((api.I2.HomeViewModel) view).getApplicationUpdateLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$w) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$b$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b$b$b) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    ((api.I2.HomeViewModel) view).q0(i3);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).l0(savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }

    /** q0(LI2/G$k;)V */
    public static void q0(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.HomeViewModel$k) configuration).a();
                    i1 = ((api.J.HttpsFilteringState) o1).getHttpsFilteringAvailable();
                    if (i1 != 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.I2.HomeViewModel$k) configuration).b();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    configuration = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (configuration != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(configuration);
                    iA1 = api.e.l.Tc;
                    configuration = ((api.a5.AbstractSnackBuilder) o0).r(iA1);
                    configuration = bridge.Runtime.cast(configuration, api.a5.Snack$h.class);
                    i0 = api.e.l.Qc;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$x) o1).$init(self);
                    configuration = ((api.a5.DefaultSnackBuilder) configuration).D(i0, o1);
                    configuration = bridge.Runtime.cast(configuration, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) configuration).y();
                    return;
                case 7:
                    iA1 = ((api.I2.HomeViewModel$k) configuration).b();
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    configuration = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (configuration != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$y) o1).$init(self, o0);
                    ((api.x5.TaskAutomaticQueue) configuration).c(o1);
                    return;
            }
        }
    }

    /** r0()V */
    public static void r0(Object self) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
        l1 = 1500L;
        ((api.I2.HomeViewModel) o0).o0(l1);
        return;
    }

    /** s0(Landroid/view/View;)V */
    public static void s0(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidTOrNewer();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment) self).notificationPermissionLauncher;
                    if (view == null) { block = 4; continue; }
                case 2:
                    o0 = "android.permission.POST_NOTIFICATIONS";
                    ((api.androidx.activity.result.ActivityResultLauncher) view).launch(o0);
                    block = 4; continue;
                case 3:
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).n0(view);
                case 4:
                    return;
            }
        }
    }

    /** t0(LI2/G$i;)Ljava/lang/Object; */
    public static Object t0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (config instanceof api.I2.HomeViewModel$i$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    config = bridge.Runtime.cast(config, api.I2.HomeViewModel$i$d.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).D0(config);
                    block = 20; continue;
                case 2:
                    i0 = (config instanceof api.I2.HomeViewModel$i$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    config = bridge.Runtime.cast(config, api.I2.HomeViewModel$i$c.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).C0(config);
                    block = 20; continue;
                case 4:
                    i0 = (config instanceof api.I2.HomeViewModel$i$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    config = bridge.Runtime.cast(config, api.I2.HomeViewModel$i$b.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).B0(config);
                    block = 20; continue;
                case 6:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    config = bridge.Runtime.cast(config, api.I2.HomeViewModel$i$a$c.class);
                    ((api.com.adguard.android.ui.fragment.HomeFragment) self).A0(config);
                    block = 20; continue;
                case 8:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 9:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$z) o1).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o2).c(o1);
                    block = 20; continue;
                case 14:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$b ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return o1;
                case 17:
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    return o1;
                case 19:
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$A) o1).$init(o0, self, config);
                    ((api.x5.TaskAutomaticQueue) o2).c(o1);
                case 20:
                    config = api.e7.Unit.a;
                    return config;
                case 21:
                    config = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) config).$init();
                    throw (Throwable) config;
            }
        }
    }

    /** u0()V */
    public static void u0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getConfigurations();
                    o0 = ((api.D1.Configurations) o0).m();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).c0(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i2 = api.e.f.w6;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.adguard.android.ui.fragment.HomeFragment$e) o0).a();
                    ((api.android.widget.ImageView) o1).setImageResource(i0);
                case 5:
                    return;
            }
        }
    }

    /** v0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q; */
    public static Object v0(Object self, Object recyclerView, Object view, Object configsHolder) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.e.f.U7;
        o1 = api.N4.RecyclerOrientation.HORIZONTAL;
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$B) o2).$init(self, configsHolder, recyclerView);
        recyclerView = api.N4.LinearRecyclerPackager$K.a(view, i0, o1, o2);
        return recyclerView;
    }

    /** w0(Landroid/view/View;)V */
    public static void w0(Object self, Object rootView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.f.f9;
        o0 = ((api.android.view.View) rootView).findViewById(i0);
        i1 = api.e.f.X5;
        o1 = ((api.android.view.View) o0).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        i2 = api.e.e.Z0;
        ((api.android.widget.ImageView) o1).setImageResource(i2);
        i1 = api.e.f.B6;
        o1 = ((api.android.view.View) o0).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
        o2 = ((api.android.view.View) rootView).getContext();
        i3 = api.e.l.xz;
        o2 = ((api.android.content.Context) o2).getString(i3);
        ((api.android.widget.TextView) o1).setText(o2);
        i1 = api.e.f.m9;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        rootView = ((api.android.view.View) rootView).getContext();
        i1 = api.e.l.cc;
        rootView = ((api.android.content.Context) rootView).getString(i1);
        ((api.android.widget.TextView) o0).setText(rootView);
        return;
    }

    /** x0(Li/c;)V */
    public static void x0(Object self, Object updateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.i.AppBackendUpdateInfo) updateInfo).d();
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    o1 = ((api.i.AppBackendUpdateInfo) updateInfo).c();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    iA1 = api.e.l.Hc;
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    updateInfo = ((api.androidx.fragment.app.Fragment) self).getString(iA1, o1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(updateInfo, o1);
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    updateInfo = ((api.a5.AbstractSnackBuilder) o1).v(updateInfo);
                    updateInfo = bridge.Runtime.cast(updateInfo, api.a5.Snack$h.class);
                    i0 = -2;
                    updateInfo = ((api.a5.AbstractSnackBuilder) updateInfo).k(i0);
                    updateInfo = bridge.Runtime.cast(updateInfo, api.a5.Snack$h.class);
                    i0 = api.e.l.Gc;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$C) o1).$init(self);
                    updateInfo = ((api.a5.DefaultSnackBuilder) updateInfo).D(i0, o1);
                    updateInfo = bridge.Runtime.cast(updateInfo, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) updateInfo).y();
                    updateInfo = ((api.com.adguard.android.ui.fragment.HomeFragment) self).getVm();
                    ((api.I2.HomeViewModel) updateInfo).H();
                    return;
            }
        }
    }

    /** y0(Landroid/view/View;)V */
    public static void y0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) self).taskAutomaticQueue;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$D) o2).$init(o0, sourceView, self);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }
}
