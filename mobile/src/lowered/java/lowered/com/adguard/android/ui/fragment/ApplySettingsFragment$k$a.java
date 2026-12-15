package lowered.com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt (com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) */
public final class ApplySettingsFragment$k$a {
    /** Lcom/adguard/android/ui/fragment/ApplySettingsFragment; */
    public Object e;
    /** LI2/j$f; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$f;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = 3;
                    i3 = 2;
                    o4 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o4);
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$c.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$c) o4).$init(o5);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o5 = ((api.I2.ApplySettingsViewModel$f) o5).k();
                    i6 = 1;
                    o7 = new api.I2.ApplySettingsViewModel$c[i6];
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o7)[i8] = o5;
                    i4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o4, o7);
                    if (i4 == 0) { block = 3; continue; }
                case 1:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i7 = api.e.l.y2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o4).$init(o5, i7);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).k();
                    if (o11 == null) { block = 3; continue; }
                case 2:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).j;
                    o5 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    o4 = ((api.android.view.View) o4).getContext();
                    i7 = api.e.l.m2;
                    o9 = ((api.I2.ApplySettingsViewModel$c) o11).a();
                    o9 = new api.java.lang.Object[] {(api.java.lang.Object) o9};
                    o12 = ((api.android.content.Context) o4).getString(i7, o9);
                    o4 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o4);
                    i14 = 4;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = o5;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o5);
                case 3:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o5 = ((api.I2.ApplySettingsViewModel$f) o5).f();
                    o7 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o7 = ((api.I2.ApplySettingsViewModel$f) o7).d();
                    o9 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o9 = ((api.I2.ApplySettingsViewModel$f) o9).s();
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o10 = ((api.I2.ApplySettingsViewModel$f) o10).g();
                    i11 = 4;
                    o11 = new api.I2.ApplySettingsViewModel$c[i11];
                    ((Object[]) o11)[i8] = o5;
                    ((Object[]) o11)[i6] = o7;
                    ((Object[]) o11)[i3] = o9;
                    ((Object[]) o11)[i2] = o10;
                    i4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o4, o11);
                    if (i4 == 0) { block = 18; continue; }
                case 4:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i7 = api.e.l.t2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o4).$init(o5, i7);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o4 = ((api.I2.ApplySettingsViewModel$f) o4).f();
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o7 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i10 = api.e.l.h2;
                    o11 = new api.java.lang.Object[i8];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = o5;
                    o9 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o10 = ((api.I2.ApplySettingsViewModel$c$e) o4).b();
                    i17 = 62;
                    i18 = 0;
                    o18 = null;
                    o11 = ", ";
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o10 = api.f7.q.u0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o7).$init(o5, o4, o9, o10);
                    ((api.java.util.List) o1).add(o7);
                case 6:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).m();
                    if (o11 == null) { block = 8; continue; }
                case 7:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.o2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 8:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o4 = ((api.I2.ApplySettingsViewModel$f) o4).d();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o7 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i10 = api.e.l.g2;
                    o11 = new api.java.lang.Object[i8];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = o5;
                    o9 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o10 = ((api.I2.ApplySettingsViewModel$c) o4).a();
                    o11 = o10;
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Iterable.class);
                    o17 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$a.e;
                    i18 = 30;
                    i19 = 0;
                    o19 = null;
                    o12 = ", ";
                    i13 = 0;
                    o13 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o10 = api.f7.q.u0(o11, o12, o13, o14, i15, o16, o17, i18, o19);
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o7).$init(o5, o4, o9, o10);
                    ((api.java.util.List) o1).add(o7);
                case 10:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).l();
                    if (o11 == null) { block = 12; continue; }
                case 11:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.n2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 12:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).s();
                    if (o11 == null) { block = 14; continue; }
                case 13:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.B2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 14:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).p();
                    if (o11 == null) { block = 16; continue; }
                case 15:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.r2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 16:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o4).g();
                    if (o11 == null) { block = 18; continue; }
                case 17:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.i2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 18:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o5 = ((api.I2.ApplySettingsViewModel$f) o5).r();
                    o7 = new api.I2.ApplySettingsViewModel$c[i6];
                    ((Object[]) o7)[i8] = o5;
                    i4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o4, o7);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 31; continue; }
                case 19:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i9 = api.e.l.z2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o4).$init(o7, i9);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o4 = ((api.I2.ApplySettingsViewModel$f) o4).r();
                    if (o4 == null) { block = 31; continue; }
                case 20:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o7 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).j;
                    o9 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.D(o10);
                    if (o9 != null) { block = 25; continue; }
                case 21:
                    o9 = api.C5.OptionalHolder.$allocate();
                    o4 = ((api.I2.ApplySettingsViewModel$c$q) o4).b();
                    if (o4 == null) { block = 23; continue; }
                case 22:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.B(o10, o4);
                    block = 24; continue;
                case 23:
                    o4 = o5;
                case 24:
                    ((api.C5.OptionalHolder) o9).$init(o4);
                    api.com.adguard.android.ui.fragment.ApplySettingsFragment.H(o10, o9);
                    block = 30; continue;
                case 25:
                    o9 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.D(o10);
                    if (o9 == null) { block = 30; continue; }
                case 26:
                    o4 = ((api.I2.ApplySettingsViewModel$c$q) o4).b();
                    if (o4 == null) { block = 28; continue; }
                case 27:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.B(o10, o4);
                    block = 29; continue;
                case 28:
                    o4 = o5;
                case 29:
                    ((api.C5.OptionalHolder) o9).e(o4);
                case 30:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$e.$allocate();
                    o11 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$b) o11).$init(o10);
                    o9 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.values();
                    o12 = api.f7.i.y0(o9);
                    o13 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$c) o13).$init(o10, o7);
                    i14 = api.e.l.J2;
                    o15 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$d) o15).$init(o10);
                    o9 = o4;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$e) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 31:
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o7 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o7 = ((api.I2.ApplySettingsViewModel$f) o7).h();
                    o9 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o9 = ((api.I2.ApplySettingsViewModel$f) o9).i();
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o10 = ((api.I2.ApplySettingsViewModel$f) o10).j();
                    o2 = new api.I2.ApplySettingsViewModel$c[i2];
                    ((Object[]) o2)[i8] = o7;
                    ((Object[]) o2)[i6] = o9;
                    ((Object[]) o2)[i3] = o10;
                    i2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o4, o2);
                    if (i2 == 0) { block = 46; continue; }
                case 32:
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i4 = api.e.l.x2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o2).$init(o3, i4);
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o2 = ((api.I2.ApplySettingsViewModel$f) o2).i();
                    if (o2 == null) { block = 38; continue; }
                case 33:
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).j;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o9 = ((api.I2.ApplySettingsViewModel$c) o2).a();
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsServer.class);
                    o10 = ((api.I2.ApplySettingsViewModel$c$o) o2).b();
                    if (o9 == null) { block = 36; continue; }
                case 34:
                    if (o10 == null) { block = 36; continue; }
                case 35:
                    o11 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.C(o3);
                    o10 = ((api.I3.DnsProvider) o10).f(o11);
                    ((api.java.lang.StringBuilder) o7).append(o10);
                    o10 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o10);
                    i11 = 10;
                    ((api.java.lang.StringBuilder) o7).append$3(i11);
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o10);
                    o4 = ((api.android.view.View) o4).getContext();
                    o9 = ((api.I3.DnsServer) o9).getType();
                    i9 = api.h2.DnsServerTypeExtensions.getNameId(o9);
                    o4 = ((api.android.content.Context) o4).getString(i9);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    block = 37; continue;
                case 36:
                    o4 = ((api.android.view.View) o4).getContext();
                    i9 = api.e.l.K2;
                    o4 = ((api.android.content.Context) o4).getString(i9);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                case 37:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i10 = api.e.l.k2;
                    o11 = new api.java.lang.Object[i8];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = o3;
                    o9 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o4).$init(o3, o2, o9, o7);
                    ((api.java.util.List) o1).add(o4);
                case 38:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).h();
                    if (o11 == null) { block = 40; continue; }
                case 39:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.j2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o2);
                case 40:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).n();
                    if (o11 == null) { block = 42; continue; }
                case 41:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.p2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o2);
                case 42:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).j();
                    if (o11 == null) { block = 44; continue; }
                case 43:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.l2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o2);
                case 44:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).o();
                    if (o11 == null) { block = 46; continue; }
                case 45:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.q2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o2);
                case 46:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o3 = ((api.I2.ApplySettingsViewModel$f) o3).c();
                    o4 = new api.I2.ApplySettingsViewModel$c[i6];
                    ((Object[]) o4)[i8] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o2, o4);
                    if (i2 == 0) { block = 49; continue; }
                case 47:
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i4 = api.e.l.w2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o2).$init(o3, i4);
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).c();
                    if (o11 == null) { block = 49; continue; }
                case 48:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i13 = api.e.l.f2;
                    o14 = new api.java.lang.Object[i8];
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o12 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o12, i13, o14, o15, i16, o17);
                    i14 = 4;
                    i13 = 0;
                    o13 = null;
                    o9 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o2);
                case 49:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o3 = ((api.I2.ApplySettingsViewModel$f) o3).b();
                    o4 = new api.I2.ApplySettingsViewModel$c[i6];
                    ((Object[]) o4)[i8] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o2, o4);
                    if (i2 == 0) { block = 54; continue; }
                case 50:
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i4 = api.e.l.v2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o2).$init(o3, i4);
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o2 = ((api.I2.ApplySettingsViewModel$f) o2).b();
                    if (o2 == null) { block = 54; continue; }
                case 51:
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i10 = api.e.l.e2;
                    o11 = new api.java.lang.Object[i8];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = o3;
                    o7 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o9 = ((api.I2.ApplySettingsViewModel$c$b) o2).b();
                    o9 = api.x3.CollectionExtensions.b(o9);
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    if (o10 == null) { block = 53; continue; }
                case 52:
                    i17 = 62;
                    i18 = 0;
                    o18 = null;
                    o11 = ", ";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o5 = api.f7.q.u0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                case 53:
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o4).$init(o3, o2, o7, o5);
                    ((api.java.util.List) o1).add(o4);
                case 54:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o3 = ((api.I2.ApplySettingsViewModel$f) o3).a();
                    o4 = new api.I2.ApplySettingsViewModel$c[i6];
                    ((Object[]) o4)[i8] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o2, o4);
                    if (i2 == 0) { block = 57; continue; }
                case 55:
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i4 = api.e.l.A2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o2).$init(o3, i4);
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o2 = ((api.I2.ApplySettingsViewModel$f) o2).a();
                    if (o2 == null) { block = 57; continue; }
                case 56:
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i10 = api.e.l.C2;
                    o11 = new api.java.lang.Object[i8];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = o3;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o7 = ((api.I2.ApplySettingsViewModel$c) o2).a();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o4).$init(o3, o2, o5, o7);
                    ((api.java.util.List) o1).add(o4);
                case 57:
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o3 = ((api.I2.ApplySettingsViewModel$f) o3).q();
                    o4 = new api.I2.ApplySettingsViewModel$c[i6];
                    ((Object[]) o4)[i8] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment.z(o2, o4);
                    if (i2 == 0) { block = 60; continue; }
                case 58:
                    o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    i4 = api.e.l.u2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$d) o2).$init(o3, i4);
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).i;
                    o11 = ((api.I2.ApplySettingsViewModel$f) o2).q();
                    if (o11 == null) { block = 60; continue; }
                case 59:
                    o10 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k$a) o0).e;
                    o15 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a.$allocate();
                    i3 = api.e.l.s2;
                    o4 = new api.java.lang.Object[i8];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o10;
                    o12 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    i14 = 4;
                    i2 = 0;
                    o2 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = o15;
                    o3 = o15;
                    o15 = o2;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.java.util.List) o1).add(o3);
                case 60:
                    return;
            }
        }
    }
}
