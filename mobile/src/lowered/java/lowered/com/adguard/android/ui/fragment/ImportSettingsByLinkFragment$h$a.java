package lowered.com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) */
public final class ImportSettingsByLinkFragment$h$a {
    /** Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment; */
    public Object e;
    /** LI2/L$f; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$f;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o30 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = 4;
                    o4 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o4);
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o5 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o5).g();
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).e();
                    i7 = 2;
                    o8 = new api.I2.ImportSettingsByLinkViewModel$d[i7];
                    i9 = 0;
                    o9 = null;
                    ((Object[]) o8)[i9] = o5;
                    i5 = 1;
                    ((Object[]) o8)[i5] = o6;
                    i4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o4, o8);
                    if (i4 == 0) { block = 6; continue; }
                case 1:
                    o11 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o12 = ((api.I2.ImportSettingsByLinkViewModel$f) o4).g();
                    o13 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    i14 = api.e.l.Te;
                    o15 = new api.java.lang.Object[i9];
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o13 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o13, i14, o15, o16, i17, o18);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o8 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o10 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).g();
                    if (o10 == null) { block = 3; continue; }
                case 2:
                    i15 = api.e.l.h2;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o8;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o14);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o8, o4);
                    o15 = ((api.I2.ImportSettingsByLinkViewModel$d$g) o10).b();
                    i22 = 62;
                    i23 = 0;
                    o23 = null;
                    o16 = ", ";
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    o10 = api.f7.q.u0(o15, o16, o17, o18, i19, o20, o21, i22, o23);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                case 3:
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).e();
                    if (o6 == null) { block = 5; continue; }
                case 4:
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.E(o8, o4);
                    i15 = api.e.l.g2;
                    o10 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o8;
                    o16 = o10;
                    o10 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o8, o4);
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$d) o6).a();
                    o14 = o6;
                    o14 = bridge.Runtime.cast(o14, api.java.lang.Iterable.class);
                    o20 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a$a.e;
                    i21 = 30;
                    i22 = 0;
                    o22 = null;
                    o15 = ", ";
                    i16 = 0;
                    o16 = null;
                    i18 = 0;
                    o18 = null;
                    o6 = api.f7.q.u0(o14, o15, o16, o17, i18, o19, o20, i21, o22);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                case 5:
                    o6 = api.e7.Unit.a;
                    o14 = ((api.java.lang.StringBuilder) o4).$toString();
                    i4 = api.e.e.f;
                    o15 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    o10 = o4;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o10).$init(o11, o12, o13, o14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 6:
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).j();
                    o8 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o8 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).k();
                    o10 = new api.I2.ImportSettingsByLinkViewModel$d[i7];
                    ((Object[]) o10)[i9] = o6;
                    ((Object[]) o10)[i5] = o8;
                    i4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o4, o10);
                    if (i4 == 0) { block = 14; continue; }
                case 7:
                    o11 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o12 = ((api.I2.ImportSettingsByLinkViewModel$f) o4).j();
                    o13 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    i14 = api.e.l.Aj;
                    o15 = new api.java.lang.Object[i9];
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o13 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o13, i14, o15, o16, i17, o18);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o8 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o10 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).j;
                    o20 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).k();
                    if (o20 == null) { block = 11; continue; }
                case 8:
                    i15 = api.e.l.ef;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o8;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o14);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o8, o4);
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$d) o20).a();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    if (o14 == null) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) o4).append(o14);
                    block = 11; continue;
                case 10:
                    o10 = ((api.android.view.View) o10).getContext();
                    i14 = api.e.l.K2;
                    o10 = ((api.android.content.Context) o10).getString(i14);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                case 11:
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).j();
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.E(o8, o4);
                    i15 = api.e.l.j2;
                    o10 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o8;
                    o16 = o10;
                    o10 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o8, o4);
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$d) o6).a();
                    o14 = o6;
                    o14 = bridge.Runtime.cast(o14, api.java.lang.Iterable.class);
                    o20 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a$b.e;
                    i21 = 30;
                    i22 = 0;
                    o22 = null;
                    o15 = ", ";
                    i16 = 0;
                    o16 = null;
                    i18 = 0;
                    o18 = null;
                    o6 = api.f7.q.u0(o14, o15, o16, o17, i18, o19, o20, i21, o22);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                case 13:
                    o6 = api.e7.Unit.a;
                    o14 = ((api.java.lang.StringBuilder) o4).$toString();
                    i4 = api.e.e.a1;
                    o15 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    o10 = o4;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o10).$init(o11, o12, o13, o14, o15);
                    ((api.java.util.List) o1).add(o4);
                case 14:
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o6 = ((api.I2.ImportSettingsByLinkViewModel$f) o6).w();
                    o8 = new api.I2.ImportSettingsByLinkViewModel$d[i5];
                    ((Object[]) o8)[i9] = o6;
                    i4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o4, o8);
                    if (i4 == 0) { block = 53; continue; }
                case 15:
                    o11 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o12 = ((api.I2.ImportSettingsByLinkViewModel$f) o4).w();
                    o13 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    i14 = api.e.l.hf;
                    o15 = new api.java.lang.Object[i9];
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o13 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o13, i14, o15, o16, i17, o18);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o6 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o8 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o10 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).p();
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).v();
                    o15 = new api.I2.ImportSettingsByLinkViewModel$d[i7];
                    ((Object[]) o15)[i9] = o10;
                    ((Object[]) o15)[i5] = o14;
                    i10 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o6, o15);
                    if (i10 == 0) { block = 21; continue; }
                case 16:
                    i15 = api.e.l.uf;
                    o10 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o10;
                    o10 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o6, o4);
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).p();
                    if (o14 == null) { block = 18; continue; }
                case 17:
                    i15 = api.e.l.nf;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o10).add(o14);
                case 18:
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).v();
                    if (o14 == null) { block = 20; continue; }
                case 19:
                    i15 = api.e.l.sf;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o10).add(o14);
                case 20:
                    i21 = 62;
                    i22 = 0;
                    o22 = null;
                    o15 = ", ";
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o14 = o10;
                    o10 = api.f7.q.u0(o14, o15, o16, o17, i18, o19, o20, i21, o22);
                    ((api.java.lang.StringBuilder) o4).append(o10);
                case 21:
                    o10 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).x();
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).m();
                    o15 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).h();
                    o16 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).i();
                    o3 = new api.I2.ImportSettingsByLinkViewModel$d[i2];
                    ((Object[]) o3)[i9] = o10;
                    ((Object[]) o3)[i5] = o14;
                    ((Object[]) o3)[i7] = o15;
                    i10 = 3;
                    ((Object[]) o3)[i10] = o16;
                    i3 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o6, o3);
                    o10 = ")";
                    o15 = " (";
                    if (i3 == 0) { block = 31; continue; }
                case 22:
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.E(o6, o4);
                    i3 = api.e.l.wf;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o2 = o15;
                    i15 = i3;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o6, o4);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).i();
                    if (o14 == null) { block = 24; continue; }
                case 23:
                    i15 = api.e.l.lf;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o3).add(o14);
                case 24:
                    o22 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).m();
                    if (o22 == null) { block = 26; continue; }
                case 25:
                    i15 = api.e.l.firstPartyCookiesDetails;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o15 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    i16 = api.e.l.Ze;
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$d) o22).a();
                    o17 = new api.java.lang.Object[] {(api.java.lang.Object) o14};
                    i22 = 0;
                    o22 = null;
                    o14 = o6;
                    o7 = o15;
                    i15 = i16;
                    o16 = o17;
                    o17 = o22;
                    o14 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    o15 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o15).$init();
                    ((api.java.lang.StringBuilder) o15).append(o7);
                    ((api.java.lang.StringBuilder) o15).append(o2);
                    ((api.java.lang.StringBuilder) o15).append(o14);
                    ((api.java.lang.StringBuilder) o15).append(o10);
                    o7 = ((api.java.lang.StringBuilder) o15).$toString();
                    ((api.java.util.List) o3).add(o7);
                case 26:
                    o7 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).x();
                    if (o7 == null) { block = 28; continue; }
                case 27:
                    i15 = api.e.l.kf;
                    o14 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o16 = o14;
                    o14 = o6;
                    o15 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    i16 = api.e.l.Ze;
                    o7 = ((api.I2.ImportSettingsByLinkViewModel$d) o7).a();
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                    o5 = o15;
                    i15 = i16;
                    o16 = o7;
                    o7 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    o14 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o14).$init();
                    ((api.java.lang.StringBuilder) o14).append(o5);
                    ((api.java.lang.StringBuilder) o14).append(o2);
                    ((api.java.lang.StringBuilder) o14).append(o7);
                    ((api.java.lang.StringBuilder) o14).append(o10);
                    o5 = ((api.java.lang.StringBuilder) o14).$toString();
                    ((api.java.util.List) o3).add(o5);
                case 28:
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).h();
                    if (o5 == null) { block = 30; continue; }
                case 29:
                    i15 = api.e.l.tf;
                    o5 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o5;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o3).add(o5);
                case 30:
                    i29 = 62;
                    i30 = 0;
                    o30 = null;
                    o23 = ", ";
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o22 = o3;
                    o3 = api.f7.q.u0(o22, o23, o24, o25, i26, o27, o28, i29, o30);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    block = 32; continue;
                case 31:
                    o2 = o15;
                case 32:
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).c();
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).b();
                    o7 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).a();
                    i14 = 3;
                    o15 = new api.I2.ImportSettingsByLinkViewModel$d[i14];
                    ((Object[]) o15)[i9] = o3;
                    i3 = 1;
                    ((Object[]) o15)[i3] = o5;
                    i3 = 2;
                    ((Object[]) o15)[i3] = o7;
                    i3 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o6, o15);
                    if (i3 == 0) { block = 40; continue; }
                case 33:
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.E(o6, o4);
                    i15 = api.e.l.wf;
                    o3 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o3;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o6, o4);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).c();
                    if (o5 == null) { block = 35; continue; }
                case 34:
                    i15 = api.e.l.cf;
                    o5 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o5;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o3).add(o5);
                case 35:
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).b();
                    if (o5 == null) { block = 37; continue; }
                case 36:
                    i15 = api.e.l.bf;
                    o5 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o5;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o3).add(o5);
                case 37:
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).a();
                    if (o5 == null) { block = 39; continue; }
                case 38:
                    i15 = api.e.l.af;
                    o5 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o5;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o3).add(o5);
                case 39:
                    i29 = 62;
                    i30 = 0;
                    o30 = null;
                    o23 = ", ";
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o22 = o3;
                    o3 = api.f7.q.u0(o22, o23, o24, o25, i26, o27, o28, i29, o30);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                case 40:
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).o();
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).q();
                    o7 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).n();
                    o14 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).t();
                    o15 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).s();
                    i0 = 5;
                    o0 = new api.I2.ImportSettingsByLinkViewModel$d[i0];
                    ((Object[]) o0)[i9] = o3;
                    i3 = 1;
                    ((Object[]) o0)[i3] = o5;
                    i3 = 2;
                    ((Object[]) o0)[i3] = o7;
                    i3 = 3;
                    ((Object[]) o0)[i3] = o14;
                    i3 = 4;
                    ((Object[]) o0)[i3] = o15;
                    i0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o6, o0);
                    if (i0 == 0) { block = 52; continue; }
                case 41:
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.E(o6, o4);
                    i15 = api.e.l.of;
                    o0 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o0;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.F(o6, o4);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).o();
                    if (o3 == null) { block = 43; continue; }
                case 42:
                    i15 = api.e.l.mf;
                    o5 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o5;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    i15 = api.e.l.vf;
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$d) o3).a();
                    o16 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    ((api.java.lang.StringBuilder) o7).append(o10);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.util.List) o0).add(o2);
                case 43:
                    o2 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).q();
                    if (o2 == null) { block = 45; continue; }
                case 44:
                    i15 = api.e.l.jf;
                    o2 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o2;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o0).add(o2);
                case 45:
                    o2 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).n();
                    if (o2 == null) { block = 47; continue; }
                case 46:
                    i15 = api.e.l.pf;
                    o2 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o2;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o0).add(o2);
                case 47:
                    o2 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).t();
                    if (o2 == null) { block = 49; continue; }
                case 48:
                    i15 = api.e.l.rf;
                    o2 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o2;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o0).add(o2);
                case 49:
                    o2 = ((api.I2.ImportSettingsByLinkViewModel$f) o8).s();
                    if (o2 == null) { block = 51; continue; }
                case 50:
                    i15 = api.e.l.qf;
                    o2 = new api.java.lang.Object[i9];
                    i18 = 4;
                    i19 = 0;
                    o19 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o6;
                    o16 = o2;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o14, i15, o16, o17, i18, o19);
                    ((api.java.util.List) o0).add(o2);
                case 51:
                    i21 = 62;
                    i22 = 0;
                    o22 = null;
                    o15 = ", ";
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o14 = o0;
                    o0 = api.f7.q.u0(o14, o15, o16, o17, i18, o19, o20, i21, o22);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                case 52:
                    o0 = api.e7.Unit.a;
                    o14 = ((api.java.lang.StringBuilder) o4).$toString();
                    i0 = api.e.e.c2;
                    o15 = api.java.lang.Integer.valueOf(i0);
                    o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    o10 = o0;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o10).$init(o11, o12, o13, o14, o15);
                    ((api.java.util.List) o1).add(o0);
                case 53:
                    o0 = self;
                    o2 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o3).l();
                    i4 = 1;
                    o5 = new api.I2.ImportSettingsByLinkViewModel$d[i4];
                    ((Object[]) o5)[i9] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o2, o5);
                    if (i2 == 0) { block = 60; continue; }
                case 54:
                    o2 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o5 = ((api.I2.ImportSettingsByLinkViewModel$f) o2).l();
                    if (o5 == null) { block = 60; continue; }
                case 55:
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    i11 = api.e.l.ff;
                    o12 = new api.java.lang.Object[i9];
                    i14 = 4;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o10 = o4;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o10, i11, o12, o13, i14, o15);
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$d$o) o5).getExtensions();
                    if (o3 == null) { block = 58; continue; }
                case 56:
                    o3 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.S(o4, o3);
                case 57:
                    o7 = o3;
                    block = 59; continue;
                case 58:
                    i3 = 0;
                    o3 = null;
                    block = 57; continue;
                case 59:
                    i3 = api.e.e.w1;
                    o8 = api.java.lang.Integer.valueOf(i3);
                    o3 = o2;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o3).$init(o4, o5, o6, o7, o8);
                    ((api.java.util.List) o1).add(o2);
                case 60:
                    o2 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o3).d();
                    i4 = 1;
                    o5 = new api.I2.ImportSettingsByLinkViewModel$d[i4];
                    ((Object[]) o5)[i9] = o3;
                    i2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o2, o5);
                    if (i2 == 0) { block = 62; continue; }
                case 61:
                    o2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o12 = ((api.I2.ImportSettingsByLinkViewModel$f) o3).d();
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    i4 = api.e.l.gf;
                    o5 = new api.java.lang.Object[i9];
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o13 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    i3 = api.e.e.Y;
                    o15 = api.java.lang.Integer.valueOf(i3);
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i14 = 0;
                    o14 = null;
                    o10 = o2;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o10).$init(o11, o12, o13, o14, o15, i16, o17);
                    ((api.java.util.List) o1).add(o2);
                case 62:
                    o2 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o3 = ((api.I2.ImportSettingsByLinkViewModel$f) o3).r();
                    o4 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o4 = ((api.I2.ImportSettingsByLinkViewModel$f) o4).u();
                    i5 = 2;
                    o5 = new api.I2.ImportSettingsByLinkViewModel$d[i5];
                    ((Object[]) o5)[i9] = o3;
                    i3 = 1;
                    ((Object[]) o5)[i3] = o4;
                    i2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.D(o2, o5);
                    if (i2 == 0) { block = 64; continue; }
                case 63:
                    o2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).i;
                    o12 = ((api.I2.ImportSettingsByLinkViewModel$f) o3).r();
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a) o0).e;
                    i4 = api.e.l.df;
                    o5 = new api.java.lang.Object[i9];
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o13 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    i3 = api.e.e.h3;
                    o15 = api.java.lang.Integer.valueOf(i3);
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i14 = 0;
                    o14 = null;
                    o10 = o2;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o10).$init(o11, o12, o13, o14, o15, i16, o17);
                    ((api.java.util.List) o1).add(o2);
                case 64:
                    return;
            }
        }
    }
}
