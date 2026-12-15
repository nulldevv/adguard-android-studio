package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) */
public final class RequestDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c; */
    public static Object s;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object iconsCache;
    /** Le7/g; */
    public Object n;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    public long eventId;
    /** Lb5/a; */
    public Object filterRuleSnack;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$c) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        long l0 = 0L;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$J.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$J) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$K) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$L) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).iconsCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$M.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$M) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$N) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$O.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$O) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.T2.RequestDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$P) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$Q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).n = o0;
        l0 = -1L;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).eventId = l0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List; */
    public static Object A(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).y0(arg2, arg3, arg4);
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).z0(arg2, arg3);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).A0(arg2, arg3);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).B0(arg2, arg3);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).C0(arg2, arg3);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).D0(arg2, arg3);
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).E0(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List; */
    public static Object H(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).F0(arg2, arg3);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).G0(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lb5/a; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).filterRuleSnack;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).progress;
        return arg1;
    }

    /** K0()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).recyclerView;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/N; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).getThreading();
        return arg1;
    }

    /** M0(I)V */
    public static void M0(Object self, int uid) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        i0 = api.e.f.A;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "uid";
        ((api.android.os.BaseBundle) o1).putInt(o2, uid);
        oA1 = api.z.EventRefererPage.StatisticsScreen;
        api.x3.BundleExtensions.i(o1, oA1);
        oA1 = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) self).o(i0, o1);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)LT2/g; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V */
    public static void O(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).M0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lb5/a;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).filterRuleSnack = arg2;
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b;ILjava/lang/String;)LN4/Q; */
    public static Object Q(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).N0(arg2, arg3, arg4);
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IILH/w;ILandroid/view/View;)V */
    public static void R(Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).O0(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).P0(arg2, arg3, arg4, arg5);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH0/a;Landroid/view/View;)V */
    public static void T(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).Q0(arg2, arg3);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).R0(arg2, arg3, arg4, arg5);
        return;
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/e; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).getBus();
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;III)Ljava/lang/CharSequence; */
    public static Object y(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).w0(arg2, arg3, arg4);
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;II)Ljava/lang/CharSequence; */
    public static Object z(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) arg1).x0(arg2, arg3, arg4);
        return arg1;
    }

    /** A0(LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List; */
    public static Object A0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 9;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$f.class);
        o3 = ((api.G.FilteringLogEvents$f) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$f.class);
        l4 = ((api.G.FilteringLogEvents$f) o1).getCreationTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i3 = api.e.l.Xx;
        i4 = api.e.l.Yx;
        i5 = api.e.l.ay;
        i6 = api.e.b.G;
        o1 = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) o1).$init(o2, i3, i4, i5, i6);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.ww;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$f.class);
        arg2 = ((api.G.FilteringLogEvents$f) arg2).getDomain();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$f.class);
        arg2 = ((api.G.FilteringLogEvents$f) arg2).getRequestUrl();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$f.class);
        arg2 = ((api.G.FilteringLogEvents$f) arg2).getDestinationAddress();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$f.class);
        l1 = ((api.G.FilteringLogEvents$f) arg2).getCreationTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$f.class);
        l1 = ((api.G.FilteringLogEvents$f) arg2).getElapsedTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** B0(LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List; */
    public static Object B0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 10;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$h.class);
        o3 = ((api.G.FilteringLogEvents$h) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$h.class);
        l4 = ((api.G.FilteringLogEvents$h) o1).getCreationTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.Xx;
        i2 = api.e.l.Zx;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.ww;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        arg2 = ((api.G.FilteringLogEvents$h) arg2).getDomain();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        arg2 = ((api.G.FilteringLogEvents$h) arg2).getRequestUrl();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        arg2 = ((api.G.FilteringLogEvents$h) arg2).getDestinationAddress();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        l1 = ((api.G.FilteringLogEvents$h) arg2).getCreationTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        l1 = ((api.G.FilteringLogEvents$h) arg2).getElapsedTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        l1 = ((api.G.FilteringLogEvents$h) arg2).getSent();
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$h.class);
        l3 = ((api.G.FilteringLogEvents$h) arg2).getReceived();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).u0(l1, l3);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).t0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** C0(LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List; */
    public static Object C0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 13;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$k.class);
        o1 = ((api.G.FilteringLogEvents$k) o1).b();
        o3 = ((api.G.DnsRequestInfo) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$k.class);
        o1 = ((api.G.FilteringLogEvents$k) o1).b();
        l4 = ((api.G.DnsRequestInfo) o1).getStartTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.Xx;
        o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$k.class);
        o2 = ((api.G.FilteringLogEvents$k) o2).a();
        o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).V(o2);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i3 = api.e.l.pw;
        o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$k.class);
        o2 = ((api.G.FilteringLogEvents$k) o2).b();
        o2 = ((api.G.DnsRequestInfo) o2).getRequestType();
        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
        i6 = 4;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o2 = self;
        o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).W(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        arg2 = ((api.G.DnsRequestInfo) arg2).getDomain();
        arg2 = api.m2.RequestDetailsExtensions.l(arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        arg2 = ((api.G.DnsRequestInfo) arg2).getUpstream();
        i1 = api.e.l.sw;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        arg2 = ((api.G.DnsRequestInfo) arg2).getRequestUrl();
        i1 = api.e.l.Ux;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        arg2 = ((api.G.DnsRequestInfo) arg2).getAnswer();
        i1 = api.e.l.gw;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        arg2 = ((api.G.DnsRequestInfo) arg2).getOriginalAnswer();
        i1 = api.e.l.qw;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        l1 = ((api.G.DnsRequestInfo) arg2).getStartTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        iA2 = ((api.G.DnsRequestInfo) arg2).getElapsedTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).d0(iA2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        l1 = ((api.G.DnsRequestInfo) arg2).getSent();
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$k.class);
        arg2 = ((api.G.FilteringLogEvents$k) arg2).b();
        l3 = ((api.G.DnsRequestInfo) arg2).getReceived();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).u0(l1, l3);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).t0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** D0(LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List; */
    public static Object D0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 7;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$n.class);
        o3 = ((api.G.FilteringLogEvents$n) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$n.class);
        l4 = ((api.G.FilteringLogEvents$n) o1).getCreationTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.Xx;
        o2 = api.com.adguard.corelibs.proxy.RequestStatus.MODIFIED_META;
        o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).V(o2);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.xw;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$n.class);
        arg2 = ((api.G.FilteringLogEvents$n) arg2).getDomain();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$n.class);
        arg2 = ((api.G.FilteringLogEvents$n) arg2).getRequestUrl();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$n.class);
        l1 = ((api.G.FilteringLogEvents$n) arg2).getCreationTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** E0(LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List; */
    public static Object E0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i2 = 0, i3 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o1 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i2 = 21;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).$init(i2);
                    o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$o.class);
                    o2 = ((api.G.FilteringLogEvents$o) o2).b();
                    o4 = ((api.G.ProxyRequestInfo) o2).getPackageName();
                    o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$o.class);
                    o2 = ((api.G.FilteringLogEvents$o) o2).b();
                    l5 = ((api.G.ProxyRequestInfo) o2).getCreationTime();
                    i8 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
                    o3 = self;
                    o7 = arg2;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o3).s0(o4, l5, o7, i8);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
                    i2 = api.e.l.Xx;
                    o3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o3 = bridge.Runtime.cast(o3, api.G.FilteringLogEvents$o.class);
                    o3 = ((api.G.FilteringLogEvents$o) o3).a();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).V(o3);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i2, o3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
                    i2 = api.e.l.zw;
                    o3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o3 = bridge.Runtime.cast(o3, api.G.FilteringLogEvents$o.class);
                    o3 = ((api.G.FilteringLogEvents$o) o3).b();
                    o3 = ((api.G.ProxyRequestInfo) o3).getType();
                    o3 = api.m2.RequestDetailsExtensions.h(o3, o0);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i2, o3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).o0(arg2, o0);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getDomain();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getRequestUrl();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getDestinationAddress();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getModifiedMetaReasons();
                    i2 = 0;
                    o2 = null;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.m2.RequestDetailsExtensions.c(arg2, o0);
                    block = 5; continue;
                case 4:
                    arg2 = o2;
                case 5:
                    i3 = api.e.l.mx;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getModifiedContentReasons();
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg2 = api.m2.RequestDetailsExtensions.b(arg2, o0);
                    block = 8; continue;
                case 7:
                    arg2 = o2;
                case 8:
                    i3 = api.e.l.lx;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    l3 = ((api.G.ProxyRequestInfo) arg2).getCreationTime();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    l3 = ((api.G.ProxyRequestInfo) arg2).getElapsedTime();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    l3 = ((api.G.ProxyRequestInfo) arg2).getSessionId();
                    iA2 = api.e.l.Mv;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Y(l3, iA2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getHttpMethod();
                    i3 = api.e.l.kx;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getReferrerUrl();
                    i3 = api.e.l.Sx;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getRedirectUrl();
                    i3 = api.e.l.Rx;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getResourceTypes();
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg2 = api.m2.RequestDetailsExtensions.f(arg2, o0);
                    block = 11; continue;
                case 10:
                    arg2 = o2;
                case 11:
                    i3 = api.e.l.Nv;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getAppliedStealthModeOptions();
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    arg2 = api.m2.RequestDetailsExtensions.a(arg2, o0);
                    block = 14; continue;
                case 13:
                    arg2 = o2;
                case 14:
                    i3 = api.e.l.hy;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    l3 = ((api.G.ProxyRequestInfo) arg2).getSent();
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$o.class);
                    arg2 = ((api.G.FilteringLogEvents$o) arg2).b();
                    l5 = ((api.G.ProxyRequestInfo) arg2).getReceived();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).u0(l3, l5);
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).t0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b$g) arg1).getTlsConnectionDetails();
                    if (arg2 == null) { block = 16; continue; }
                case 15:
                    o2 = api.m2.RequestDetailsExtensions.i(arg2, o0);
                case 16:
                    iA2 = api.e.l.wy;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(o2, iA2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b$g) arg1).getOriginalCertificateInfo();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).n0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).b(arg1);
                    iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).c();
                    arg1 = new api.N4.RecyclerEntities$S[iA1];
                    arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).d(arg1);
                    arg1 = api.f7.q.r(arg1);
                    return arg1;
            }
        }
    }

    /** F0(LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List; */
    public static Object F0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 8;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
        o3 = ((api.G.FilteringLogEvents$r) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
        l4 = ((api.G.FilteringLogEvents$r) o1).getCreationTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.Xx;
        o2 = api.com.adguard.corelibs.proxy.RequestStatus.MODIFIED_CONTENT;
        o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).V(o2);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.yw;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$r.class);
        arg2 = ((api.G.FilteringLogEvents$r) arg2).getDomain();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$r.class);
        arg2 = ((api.G.FilteringLogEvents$r) arg2).getRequestUrl();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$r.class);
        l1 = ((api.G.FilteringLogEvents$r) arg2).getCreationTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$r.class);
        arg2 = ((api.G.FilteringLogEvents$r) arg2).getHtmlElement();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).p0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** G0(LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List; */
    public static Object G0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 10;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$s.class);
        o3 = ((api.G.FilteringLogEvents$s) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$s.class);
        l4 = ((api.G.FilteringLogEvents$s) o1).getCreationTime();
        i7 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
        o2 = self;
        o6 = arg2;
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i3 = api.e.l.Xx;
        i4 = api.e.l.gy;
        i5 = api.e.l.ay;
        i6 = api.e.b.I;
        o1 = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) o1).$init(o2, i3, i4, i5, i6);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.ww;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        arg2 = ((api.G.FilteringLogEvents$s) arg2).getDomain();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        arg2 = ((api.G.FilteringLogEvents$s) arg2).getRequestUrl();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        arg2 = ((api.G.FilteringLogEvents$s) arg2).getDestinationAddress();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        l1 = ((api.G.FilteringLogEvents$s) arg2).getCreationTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        l1 = ((api.G.FilteringLogEvents$s) arg2).getElapsedTime();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        l1 = ((api.G.FilteringLogEvents$s) arg2).getSent();
        arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$s.class);
        l3 = ((api.G.FilteringLogEvents$s) arg2).getReceived();
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).u0(l1, l3);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).t0(arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg2);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** H0(LG/h;)[LN4/S; */
    public static Object H0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.f7.q.m();
                    block = 18; continue;
                case 6:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$n.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).h0(o2);
                    block = 18; continue;
                case 8:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$s.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).k0(o2);
                    block = 18; continue;
                case 10:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$d.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).f0(o2);
                    block = 18; continue;
                case 12:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$k.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).g0(o2);
                    block = 18; continue;
                case 14:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$r.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).j0(o2);
                    block = 18; continue;
                case 16:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i2 == 0) { block = 27; continue; }
                case 17:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$o.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).i0(o2);
                case 18:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    i3 = i3 ^ i1;
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i2 = 0;
                    o2 = null;
                case 21:
                    if (o2 == null) { block = 25; continue; }
                case 22:
                    o2 = api.f7.q.b1(o2);
                    if (o2 == null) { block = 25; continue; }
                case 23:
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j.$allocate();
                    i4 = api.e.l.Rw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j) o3).$init(self, i4);
                    ((api.java.util.List) o2).add(i0, o3);
                    o3 = new api.N4.RecyclerEntities$S[i0];
                    o2 = ((api.java.util.Collection) o2).toArray(o3);
                    o2 = bridge.Runtime.cast(o2, api.N4.RecyclerEntities$S[].class);
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j.$allocate();
                    i3 = api.e.l.Rw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j) o2).$init(self, i3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$k.$allocate();
                    i4 = api.e.l.Sw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$k) o3).$init(self, i4);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).v0(arg1);
                    i4 = 3;
                    o4 = new api.N4.RecyclerEntities$S[i4];
                    ((Object[]) o4)[i0] = o2;
                    ((Object[]) o4)[i1] = o3;
                    i1 = 2;
                    ((Object[]) o4)[i1] = arg1;
                    arg1 = api.f7.q.r(o4);
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    arg1 = ((api.java.util.Collection) arg1).toArray(o0);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.N4.RecyclerEntities$S[].class);
                case 26:
                    return o2;
                case 27:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** I0(LG/h$c;I)[LN4/S; */
    public static Object I0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg1 = new api.N4.RecyclerEntities$S[i1];
                    return arg1;
                case 2:
                    o7 = ((api.G.FilteringLogEvents$c) arg1).getFirewallBlockingStrategy();
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    arg1 = new api.N4.RecyclerEntities$S[i1];
                    return arg1;
                case 4:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j.$allocate();
                    i0 = api.e.l.Rw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j) arg1).$init(self, i0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g.$allocate();
                    i4 = api.m2.RequestDetailsExtensions.g(o7);
                    i6 = api.m2.RequestDetailsExtensions.getGlobalRule(o7);
                    o2 = o0;
                    o3 = self;
                    i5 = arg2;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g) o2).$init(o3, i4, i5, i6, o7);
                    arg2 = 2;
                    oA2 = new api.N4.RecyclerEntities$S[arg2];
                    ((Object[]) oA2)[i1] = arg1;
                    iA1 = 1;
                    ((Object[]) oA2)[iA1] = o0;
                    arg1 = api.f7.q.p(oA2);
                    oA2 = new api.N4.RecyclerEntities$S[i1];
                    arg1 = ((api.java.util.Collection) arg1).toArray(oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S[].class);
                    return arg1;
            }
        }
    }

    /** J0()Lx5/n; */
    public static Object getIconsCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).iconsCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** L0()LT2/g; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T2.RequestDetailsViewModel.class);
        return o0;
    }

    /** N0(LT2/g$b$b;ILjava/lang/String;)LN4/Q; */
    public static Object N0(Object self, Object configuration, int uid, Object label) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E) o2).$init(self, configuration, uid, label);
                    iA1 = 2;
                    configuration = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configuration;
            }
        }
    }

    /** O0(IILH/w;ILandroid/view/View;)V */
    public static void O0(Object self, int titleId, int messageId, Object strategy, int uid, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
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
                    o7 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F.$allocate();
                    o1 = o7;
                    i2 = titleId;
                    i3 = messageId;
                    o4 = self;
                    o5 = strategy;
                    i6 = uid;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F) o1).$init(i2, i3, o4, o5, i6);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable firewall blocking rule";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    o4 = o7;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** P0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void P0(Object self, Object arg1, Object ruleType, Object payload, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G) o4).$init(arg1, payload, self, ruleType);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove filtering rule";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Q0(LH0/a;Landroid/view/View;)V */
    public static void Q0(Object self, Object originalCertificateInfo, Object sourceView) throws Throwable {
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
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H) o4).$init(o1, originalCertificateInfo);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Original certificate info";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** R0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void R0(Object self, Object arg1, Object ruleType, Object payload, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I) o4).$init(arg1, payload, self, ruleType);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove filtering rule";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence; */
    public static Object V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$m.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.l.cy;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.G;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                    block = 8; continue;
                case 3:
                    iA1 = api.e.l.Yx;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.G;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                    block = 8; continue;
                case 4:
                    iA1 = api.e.l.gy;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.I;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                    block = 8; continue;
                case 5:
                    iA1 = api.e.l.dy;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.E;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                    block = 8; continue;
                case 6:
                    iA1 = api.e.l.ey;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.r;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                    block = 8; continue;
                case 7:
                    iA1 = api.e.l.fy;
                    i0 = api.e.l.ay;
                    i1 = api.e.b.r;
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).w0(iA1, i0, i1);
                case 8:
                    return arg1;
            }
        }
    }

    /** W(LG/h$k;)LN4/S; */
    public static Object W(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.FilteringLogEvents$e.class);
                    arg1 = ((api.G.FilteringLogEvents$e) arg1).getBlockingReason();
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).X(arg1);
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$p ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** X(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d; */
    public static Object X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.m2.RequestDetailsExtensions.j(arg1, o0);
                    block = 4; continue;
                case 3:
                    arg1 = o1;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
                    i0 = api.e.l.hw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) o1).$init(self, i0, arg1);
                case 6:
                    return o1;
            }
        }
    }

    /** Y(JI)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object Y(Object self, long arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
        oA1 = api.java.lang.String.valueOf(arg1);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, arg2, oA1);
        return o0;
    }

    /** Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object Z(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, arg2, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object a0(Object self, long arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
        i1 = api.e.l.Wx;
        o2 = api.java.text.SimpleDateFormat.$allocate();
        o3 = "HH:mm:ss";
        o4 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o2).$init(o3, o4);
        o3 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o3).$init(arg1);
        oA1 = ((api.java.text.DateFormat) o2).format(o3);
        oA2 = "format(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oA1, oA2);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, oA1);
        return o0;
    }

    /** b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    i1 = api.e.l.aw;
                    o2 = api.G5.Networker.n;
                    arg1 = ((api.G5.Networker) o2).z(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object c0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    i1 = api.e.l.tw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** d0(I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object d0(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o7 = null, oA1 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
        i1 = api.e.l.vw;
        i3 = api.e.l.uw;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        o4 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        i6 = 4;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o2 = self;
        oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, oA1);
        return o0;
    }

    /** e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object e0(Object self, long arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o7 = null, oA1 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
        i1 = api.e.l.vw;
        i3 = api.e.l.uw;
        oA1 = api.java.lang.Long.valueOf(arg1);
        o4 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        i6 = 4;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o2 = self;
        oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, oA1);
        return o0;
    }

    /** f0(LG/h$d;)Ljava/util/List; */
    public static Object f0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$d) arg1).getAppliedRule();
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogEvents$d) arg1).getDestinationAddress();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.G.FilteringLogEvents$d) arg1).getAppliedRule();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i3 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    o1 = ((api.T2.RequestDetailsViewModel) o1).q(o2, i3);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 5:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    i2 = -1;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b.$allocate();
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$p) o2).$init(self, arg1);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$q) o3).$init(self, arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b) o0).$init(o2, o3);
                    block = 8; continue;
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.T2.RequestDetailsViewModel) o2).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b) o0).$init(o2);
                case 8:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    arg1 = ((api.G.FilteringLogEvents$d) arg1).getAppliedRule();
                    arg1 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                    o3 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o3);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o2).$init(self, o0, arg1, o1);
                    arg1 = o2;
                case 9:
                    arg1 = api.f7.q.q(arg1);
                    return arg1;
                case 10:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** g0(LG/h$k;)Ljava/util/List; */
    public static Object g0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$k) arg1).c();
                    if (o0 == null) { block = 30; continue; }
                case 1:
                    i1 = ((api.java.util.Map) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 30; continue;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$k) arg1).b();
                    o1 = ((api.G.DnsRequestInfo) o1).getDomain();
                    if (o1 == null) { block = 29; continue; }
                case 7:
                    i1 = api.N8.o.y(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 29; continue;
                case 9:
                    i1 = (arg1 instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o6 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = ((api.T2.RequestDetailsViewModel) o5).p(o6, i4);
                    if (o5 != null) { block = 13; continue; }
                case 12:
                    o3 = api.f7.q.m();
                    block = 27; continue;
                case 13:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.f7.q.x(o3, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 26; continue; }
                case 15:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i8 = -1;
                    if (i4 != i8) { block = 22; continue; }
                case 16:
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o8 = api.T2.RuleType.Block;
                    block = 19; continue;
                case 18:
                    o8 = api.T2.RuleType.Whitelist;
                case 19:
                    o9 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$o) o9).$init(self, o7, o8);
                    o10 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n) o10).$init(self, o7, o8);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b) o8).$init(o9, o10);
                    block = 25; continue;
                case 21:
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a) o8).$init(o9, o10);
                    block = 25; continue;
                case 22:
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o9 = ((api.T2.RequestDetailsViewModel) o9).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b) o8).$init(o9);
                    block = 25; continue;
                case 24:
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o9 = ((api.T2.RequestDetailsViewModel) o9).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a) o8).$init(o9);
                case 25:
                    o9 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o9).$init(self, o8, o7, o5);
                    ((api.java.util.Collection) o6).add(o9);
                    block = 14; continue;
                case 26:
                    o3 = o6;
                case 27:
                    api.f7.q.C(o2, o3);
                    block = 10; continue;
                case 28:
                    return o2;
                case 29:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 30:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** h0(LG/h$n;)Ljava/util/List; */
    public static Object h0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$n) arg1).getAppliedRules();
                    if (o0 == null) { block = 15; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    o0 = ((api.G.FilteringLogEvents$n) arg1).getAppliedRules();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i2) { block = 14; continue; }
                case 5:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o6 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i7 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    o5 = ((api.T2.RequestDetailsViewModel) o5).q(o6, i7);
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    i4 = 0;
                    o4 = null;
                    block = 11; continue;
                case 7:
                    i6 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    i7 = -1;
                    if (i6 != i7) { block = 9; continue; }
                case 8:
                    o6 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c.$allocate();
                    o7 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$r) o7).$init(self, o4);
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s) o8).$init(self, o4);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c) o6).$init(o7, o8);
                    block = 10; continue;
                case 9:
                    o6 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o7 = ((api.T2.RequestDetailsViewModel) o7).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d) o6).$init(o7);
                case 10:
                    o7 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    o4 = ((api.com.adguard.filter.NativeFilterRule) o4).ruleText;
                    o8 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o8);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o7).$init(self, o6, o4, o5);
                    o4 = o7;
                case 11:
                    if (o4 == null) { block = 13; continue; }
                case 12:
                    ((api.java.util.Collection) o1).add(o4);
                case 13:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 14:
                    return o1;
                case 15:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** i0(LG/h$o;)Ljava/util/List; */
    public static Object i0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i5 = 0, i6 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.G.FilteringLogEvents$o) arg1).b();
                    o2 = ((api.G.ProxyRequestInfo) o2).getAppliedRules();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o1 = api.f7.q.m();
                    return o1;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o3 = ((api.T2.RequestDetailsViewModel) o3).s(o1);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.T2.FilterRuleAction.class);
                    o7 = ((api.T2.FilterRuleAction) o5).q();
                    if (o7 == null) { block = 6; continue; }
                case 5:
                    o6 = api.e7.Tuples$t.a(o7, o5);
                    block = 7; continue;
                case 6:
                    i6 = 0;
                    o6 = null;
                case 7:
                    if (o6 == null) { block = 3; continue; }
                case 8:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 3; continue;
                case 9:
                    o3 = api.f7.L.s(o4);
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).cookie;
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o4, o3);
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).stealth;
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o5, o3);
                    o7 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).csp;
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o7, o3);
                    o8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).replace;
                    o8 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o8, o3);
                    o9 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).removeheader;
                    o9 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o9, o3);
                    o10 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).url;
                    o11 = ((api.java.util.Map) o3).get(o10);
                    o11 = bridge.Runtime.cast(o11, api.T2.FilterRuleAction.class);
                    o10 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).l0(o1, o10, o11);
                    o11 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).referrer;
                    o12 = ((api.java.util.Map) o3).get(o11);
                    o12 = bridge.Runtime.cast(o12, api.T2.FilterRuleAction.class);
                    o11 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).l0(o1, o11, o12);
                    o12 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).removeparam;
                    if (o12 == null) { block = 15; continue; }
                case 10:
                    o14 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o14).$init();
                    i15 = java.lang.reflect.Array.getLength(o12);
                    i6 = 0;
                    o6 = null;
                case 11:
                    if (i6 >= i15) { block = 16; continue; }
                case 12:
                    o13 = ((Object[]) o12)[i6];
                    o17 = ((api.java.util.Map) o3).get(o13);
                    o18 = o12;
                    o12 = o17;
                    o12 = bridge.Runtime.cast(o12, api.T2.FilterRuleAction.class);
                    o12 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).l0(o1, o13, o12);
                    if (o12 == null) { block = 14; continue; }
                case 13:
                    ((api.java.util.Collection) o14).add(o12);
                case 14:
                    i6 = i6 + 1;
                    o12 = o18;
                    block = 11; continue;
                case 15:
                    i14 = 0;
                    o14 = null;
                case 16:
                    if (o14 != null) { block = 18; continue; }
                case 17:
                    o14 = api.f7.q.m();
                case 18:
                    o6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).urltransform;
                    if (o6 == null) { block = 24; continue; }
                case 19:
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    i13 = java.lang.reflect.Array.getLength(o6);
                    i15 = 0;
                    o15 = null;
                case 20:
                    if (i15 >= i13) { block = 25; continue; }
                case 21:
                    i17 = i13;
                    o13 = ((Object[]) o6)[i15];
                    o18 = ((api.java.util.Map) o3).get(o13);
                    o19 = o6;
                    o6 = o18;
                    o6 = bridge.Runtime.cast(o6, api.T2.FilterRuleAction.class);
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).l0(o1, o13, o6);
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    ((api.java.util.Collection) o12).add(o6);
                case 23:
                    i15 = i15 + 1;
                    i13 = i17;
                    o6 = o19;
                    block = 20; continue;
                case 24:
                    i12 = 0;
                    o12 = null;
                case 25:
                    if (o12 != null) { block = 27; continue; }
                case 26:
                    o12 = api.f7.q.m();
                case 27:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).xmlprune;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o1, o3);
                    o6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).basicContent;
                    if (o6 == null) { block = 29; continue; }
                case 28:
                    i13 = 1;
                    o13 = new api.com.adguard.filter.NativeFilterRule[i13];
                    i15 = 0;
                    o15 = null;
                    ((Object[]) o13)[i15] = o6;
                    o6 = o13;
                    block = 30; continue;
                case 29:
                    i6 = 0;
                    o6 = null;
                case 30:
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o6, o3);
                    o13 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).extension;
                    o13 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o13, o3);
                    o15 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).jsonprune;
                    o15 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o15, o3);
                    arg1 = o13;
                    o13 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).hls;
                    o13 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o13, o3);
                    o16 = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).permissions;
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o5, o3);
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).referrerpolicy;
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o0).r0(o2, o3);
                    o3 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i0 = 16;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).$init(i0);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).a(o10);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).a(o11);
                    i0 = 0;
                    o0 = null;
                    o10 = new api.N4.RecyclerEntities$S[i0];
                    o10 = ((api.java.util.Collection) o14).toArray(o10);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o10);
                    o10 = new api.N4.RecyclerEntities$S[i0];
                    o10 = ((api.java.util.Collection) o12).toArray(o10);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o10);
                    o10 = new api.N4.RecyclerEntities$S[i0];
                    o6 = ((api.java.util.Collection) o6).toArray(o10);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o6);
                    o6 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o1).toArray(o6);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o15).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o13).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o7).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o8).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o9).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o5).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o2).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o1 = ((api.java.util.Collection) o4).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o1 = new api.N4.RecyclerEntities$S[i0];
                    o2 = o16;
                    o1 = ((api.java.util.Collection) o2).toArray(o1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o1);
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    o1 = arg1;
                    o0 = ((api.java.util.Collection) o1).toArray(o0);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o3).b(o0);
                    i0 = ((api.kotlin.jvm.internal.SpreadBuilder) o3).c();
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) o3).d(o0);
                    o0 = api.f7.q.r(o0);
                    return o0;
            }
        }
    }

    /** j0(LG/h$r;)Ljava/util/List; */
    public static Object j0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$r) arg1).getHtmlElement();
                    i0 = api.N8.o.y(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogEvents$r) arg1).getAppliedRule();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o2 = ((api.G.FilteringLogEvents$r) arg1).getAppliedRule();
                    i2 = ((api.com.adguard.filter.NativeFilterRule) o2).filterListId;
                    o0 = ((api.T2.RequestDetailsViewModel) o0).q(o1, i2);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 5:
                    o1 = ((api.G.FilteringLogEvents$r) arg1).getAppliedRule();
                    i1 = ((api.com.adguard.filter.NativeFilterRule) o1).filterListId;
                    i2 = -1;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c.$allocate();
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v) o2).$init(self, arg1);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$w) o3).$init(self, arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c) o1).$init(o2, o3);
                    block = 8; continue;
                case 7:
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.T2.RequestDetailsViewModel) o2).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d) o1).$init(o2);
                case 8:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    arg1 = ((api.G.FilteringLogEvents$r) arg1).getAppliedRule();
                    arg1 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                    o3 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o3);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o2).$init(self, o1, arg1, o0);
                    arg1 = api.f7.q.e(o2);
                    return arg1;
                case 9:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** k0(LG/h$s;)Ljava/util/List; */
    public static Object k0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$s) arg1).getAppliedRule();
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogEvents$s) arg1).getDestinationAddress();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.G.FilteringLogEvents$s) arg1).getAppliedRule();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i3 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    o1 = ((api.T2.RequestDetailsViewModel) o1).q(o2, i3);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 5:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    i2 = -1;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a.$allocate();
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$t) o2).$init(self, arg1);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$u) o3).$init(self, arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a) o0).$init(o2, o3);
                    block = 8; continue;
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.T2.RequestDetailsViewModel) o2).r(arg1);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a) o0).$init(o2);
                case 8:
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    arg1 = ((api.G.FilteringLogEvents$s) arg1).getAppliedRule();
                    arg1 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                    o3 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o3);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o2).$init(self, o0, arg1, o1);
                    arg1 = o2;
                case 9:
                    arg1 = api.f7.q.q(arg1);
                    return arg1;
                case 10:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S; */
    public static Object l0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i3 = ((api.com.adguard.filter.NativeFilterRule) arg2).filterListId;
                    o1 = ((api.T2.RequestDetailsViewModel) o1).q(o2, i3);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i2 = ((api.com.adguard.filter.NativeFilterRule) arg2).filterListId;
                    i3 = -1;
                    if (i2 != i3) { block = 13; continue; }
                case 5:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.T2.RuleType.Whitelist;
                    block = 8; continue;
                case 7:
                    arg1 = api.T2.RuleType.Block;
                case 8:
                    arg3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y) arg3).$init(self, arg2, arg1);
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$x) o0).$init(self, arg2, arg1);
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$m.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o2)[iA1];
                    i2 = 1;
                    if (iA1 == i2) { block = 12; continue; }
                case 9:
                    i2 = 2;
                    if (iA1 != i2) { block = 11; continue; }
                case 10:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b) arg1).$init(arg3, o0);
                    block = 25; continue;
                case 11:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a) arg1).$init(arg3, o0);
                    block = 25; continue;
                case 13:
                    i2 = (arg1 instanceof api.G.FilteringLogEvents$q ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$m ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$e) arg1).$init(arg3);
                    block = 25; continue;
                case 17:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d) arg1).$init(arg3);
                    block = 25; continue;
                case 19:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a) arg1).$init(arg3);
                    block = 25; continue;
                case 21:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b) arg1).$init(arg3);
                    block = 25; continue;
                case 23:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    if (iA1 == 0) { block = 26; continue; }
                case 24:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$c) arg1).$init(arg3);
                case 25:
                    arg3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    arg2 = ((api.com.adguard.filter.NativeFilterRule) arg2).ruleText;
                    o0 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) arg3).$init(self, arg1, arg2, o1);
                    return arg3;
                case 26:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0(Lcom/adguard/filter/NativeFilterRule;LT2/c;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f; */
    public static Object m0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) arg1).filterListId;
                    i1 = -1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    iA1 = ((api.com.adguard.filter.NativeFilterRule) arg1).isContentModifyingRule();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d) arg1).$init(arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$e) arg1).$init(arg2);
                case 4:
                    return arg1;
                case 5:
                    iA2 = ((api.com.adguard.filter.NativeFilterRule) arg1).isWhitelist;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = api.T2.RuleType.Whitelist;
                    block = 8; continue;
                case 7:
                    arg2 = api.T2.RuleType.Block;
                case 8:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$A) o0).$init(self, arg1, arg2);
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$z) o1).$init(self, arg1, arg2);
                    iA1 = ((api.com.adguard.filter.NativeFilterRule) arg1).isContentModifyingRule();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c) arg1).$init(o0, o1);
                    block = 11; continue;
                case 10:
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$d) arg1).$init(o0, o1);
                case 11:
                    return arg1;
            }
        }
    }

    /** n0(LH0/a;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o6 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i.$allocate();
                    i2 = api.e.l.Dx;
                    o3 = ((api.H0.OriginalCertificateInfo) arg1).c();
                    i4 = api.e.e.x1;
                    o0 = o6;
                    o1 = self;
                    o5 = arg1;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) o0).$init(o1, i2, o3, i4, o5);
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                case 3:
                    return o6;
            }
        }
    }

    /** o0(LG/h$o;Landroid/content/Context;)LN4/S; */
    public static Object o0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.FilteringLogEvents$g.class);
                    arg1 = ((api.G.FilteringLogEvents$g) arg1).getBlockedReasons();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = api.m2.RequestDetailsExtensions.d(arg1, arg2);
                case 3:
                    iA1 = api.e.l.Hv;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(o1, iA1);
                    block = 15; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.G.FilteringLogEvents$l.class);
                    arg1 = ((api.G.FilteringLogEvents$l) arg1).getFailedReasons();
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = api.m2.RequestDetailsExtensions.e(arg1, arg2);
                case 7:
                    iA1 = api.e.l.Cw;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(o1, iA1);
                    block = 15; continue;
                case 8:
                    iA2 = (arg1 instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    iA2 = (arg1 instanceof api.G.FilteringLogEvents$m ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    iA2 = (arg1 instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$q ? 1 : 0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    return o1;
                case 16:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.b2;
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
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).filterRuleSnack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).filterRuleSnack = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "filter_rule_added";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.T2.RuleType.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    ((api.T2.RequestDetailsViewModel) o1).w(o0);
                case 7:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).recyclerView = savedInstanceState;
                    iA2 = api.e.f.x7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).progress = savedInstanceState;
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 6; continue; }
                case 1:
                    o1 = "event_id";
                    l2 = -1L;
                    l4 = ((api.android.os.BaseBundle) savedInstanceState).getLong(o1, l2);
                    savedInstanceState = api.java.lang.Long.valueOf(l4);
                    l4 = ((api.java.lang.Number) savedInstanceState).longValue();
                    i1 = Long.compare(l4, l2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    savedInstanceState = o0;
                case 4:
                    if (savedInstanceState == null) { block = 6; continue; }
                case 5:
                    l0 = ((api.java.lang.Long) savedInstanceState).longValue();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).eventId = l0;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    savedInstanceState = ((api.T2.RequestDetailsViewModel) savedInstanceState).getLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$B) o2).$init(self);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$D) o3).$init(o2);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, o3);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    savedInstanceState = ((api.T2.RequestDetailsViewModel) savedInstanceState).getFilterRuleEventLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$C) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$D) view).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    l0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).eventId;
                    ((api.T2.RequestDetailsViewModel) view).A(l0);
                    return;
                case 6:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }

    /** p0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    i1 = api.e.l.yw;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object q0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    i1 = api.e.l.Ux;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List; */
    public static Object r0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 11; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    o5 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i6 = ((api.com.adguard.filter.NativeFilterRule) o3).filterListId;
                    o4 = ((api.T2.RequestDetailsViewModel) o4).q(o5, i6);
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    i3 = 0;
                    o3 = null;
                    block = 8; continue;
                case 7:
                    o5 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.$allocate();
                    o6 = ((api.java.util.Map) arg2).get(o3);
                    o6 = bridge.Runtime.cast(o6, api.T2.FilterRuleAction.class);
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).m0(o3, o6);
                    o3 = ((api.com.adguard.filter.NativeFilterRule) o3).ruleText;
                    o7 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o7);
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e) o5).$init(self, o6, o3, o4);
                    o3 = o5;
                case 8:
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o3);
                case 10:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 11:
                    return o0;
                case 12:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l; */
    public static Object s0(Object self, Object arg1, long arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i0 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getIconsCache();
                    o0 = ((api.x5.MemCache) o0).i(arg1);
                    o0 = bridge.Runtime.cast(o0, api.E5.Icon.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.E5.Icon) o0).a();
                case 2:
                    o2 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = o8;
                    o1 = self;
                    o3 = arg3;
                    l4 = arg2;
                    i6 = arg4;
                    o7 = arg1;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l) o0).$init(o1, o2, o3, l4, i6, o7);
                    return o8;
            }
        }
    }

    /** t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b; */
    public static Object t0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b.$allocate();
                    i1 = api.e.l.Vx;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b) o0).$init(self, i1, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** u0(JJ)Ljava/lang/String; */
    public static Object u0(Object self, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(bytesSent, l0);
                    if (i2 != 0) { block = 3; continue; }
                case 1:
                    i0 = Long.compare(bytesReceived, l0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    oA1 = null;
                    return oA1;
                case 3:
                    o0 = api.t2.Traffic.c;
                    oA3 = ((api.t2.Traffic$a) o0).d(bytesReceived);
                    oA1 = ((api.t2.Traffic$a) o0).d(bytesSent);
                    i1 = api.e.l.By;
                    oA2 = ((api.t2.Traffic) oA3).b();
                    i3 = ((api.t2.Traffic$b) oA2).getPlaceholderId();
                    lA2 = Double.doubleToRawLongBits(((api.t2.Traffic) oA3).a());
                    oA2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA2));
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    oA3 = ((api.t2.Traffic) oA1).b();
                    i3 = ((api.t2.Traffic$b) oA3).getPlaceholderId();
                    bytesReceived = Double.doubleToRawLongBits(((api.t2.Traffic) oA1).a());
                    oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bytesReceived));
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) oA1};
                    i4 = 4;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    return oA1;
            }
        }
    }

    /** v0(LG/h;)LN4/S; */
    public static Object v0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).getVm();
                    arg1 = ((api.T2.RequestDetailsViewModel) o0).r(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a) o0).$init(self, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** w0(III)Ljava/lang/CharSequence; */
    public static Object w0(Object self, int valueId, int coloredValueId, int valueColorAttrRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, oA1 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = 0;
        o0 = null;
        o3 = new api.java.lang.Object[i0];
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        i2 = valueId;
        oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
        oA1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).x0(oA1, coloredValueId, valueColorAttrRes);
        return oA1;
    }

    /** x0(Ljava/lang/String;II)Ljava/lang/CharSequence; */
    public static Object x0(Object self, Object value, int coloredValueId, int valueColorAttrRes) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    valueColorAttrRes = api.y3.ColorExtensions.a(o0, valueColorAttrRes);
                    i1 = 0;
                    o1 = null;
                    oA3 = api.y3.ColorExtensions.c(valueColorAttrRes, i1);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) oA3, (api.java.lang.Object) value};
                    oA2 = api.y3.StringExtensions.a(o0, coloredValueId, oA3);
                    if (oA2 == null) { block = 3; continue; }
                case 2:
                    value = oA2;
                case 3:
                    return value;
            }
        }
    }

    /** y0(LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List; */
    public static Object y0(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L;
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 9;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$c.class);
        o3 = ((api.G.FilteringLogEvents$c) o1).getPackageName();
        o1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$c.class);
        l4 = ((api.G.FilteringLogEvents$c) o1).getCreationTime();
        o2 = self;
        o6 = arg3;
        i7 = arg2;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o2).s0(o3, l4, o6, i7);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i3 = api.e.l.Xx;
        i4 = api.e.l.Yx;
        i5 = api.e.l.ay;
        i6 = api.e.b.G;
        o1 = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) o1).$init(o2, i3, i4, i5, i6);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
        i1 = api.e.l.zw;
        i2 = api.e.l.ww;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg3).$init(self, i1, i2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg3 = bridge.Runtime.cast(arg3, api.G.FilteringLogEvents$c.class);
        arg3 = ((api.G.FilteringLogEvents$c) arg3).getDomain();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg3);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg3 = bridge.Runtime.cast(arg3, api.G.FilteringLogEvents$c.class);
        arg3 = ((api.G.FilteringLogEvents$c) arg3).getRequestUrl();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg3);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg3 = bridge.Runtime.cast(arg3, api.G.FilteringLogEvents$c.class);
        arg3 = ((api.G.FilteringLogEvents$c) arg3).getDestinationAddress();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg3);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg3 = bridge.Runtime.cast(arg3, api.G.FilteringLogEvents$c.class);
        l1 = ((api.G.FilteringLogEvents$c) arg3).getCreationTime();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg3 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg3 = bridge.Runtime.cast(arg3, api.G.FilteringLogEvents$c.class);
        l1 = ((api.G.FilteringLogEvents$c) arg3).getElapsedTime();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(arg3);
        arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
        arg1 = bridge.Runtime.cast(arg1, api.G.FilteringLogEvents$c.class);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).I0(arg1, arg2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        arg1 = new api.N4.RecyclerEntities$S[iA1];
        arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(arg1);
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }

    /** z0(LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List; */
    public static Object z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o1 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i2 = 10;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).$init(i2);
                    o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$d.class);
                    o4 = ((api.G.FilteringLogEvents$d) o2).getPackageName();
                    o2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.G.FilteringLogEvents$d.class);
                    l5 = ((api.G.FilteringLogEvents$d) o2).getCreationTime();
                    i8 = ((api.T2.RequestDetailsViewModel$b$b) arg1).c();
                    o3 = self;
                    o7 = arg2;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) o3).s0(o4, l5, o7, i8);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
                    i4 = api.e.l.Xx;
                    i5 = api.e.l.Yx;
                    i6 = api.e.l.ay;
                    i7 = api.e.b.G;
                    o2 = arg2;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) o2).$init(o3, i4, i5, i6, i7);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d.$allocate();
                    i2 = api.e.l.zw;
                    i3 = api.e.l.ww;
                    ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) arg2).$init(self, i2, i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    arg2 = ((api.G.FilteringLogEvents$d) arg2).getRequestBlockedReason();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.m2.RequestDetailsExtensions.d(arg2, o0);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    arg2 = null;
                case 5:
                    i0 = api.e.l.Hv;
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).Z(arg2, i0);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    arg2 = ((api.G.FilteringLogEvents$d) arg2).getDomain();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).c0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    arg2 = ((api.G.FilteringLogEvents$d) arg2).getRequestUrl();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).q0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    arg2 = ((api.G.FilteringLogEvents$d) arg2).getDestinationAddress();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).b0(arg2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    l2 = ((api.G.FilteringLogEvents$d) arg2).getCreationTime();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).a0(l2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg2 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.G.FilteringLogEvents$d.class);
                    l2 = ((api.G.FilteringLogEvents$d) arg2).getElapsedTime();
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).e0(l2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(arg2);
                    arg1 = ((api.T2.RequestDetailsViewModel$b$b) arg1).a();
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment) self).H0(arg1);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o1).b(arg1);
                    iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).c();
                    arg1 = new api.N4.RecyclerEntities$S[iA1];
                    arg1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).d(arg1);
                    arg1 = api.f7.q.r(arg1);
                    return arg1;
            }
        }
    }
}
