package lowered.com.adguard.android.ui.activity.tv;

/** TvMainActivity.kt (com.adguard.android.ui.activity.tv.TvMainActivity) */
public final class TvMainActivity {
    /** Lcom/adguard/android/ui/activity/tv/TvMainActivity$a; */
    public static Object A;
    /** Ljava/util/Set; */
    public static Object B;
    /** Landroidx/drawerlayout/widget/DrawerLayout; */
    public Object navDrawer;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView; */
    public Object navigationView;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object mainSideBar;
    /** Lm6/g; */
    public Object settingsManager;
    /** Landroid/view/View; */
    public Object lastFocusedView;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMainActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.tv.TvMainActivity.A = o0;
        i0 = api.e.e.T1;
        o0 = api.java.lang.Integer.valueOf(i0);
        i1 = api.e.e.S1;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.e.W1;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = api.e.e.V1;
        o3 = api.java.lang.Integer.valueOf(i3);
        o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
        o0 = api.n6.V.i(o0);
        api.com.adguard.android.ui.activity.tv.TvMainActivity.B = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.g.z;
        i1 = api.e.e.X0;
        ((api.W3.NavigationFragmentActivity) self).$init(i0, i1);
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.activity.tv.TvMainActivity$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).settingsManager = o0;
        return;
    }

    /** J(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvMainActivity.a0(arg1, arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvMainActivity.L(arg1, arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity) arg1).X();
        return;
    }

    /** M(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)Landroidx/constraintlayout/widget/ConstraintLayout; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) arg1).mainSideBar;
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)Landroidx/navigation/NavController; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.W3.NavigationFragmentActivity) arg1).getNavController();
        return arg1;
    }

    /** Q()LU0/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).settingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.SettingsManager.class);
        return o0;
    }

    /** U(Lcom/adguard/android/ui/activity/tv/TvMainActivity;ILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void U(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) arg1).T(arg2, arg3);
                    return;
            }
        }
    }

    /** a0(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 4; continue; }
                case 2:
                    iA2 = ((api.android.view.View) arg3).getId();
                    i0 = api.e.e.u1;
                    if (iA2 != i0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) arg1).lastFocusedView = arg2;
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) arg1).X();
                case 4:
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i2 = 0x800003;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isDrawerVisible(i2);
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    o0 = ((api.W3.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    i2 = api.e.e.T1;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i3 = ((api.java.lang.Integer) o0).intValue();
                    if (i3 != i2) { block = 12; continue; }
                case 11:
                    ((api.android.app.Activity) self).finish();
                    block = 20; continue;
                case 12:
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView;
                    if (o0 == null) { block = 20; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o0).P();
                    block = 20; continue;
                case 15:
                    o1 = api.com.adguard.android.ui.activity.tv.TvMainActivity.B;
                    i0 = api.n6.q.b0(o1, o0);
                    if (i0 == 0) { block = 19; continue; }
                case 16:
                    i0 = ((api.W3.NavigationFragmentActivity) self).A();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    o0 = ((api.android.app.Activity) self).getCurrentFocus();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).lastFocusedView = o0;
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).X();
                    block = 20; continue;
                case 19:
                    ((api.W3.NavigationFragmentActivity) self).$parent$E();
                case 20:
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0x800003;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).closeDrawer(i1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).lastFocusedView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).requestFocus();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).lastFocusedView = o0;
                    return;
            }
        }
    }

    /** P()Lm6/s; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null, o19 = null, o20 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = api.s4.TvNavigationTopViewItem.$allocate();
                    i2 = api.e.j.c;
                    i1 = api.e.j.y2;
                    o3 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).getSettingsManager();
                    o1 = ((api.U0.SettingsManager) o1).M();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o4 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o4);
                    o4 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                case 2:
                    o4 = o1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 2; continue;
                case 4:
                    i5 = api.e.d.a;
                    o6 = api.com.adguard.android.ui.activity.tv.TvMainActivity$g.e;
                    o1 = o7;
                    ((api.s4.TvNavigationTopViewItem) o1).$init(i2, o3, o4, i5, o6);
                    o1 = api.n6.q.e(o7);
                    o8 = api.s4.TvNavigationViewItem.$allocate();
                    i3 = api.e.j.z2;
                    i5 = api.e.d.v;
                    i2 = api.e.e.T1;
                    o6 = api.java.lang.Integer.valueOf(i2);
                    o7 = api.com.adguard.android.ui.activity.tv.TvMainActivity$c.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$c) o7).$init(o0);
                    i4 = 0;
                    o4 = null;
                    o2 = o8;
                    ((api.s4.TvNavigationViewItem) o2).$init(i3, o4, i5, o6, o7);
                    o2 = api.s4.TvNavigationViewItem.$allocate();
                    i10 = api.e.j.G2;
                    i12 = api.e.d.w;
                    i3 = api.e.e.V1;
                    o13 = api.java.lang.Integer.valueOf(i3);
                    o14 = api.com.adguard.android.ui.activity.tv.TvMainActivity$d.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$d) o14).$init(o0);
                    i11 = 0;
                    o11 = null;
                    o9 = o2;
                    ((api.s4.TvNavigationViewItem) o9).$init(i10, o11, i12, o13, o14);
                    o3 = api.s4.TvNavigationViewItem.$allocate();
                    i16 = api.e.j.c2;
                    i18 = api.e.d.u;
                    i4 = api.e.e.S1;
                    o19 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.com.adguard.android.ui.activity.tv.TvMainActivity$e.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$e) o4).$init(o0);
                    i17 = 0;
                    o17 = null;
                    o15 = o3;
                    o20 = o4;
                    ((api.s4.TvNavigationViewItem) o15).$init(i16, o17, i18, o19, o20);
                    o4 = api.s4.TvNavigationViewItem.$allocate();
                    i10 = api.e.j.r4;
                    i12 = api.e.d.y;
                    o14 = api.com.adguard.android.ui.activity.tv.TvMainActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$f) o14).$init(o0);
                    i13 = 0;
                    o13 = null;
                    o9 = o4;
                    ((api.s4.TvNavigationViewItem) o9).$init(i10, o11, i12, o13, o14);
                    o2 = new api.s4.TvNavigationViewItem[] {(api.s4.TvNavigationViewItem) o8, (api.s4.TvNavigationViewItem) o2, (api.s4.TvNavigationViewItem) o3, (api.s4.TvNavigationViewItem) o4};
                    o2 = api.n6.q.p(o2);
                    o9 = api.s4.TvNavigationViewItem.$allocate();
                    i4 = api.e.j.q4;
                    i6 = api.e.d.x;
                    i3 = api.e.e.W1;
                    o7 = api.java.lang.Integer.valueOf(i3);
                    o8 = api.com.adguard.android.ui.activity.tv.TvMainActivity$b.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$b) o8).$init(o0);
                    i5 = 0;
                    o5 = null;
                    o3 = o9;
                    ((api.s4.TvNavigationViewItem) o3).$init(i4, o5, i6, o7, o8);
                    o3 = api.n6.q.e(o9);
                    o4 = api.m6.Tuples$s.$allocate();
                    ((api.m6.Tuples$s) o4).$init(o1, o2, o3);
                    return o4;
            }
        }
    }

    /** R(Landroid/content/Intent;)V */
    public static void R(Object self, Object intent) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigate to tv dns servers";
                    i0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).S(o0, intent);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).W();
                    block = 4; continue;
                case 2:
                    o0 = "navigate to tv about license";
                    iA1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).S(o0, intent);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).V();
                case 4:
                    return;
            }
        }
    }

    /** S(Ljava/lang/String;Landroid/content/Intent;)Z */
    public static int S(Object self, Object extra, Object intent) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.android.content.Intent) intent).getBooleanExtra(extra, i0);
        ((api.android.content.Intent) intent).removeExtra(extra);
        return i0;
    }

    /** T(ILandroid/os/Bundle;)V */
    public static void T(Object self, int navigateId, Object bundle) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W3.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i0 != navigateId) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.W3.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.navigation.NavController) o0).navigate(navigateId, bundle);
                case 6:
                    return;
            }
        }
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = api.e.e.U1;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.com.adguard.android.ui.activity.tv.TvMainActivity.U(self, i0, o1, i2, o1);
        return;
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        i0 = api.e.e.V1;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "tv-add-dns-server";
        i3 = 1;
        ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
        o2 = api.m6.Unit.a;
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).T(i0, o1);
        return;
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0x800003;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).openDrawer(i1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o0).O();
                case 4:
                    return;
            }
        }
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.activity.tv.TvMainActivity$h.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity$h) o1).$init(self);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).addDrawerListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** Z(Landroid/view/View;)V */
    public static void Z(Object self, Object rootView) throws Throwable {
        Object o0 = null;
        rootView = ((api.android.view.View) rootView).getViewTreeObserver();
        o0 = api.E1.e.$allocate();
        ((api.E1.e) o0).$init(self);
        ((api.android.view.ViewTreeObserver) rootView).addOnGlobalFocusChangeListener(o0);
        return;
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.SymbioticActivity) self).$parent$k(savedInstanceState);
                    iA1 = api.e.f.c;
                    ((api.Q3.SymbioticActivity) self).setContentView(iA1);
                    iA1 = api.e.e.Z0;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView = savedInstanceState;
                    iA1 = api.e.e.q0;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.drawerlayout.widget.DrawerLayout.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer = savedInstanceState;
                    iA1 = api.e.e.u1;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).mainSideBar = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).P();
                    o0 = ((api.m6.Tuples$s) savedInstanceState).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o1 = ((api.m6.Tuples$s) savedInstanceState).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    savedInstanceState = ((api.m6.Tuples$s) savedInstanceState).c();
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.java.util.List.class);
                    o2 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i3 = api.e.b.k;
                    i3 = api.B2.ColorExtensions.a(self, i3);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o2).setScrimColor(i3);
                case 2:
                    o2 = ((api.W3.NavigationFragmentActivity) self).getNavController();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o3).setupWithNavController(o2);
                case 5:
                    o2 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o2).Q(o0, o1, savedInstanceState, o3);
                case 7:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).mainSideBar;
                    if (savedInstanceState == null) { block = 9; continue; }
                case 8:
                    o0 = api.E1.d.$allocate();
                    ((api.E1.d) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 9:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).Y();
                    iA1 = 0x1020002;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).Z(savedInstanceState);
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    if (savedInstanceState == null) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).R(savedInstanceState);
                case 11:
                    return;
            }
        }
    }

    /** l(Landroid/content/Intent;)V */
    public static void l(Object self, Object intent) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.W3.NavigationFragmentActivity) self).$parent$l(intent);
                    if (intent == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).R(intent);
                case 2:
                    return;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int keyCode, Object event) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (keyCode != i0) { block = 2; continue; }
                case 1:
                    keyCode = ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onKeyDown(keyCode, event);
                    return keyCode;
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i2 = 0x800003;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isDrawerVisible(i2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = 22;
                    i2 = 1;
                    if (keyCode != i0) { block = 11; continue; }
                case 6:
                    oA1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).mainSideBar;
                    if (oA1 == null) { block = 10; continue; }
                case 7:
                    keyCode = ((api.android.view.View) oA1).isFocusable();
                    if (keyCode != 0) { block = 10; continue; }
                case 8:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).O();
                case 9:
                    i1 = i2;
                    block = 13; continue;
                case 10:
                    ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).O();
                    block = 13; continue;
                case 11:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navigationView;
                    if (o0 == null) { block = 9; continue; }
                case 12:
                    o1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity) self).navDrawer;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o0).N(keyCode, event, o1);
                case 13:
                    return i1;
            }
        }
    }
}
