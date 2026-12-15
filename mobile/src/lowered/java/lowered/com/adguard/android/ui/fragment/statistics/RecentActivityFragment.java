package lowered.com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt (com.adguard.android.ui.fragment.statistics.RecentActivityFragment) */
public final class RecentActivityFragment {
    /** Ljava/text/SimpleDateFormat; */
    public static Object A;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a; */
    public static Object z;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object search;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object collapsedSearchView;
    /** Landroid/widget/ImageView; */
    public Object filterButton;
    /** LC5/c; */
    public Object configurationHolder;
    /** Lb5/b; */
    public Object exportProgress;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h; */
    public Object searchListener;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object createDocumentLauncher;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.z = o0;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "HH:mm:ss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.A = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$m) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$n) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.RecentActivityViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$p) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).iconCache = o0;
        o0 = api.C5.WeakHolder.$allocate();
        i2 = 1;
        ((api.C5.WeakHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).configurationHolder = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$h) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).searchListener = o0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument.$allocate();
        o1 = api.B5.MimeType.Application_Zip;
        o1 = ((api.B5.MimeType) o1).getMime();
        ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) o0).$init(o1);
        o1 = api.l2.Y.$allocate();
        ((api.l2.Y) o1).$init(self);
        o0 = ((api.androidx.fragment.app.Fragment) self).registerForActivityResult(o0, o1);
        o1 = "registerForActivityResult(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).createDocumentLauncher = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.i0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.Z(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.W(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LC5/c; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).configurationHolder;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lx5/n; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).getIconCache();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).progress;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).recyclerView;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).search;
        return arg1;
    }

    /** K()Ljava/text/SimpleDateFormat; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.A;
        return o0;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LV2/l; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).getVm();
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;ILandroid/os/Bundle;)V */
    public static void M(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Ljava/lang/String; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).b0();
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).c0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).d0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;)Le7/E; */
    public static Object Q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).e0(arg2);
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LN4/Q;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object S(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).j0(arg2, arg3);
        return arg1;
    }

    /** T(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V */
    public static void T(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).k0(arg2, arg3, arg4);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/app/Activity;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).l0(arg2, arg3);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Le7/E; */
    public static Object V(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).m0();
        return arg1;
    }

    /** W(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).getVm();
                    ((api.V2.RecentActivityViewModel) arg1).T(arg2);
                case 2:
                    return;
            }
        }
    }

    /** X()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.v0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.NavigationFragment.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** h0(Landroid/widget/ImageView;)V */
    public static void h0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.q;
        o1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.l2.a0.$allocate();
        ((api.l2.a0) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** i0(LL4/b;Landroid/view/View;)V */
    public static void i0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** Y()LV2/l; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.RecentActivityViewModel.class);
        return o0;
    }

    /** a0()Landroid/os/Parcelable; */
    public static Object a0(Object self) throws Throwable {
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
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** b0()Ljava/lang/String; */
    public static Object b0(Object self) throws Throwable {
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
                    o1 = "search query";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** c0(LV2/l$g;)V */
    public static void c0(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    configuration = ((api.V2.RecentActivityViewModel$g) configuration).getExportState();
                    i0 = (configuration instanceof api.V2.RecentActivityViewModel$h$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = configuration;
                    o2 = bridge.Runtime.cast(o2, api.V2.RecentActivityViewModel$h$c.class);
                    i2 = ((api.V2.RecentActivityViewModel$h$c) o2).a();
                    ((api.b5.ProgressSnackbarWrapper) o0).f(i2);
                    o0 = api.e7.Unit.a;
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 26; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o2 = api.a5.Snack$i.$allocate();
                    ((api.a5.Snack$i) o2).$init(o0);
                    i0 = api.e.l.xv;
                    o0 = ((api.a5.AbstractSnackBuilder) o2).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$i.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.ProgressSnackbarWrapper.class);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    configuration = bridge.Runtime.cast(configuration, api.V2.RecentActivityViewModel$h$c.class);
                    iA1 = ((api.V2.RecentActivityViewModel$h$c) configuration).a();
                    ((api.b5.ProgressSnackbarWrapper) o0).e(iA1);
                    o1 = o0;
                case 9:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress = o1;
                    block = 26; continue;
                case 10:
                    i0 = (configuration instanceof api.V2.RecentActivityViewModel$h$d ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 13:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress = o1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i2 = api.e.l.yv;
                    o3 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$f) o3).$init(configuration, self, o0);
                    o1 = ((api.a5.DefaultSnackBuilder) o1).D(i2, o3);
                    o1 = bridge.Runtime.cast(o1, api.a5.Snack$h.class);
                    i3 = api.e.l.Av;
                    o2 = configuration;
                    o2 = bridge.Runtime.cast(o2, api.V2.RecentActivityViewModel$h$d.class);
                    o2 = ((api.V2.RecentActivityViewModel$h$d) o2).a();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$g) o3).$init(configuration, self, o0);
                    configuration = ((api.a5.AbstractSnackBuilder) o1).u(o2, o3);
                    configuration = bridge.Runtime.cast(configuration, api.a5.Snack$h.class);
                    i0 = 5000;
                    configuration = ((api.a5.AbstractSnackBuilder) configuration).k(i0);
                    configuration = bridge.Runtime.cast(configuration, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) configuration).y();
                case 15:
                    configuration = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                    ((api.V2.RecentActivityViewModel) configuration).N();
                    block = 26; continue;
                case 16:
                    o0 = api.V2.RecentActivityViewModel$h$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(configuration, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    configuration = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress;
                    if (configuration == null) { block = 19; continue; }
                case 18:
                    ((api.b5.SnackbarWrapper) configuration).a();
                case 19:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress = o1;
                    configuration = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (configuration == null) { block = 21; continue; }
                case 20:
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(configuration);
                    iA1 = api.e.l.wv;
                    configuration = ((api.a5.AbstractSnackBuilder) o0).r(iA1);
                    configuration = bridge.Runtime.cast(configuration, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) configuration).y();
                case 21:
                    configuration = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                    ((api.V2.RecentActivityViewModel) configuration).N();
                    block = 26; continue;
                case 22:
                    o0 = api.V2.RecentActivityViewModel$h$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(configuration, o0);
                    if (iA1 == 0) { block = 26; continue; }
                case 23:
                    configuration = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress;
                    if (configuration == null) { block = 25; continue; }
                case 24:
                    ((api.b5.SnackbarWrapper) configuration).a();
                case 25:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress = o1;
                case 26:
                    return;
            }
        }
    }

    /** d0(LV2/l$g;)V */
    public static void d0(Object self, Object configuration) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).filterButton;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    iA1 = ((api.V2.RecentActivityViewModel$g) configuration).getFiltersCustomized();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.e.v1;
                    block = 4; continue;
                case 3:
                    iA1 = api.e.e.u1;
                case 4:
                    ((api.android.widget.ImageView) o0).setImageResource(iA1);
                case 5:
                    return;
            }
        }
    }

    /** e0(Ljava/lang/String;)Le7/E; */
    public static Object e0(Object self, Object searchValue) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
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
                    o1 = "search query";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o1, searchValue);
                    searchValue = api.e7.Unit.a;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    searchValue = null;
                case 5:
                    return searchValue;
            }
        }
    }

    /** f0()Le7/E; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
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
                    o0 = api.e7.Unit.a;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return o0;
            }
        }
    }

    /** g0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V */
    public static void g0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).searchListener;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).w(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setText(arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).searchListener;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).k(arg2);
        return;
    }

    /** j0(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object j0(Object self, Object configurationHolder, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j) o0).$init(configurationHolder, self);
        iA1 = 2;
        i1 = 0;
        o1 = null;
        configurationHolder = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA1, o1);
        return configurationHolder;
    }

    /** k0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V */
    public static void k0(Object self, Object view, Object viewState, int highContrastTheme) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (highContrastTheme != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = api.V2.RecentActivityViewModel$j.Default;
                    if (viewState == oA3) { block = 4; continue; }
                case 3:
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setMiddleTitleColorByAttr(iA2);
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setMiddleSummaryColorByAttr(iA2);
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setEndTitleColorByAttr(iA2);
                    block = 5; continue;
                case 4:
                    iA2 = api.e.b.r;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setMiddleTitleColorByAttr(iA2);
                    iA2 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setMiddleSummaryColorByAttr(iA2);
                    iA2 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) view).setEndTitleColorByAttr(iA2);
                case 5:
                    return;
            }
        }
    }

    /** l0(Landroid/app/Activity;Landroid/view/View;)V */
    public static void l0(Object self, Object activity, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k) o4).$init(self);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "RecentActivity Clear all dialog";
        i2 = 0;
        o2 = null;
        o0 = activity;
        o3 = sourceView;
        api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** m0()Le7/E; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).createDocumentLauncher;
                        o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                        o1 = ((api.V2.RecentActivityViewModel) o1).W();
                        ((api.androidx.activity.result.ActivityResultLauncher) o0).launch(o1);
                        o0 = api.e7.Unit.a;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.wv;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    o0 = api.e7.Unit.a;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.a2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).exportProgress = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).recyclerAssistant = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).filterButton = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).f0();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).search;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getEditTextView();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.AppCompatEditText) o1).getText();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) o1).$toString();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.V2.RecentActivityViewModel) o0).l0(o1);
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onStart();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    o1 = "search query";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o2 == null) { block = 10; continue; }
                case 6:
                    o2 = ((api.android.os.BaseBundle) o2).getString(o1);
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.os.Bundle) o0).remove(o1);
                case 9:
                    o0 = o2;
                    block = 12; continue;
                case 10:
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).search;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).g0(o1, o0);
                case 14:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).collapsedSearchView;
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).g0(o1, o0);
                case 16:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).softInputModeAssistant;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    i0 = 0;
                    o0 = null;
                    o1 = "search query";
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    savedInstanceState = ((api.androidx.navigation.NavController) savedInstanceState).getPreviousBackStackEntry();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    savedInstanceState = ((api.androidx.navigation.NavBackStackEntry) savedInstanceState).getSavedStateHandle();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = ((api.androidx.lifecycle.SavedStateHandle) savedInstanceState).get(o1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    savedInstanceState = o0;
                case 5:
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o2 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.NavController) o2).getPreviousBackStackEntry();
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getSavedStateHandle();
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o3 = "recent_list_state";
                    o2 = ((api.androidx.lifecycle.SavedStateHandle) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.android.os.Parcelable.class);
                    block = 10; continue;
                case 9:
                    o2 = o0;
                case 10:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 14; continue; }
                case 11:
                    o4 = "search query company";
                    o3 = ((api.android.os.BaseBundle) o3).getString(o4);
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o4 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "company:";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.android.os.BaseBundle) o4).putString(o1, o3);
                case 14:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 19; continue; }
                case 15:
                    o3 = ((api.android.os.BaseBundle) o3).getString(o1);
                    if (o3 == null) { block = 19; continue; }
                case 16:
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 18; continue; }
                case 17:
                    ((api.android.os.Bundle) savedInstanceState).remove(o1);
                case 18:
                    savedInstanceState = o3;
                case 19:
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).recyclerView = o1;
                    i1 = api.e.f.x7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).progress = o1;
                    i1 = api.e.f.z8;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setEnabled(i3);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).search = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).collapsedSearchView = o1;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).recyclerView;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o3 = api.N4.RVFastScroller.$allocate();
                    o5 = ((api.android.view.View) view).getContext();
                    o6 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i7 = api.e.b.z;
                    i5 = api.y3.ColorExtensions.a(o5, i7);
                    o7 = ((api.android.view.View) view).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
                    i6 = api.e.b.A;
                    i6 = api.y3.ColorExtensions.a(o7, i6);
                    o7 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$d) o7).$init(o4);
                    ((api.N4.RVFastScroller) o3).$init(o1, i5, i6, o7);
                case 21:
                    i1 = api.e.f.J3;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o0 = api.l2.Z.$allocate();
                    ((api.l2.Z) o0).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(o0);
                    o0 = o1;
                case 23:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).filterButton = o0;
                    i0 = api.e.f.i7;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.android.widget.ImageView.class);
                    if (view == null) { block = 25; continue; }
                case 24:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).h0(view);
                case 25:
                    view = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).search;
                    if (view == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).searchListener;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).k(o0);
                case 27:
                    view = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(o0);
                    o1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e) o1).$init(self, savedInstanceState, o2, o4);
                    ((api.M5.UiStateViewModel) view).i(o0, o1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).search;
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).collapsedSearchView;
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.v9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.V5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.j9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i7 = api.e.f.z8;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o7};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.Tuples$t.a(view, o0);
                    o7 = api.f7.L.e(o0);
                    i0 = api.e.f.k2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    view = api.e7.Tuples$t.a(view, o0);
                    o8 = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o3).a(o4, o5, o6, o7, o8);
                    view = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).getVm();
                    ((api.V2.RecentActivityViewModel) view).l0(savedInstanceState);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).b0();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).a0();
        i0 = ((api.Z4.NavigationFragment) self).$parent$v();
        return i0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).b0();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).a0();
        ((api.com.adguard.android.ui.fragment.BackButtonFragment) self).$parent$y();
        return;
    }
}
