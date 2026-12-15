package lowered.com.adguard.android.ui.activity;

/** MainActivity.kt (com.adguard.android.ui.activity.MainActivity) */
public final class MainActivity {
    /** Lcom/adguard/android/ui/activity/MainActivity$a; */
    public static Object I;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.MainActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.MainActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.MainActivity.I = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        i1 = api.e.i.d;
        i2 = api.e.f.P6;
        i3 = api.e.g.e;
        i4 = api.e.f.Q6;
        i5 = api.e.f.x1;
        i0 = api.e.f.w1;
        o6 = api.java.lang.Integer.valueOf(i0);
        i7 = api.e.h.n;
        i0 = api.e.f.s5;
        o0 = api.java.lang.Integer.valueOf(i0);
        o8 = api.f7.V.c(o0);
        i0 = api.e.f.s5;
        o0 = api.java.lang.Integer.valueOf(i0);
        o9 = api.f7.V.c(o0);
        o0 = self;
        ((api.Z4.BottomNavigationFragmentActivity) o0).$init(i1, i2, i3, i4, i5, o6, i7, o8, o9);
        return;
    }

    /** B0(Lcom/adguard/android/ui/activity/MainActivity;IILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void B0(Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    ((api.com.adguard.android.ui.activity.MainActivity) arg1).A0(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** A0(IILandroid/os/Bundle;)V */
    public static void A0(Object self, int parentId, int id, Object bundle) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).navigate(parentId);
                case 2:
                    oA1 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o0).$init();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i1 = id;
                    o0 = api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o0, i1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).build();
                    ((api.androidx.navigation.NavController) oA1).navigate(id, bundle, o0);
                case 4:
                    return;
            }
        }
    }

    /** C0()V */
    public static void C0(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.j5;
                    o1 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavController) o1).getCurrentDestination();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = api.e.f.k5;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = "navigate to private browser settings";
                    i4 = 1;
                    ((api.android.os.BaseBundle) o2).putBoolean(o3, i4);
                    o3 = api.e7.Unit.a;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(i1, i0, o2);
                    return;
            }
        }
    }

    /** D0()V */
    public static void D0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.Navigation.a;
        i7 = 60;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** E0(Landroid/content/Intent;)V */
    public static void E0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "search query";
                    o1 = ((api.com.adguard.android.ui.activity.MainActivity) self).i0(intent, o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = "navigate strategy";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).h0(intent, o2);
                    if (intent != null) { block = 4; continue; }
                case 3:
                    intent = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                case 4:
                    i2 = api.e.f.r5;
                    o3 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o3 == null) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.navigation.NavController) o3).getCurrentDestination();
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    i3 = ((api.androidx.navigation.NavDestination) o3).getId();
                    if (i3 != i2) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    ((api.android.os.BaseBundle) o3).putString(o0, o1);
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                    if (intent != o0) { block = 10; continue; }
                case 9:
                    iA1 = api.e.f.q5;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(iA1, i2, o3);
                    block = 12; continue;
                case 10:
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Direct;
                    if (intent != o0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).y0(i2, o3);
                case 12:
                    return;
            }
        }
    }

    /** F0()V */
    public static void F0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v3.d.a;
                    o1 = api.i.ApplicationUpdateManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.v3.d) o0).f(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.i.ApplicationUpdateManager.class);
                    ((api.i.ApplicationUpdateManager) o0).Ab();
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.A5;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = api.e.f.Q4;
                    i1 = api.e.f.A5;
                    o2 = api.android.os.Bundle.EMPTY;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(i0, i1, o2);
                case 5:
                    return;
            }
        }
    }

    /** G0()V */
    public static void G0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.activity.MainActivity$c.e;
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Youtube player disabled";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** g0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object g0(Object self, Object intent, Object key) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = ((api.android.content.Intent) intent).getIntExtra(key, i0);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = ((api.java.lang.Number) o1).intValue();
                    i3 = 0;
                    o3 = null;
                    if (i2 == i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.content.Intent) intent).removeExtra(key);
                    o3 = o1;
                case 5:
                    return o3;
            }
        }
    }

    /** h0(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable; */
    public static Object h0(Object self, Object intent, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) intent).getSerializableExtra(key);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.Intent) intent).removeExtra(key);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** i0(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i0(Object self, Object intent, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) intent).getStringExtra(key);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.Intent) intent).removeExtra(key);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** j0(Landroid/content/Intent;)V */
    public static void j0(Object self, Object intent) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigate to dns servers";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).s0();
                    block = 36; continue;
                case 2:
                    o0 = "navigate to updates fragment";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).F0();
                    block = 36; continue;
                case 4:
                    o0 = "navigate to custom filter group";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).t0();
                    block = 36; continue;
                case 6:
                    o0 = "navigate to apps management";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).q0();
                    block = 36; continue;
                case 8:
                    o0 = "navigate to apps operating through proxy";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).r0();
                    block = 36; continue;
                case 10:
                    o0 = "navigate to apply settings fragment";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).o0();
                    block = 36; continue;
                case 12:
                    o0 = "navigate to recent activity with search query";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).E0(intent);
                    block = 36; continue;
                case 14:
                    o0 = "navigate to firewall quick actions";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).x0(intent);
                    block = 36; continue;
                case 16:
                    o0 = "navigate to statistics for app";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).n0(intent);
                    block = 36; continue;
                case 18:
                    o0 = "navigate to apps management for app";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).p0(intent);
                    block = 36; continue;
                case 20:
                    o0 = "navigate to custom firewall rules for app";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).u0(intent);
                    block = 36; continue;
                case 22:
                    o0 = "navigate to statistics for domain";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).v0(intent);
                    block = 36; continue;
                case 24:
                    o0 = "navigate to private browser settings";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).C0();
                    block = 36; continue;
                case 26:
                    o0 = "navigate to about license";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).m0();
                    block = 36; continue;
                case 28:
                    o0 = "navigate to promo activity";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).D0();
                    block = 36; continue;
                case 30:
                    o0 = "navigate to extensions";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).w0();
                    block = 36; continue;
                case 32:
                    o0 = "navigate to import settings by link";
                    i0 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).z0();
                    block = 36; continue;
                case 34:
                    o0 = "open disabled youtube player dialog";
                    iA1 = ((api.com.adguard.android.ui.activity.MainActivity) self).k0(o0, intent);
                    if (iA1 == 0) { block = 36; continue; }
                case 35:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).G0();
                case 36:
                    return;
            }
        }
    }

    /** k0(Ljava/lang/String;Landroid/content/Intent;)Z */
    public static int k0(Object self, Object extra, Object intent) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.android.content.Intent) intent).getBooleanExtra(extra, i0);
        ((api.android.content.Intent) intent).removeExtra(extra);
        return i0;
    }

    /** l0([IILandroid/os/Bundle;)V */
    public static void l0(Object self, Object intermediateWaypoints, int id, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(intermediateWaypoints);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) intermediateWaypoints)[i1];
                    o3 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.navigation.NavController) o3).navigate(i2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    intermediateWaypoints = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (intermediateWaypoints == null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o0).$init();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i1 = id;
                    o0 = api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o0, i1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).build();
                    ((api.androidx.navigation.NavController) intermediateWaypoints).navigate(id, bundle, o0);
                case 7:
                    return;
            }
        }
    }

    /** m0()V */
    public static void m0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.X4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = api.e.f.f5;
                    i4 = api.e.f.X4;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.MainActivity.B0(o2, i3, i4, o5, i6, o7);
                case 5:
                    return;
            }
        }
    }

    /** n0(Landroid/content/Intent;)V */
    public static void n0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "package name";
                    o0 = ((api.com.adguard.android.ui.activity.MainActivity) self).i0(intent, o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = "navigate strategy";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).h0(intent, o1);
                    if (intent != null) { block = 4; continue; }
                case 3:
                    intent = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                case 4:
                    i1 = api.e.f.j4;
                    o2 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o2 == null) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.navigation.NavController) o2).getCurrentDestination();
                    if (o2 == null) { block = 8; continue; }
                case 6:
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    if (i2 != i1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = "package_name";
                    ((api.android.os.BaseBundle) o2).putString(o3, o0);
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                    if (intent != o0) { block = 10; continue; }
                case 9:
                    iA1 = api.e.f.q5;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(iA1, i1, o2);
                    block = 12; continue;
                case 10:
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Direct;
                    if (intent != o0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).y0(i1, o2);
                case 12:
                    return;
            }
        }
    }

    /** o0()V */
    public static void o0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.k4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = api.e.f.k4;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = api.v3.d.a;
                    o4 = api.a1.SettingsManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i5 = 0;
                    o5 = null;
                    o3 = ((api.v3.d) o3).f(o4, o5);
                    o3 = bridge.Runtime.cast(o3, api.a1.SettingsManager.class);
                    i3 = ((api.a1.SettingsManager) o3).r7();
                    i3 = i3 ^ 1;
                    o4 = "navigate to onboarding";
                    ((api.android.os.BaseBundle) o2).putBoolean(o4, i3);
                    o3 = api.e7.Unit.a;
                    ((api.androidx.navigation.NavController) o0).navigate(i1, o2);
                case 6:
                    return;
            }
        }
    }

    /** p0(Landroid/content/Intent;)V */
    public static void p0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uid";
                    o1 = ((api.com.adguard.android.ui.activity.MainActivity) self).g0(intent, o0);
                    if (o1 == null) { block = 11; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = "navigate strategy";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).h0(intent, o2);
                    if (intent != null) { block = 3; continue; }
                case 2:
                    intent = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                case 3:
                    i2 = api.e.f.m4;
                    o3 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    o3 = ((api.androidx.navigation.NavController) o3).getCurrentDestination();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.androidx.navigation.NavDestination) o3).getId();
                    if (i3 != i2) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    ((api.android.os.BaseBundle) o3).putInt(o0, i1);
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                    if (intent != o0) { block = 9; continue; }
                case 8:
                    iA1 = api.e.f.l4;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(iA1, i2, o3);
                    block = 11; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Direct;
                    if (intent != o0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).y0(i2, o3);
                case 11:
                    return;
            }
        }
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.l4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = api.e.f.f5;
                    i4 = api.e.f.l4;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.MainActivity.B0(o2, i3, i4, o5, i6, o7);
                case 5:
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z4.BottomNavigationFragmentActivity) self).$parent$r(savedInstanceState);
                    o0 = ((api.Z4.BottomNavigationFragmentActivity) self).getBottomNavigationView();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.navigation.NavigationBarView) o0).setItemIconTintList(o1);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 1:
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    if (savedInstanceState == null) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).j0(savedInstanceState);
                case 3:
                    return;
            }
        }
    }

    /** r0()V */
    public static void r0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.n4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = api.e.f.f5;
                    i4 = api.e.f.n4;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.MainActivity.B0(o2, i3, i4, o5, i6, o7);
                case 5:
                    return;
            }
        }
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object intent) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z4.NavigationFragmentActivity) self).$parent$s(intent);
                    if (intent == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).j0(intent);
                case 2:
                    return;
            }
        }
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.w4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = api.e.f.k5;
                    i1 = api.e.f.w4;
                    o2 = api.android.os.Bundle.EMPTY;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(i0, i1, o2);
                case 5:
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        ((api.T4.SymbioticActivity) self).$parent$t();
        return;
    }

    /** t0()V */
    public static void t0(Object self) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        i0 = api.e.f.f5;
        i1 = api.e.f.J4;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = api.com.adguard.android.model.filter.FilterGroup.Custom;
        i3 = ((api.com.adguard.android.model.filter.FilterGroup) o3).getCode();
        o4 = "filter_group";
        ((api.android.os.BaseBundle) o2).putInt(o4, i3);
        o3 = api.e7.Unit.a;
        ((api.com.adguard.android.ui.activity.MainActivity) self).A0(i0, i1, o2);
        return;
    }

    /** u0(Landroid/content/Intent;)V */
    public static void u0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uid";
                    o0 = ((api.com.adguard.android.ui.activity.MainActivity) self).g0(intent, o0);
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = "navigate strategy";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).h0(intent, o1);
                    if (intent != null) { block = 3; continue; }
                case 2:
                    intent = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                case 3:
                    i1 = api.e.f.O4;
                    o2 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.navigation.NavController) o2).getCurrentDestination();
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    if (i2 != i1) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = "app_uid_key";
                    ((api.android.os.BaseBundle) o2).putInt(o3, i0);
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                    if (intent != o0) { block = 9; continue; }
                case 8:
                    iA1 = api.e.f.k5;
                    i0 = api.e.f.L4;
                    i3 = api.e.f.M4;
                    intent = new int[] {iA1, i0, i3};
                    ((api.com.adguard.android.ui.activity.MainActivity) self).l0(intent, i1, o2);
                    block = 11; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Direct;
                    if (intent != o0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).y0(i1, o2);
                case 11:
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        ((api.Z4.BottomNavigationFragmentActivity) self).$parent$v();
        return;
    }

    /** v0(Landroid/content/Intent;)V */
    public static void v0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    o1 = ((api.com.adguard.android.ui.activity.MainActivity) self).i0(intent, o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = "company name";
                    o3 = ((api.com.adguard.android.ui.activity.MainActivity) self).i0(intent, o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = "navigate strategy";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).h0(intent, o4);
                    if (intent != null) { block = 6; continue; }
                case 5:
                    intent = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                case 6:
                    i4 = api.e.f.x4;
                    o5 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o5 == null) { block = 10; continue; }
                case 7:
                    o5 = ((api.androidx.navigation.NavController) o5).getCurrentDestination();
                    if (o5 == null) { block = 10; continue; }
                case 8:
                    i5 = ((api.androidx.navigation.NavDestination) o5).getId();
                    if (i5 != i4) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    ((api.android.os.BaseBundle) o5).putString(o0, o1);
                    ((api.android.os.BaseBundle) o5).putString(o2, o3);
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Nested;
                    if (intent != o0) { block = 12; continue; }
                case 11:
                    iA1 = api.e.f.q5;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).A0(iA1, i4, o5);
                    block = 14; continue;
                case 12:
                    o0 = api.com.adguard.android.ui.activity.MainActivity$b.Direct;
                    if (intent != o0) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.ui.activity.MainActivity) self).y0(i4, o5);
                case 14:
                    return;
            }
        }
    }

    /** w0()V */
    public static void w0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.F4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = api.e.f.f5;
                    i4 = api.e.f.F4;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.MainActivity.B0(o2, i3, i4, o5, i6, o7);
                case 5:
                    return;
            }
        }
    }

    /** x0(Landroid/content/Intent;)V */
    public static void x0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "firewall quick actions search query";
                    intent = ((api.com.adguard.android.ui.activity.MainActivity) self).i0(intent, o0);
                    if (intent != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "search query";
                    ((api.android.os.BaseBundle) o0).putString(o1, intent);
                    iA1 = api.e.f.k5;
                    i1 = api.e.f.L4;
                    intent = new int[] {iA1, i1};
                    i1 = api.e.f.N4;
                    ((api.com.adguard.android.ui.activity.MainActivity) self).l0(intent, i1, o0);
                    return;
            }
        }
    }

    /** y0(ILandroid/os/Bundle;)V */
    public static void y0(Object self, int id, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o1).$init();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    i2 = id;
                    o1 = api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o1, i2, i3, i4, i5, o6);
                    o1 = ((api.androidx.navigation.NavOptions$Builder) o1).build();
                    ((api.androidx.navigation.NavController) o0).navigate(id, bundle, o1);
                case 2:
                    return;
            }
        }
    }

    /** z0()V */
    public static void z0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = api.e.f.W4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).getNavController();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = api.e.f.W4;
                    ((api.androidx.navigation.NavController) o0).navigate(i1);
                case 6:
                    return;
            }
        }
    }
}
