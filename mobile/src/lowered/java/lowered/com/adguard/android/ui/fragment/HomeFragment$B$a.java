package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$B$a) */
public final class HomeFragment$B$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** LC5/a; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LC5/a;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null, o21 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l13 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).i;
                    o3 = ((api.C5.Holder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Iterable.class);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.I2.HomeViewModel$g.class);
                    ((api.java.util.Collection) o4).add(o6);
                    block = 3; continue;
                case 5:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 6:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 7:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g.class);
                    i7 = ((api.I2.HomeViewModel$g) o7).getShouldBeShown();
                    if (i7 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 6; continue;
                case 9:
                    i4 = ((api.java.util.List) o3).isEmpty();
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    i6 = ((api.java.util.List) o3).size();
                    o7 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).j;
                    i7 = ((api.android.view.View) o7).getWidth();
                    i4 = api.com.adguard.android.ui.fragment.HomeFragment.y(o4, o2, i6, i7);
                    o6 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o8 = ((api.java.lang.Iterable) o3).iterator();
                case 12:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 15; continue; }
                case 13:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.I2.HomeViewModel$g.class);
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment.Z(o6, o9);
                    if (o9 == null) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o7).add(o9);
                    block = 12; continue;
                case 15:
                    o6 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o9 = ((api.java.lang.Iterable) o3).iterator();
                case 16:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 19; continue; }
                case 17:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.I2.HomeViewModel$g.class);
                    o10 = api.com.adguard.android.ui.fragment.HomeFragment.Y(o6, o10);
                    if (o10 == null) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o8).add(o10);
                    block = 16; continue;
                case 19:
                    i5 = api.f7.q.x(o8, i5);
                    i5 = api.f7.L.d(i5);
                    i6 = 16;
                    i5 = api.z7.l.c(i5, i6);
                    o6 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o6).$init(i5);
                    o5 = ((api.java.lang.Iterable) o8).iterator();
                case 20:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    o8 = ((api.java.util.Iterator) o5).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.s2.StoryArgs.class);
                    o9 = ((api.s2.StoryArgs) o9).a();
                    o9 = ((api.java.lang.Enum) o9).name();
                    ((api.java.util.Map) o6).put(o9, o8);
                    block = 20; continue;
                case 22:
                    o5 = api.com.adguard.android.ui.fragment.HomeFragment$B$a$a.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$B$a$a) o5).$init(o8, o7, o6);
                    o6 = ((api.com.adguard.android.ui.fragment.HomeFragment$B$a) o0).e;
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 23:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 49; continue; }
                case 24:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g.class);
                    i8 = (o7 instanceof api.I2.HomeViewModel$g$d ? 1 : 0);
                    if (i8 == 0) { block = 26; continue; }
                case 25:
                    o8 = api.com.adguard.android.ui.fragment.HomeFragment$f.$allocate();
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g$d.class);
                    i7 = ((api.I2.HomeViewModel$g$d) o7).c();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$f) o8).$init(o6, i4, i7);
                    ((api.java.util.List) o1).add(o8);
                    block = 48; continue;
                case 26:
                    i8 = (o7 instanceof api.I2.HomeViewModel$g$a ? 1 : 0);
                    if (i8 == 0) { block = 28; continue; }
                case 27:
                    o7 = api.com.adguard.android.ui.fragment.HomeFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$b) o7).$init(o6, i4, o5);
                    ((api.java.util.List) o1).add(o7);
                    block = 48; continue;
                case 28:
                    i8 = (o7 instanceof api.I2.HomeViewModel$g$f$b ? 1 : 0);
                    if (i8 == 0) { block = 30; continue; }
                case 29:
                    o15 = api.com.adguard.android.ui.fragment.HomeFragment$m.$allocate();
                    i10 = api.e.l.cc;
                    o16 = api.z5.InformationQuantityConverter.$allocate();
                    ((api.z5.InformationQuantityConverter) o16).$init();
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g$f$b.class);
                    l17 = ((api.I2.HomeViewModel$g$f) o7).c();
                    i20 = 2;
                    i21 = 0;
                    o21 = null;
                    i19 = 0;
                    o19 = null;
                    o7 = api.y5.DataConverter.b(o16, l17, i19, i20, o21);
                    o11 = api.g.TupleDoubleDataUnitExtensions.d(o7, o2);
                    i12 = api.e.b.I;
                    i13 = api.e.e.B2;
                    o7 = api.com.adguard.android.model.Card.StatisticSavedDataUsage;
                    o8 = o15;
                    o9 = o6;
                    i14 = i4;
                    o0 = o15;
                    o15 = o7;
                    o16 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$m) o8).$init(o9, i10, o11, i12, i13, i14, o15, o16);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 30:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$f$a ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$m.$allocate();
                    i10 = api.e.l.bc;
                    o8 = api.Z2.DataConverters.a;
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment.E(o6);
                    o11 = api.Z2.DataConverters$a.SinceMillions;
                    o12 = ((api.Z2.DataConverters) o8).a(o9, o11);
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g$f$a.class);
                    l13 = ((api.I2.HomeViewModel$g$f) o7).c();
                    i16 = 2;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o7 = api.y5.DataConverter.b(o12, l13, i15, i16, o17);
                    o11 = api.g.TupleDoubleDataUnitExtensions.b(o7, o2);
                    i12 = api.e.b.G;
                    i13 = api.e.e.S;
                    o15 = api.com.adguard.android.model.Card.StatisticAdsBlocked;
                    o8 = o0;
                    o9 = o6;
                    i14 = i4;
                    o16 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$m) o8).$init(o9, i10, o11, i12, i13, i14, o15, o16);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 32:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$f$c ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$m.$allocate();
                    i10 = api.e.l.ec;
                    o8 = api.Z2.DataConverters.a;
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment.E(o6);
                    o11 = api.Z2.DataConverters$a.SinceMillions;
                    o12 = ((api.Z2.DataConverters) o8).a(o9, o11);
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g$f$c.class);
                    l13 = ((api.I2.HomeViewModel$g$f) o7).c();
                    i16 = 2;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o7 = api.y5.DataConverter.b(o12, l13, i15, i16, o17);
                    o11 = api.g.TupleDoubleDataUnitExtensions.b(o7, o2);
                    i12 = api.e.b.E;
                    i13 = api.e.e.Y2;
                    o15 = api.com.adguard.android.model.Card.StatisticTrackersBlocked;
                    o8 = o0;
                    o9 = o6;
                    i14 = i4;
                    o16 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$m) o8).$init(o9, i10, o11, i12, i13, i14, o15, o16);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 34:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$g ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$g.$allocate();
                    i11 = api.e.l.Cb;
                    i12 = api.e.e.h2;
                    o13 = api.com.adguard.android.model.Card.UnlockAdvancedFeatures;
                    o8 = o0;
                    o9 = o6;
                    i10 = i4;
                    o14 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$g) o8).$init(o9, i10, i11, i12, o13, o14);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 36:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$c ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$g.$allocate();
                    i11 = api.e.l.zb;
                    i12 = api.e.e.i2;
                    o13 = api.com.adguard.android.model.Card.MorePrivacyTools;
                    o8 = o0;
                    o9 = o6;
                    i10 = i4;
                    o14 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$g) o8).$init(o9, i10, i11, i12, o13, o14);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 38:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$h ? 1 : 0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$g.$allocate();
                    i11 = api.e.l.Db;
                    i12 = api.e.e.g3;
                    o13 = api.com.adguard.android.model.Card.WatchVideosAdFree;
                    o8 = o0;
                    o9 = o6;
                    i10 = i4;
                    o14 = o5;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$g) o8).$init(o9, i10, i11, i12, o13, o14);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 40:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$e ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$k) o0).$init(o6, i4);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 42:
                    i0 = (o7 instanceof api.I2.HomeViewModel$g$b ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 43:
                    o7 = bridge.Runtime.cast(o7, api.I2.HomeViewModel$g$b.class);
                    o0 = ((api.I2.HomeViewModel$g$b) o7).c();
                    i0 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
                    if (i0 == 0) { block = 46; continue; }
                case 44:
                    o0 = ((api.I2.HomeViewModel$g$b) o7).c();
                    i0 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringEnabled();
                    if (i0 != 0) { block = 46; continue; }
                case 45:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$d.$allocate();
                    o7 = ((api.I2.HomeViewModel$g$b) o7).c();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$d) o0).$init(o6, o7, i4);
                    ((api.java.util.List) o1).add(o0);
                    block = 48; continue;
                case 46:
                    o0 = ((api.I2.HomeViewModel$g$b) o7).c();
                    i0 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
                    if (i0 != 0) { block = 48; continue; }
                case 47:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$c.$allocate();
                    o7 = ((api.I2.HomeViewModel$g$b) o7).c();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$c) o0).$init(o6, o7, i4);
                    ((api.java.util.List) o1).add(o0);
                case 48:
                    o0 = self;
                    block = 23; continue;
                case 49:
                    return;
            }
        }
    }
}
