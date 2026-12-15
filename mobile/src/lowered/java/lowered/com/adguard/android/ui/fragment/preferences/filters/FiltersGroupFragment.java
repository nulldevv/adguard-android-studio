package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) */
public final class FiltersGroupFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b; */
    public static Object t;
    /** LC3/a; */
    public static Object u;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object l;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object localizationManager;
    /** Le7/g; */
    public Object localization;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lcom/adguard/android/model/filter/FilterGroup; */
    public Object filterGroup;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.t = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.u = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$t) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$u) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$v) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FiltersGroupViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$w) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$x) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).l = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$q) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$r) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).localizationManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$s) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).localization = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).subscriptions = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int A(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).getPremium(arg2);
        return iA0;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lm3/N; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).getThreading();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LA2/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LI2/z; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LX1/a;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).T(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Ljava/lang/String;)LD/a; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).U(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LA2/b;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).transitiveWarningHandler = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).V(arg2, arg3);
        return arg1;
    }

    /** L()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** N()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** O()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** P()Lp0/a; */
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** Q(Lcom/adguard/android/model/filter/FilterGroup;)Z */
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

    /** R()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** V(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object V(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m) o0).$init(configurationHolder, self, recyclerView);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;ILjava/lang/Object;)V */
    public static void X(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).W(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** w(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lcom/adguard/android/model/filter/FilterGroup; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).filterGroup;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/a;)Ljava/lang/String; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).M(arg2);
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LD1/h; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).getLinks();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lp0/a; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** M(Lp1/a;)Ljava/lang/String; */
    public static Object M(Object self, Object filter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p1.Filter) filter).getVersion();
                    o0 = api.x3.StringExtensions.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = "";
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i3 = api.e.l.D8;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    o3 = ((api.p1.Filter) filter).getLastTimeDownloaded();
                    if (o3 == null) { block = 8; continue; }
                case 5:
                    o2 = api.a3.DateFormatter.a;
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.u;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getLocalization();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    filter = api.a3.DateFormatter.c(o2, o3, o4, o5, o6, i7, o8);
                    if (filter == null) { block = 8; continue; }
                case 6:
                    i3 = api.e.l.C8;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) filter};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    filter = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    if (filter == null) { block = 8; continue; }
                case 7:
                    o1 = filter;
                case 8:
                    filter = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) filter).$init();
                    ((api.java.lang.StringBuilder) filter).append(o0);
                    ((api.java.lang.StringBuilder) filter).append(o1);
                    filter = ((api.java.lang.StringBuilder) filter).$toString();
                    filter = api.x3.StringExtensions.e(filter);
                    filter = bridge.Runtime.cast(filter, api.java.lang.String.class);
                    return filter;
            }
        }
    }

    /** S()LI2/z; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).l;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FiltersGroupViewModel.class);
        return o0;
    }

    /** T(LX1/a;)V */
    public static void T(Object self, Object addCustomFilterEvent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$f) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$g) o1).$init(self);
        addCustomFilterEvent = ((api.X1.FilterNavigationEvents) addCustomFilterEvent).a();
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).W(o0, o1, addCustomFilterEvent, o2);
        addCustomFilterEvent = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getBus();
        o0 = api.X1.FilterNavigationEvents.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) addCustomFilterEvent).d(o0);
        return;
    }

    /** U(Ljava/lang/String;)LD/a; */
    public static Object U(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getBus();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getThreading();
                    o1 = ((api.m3.Threading) o1).getBackground();
                    o2 = api.D.FilterInfoEvent.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    o4 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o4)[i3] = o2;
                    o9 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$k) o9).$init(self, url);
                    i10 = 240;
                    i11 = 0;
                    o11 = null;
                    l2 = 100000L;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    url = api.m3.ChannelExtensions.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
                    url = bridge.Runtime.cast(url, api.D.FilterInfoEvent.class);
                    if (url == null) { block = 2; continue; }
                case 1:
                    url = ((api.D.FilterInfoEvent) url).a();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    url = null;
                case 3:
                    return url;
            }
        }
    }

    /** W(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V */
    public static void W(Object self, Object getFilterInfo, Object addFilter, Object defaultUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) o4).$init(self, defaultUrl, getFilterInfo, addFilter);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add a new custom filter";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.N0;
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
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).recyclerAssistant = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).filterGroup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getVm();
                    ((api.I2.FiltersGroupViewModel) o1).n(o0);
                    block = 3; continue;
                case 2:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).subscriptions;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getBus();
                    o6 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$h) o6).$init(self);
                    o2 = api.X1.FilterNavigationEvents.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    i4 = 1;
                    i5 = 1;
                    o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.model.filter.FilterGroup.Companion;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "filter_group";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    block = 3; continue;
                case 2:
                    i0 = -2147483648;
                case 3:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    savedInstanceState = api.x5.Countable$a.ofOrNull$default(savedInstanceState, i0, o2, i1, o2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.android.model.filter.FilterGroup.class);
                    if (savedInstanceState == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).filterGroup = savedInstanceState;
                    i0 = api.e.f.K4;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getVm();
                    o1 = ((api.I2.FiltersGroupViewModel) o1).getConfigurationLiveData();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i) o3).$init(self, view, o0, savedInstanceState);
                    view = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$l) view).$init(o3);
                    ((api.g5.RealTimeLiveData) o1).observe(o2, view);
                    view = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment) self).getVm();
                    view = ((api.I2.FiltersGroupViewModel) view).getConsentDialogConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j) o2).$init(self, o0, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$l) savedInstanceState).$init(o2);
                    ((api.androidx.lifecycle.LiveData) view).observe(o1, savedInstanceState);
                    return;
                case 5:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o2, iA2, o2);
                    return;
            }
        }
    }
}
