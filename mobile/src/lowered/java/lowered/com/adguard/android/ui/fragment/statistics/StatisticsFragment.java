package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment) */
public final class StatisticsFragment {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object localization;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$H.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$H) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$I.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$I) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$J.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$J) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.StatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$K) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$L) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$F) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$G) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V */
    public static void A(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).V(arg2, arg3);
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).W(arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).X(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lx5/n; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).progress;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).recycler;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LV2/m; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;ILandroid/os/Bundle;)V */
    public static void J(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).c0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).d0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LN4/Q;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LC5/b;)LN4/Q; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).e0(arg2);
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/widget/ImageView;LC5/b;)V */
    public static void O(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).f0(arg2, arg3);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).h0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).j0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).k0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).l0(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V */
    public static void T(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).n0(arg2, arg3, arg4);
        return;
    }

    /** Z()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** a0()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** d0(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void d0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.C5.OptionalHolder) arg4).a();
        o0 = bridge.Runtime.cast(o0, api.F2.SelectedItem3.class);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setItemSelectedQuietly(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$w.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$w) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** e0(LC5/b;)LN4/Q; */
    public static Object e0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).recycler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$y) o2).$init(configurationHolder, self);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** g0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;Landroid/view/View;)V */
    public static void g0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = ((api.V2.StatisticsViewModel$j) arg2).m();
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).m0(arg2, arg3);
        return;
    }

    /** i0(LL4/b;Landroid/view/View;)V */
    public static void i0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment.g0(arg1, arg2, arg3);
        return;
    }

    /** y(LL4/b;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment.i0(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V */
    public static void z(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) arg1).U(arg2, arg3);
        return;
    }

    /** U(Ljava/util/List;LV2/m$j;)V */
    public static void U(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$q.$allocate();
                    o1 = ((api.V2.StatisticsViewModel$j) arg2).s();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$q) o0).$init(self, o1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.V2.StatisticsViewModel$j) arg2).b();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = 10;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.W2.AppStatisticsToShow.class);
                    o4 = ((api.V2.StatisticsViewModel$j) arg2).a();
                    o5 = ((api.W2.AppStatisticsToShow) o3).d();
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 == null) { block = 7; continue; }
                case 4:
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = api.f7.q.x(o4, i1);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.W2.CompanyStatisticsToShow.class);
                    o7 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$l) o7).$init(self, o6);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 5; continue;
                case 7:
                    o5 = api.f7.q.m();
                case 8:
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a.$allocate();
                    o6 = api.C5.Holder.$allocate();
                    o7 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o6).$init(o7);
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$a) o4).$init(self, o3, o5, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 2; continue;
                case 9:
                    ((api.java.util.List) arg1).addAll(o2);
                    i0 = ((api.V2.StatisticsViewModel$j) arg2).q();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$o) o0).$init(self);
                    ((api.java.util.List) arg1).add(o0);
                    block = 12; continue;
                case 11:
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$b) o0).$init(self);
                    ((api.java.util.List) arg1).add(o0);
                case 12:
                    o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r.$allocate();
                    o2 = ((api.V2.StatisticsViewModel$j) arg2).t();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) o0).$init(self, o2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.V2.StatisticsViewModel$j) arg2).l();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 18; continue; }
                case 13:
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.W2.CompanyStatisticsToShow.class);
                    o3 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$g) o3).$init(self, o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 14; continue;
                case 16:
                    ((api.java.util.List) arg1).addAll(o2);
                    iA2 = ((api.V2.StatisticsViewModel$j) arg2).r();
                    if (iA2 == 0) { block = 19; continue; }
                case 17:
                    arg2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$p) arg2).$init(self);
                    ((api.java.util.List) arg1).add(arg2);
                    block = 19; continue;
                case 18:
                    arg2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$h) arg2).$init(self);
                    ((api.java.util.List) arg1).add(arg2);
                case 19:
                    return;
            }
        }
    }

    /** V(Ljava/util/List;LV2/m$j;)V */
    public static void V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$d) o0).$init(self);
        ((api.java.util.List) arg1).add(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c.$allocate();
        l1 = Double.doubleToRawLongBits(((api.V2.StatisticsViewModel$j) arg2).c());
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) o0).$init(self, Double.longBitsToDouble(l1));
        ((api.java.util.List) arg1).add(o0);
        return;
    }

    /** W(Ljava/util/List;LV2/m$j;)V */
    public static void W(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i10 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s.$allocate();
        o1 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Dns;
        o2 = ((api.V2.StatisticsViewModel$j) arg2).o();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) o0).$init(self, o1, o2);
        ((api.java.util.List) arg1).add(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$j.$allocate();
        o5 = ((api.V2.StatisticsViewModel$j) arg2).f();
        o6 = ((api.V2.StatisticsViewModel$j) arg2).g();
        o7 = ((api.V2.StatisticsViewModel$j) arg2).m();
        o8 = api.C5.Holder.$allocate();
        o1 = api.java.lang.Boolean.FALSE;
        ((api.C5.Holder) o8).$init(o1);
        o9 = api.C5.OptionalHolder.$allocate();
        i2 = 0;
        o2 = null;
        i10 = 1;
        ((api.C5.OptionalHolder) o9).$init(o2, i10, o2);
        o3 = o0;
        o4 = self;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$j) o3).$init(o4, o5, o6, o7, o8, o9);
        ((api.java.util.List) arg1).add(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$k.$allocate();
        o5 = ((api.V2.StatisticsViewModel$j) arg2).h();
        o6 = ((api.V2.StatisticsViewModel$j) arg2).i();
        o7 = ((api.V2.StatisticsViewModel$j) arg2).m();
        o8 = api.C5.Holder.$allocate();
        ((api.C5.Holder) o8).$init(o1);
        o9 = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) o9).$init(o2, i10, o2);
        o3 = o0;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$k) o3).$init(o4, o5, o6, o7, o8, o9);
        ((api.java.util.List) arg1).add(o0);
        return;
    }

    /** X(Ljava/util/List;LV2/m$j;)V */
    public static void X(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i9 = 0, i10 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s.$allocate();
        o1 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Requests;
        o2 = ((api.V2.StatisticsViewModel$j) arg2).p();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) o0).$init(self, o1, o2);
        ((api.java.util.List) arg1).add(o0);
        o7 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$n.$allocate();
        o2 = ((api.V2.StatisticsViewModel$j) arg2).j();
        o3 = ((api.V2.StatisticsViewModel$j) arg2).k();
        o4 = ((api.V2.StatisticsViewModel$j) arg2).m();
        o5 = api.C5.Holder.$allocate();
        o8 = api.java.lang.Boolean.FALSE;
        ((api.C5.Holder) o5).$init(o8);
        o6 = api.C5.OptionalHolder.$allocate();
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.C5.OptionalHolder) o6).$init(o9, i10, o9);
        o0 = o7;
        o1 = self;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$n) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.java.util.List) arg1).add(o7);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$m) o0).$init(self);
        ((api.java.util.List) arg1).add(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s.$allocate();
        o1 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.DataUsage;
        o2 = ((api.V2.StatisticsViewModel$j) arg2).n();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) o0).$init(self, o1, o2);
        ((api.java.util.List) arg1).add(o0);
        o7 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$i.$allocate();
        o2 = ((api.V2.StatisticsViewModel$j) arg2).d();
        o3 = ((api.V2.StatisticsViewModel$j) arg2).e();
        o4 = ((api.V2.StatisticsViewModel$j) arg2).m();
        o5 = api.C5.Holder.$allocate();
        ((api.C5.Holder) o5).$init(o8);
        o6 = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) o6).$init(o9, i10, o9);
        o0 = o7;
        o1 = self;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$i) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.java.util.List) arg1).add(o7);
        return;
    }

    /** Y()Lz/e; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.StatisticsScreen;
        return o0;
    }

    /** b0()LV2/m; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.StatisticsViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).Y();
        return o0;
    }

    /** c0(Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void c0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.C5.OptionalHolder) arg4).a();
        o0 = bridge.Runtime.cast(o0, api.F2.SelectedItem2.class);
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).setItemSelectedQuietly(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$x.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$x) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructTTS) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** f0(Landroid/widget/ImageView;LC5/b;)V */
    public static void f0(Object self, Object datePeriodOption, Object configurationHolder) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    configurationHolder = ((api.C5.OptionalHolder) configurationHolder).a();
                    configurationHolder = bridge.Runtime.cast(configurationHolder, api.V2.StatisticsViewModel$j.class);
                    if (configurationHolder != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.V2.StatisticsViewModel$j) configurationHolder).m();
                    i0 = api.m2.LongRangeExtensions.a(o0);
                    ((api.android.widget.ImageView) datePeriodOption).setImageResource(i0);
                    o0 = api.l2.v0.$allocate();
                    ((api.l2.v0) o0).$init(self, configurationHolder);
                    ((api.android.view.View) datePeriodOption).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** h0(Landroid/view/View;)V */
    public static void h0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.u;
        o1 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$z) o1).$init(option, self);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.l2.w0.$allocate();
        ((api.l2.w0) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** j0(Landroid/view/View;)V */
    public static void j0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$A) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Clear all statistics";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** k0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V */
    public static void k0(Object self, Object selectedStatisticsSortedBy, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$B) o4).$init(selectedStatisticsSortedBy, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the app statistic for applications on the main statistics screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** l0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V */
    public static void l0(Object self, Object selectedStatisticsSortedBy, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$C) o4).$init(selectedStatisticsSortedBy, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the app statistic for companies on the main statistics screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** m0(Lcom/adguard/android/storage/DatePeriod;Landroid/view/View;)V */
    public static void m0(Object self, Object selectedDatePeriod, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$D) o4).$init(selectedDatePeriod, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the Statistics fragment";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** n0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V */
    public static void n0(Object self, Object entityType, Object selectedNetworkType, Object sourceView) throws Throwable {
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
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Select the network type for the entity type \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(entityType);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$E) o4).$init(selectedNetworkType, entityType, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.e2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).getVm();
        ((api.V2.StatisticsViewModel) o0).u();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).recycler = savedInstanceState;
        iA2 = api.e.f.x7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).progress = savedInstanceState;
        iA2 = api.e.f.i7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) savedInstanceState).setEnabled(i0);
        i1 = api.e.f.J2;
        o1 = ((api.android.view.View) view).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        ((api.android.view.View) o1).setEnabled(i0);
        i0 = api.e.f.m2;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).getVm();
        o0 = ((api.V2.StatisticsViewModel) o0).getConfigurationLiveData();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$u) o3).$init(self, o1, view, savedInstanceState);
        savedInstanceState = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$v) savedInstanceState).$init(o3);
        ((api.g5.RealTimeLiveData) o0).observe(o2, savedInstanceState);
        savedInstanceState = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.Tuples$t.a(savedInstanceState, o0);
        o0 = api.f7.L.e(o0);
        i1 = api.e.f.V5;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
        o1 = api.f7.q.p(o1);
        savedInstanceState = api.e7.Tuples$t.a(savedInstanceState, o1);
        savedInstanceState = api.f7.L.e(savedInstanceState);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) view).i(o0, savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
