package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) */
public final class FilterDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$a; */
    public static Object s;
    /** LC3/a; */
    public static Object t;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object localizationManager;
    /** Le7/g; */
    public Object localization;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.s = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$s.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$s) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$t) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$u) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FilterDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$v) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$w) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$q) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).localizationManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$r) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).localization = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.X(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.W(arg1, arg2);
        return;
    }

    /** D()LC3/a; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.t;
        return o0;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LD1/h; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).getLinks();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LF5/f; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).getLocalization();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)Lp0/a; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).getPremium(arg2);
        return iA0;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LN4/Q; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LA2/b; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LI2/x; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;LN4/Q;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;LA2/b;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).transitiveWarningHandler = arg2;
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).V(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)LN4/Q; */
    public static Object O(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).Y(arg2, arg3, arg4);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;Lq1/a;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) arg1).Z(arg2, arg3, arg4);
        return;
    }

    /** Q()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** R()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** S()Lp0/a; */
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** X(LL4/b;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** T(Lcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int getPremium(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** U()LI2/x; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FilterDetailsViewModel.class);
        return o0;
    }

    /** V(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)V */
    public static void V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.C5.OptionalHolder) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.I2.FilterDetailsViewModel$a.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.I2.FilterDetailsViewModel$a) arg2).f();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
                    return;
                case 4:
                    i1 = api.e.f.n1;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = api.X1.b.$allocate();
                    ((api.X1.b) o2).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                case 6:
                    i1 = api.e.f.z9;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    o2 = ((api.I2.FilterDetailsViewModel$a) arg2).d();
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    o2 = ((api.q1.LocalizationInfo) o2).b();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = ((api.p1.FilterWithMeta) o0).a();
                    o2 = ((api.p1.Filter) o2).getName();
                case 12:
                    ((api.android.widget.TextView) o1).setText(o2);
                case 13:
                    i1 = api.e.f.l2;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    o2 = ((api.I2.FilterDetailsViewModel$a) arg2).d();
                    if (o2 == null) { block = 18; continue; }
                case 16:
                    o2 = ((api.q1.LocalizationInfo) o2).b();
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o2 = ((api.p1.FilterWithMeta) o0).a();
                    o2 = ((api.p1.Filter) o2).getName();
                case 19:
                    ((api.android.widget.TextView) o1).setText(o2);
                case 20:
                    i1 = api.e.f.i7;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 24; continue; }
                case 21:
                    o3 = ((api.p1.FilterWithMeta) o0).a();
                    o3 = ((api.p1.Filter) o3).getGroup();
                    o4 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o3 == o4) { block = 23; continue; }
                case 22:
                    i3 = 8;
                    ((api.android.widget.ImageView) o1).setVisibility(i3);
                    block = 24; continue;
                case 23:
                    ((api.android.widget.ImageView) o1).setVisibility(i2);
                    i3 = api.e.h.e;
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l) o4).$init(o1, self, o0, arg2);
                    o3 = api.L4.PopupPackager$f.a(o1, i3, o4);
                    o4 = api.X1.c.$allocate();
                    ((api.X1.c) o4).$init(o3);
                    ((api.android.view.View) o1).setOnClickListener(o4);
                case 24:
                    i1 = api.e.f.m9;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    o3 = ((api.I2.FilterDetailsViewModel$a) arg2).d();
                    if (o3 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.q1.LocalizationInfo) o3).a();
                    if (o3 != null) { block = 27; continue; }
                case 26:
                    o3 = ((api.p1.FilterWithMeta) o0).a();
                    o3 = ((api.p1.Filter) o3).getDescription();
                case 27:
                    if (o3 != null) { block = 30; continue; }
                case 28:
                    if (o1 == null) { block = 35; continue; }
                case 29:
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    api.W4.VisibilityExtensions.b(o1, i2, i3, o4);
                    block = 35; continue;
                case 30:
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    ((api.android.widget.TextView) o1).setText(o3);
                case 33:
                    if (o1 == null) { block = 35; continue; }
                case 34:
                    api.W4.VisibilityExtensions.c(o1);
                case 35:
                    i1 = api.e.f.A6;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (arg1 == null) { block = 43; continue; }
                case 36:
                    o1 = ((api.I2.FilterDetailsViewModel$a) arg2).d();
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    o1 = ((api.q1.LocalizationInfo) o1).b();
                    if (o1 != null) { block = 39; continue; }
                case 38:
                    o1 = ((api.p1.FilterWithMeta) o0).a();
                    o1 = ((api.p1.Filter) o1).getName();
                case 39:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleTitle(o1);
                    o1 = ((api.p1.FilterWithMeta) o0).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$m) o2).$init(self, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(i1, o2);
                    o1 = ((api.I2.FilterDetailsViewModel$a) arg2).d();
                    if (o1 == null) { block = 41; continue; }
                case 40:
                    o1 = ((api.q1.LocalizationInfo) o1).b();
                    if (o1 != null) { block = 42; continue; }
                case 41:
                    o0 = ((api.p1.FilterWithMeta) o0).a();
                    o1 = ((api.p1.Filter) o0).getName();
                case 42:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setSwitchTalkback(o1);
                    arg2 = ((api.I2.FilterDetailsViewModel$a) arg2).c();
                    api.X4.ViewColorStrategyExtensions.h(arg1, arg2);
                case 43:
                    return;
            }
        }
    }

    /** Y(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)LN4/Q; */
    public static Object Y(Object self, Object recyclerView, Object collapsingView, Object configurationHolder) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n) o0).$init(configurationHolder, self, collapsingView);
        iA2 = 2;
        iA3 = 0;
        configurationHolder = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, configurationHolder, o0, iA2, configurationHolder);
        return recyclerView;
    }

    /** Z(Lp1/d;Lq1/a;Landroid/view/View;)V */
    public static void Z(Object self, Object filterWithMeta, Object localization, Object sourceView) throws Throwable {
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
                    if (localization == null) { block = 5; continue; }
                case 3:
                    localization = ((api.q1.LocalizationInfo) localization).b();
                    if (localization == null) { block = 5; continue; }
                case 4:
                    localization = api.x3.StringExtensions.e(localization);
                    localization = bridge.Runtime.cast(localization, api.java.lang.String.class);
                    if (localization != null) { block = 6; continue; }
                case 5:
                    localization = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    localization = ((api.p1.Filter) localization).getName();
                case 6:
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o) o4).$init(localization, self, filterWithMeta);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove custom filter";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.J0;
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
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).recyclerAssistant = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "filter_id";
                    iA2 = ((api.android.os.BaseBundle) savedInstanceState).getInt(o0);
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView.class);
                    i0 = api.e.f.x7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).getVm();
                    o1 = ((api.I2.FilterDetailsViewModel) o1).getConsentDialogConfigurationLiveData();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i) o3).$init(self, o4);
                    o5 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$k) o5).$init(o3);
                    ((api.androidx.lifecycle.LiveData) o1).observe(o2, o5);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).getVm();
                    o7 = ((api.I2.FilterDetailsViewModel) o1).getConfigurationLiveData();
                    o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o1);
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j.$allocate();
                    o1 = o9;
                    o2 = self;
                    o3 = view;
                    o5 = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j) o1).$init(o2, o3, o4, o5, o6);
                    view = api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$k) view).$init(o9);
                    ((api.g5.RealTimeLiveData) o7).observe(o8, view);
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(view, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.m9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.A6;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
                    o2 = api.f7.q.p(o2);
                    view = api.e7.Tuples$t.a(view, o2);
                    view = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o0).i(o1, view);
                    view = ((api.com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment) self).getVm();
                    ((api.I2.FilterDetailsViewModel) view).f(iA2);
                    return;
                case 2:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }
}
