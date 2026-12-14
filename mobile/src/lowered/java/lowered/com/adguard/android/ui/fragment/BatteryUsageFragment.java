package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.BatteryUsageFragment */
public final class BatteryUsageFragment {
    /** Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a; */
    public static Object z;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT; */
    public Object q;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT; */
    public Object r;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT; */
    public Object s;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object t;
    /** Landroid/widget/TextView; */
    public Object u;
    /** Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView; */
    public Object v;
    /** Landroidx/core/widget/NestedScrollView; */
    public Object w;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object x;
    /** Ljava/util/ArrayList; */
    public Object y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.BatteryUsageFragment.z = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).o = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).y = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** B(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.BatteryUsageFragment.N(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/BatteryUsageFragment;)Lp/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) arg1).F();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Lp/a$c;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) arg1).M(arg2);
        return;
    }

    /** N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        o0 = api.g5.k.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o1, arg3);
        arg2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) arg2).H();
        o2 = ((api.D1.h) arg2).b();
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o3 = arg1;
        api.g5.k.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** E(Landroid/view/View;[I)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    i3 = ((int[]) arg2)[i2];
                    o3 = ((api.android.view.View) arg1).findViewById(i3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.android.view.View) o3).setClickable(i1);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** F()Lp/a; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p.a.class);
        return o0;
    }

    /** G(J)J */
    public static long G(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 3600;
        l0 = (long) i0;
        arg1 = arg1 / l0;
        return arg1;
    }

    /** H()LD1/h; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** I(J)J */
    public static long I(Object self, long arg1) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).G(arg1);
        i2 = 60;
        l2 = (long) i2;
        l0 = l0 * l2;
        l0 = l0 * l2;
        arg1 = arg1 - l0;
        arg1 = arg1 / l2;
        return arg1;
    }

    /** J(J)J */
    public static long J(Object self, long arg1) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).G(arg1);
        i2 = 60;
        l2 = (long) i2;
        l0 = l0 * l2;
        l0 = l0 * l2;
        l0 = arg1 - l0;
        arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).I(arg1);
        arg1 = arg1 * l2;
        l0 = l0 - arg1;
        return l0;
    }

    /** K(J)Ljava/lang/String; */
    public static Object K(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null, o10 = null, oA1 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).G(arg1);
                    l2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).I(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).J(arg1);
                    l4 = 0L;
                    i4 = Long.compare(l0, l4);
                    if (i4 <= 0) { block = 2; continue; }
                case 1:
                    i6 = api.e.l.d4;
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = api.java.lang.Long.valueOf(l2);
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) oA1};
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o5, i6, o7, o8, i9, o10);
                    block = 3; continue;
                case 2:
                    i1 = api.e.l.e4;
                    o0 = api.java.lang.Long.valueOf(l2);
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) oA1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o0, i1, o2, o3, i4, o5);
                case 3:
                    return oA1;
            }
        }
    }

    /** L(J)Ljava/lang/String; */
    public static Object L(Object self, long arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.t2.c.c;
        oA1 = ((api.t2.c$a) o0).d(arg1);
        oA2 = ((api.t2.c) oA1).b();
        i1 = ((api.t2.c$b) oA2).getPlaceholderId();
        arg1 = Double.doubleToRawLongBits(((api.t2.c) oA1).a());
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(arg1));
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        oA1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o0, i1, o2, o3, i4, o5);
        return oA1;
    }

    /** M(Lp/a$c;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p.a$c) arg1).b();
                    l0 = Double.doubleToRawLongBits(((api.p.b) o0).i());
                    o2 = ((api.p.a$c) arg1).b();
                    l2 = Double.doubleToRawLongBits(((api.p.b) o2).c());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).t;
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "dailyUsageMah";
                    api.kotlin.jvm.internal.p.x(o2);
                    o2 = o3;
                case 2:
                    i5 = api.e.l.c4;
                    o4 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o4, i5, o6, o7, i8, o9);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o2).setMiddleSummary(o4);
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).u;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = "dailyUsagePercent";
                    api.kotlin.jvm.internal.p.x(o2);
                    o2 = o3;
                case 4:
                    i5 = api.e.l.f4;
                    i4 = 100;
                    l6 = Double.doubleToRawLongBits((double) i4);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    o4 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).F();
                    l6 = Double.doubleToRawLongBits(((api.p.a) o4).m());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l6));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o4, i5, o6, o7, i8, o9);
                    ((api.android.widget.TextView) o2).setText(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).p;
                    i1 = 2;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.p.a$c) arg1).b();
                    l4 = ((api.p.b) o2).e();
                    o2 = ((api.p.a$c) arg1).b();
                    l6 = ((api.p.b) o2).k();
                    l4 = l4 + l6;
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).K(l4);
                    api.p5.e$a.a(o0, o2, o3, i1, o3);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).q;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.p.a$c) arg1).b();
                    l4 = ((api.p.b) o2).b();
                    o2 = ((api.p.a$c) arg1).b();
                    l6 = ((api.p.b) o2).h();
                    l4 = l4 + l6;
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).K(l4);
                    api.p5.e$a.a(o0, o2, o3, i1, o3);
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).r;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.p.a$c) arg1).b();
                    l4 = ((api.p.b) o2).f();
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).L(l4);
                    api.p5.e$a.a(o0, o2, o3, i1, o3);
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).s;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.p.a$c) arg1).b();
                    l4 = ((api.p.b) o2).l();
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).L(l4);
                    api.p5.e$a.a(o0, o2, o3, i1, o3);
                case 12:
                    ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).P(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).w;
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    arg1 = "usageDetails";
                    api.kotlin.jvm.internal.p.x(arg1);
                    o4 = o3;
                    block = 15; continue;
                case 14:
                    o4 = arg1;
                case 15:
                    i11 = 30;
                    i12 = 0;
                    o12 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    api.h5.a.g(o4, i5, l6, l8, o10, i11, o12);
                    arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).x;
                    o0 = "progress";
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.x(o0);
                    o4 = o3;
                    block = 18; continue;
                case 17:
                    o4 = arg1;
                case 18:
                    i11 = 30;
                    i12 = 0;
                    o12 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    api.h5.a.k(o4, i5, l6, l8, o10, i11, o12);
                    arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).x;
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    api.kotlin.jvm.internal.p.x(o0);
                    block = 21; continue;
                case 20:
                    o3 = arg1;
                case 21:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o3).e();
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o16 = null, o18 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i16 = 0, i17 = 0, i18 = 0;
        long l3 = 0L, l5 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.h5.a.a;
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) o0).w;
                    i9 = 0;
                    o9 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "usageDetails";
                    api.kotlin.jvm.internal.p.x(o2);
                    o2 = o9;
                case 2:
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    l3 = 0L;
                    l5 = 0L;
                    o1 = api.h5.a.w(o1, o2, l3, l5, i7, o8);
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) o0).x;
                    o3 = "progress";
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o3);
                    o2 = o9;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o2).d();
                    o2 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) o0).x;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.x(o3);
                    o10 = o9;
                    block = 7; continue;
                case 6:
                    o10 = o2;
                case 7:
                    i17 = 30;
                    i18 = 0;
                    o18 = null;
                    i11 = 0;
                    o11 = null;
                    l12 = 0L;
                    l14 = 0L;
                    i16 = 0;
                    o16 = null;
                    api.h5.a.g(o10, i11, l12, l14, o16, i17, o18);
                    o2 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o2).$init();
                    o3 = api.java.util.Calendar.getInstance();
                    ((api.java.util.Calendar) o3).setTime(o2);
                    i4 = 5;
                    i5 = -1;
                    ((api.java.util.Calendar) o3).add(i4, i5);
                    o4 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).F();
                    o3 = ((api.java.util.Calendar) o3).getTime();
                    o5 = "getTime(...)";
                    api.kotlin.jvm.internal.p.f(o3, o5);
                    ((api.p.a) o4).v(o3, o2);
                    ((api.android.animation.Animator) o1).start();
                    return;
            }
        }
    }

    /** P(Lp/a$c;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p.a$c) arg1).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = api.m5.j.$allocate();
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Date.class);
                    l4 = ((api.java.util.Date) o4).getTime();
                    o6 = ((api.java.util.Map$Entry) o2).getValue();
                    o6 = bridge.Runtime.cast(o6, api.p.b.class);
                    l6 = Double.doubleToRawLongBits(((api.p.b) o6).i());
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.p.b.class);
                    l8 = Double.doubleToRawLongBits(((api.p.b) o2).c());
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    ((api.m5.j) o3).$init(l4, Double.longBitsToDouble(l6));
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.b1(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).v;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = "chartView";
                    api.kotlin.jvm.internal.p.x(o1);
                    o1 = o2;
                case 5:
                    o3 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).w;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = "usageDetails";
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 8; continue;
                case 7:
                    o2 = o3;
                case 8:
                    o3 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$c) o3).$init(o0, arg1, self);
                    api.w4.c.a(o1, o2, o3);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.r0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).A();
        o1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).y;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).O();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.A2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).p = arg2;
        iA2 = api.e.f.z2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).q = arg2;
        iA2 = api.e.f.M6;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).r = arg2;
        iA2 = api.e.f.W9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).s = arg2;
        iA2 = api.e.f.r1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).t = arg2;
        iA2 = api.e.f.s1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).u = arg2;
        iA2 = api.e.f.X1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).v = arg2;
        iA2 = api.e.f.x7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).x = arg2;
        iA2 = api.e.f.O9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = arg2;
        o0 = bridge.Runtime.cast(o0, api.androidx.core.widget.NestedScrollView.class);
        api.kotlin.jvm.internal.p.d(o0);
        i1 = 0;
        o1 = null;
        o1 = new api.android.view.View[i1];
        i2 = 0;
        o2 = null;
        i3 = 2;
        api.W4.o.h(o0, o1, o2, i3, o2);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.p.f(arg2, o1);
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).w = o0;
        iA2 = api.e.f.m2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i1 = api.e.f.l2;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        o1 = api.e7.t.a(o0, o1);
        o1 = api.f7.L.e(o1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = api.e.f.V5;
        o3 = api.java.lang.Integer.valueOf(i3);
        i4 = api.e.f.m9;
        o4 = api.java.lang.Integer.valueOf(i4);
        o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
        o2 = api.f7.q.p(o2);
        o0 = api.e7.t.a(o0, o2);
        o0 = api.f7.L.e(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg2).i(o1, o0);
        iA2 = api.e.f.n6;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        o0 = api.P1.k.$allocate();
        ((api.P1.k) o0).$init(arg2, self);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        iA2 = api.e.f.r1;
        i0 = api.e.f.A2;
        i1 = api.e.f.z2;
        i2 = api.e.f.M6;
        i3 = api.e.f.W9;
        arg2 = new int[] {iA2, i0, i1, i2, i3};
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).E(arg1, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).y;
        o0 = ((api.com.adguard.android.ui.fragment.BatteryUsageFragment) self).A();
        o5 = api.com.adguard.android.ui.fragment.BatteryUsageFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.BatteryUsageFragment$b) o5).$init(self);
        arg2 = api.p.a$c.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }
}
