package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) */
public final class HttpsFilteredAppsFragment {
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object threading;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$r.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$r) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$u) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$v) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$w) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.HttpsFilteredAppsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$x) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$y) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$s) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$t) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).threading = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** B(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.Y(arg1, arg2, arg3, arg4);
        return;
    }

    /** C(LL4/b;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.b0(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LS2/b$d;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b; */
    public static Object D(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).T(arg2, arg3);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LS2/b$d;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).U(arg2);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lx5/n; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).getIconCache();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).preloader;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).recyclerView;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).searchView;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lm3/N; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).getThreading();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)LA2/b; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)LS2/b; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).getVm();
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LN4/Q;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).Z(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LC5/b;)LN4/Q; */
    public static Object P(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).c0(arg2);
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LC5/b;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).d0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).e0(arg2);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg1).f0(arg2);
        return;
    }

    /** V()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** W()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** Y(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void Y(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) arg2).getVm();
        o2 = ((api.S2.HttpsFilteredAppsViewModel) arg1).r();
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o3 = arg3;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** a0(Landroid/view/View;)V */
    public static void a0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.k;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.Z1.l.$allocate();
        ((api.Z1.l) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** b0(LL4/b;Landroid/view/View;)V */
    public static void b0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** T(LS2/b$d;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b; */
    public static Object T(Object self, Object groupToShow, Object colorStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i9 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = api.g.AppExtensions.a(o0, o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.e.j.c;
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    i2 = ((api.java.util.List) o2).size();
                    o3 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    i4 = 0;
                    o4 = null;
                    o0 = api.y3.StringExtensions.c(o0, i1, i2, i4, o3);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o0 = "";
                    block = 3; continue;
                case 5:
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    o14 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o14).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c.$allocate();
                    o9 = ((api.h.AppsProvider$d) o2).a();
                    o10 = ((api.h.AppsProvider$d) o2).b();
                    i11 = ((api.h.AppsProvider$d) o2).c();
                    o7 = o3;
                    o8 = self;
                    o12 = o0;
                    o13 = colorStrategy;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c) o7).$init(o8, o9, o10, i11, o12, o13);
                    ((api.java.util.Collection) o14).add(o3);
                    block = 6; continue;
                case 8:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b.$allocate();
                    i4 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).e();
                    i7 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).d();
                    o8 = api.C5.Holder.$allocate();
                    i2 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).c();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.C5.Holder) o8).$init(o2);
                    i9 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).b();
                    o11 = api.C5.Holder.$allocate();
                    o2 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o11).$init(o2);
                    o2 = o1;
                    o3 = self;
                    o10 = o14;
                    o12 = colorStrategy;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b) o2).$init(o3, i4, o5, o6, i7, o8, i9, o10, o11, o12);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    return o1;
            }
        }
    }

    /** U(LS2/b$d;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f; */
    public static Object U(Object self, Object groupToShow) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = api.g.AppExtensions.a(o0, o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.e.j.c;
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    i2 = ((api.java.util.List) o2).size();
                    o3 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    i4 = 0;
                    o4 = null;
                    o0 = api.y3.StringExtensions.c(o0, i1, i2, i4, o3);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o0 = "";
                    block = 3; continue;
                case 5:
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).a();
                    o13 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o13).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d.$allocate();
                    o9 = ((api.h.AppsProvider$d) o2).a();
                    o10 = ((api.h.AppsProvider$d) o2).b();
                    i11 = ((api.h.AppsProvider$d) o2).c();
                    o7 = o3;
                    o8 = self;
                    o12 = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d) o7).$init(o8, o9, o10, i11, o12);
                    ((api.java.util.Collection) o13).add(o3);
                    block = 6; continue;
                case 8:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f.$allocate();
                    i4 = ((api.S2.HttpsFilteredAppsViewModel$d) groupToShow).e();
                    o8 = api.C5.Holder.$allocate();
                    groupToShow = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o8).$init(groupToShow);
                    o2 = o1;
                    o3 = self;
                    o7 = o13;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f) o2).$init(o3, i4, o5, o6, o7, o8);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    return o1;
            }
        }
    }

    /** X()LS2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteredAppsViewModel.class);
        return o0;
    }

    /** Z(Landroid/view/View;)V */
    public static void Z(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Enable https filtering for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c0(LC5/b;)LN4/Q; */
    public static Object c0(Object self, Object holder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k) o2).$init(self, holder);
                    iA1 = 2;
                    holder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return holder;
            }
        }
    }

    /** d0(LC5/b;)V */
    public static void d0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o20 = null;
        int i4 = 0, i5 = 0, i7 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.C5.OptionalHolder) configurationHolder).a();
                    o2 = bridge.Runtime.cast(o2, api.S2.HttpsFilteredAppsViewModel$g.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$l) o3).$init(o0);
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) o0).transitiveWarningHandler;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.t7.Functions$a) o3).invoke();
                    return;
                case 6:
                    i4 = api.e.l.He;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    i7 = 0;
                    o7 = null;
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    o9 = o7;
                    block = 9; continue;
                case 8:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o4 = ((api.android.content.Context) o1).getString(i4, o5);
                    i5 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    o9 = o4;
                case 9:
                    if (o9 != null) { block = 11; continue; }
                case 10:
                    ((api.t7.Functions$a) o3).invoke();
                    return;
                case 11:
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Ge;
                    o10 = ((api.android.content.Context) o1).getText(i5);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$m) o11).$init(o0, o2);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$n) o12).$init(o0);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$o.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$o) o13).$init(o1);
                    i19 = 736;
                    i20 = 0;
                    o20 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 1;
                    i18 = 0;
                    o18 = null;
                    o8 = o4;
                    ((api.A2.TransitiveWarningBundle) o8).$init(o9, o10, o11, o12, o13, o14, o15, i16, i17, i18, i19, o20);
                    o1 = api.f7.q.e(o4);
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) o0).recyclerView;
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    o4 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o4);
                    block = 14; continue;
                case 13:
                    o7 = o4;
                case 14:
                    ((api.A2.TransitiveWarningHandler) o2).$init(o7, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) o0).transitiveWarningHandler = o2;
                    ((api.t7.Functions$a) o3).invoke();
                    return;
            }
        }
    }

    /** e0(Landroid/view/View;)V */
    public static void e0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable https filtering for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** f0(Landroid/view/View;)V */
    public static void f0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset to default https filtering for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    iA3 = 123;
                    if (requestCode == iA3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    requestCode = -1;
                    if (resultCode != requestCode) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).getBus();
                    oA2 = api.J.CheckHttpsCaEvent.a;
                    data = api.J.CheckHttpsCaEvent.class;
                    data = api.kotlin.jvm.internal.Reflection.b(data);
                    ((api.m3.Bus$e) oA1).a(data, oA2);
                    oA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).getVm();
                    ((api.S2.HttpsFilteredAppsViewModel) oA1).s();
                case 4:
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
        iA3 = api.e.g.z1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).recyclerAssistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).softInputModeAssistant;
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
        iA2 = api.e.f.z8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).searchView = savedInstanceState;
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).recyclerView = savedInstanceState;
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.i7;
        o3 = ((api.android.view.View) view).findViewById(iA2);
        iA2 = 0;
        savedInstanceState = null;
        ((api.android.view.View) o3).setEnabled(iA2);
        i0 = api.e.f.c6;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o4 = o0;
        o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
        o0 = api.Z1.k.$allocate();
        ((api.Z1.k) o0).$init(o4, self, view);
        ((api.android.view.View) o4).setOnClickListener(o0);
        ((api.android.view.View) o4).setEnabled(iA2);
        iA2 = api.e.f.k2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o7 = savedInstanceState;
        o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = api.e.f.w8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o6 = savedInstanceState;
        o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup.class);
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o1 = savedInstanceState;
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o3);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).a0(o3);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).getVm();
        savedInstanceState = ((api.S2.HttpsFilteredAppsViewModel) savedInstanceState).getConfigurationLiveData();
        o9 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
        o10 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g.$allocate();
        o0 = o10;
        o2 = self;
        o8 = view;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        view = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$h) view).$init(o10);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o9, view);
        view = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).getVm();
        ((api.S2.HttpsFilteredAppsViewModel) view).s();
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment) self).searchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 5:
                    return i0;
            }
        }
    }
}
