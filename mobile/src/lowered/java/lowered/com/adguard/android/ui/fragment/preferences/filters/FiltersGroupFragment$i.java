package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) */
public final class FiltersGroupFragment$i {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Lcom/adguard/android/model/filter/FilterGroup; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o45 = null, o47 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0, i47 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.B(o2);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    ((api.N4.RecyclerAssistant) o2).a();
                    return;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$a) o2).$init(o3, o4, o1);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o4 = ((api.android.view.View) o4).getContext();
                    o15 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o15);
                    i5 = api.e.l.h7;
                    i14 = 0;
                    o14 = null;
                    o6 = new api.java.lang.Object[i14];
                    i13 = 63;
                    i18 = 0;
                    o18 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o6 = o18;
                    block = 5; continue;
                case 4:
                    o6 = api.java.util.Arrays.copyOf(o6, i14);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i13);
                    o6 = o4;
                case 5:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o4 = ((api.android.view.View) o4).getContext();
                    i5 = api.e.l.c7;
                    o7 = ((api.android.content.Context) o4).getText(i5);
                    o8 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$i.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$i) o8).$init(o4, o5);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$j.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$j) o9).$init(o4);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$k.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$k) o10).$init(o2, o1, o4);
                    i16 = 736;
                    i17 = 0;
                    o17 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i4 = 0;
                    o4 = null;
                    i19 = 1;
                    i20 = 0;
                    o20 = null;
                    o5 = o3;
                    i13 = i4;
                    i4 = i14;
                    i14 = i19;
                    o4 = o15;
                    i15 = i20;
                    ((api.A2.TransitiveWarningBundle) o5).$init(o6, o7, o8, o9, o10, o11, o12, i13, i14, i15, i16, o17);
                    o5 = api.A2.TransitiveWarningBundle.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o6 = ((api.android.view.View) o6).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o4);
                    i7 = api.e.l.e7;
                    i8 = 0;
                    o8 = null;
                    o9 = new api.java.lang.Object[i8];
                    if (i7 != 0) { block = 7; continue; }
                case 6:
                    o23 = o18;
                    i7 = 63;
                    block = 8; continue;
                case 7:
                    o9 = api.java.util.Arrays.copyOf(o9, i8);
                    o6 = ((api.android.content.Context) o6).getString(i7, o9);
                    i7 = 63;
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(o6, i7);
                    o23 = o6;
                case 8:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o6 = ((api.android.view.View) o6).getContext();
                    i8 = api.e.l.c7;
                    o24 = ((api.android.content.Context) o6).getText(i8);
                    o6 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$l.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$l) o6).$init(o8, o9);
                    o8 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$m.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$m) o8).$init(o9);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$n.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$n) o9).$init(o2, o1, o10);
                    i33 = 736;
                    i34 = 0;
                    o34 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 1;
                    i32 = 0;
                    o32 = null;
                    o22 = o5;
                    o25 = o6;
                    o26 = o8;
                    o27 = o9;
                    ((api.A2.TransitiveWarningBundle) o22).$init(o23, o24, o25, o26, o27, o28, o29, i30, i31, i32, i33, o34);
                    o6 = api.A2.TransitiveWarningBundle.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o8 = ((api.android.view.View) o8).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o4);
                    i9 = api.e.l.f7;
                    i10 = 0;
                    o10 = null;
                    o11 = new api.java.lang.Object[i10];
                    if (i9 != 0) { block = 10; continue; }
                case 9:
                    o36 = o18;
                    block = 11; continue;
                case 10:
                    o11 = api.java.util.Arrays.copyOf(o11, i10);
                    o8 = ((api.android.content.Context) o8).getString(i9, o11);
                    o8 = api.androidx.core.text.HtmlCompat.fromHtml(o8, i7);
                    o36 = o8;
                case 11:
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o8 = ((api.android.view.View) o8).getContext();
                    i9 = api.e.l.c7;
                    o37 = ((api.android.content.Context) o8).getText(i9);
                    o8 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$o.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$o) o8).$init(o9, o10);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$p.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$p) o9).$init(o10);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$q.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$q) o10).$init(o2, o1, o11);
                    i46 = 736;
                    i47 = 0;
                    o47 = null;
                    i41 = 0;
                    o41 = null;
                    i42 = 0;
                    o42 = null;
                    i43 = 0;
                    o43 = null;
                    i44 = 1;
                    i45 = 0;
                    o45 = null;
                    o35 = o6;
                    o38 = o8;
                    o39 = o9;
                    o40 = o10;
                    ((api.A2.TransitiveWarningBundle) o35).$init(o36, o37, o38, o39, o40, o41, o42, i43, i44, i45, i46, o47);
                    o8 = api.A2.TransitiveWarningBundle.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o9 = ((api.android.view.View) o9).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o4);
                    i10 = api.e.l.i7;
                    i11 = 0;
                    o11 = null;
                    o12 = new api.java.lang.Object[i11];
                    if (i10 != 0) { block = 13; continue; }
                case 12:
                    o21 = o18;
                    block = 14; continue;
                case 13:
                    o12 = api.java.util.Arrays.copyOf(o12, i11);
                    o9 = ((api.android.content.Context) o9).getString(i10, o12);
                    o9 = api.androidx.core.text.HtmlCompat.fromHtml(o9, i7);
                    o21 = o9;
                case 14:
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o9 = ((api.android.view.View) o9).getContext();
                    i10 = api.e.l.c7;
                    o22 = ((api.android.content.Context) o9).getText(i10);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$b.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$b) o9).$init(o10, o11);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$c.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$c) o10).$init(o11);
                    o11 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$d.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$d) o11).$init(o2, o1, o12);
                    i31 = 736;
                    i32 = 0;
                    o32 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 1;
                    i30 = 0;
                    o30 = null;
                    o20 = o8;
                    o23 = o9;
                    o24 = o10;
                    o25 = o11;
                    ((api.A2.TransitiveWarningBundle) o20).$init(o21, o22, o23, o24, o25, o26, o27, i28, i29, i30, i31, o32);
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o9 = ((api.android.view.View) o9).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o4);
                    i4 = api.e.l.g7;
                    i10 = 0;
                    o10 = null;
                    o11 = new api.java.lang.Object[i10];
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    o20 = o18;
                    block = 17; continue;
                case 16:
                    o10 = api.java.util.Arrays.copyOf(o11, i10);
                    o4 = ((api.android.content.Context) o9).getString(i4, o10);
                    o18 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i7);
                    block = 15; continue;
                case 17:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    o4 = ((api.android.view.View) o4).getContext();
                    i7 = api.e.l.d7;
                    o21 = ((api.android.content.Context) o4).getText(i7);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) o7).$init(o9);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$f.$allocate();
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$f) o9).$init(o10);
                    o10 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$g.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$g) o10).$init(o2, o11);
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$h.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).k;
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$h) o2).$init(o11, o12);
                    i30 = 672;
                    i31 = 0;
                    o31 = null;
                    i25 = 0;
                    o25 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 1;
                    i29 = 0;
                    o29 = null;
                    o19 = o4;
                    o22 = o7;
                    o23 = o9;
                    o24 = o10;
                    o26 = o2;
                    ((api.A2.TransitiveWarningBundle) o19).$init(o20, o21, o22, o23, o24, o25, o26, i27, i28, i29, i30, o31);
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o3, (api.A2.TransitiveWarningBundle) o5, (api.A2.TransitiveWarningBundle) o6, (api.A2.TransitiveWarningBundle) o8, (api.A2.TransitiveWarningBundle) o4};
                    o2 = api.f7.q.p(o2);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o4 = api.A2.TransitiveWarningHandler.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).i;
                    ((api.A2.TransitiveWarningHandler) o4).$init(o5, o2);
                    api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.J(o3, o4);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).e;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o0).j;
                    o4 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.K(o2, o3, o1);
                    api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.I(o2, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
