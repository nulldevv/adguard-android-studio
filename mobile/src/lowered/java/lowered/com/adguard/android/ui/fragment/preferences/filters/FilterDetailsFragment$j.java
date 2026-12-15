package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) */
public final class FilterDetailsFragment$j {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o48 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i24 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i37 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0, i47 = 0, i48 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.C5.OptionalHolder) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.FilterDetailsViewModel$a.class);
                    i3 = 3;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    if (o2 == null) { block = 23; continue; }
                case 1:
                    o2 = ((api.I2.FilterDetailsViewModel$a) o2).f();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 23; continue;
                case 3:
                    o6 = ((api.p1.FilterWithMeta) o2).a();
                    o6 = ((api.p1.Filter) o6).getGroup();
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o1, i5, o4, i3, o4);
                    return;
                case 5:
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$b.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$b) o3).$init(o7, o6, o1);
                    o7 = api.A2.TransitiveWarningBundle.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    o8 = ((api.android.view.View) o8).getContext();
                    o15 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o15);
                    i9 = api.e.l.U6;
                    o10 = new api.java.lang.Object[i5];
                    i14 = 63;
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    o9 = o4;
                    block = 8; continue;
                case 7:
                    o10 = api.java.util.Arrays.copyOf(o10, i5);
                    o8 = ((api.android.content.Context) o8).getString(i9, o10);
                    o8 = api.androidx.core.text.HtmlCompat.fromHtml(o8, i14);
                    o9 = o8;
                case 8:
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i17 = api.e.l.P6;
                    o10 = new api.java.lang.Object[i5];
                    i20 = 4;
                    i21 = 0;
                    o21 = null;
                    i19 = 0;
                    o19 = null;
                    o16 = o8;
                    o18 = o10;
                    o10 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o16, i17, o18, o19, i20, o21);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$i.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$i) o11).$init(o8, o2);
                    o12 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$j.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$j) o12).$init(o8);
                    o13 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$k) o13).$init(o3, o1, o6);
                    i19 = 992;
                    i20 = 0;
                    o20 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    o8 = o7;
                    i4 = i14;
                    o14 = o16;
                    o4 = o15;
                    o15 = o17;
                    i16 = i18;
                    i17 = i21;
                    i18 = i22;
                    ((api.A2.TransitiveWarningBundle) o8).$init(o9, o10, o11, o12, o13, o14, o15, i16, i17, i18, i19, o20);
                    o8 = api.A2.TransitiveWarningBundle.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    o9 = ((api.android.view.View) o9).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o4);
                    i10 = api.e.l.R6;
                    o11 = new api.java.lang.Object[i5];
                    if (i10 != 0) { block = 10; continue; }
                case 9:
                    i24 = 0;
                    o24 = null;
                    block = 11; continue;
                case 10:
                    o11 = api.java.util.Arrays.copyOf(o11, i5);
                    o9 = ((api.android.content.Context) o9).getString(i10, o11);
                    i10 = 63;
                    o9 = api.androidx.core.text.HtmlCompat.fromHtml(o9, i10);
                    o24 = o9;
                case 11:
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i10 = api.e.l.P6;
                    o11 = new api.java.lang.Object[i5];
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o25 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o9, i10, o11, o12, i13, o14);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$l.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$l) o9).$init(o10, o2);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$m.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$m) o10).$init(o11);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$n) o11).$init(o3, o1, o6);
                    i34 = 992;
                    i35 = 0;
                    o35 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    o23 = o8;
                    o26 = o9;
                    o27 = o10;
                    o28 = o11;
                    ((api.A2.TransitiveWarningBundle) o23).$init(o24, o25, o26, o27, o28, o29, o30, i31, i32, i33, i34, o35);
                    o9 = api.A2.TransitiveWarningBundle.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    o10 = ((api.android.view.View) o10).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o4);
                    i11 = api.e.l.S6;
                    o12 = new api.java.lang.Object[i5];
                    if (i11 != 0) { block = 13; continue; }
                case 12:
                    i37 = 0;
                    o37 = null;
                    block = 14; continue;
                case 13:
                    o12 = api.java.util.Arrays.copyOf(o12, i5);
                    o10 = ((api.android.content.Context) o10).getString(i11, o12);
                    i11 = 63;
                    o10 = api.androidx.core.text.HtmlCompat.fromHtml(o10, i11);
                    o37 = o10;
                case 14:
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i11 = api.e.l.P6;
                    o12 = new api.java.lang.Object[i5];
                    i14 = 4;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o38 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o10, i11, o12, o13, i14, o15);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$o.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$o) o10).$init(o11, o2);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$p.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$p) o11).$init(o12);
                    o12 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$q) o12).$init(o3, o1, o6);
                    i47 = 992;
                    i48 = 0;
                    o48 = null;
                    i42 = 0;
                    o42 = null;
                    i43 = 0;
                    o43 = null;
                    i44 = 0;
                    o44 = null;
                    i45 = 0;
                    o45 = null;
                    i46 = 0;
                    o46 = null;
                    o36 = o9;
                    o39 = o10;
                    o40 = o11;
                    o41 = o12;
                    ((api.A2.TransitiveWarningBundle) o36).$init(o37, o38, o39, o40, o41, o42, o43, i44, i45, i46, i47, o48);
                    o10 = api.A2.TransitiveWarningBundle.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    o11 = ((api.android.view.View) o11).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o4);
                    i12 = api.e.l.V6;
                    o13 = new api.java.lang.Object[i5];
                    if (i12 != 0) { block = 16; continue; }
                case 15:
                    i24 = 0;
                    o24 = null;
                    block = 17; continue;
                case 16:
                    o13 = api.java.util.Arrays.copyOf(o13, i5);
                    o11 = ((api.android.content.Context) o11).getString(i12, o13);
                    i12 = 63;
                    o11 = api.androidx.core.text.HtmlCompat.fromHtml(o11, i12);
                    o24 = o11;
                case 17:
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i12 = api.e.l.P6;
                    o13 = new api.java.lang.Object[i5];
                    i15 = 4;
                    i16 = 0;
                    o16 = null;
                    i14 = 0;
                    o14 = null;
                    o25 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o11, i12, o13, o14, i15, o16);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$c.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$c) o11).$init(o12, o2);
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$d.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$d) o2).$init(o12);
                    o12 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$e) o12).$init(o3, o1, o6);
                    i34 = 992;
                    i35 = 0;
                    o35 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    o23 = o10;
                    o26 = o11;
                    o27 = o2;
                    o28 = o12;
                    ((api.A2.TransitiveWarningBundle) o23).$init(o24, o25, o26, o27, o28, o29, o30, i31, i32, i33, i34, o35);
                    o2 = api.A2.TransitiveWarningBundle.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    o11 = ((api.android.view.View) o11).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o4);
                    i4 = api.e.l.T6;
                    o12 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    i37 = 0;
                    o37 = null;
                    block = 20; continue;
                case 19:
                    o12 = api.java.util.Arrays.copyOf(o12, i5);
                    o4 = ((api.android.content.Context) o11).getString(i4, o12);
                    i11 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o37 = o4;
                case 20:
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i12 = api.e.l.Q6;
                    o13 = new api.java.lang.Object[i5];
                    i15 = 4;
                    i16 = 0;
                    o16 = null;
                    i14 = 0;
                    o14 = null;
                    o38 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o11, i12, o13, o14, i15, o16);
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$f.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$f) o4).$init(o11);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$g.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$g) o11).$init(o12);
                    o12 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$h) o12).$init(o3, o6);
                    i47 = 992;
                    i48 = 0;
                    o48 = null;
                    i42 = 0;
                    o42 = null;
                    i43 = 0;
                    o43 = null;
                    i44 = 0;
                    o44 = null;
                    i45 = 0;
                    o45 = null;
                    i46 = 0;
                    o46 = null;
                    o36 = o2;
                    o39 = o4;
                    o40 = o11;
                    o41 = o12;
                    ((api.A2.TransitiveWarningBundle) o36).$init(o37, o38, o39, o40, o41, o42, o43, i44, i45, i46, i47, o48);
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o7, (api.A2.TransitiveWarningBundle) o8, (api.A2.TransitiveWarningBundle) o9, (api.A2.TransitiveWarningBundle) o10, (api.A2.TransitiveWarningBundle) o2};
                    o2 = api.f7.q.p(o2);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    o4 = api.A2.TransitiveWarningHandler.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).i;
                    ((api.A2.TransitiveWarningHandler) o4).$init(o6, o2);
                    api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.M(o3, o4);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.I(o2);
                    if (o2 == null) { block = 22; continue; }
                case 21:
                    ((api.N4.RecyclerAssistant) o2).a();
                    return;
                case 22:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).j;
                    o4 = "$recycler";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).k;
                    o6 = "$collapsingView";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o6);
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.O(o2, o3, o4, o1);
                    api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.L(o2, o1);
                    o1 = api.h5.Animation.a;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).l;
                    o3 = "$progress";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).j;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).k;
                    i6 = 2;
                    o6 = new api.android.view.View[i6];
                    ((Object[]) o6)[i5] = o3;
                    i3 = 1;
                    ((Object[]) o6)[i3] = o4;
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).l;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$a) o3).$init(o4);
                    ((api.h5.Animation) o1).n(o2, o6, o3);
                    return;
                case 23:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o0).e;
                    i2 = 0;
                    o2 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o1, i5, o2, i3, o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
