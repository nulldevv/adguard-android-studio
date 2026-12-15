package lowered.com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) */
public final class DeveloperToolsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a; */
    public static Object u;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object importViewModel;
    /** Le7/g; */
    public Object localizationManager;
    /** Le7/g; */
    public Object fsAdapter;
    /** Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow; */
    public Object logsExport;
    /** LO2/l; */
    public Object savedPendingImport;
    /** LN4/Q; */
    public Object assistant;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;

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
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a0.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a0) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b0) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c0) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o4 = api.I2.DeveloperToolsViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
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
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i0) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Z) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).importViewModel = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$X.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$X) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).localizationManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Y) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).fsAdapter = o0;
        o0 = api.com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.$allocate();
        o1 = api.p2.Kind$b.i;
        ((api.com.adguard.android.ui.preferences.catalog.flows.FileExportFlow) o0).$init(self, o1);
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).logsExport = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LI2/s$b;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).N(arg2);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).assistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lp0/a; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).logsExport;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).recyclerView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LI2/s; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V */
    public static void I(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).T();
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LN4/Q;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) arg1).assistant = arg2;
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
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** S(Le7/g;)LN2/a; */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.N2.ExportViewModel.class);
        return arg1;
    }

    /** U(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object U(Object self, Object view, Object holder) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U) o3).$init(holder, self);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = view;
        view = api.N4.LinearRecyclerPackager$K.c(o0, i1, o2, o3, i4, o5);
        return view;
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
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getUserFiltersEnabled();
                    i3 = api.e.l.vz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$C) o5).$init(o6);
                    o0 = o12;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o13 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getAdBlockingEnabled();
                    i3 = api.e.l.ez;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$D) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$E) o5).$init(o6);
                    o0 = o13;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o14 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getTrackingProtectionEnabled();
                    i3 = api.e.l.uz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$F) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$G) o5).$init(o6);
                    o0 = o14;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o15 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getAnnoyancesEnabled();
                    i3 = api.e.l.fz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g) o5).$init(o7, o6, o8);
                    o0 = o15;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o16 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getDnsProtectionEnabled();
                    i3 = api.e.l.jz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i) o5).$init(o6);
                    o0 = o16;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o17 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getDnsFilteringEnabled();
                    i3 = api.e.l.iz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$j) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$k) o5).$init(o6);
                    o0 = o17;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o18 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getDnsUserFiltersEnabled();
                    i3 = api.e.l.kz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$l) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$m) o5).$init(o6);
                    o0 = o18;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o19 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getFirewallEnabled();
                    i3 = api.e.l.oz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$n) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$o) o5).$init(o7, o6);
                    o0 = o19;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o20 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getExtensionsEnabled();
                    i3 = api.e.l.wz;
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$q) o4).$init(o6);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$r) o5).$init(o7, o6);
                    o0 = o20;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) o0).$init(o1, i2, i3, o4, o5);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b.$allocate();
                    i0 = api.e.l.rz;
                    o1 = ((api.I2.DeveloperToolsViewModel$b) arg1).getLogLevel();
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s) o2).$init(o6, o8, o7);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b) o5).$init(o6, i0, o1, o2);
                    o8 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c.$allocate();
                    i0 = api.e.l.lz;
                    o1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$t) o1).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c) o8).$init(o6, i0, o1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e.$allocate();
                    i0 = ((api.I2.DeveloperToolsViewModel$b) arg1).getWriteHar();
                    i1 = api.e.l.hz;
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$u) o2).$init(o6);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e) o4).$init(o6, i0, i1, o2);
                    o21 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d.$allocate();
                    i2 = ((api.I2.DeveloperToolsViewModel$b) arg1).getProxyEnabled();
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
                    o2 = new api.N4.RecyclerEntities$S[i2];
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
    public static Object getFsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).fsAdapter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.FileSystemAdapter.class);
        return o0;
    }

    /** P()LN2/b; */
    public static Object getImportViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).importViewModel;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.N2.b.class);
        return o0;
    }

    /** R()LI2/s; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.DeveloperToolsViewModel.class);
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    o0 = ((api.N2.b) o0).getState();
                    i1 = ((api.O2.ImportUiState$j) o0).getNeedsDialogResume();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    o0 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o4 = ((api.O2.ImportUiState$c) o0).getUri();
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$R.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$R) o5).$init(self);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o1, o2, o3, o4, o5, o6);
                    return;
                case 7:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).savedPendingImport;
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.O2.ImportUiState$j) o0).getUi();
                    i1 = (o1 instanceof api.O2.ImportUiState$l$k$l ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$S.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$S) o5).$init(self);
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o1, o2, o3, o4, o5, o6);
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).savedPendingImport = o0;
                case 13:
                    return;
            }
        }
    }

    /** V(Ljava/lang/String;Landroid/view/View;)V */
    public static void V(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$V) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$W.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$W) o5).$init(self);
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    o3 = privacyUrl;
                    api.B2.RelatedToUsageAccessExtensions.d(o0, o1, o2, o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** W(Landroid/view/View;)V */
    public static void W(Object self, Object sourceView) throws Throwable {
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
                    o2 = sourceView;
                    api.B2.RelatedToUsageAccessExtensions.b(o0, o1, o2, i3, i4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = -1;
                    if (resultCode == i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (data == null) { block = 14; continue; }
                case 5:
                    o3 = ((api.android.content.Intent) data).getData();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    resultCode = 1910;
                    if (requestCode == resultCode) { block = 11; continue; }
                case 8:
                    resultCode = 2610;
                    if (requestCode == resultCode) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$N.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$N) o4).$init(self);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o0, o1, o2, o3, o4, o5);
                    block = 14; continue;
                case 11:
                    oA1 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$H.$allocate();
                    resultCode = 0;
                    oA2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$H) oA1).$init(oA2);
                    data = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$I) data).$init(self);
                    o0 = api.e7.Lazy$k.NONE;
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$J.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$J) o2).$init(data);
                    data = api.e7.h.a(o0, o2);
                    o0 = api.N2.ExportViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$K.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$K) o2).$init(data);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$L.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$L) o4).$init(oA2, data);
                    oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o0, o2, o4, oA1);
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getFsAdapter();
                    o5 = ((api.l4.FileSystemAdapter) oA2).e(o3);
                    if (o5 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.S(oA1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$M.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$M) o4).$init(self);
                    o0 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.k(o0, o1, o2, o3, o4, o5);
                case 14:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(savedInstanceState);
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.O2.PendingImport.e;
                    savedInstanceState = ((api.O2.PendingImport$a) o0).a(savedInstanceState);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    savedInstanceState = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).savedPendingImport = savedInstanceState;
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
        iA3 = api.e.g.B0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).assistant = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
                    permissions = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.g(grantResults, permissions);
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
                    if (requestCode == iA2) { block = 7; continue; }
                case 5:
                    iA2 = 2610;
                    if (requestCode == iA2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o8 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$O.$allocate();
                    permissions = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getVm();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$O) o8).$init(permissions);
                    i4 = 2610;
                    i5 = 1910;
                    o0 = self;
                    o2 = self;
                    i6 = requestCode;
                    o7 = grantResults;
                    api.b2.RelatedToImportExportSettingsExtensions$x.h(o0, o1, o2, o3, i4, i5, i6, o7, o8);
                case 8:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getVm();
        ((api.I2.DeveloperToolsViewModel) o0).l();
        ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).T();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(outState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    o0 = ((api.N2.b) o0).getState();
                    o1 = ((api.O2.ImportUiState$j) o0).getPendingSettingsCheck();
                    o2 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    i3 = ((api.O2.ImportUiState$j) o0).getNeedsDialogResume();
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.O2.PendingImport.$allocate();
                    o0 = ((api.O2.ImportUiState$j) o0).getSkippedSettings();
                    o4 = ((api.O2.ImportUiState$c) o2).getUri();
                    o2 = ((api.O2.ImportUiState$c) o2).getSelectedCategories();
                    ((api.O2.PendingImport) o3).$init(o0, o1, o4, o2);
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).savedPendingImport;
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    ((api.O2.PendingImport) o3).e(outState);
                case 7:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).recyclerView = savedInstanceState;
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.V5;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o1, o0);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getVm();
                    savedInstanceState = ((api.I2.DeveloperToolsViewModel) savedInstanceState).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$P.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$P) o2).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$T.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$T) view).$init(o2);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(savedInstanceState);
                    o0 = api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Q) o0).$init(self);
                    ((api.M5.UiStateViewModel) view).i(savedInstanceState, o0);
                    view = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    view = ((api.N2.b) view).getState();
                    view = ((api.O2.ImportUiState$j) view).getDataForImport();
                    if (view != null) { block = 2; continue; }
                case 1:
                    view = ((api.com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) self).getImportViewModel();
                    ((api.M5.UiStateViewModel) view).j();
                case 2:
                    return;
            }
        }
    }
}
