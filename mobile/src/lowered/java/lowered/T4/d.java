package lowered.T4;

/** T4.d */
public final class d {
    /** Le7/g; */
    public Object e;
    /** Le7/g; */
    public Object i;
    /** LT4/f; */
    public Object j;
    public boolean k;
    /** LT4/d$a; */
    public Object l;
    public boolean m;
    public boolean n;
    /** Lm3/b; */
    public Object o;
    /** Le7/g; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.T4.d$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T4.d$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.T4.d) self).e = o0;
        o0 = api.T4.d$e.$allocate();
        ((api.T4.d$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.T4.d) self).i = o0;
        i0 = 1;
        ((api.T4.d) self).k = i0;
        o0 = api.T4.d$a.$allocate();
        i8 = 63;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = o0;
        ((api.T4.d$a) o1).$init(i2, i3, i4, i5, i6, i7, i8, o9);
        ((api.T4.d) self).l = o0;
        o0 = api.m3.b.$allocate();
        o1 = api.java.lang.Boolean.FALSE;
        ((api.m3.b) o0).$init(o1);
        ((api.T4.d) self).o = o0;
        o0 = api.T4.d$f.$allocate();
        ((api.T4.d$f) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.T4.d) self).p = o0;
        return;
    }

    /** A(Lkotlin/jvm/internal/D;LT4/d;Lkotlin/jvm/internal/G;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object A(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$isImeAnimating";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "$systemInsetsCache";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "windowInsets";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    iA0 = ((api.kotlin.jvm.internal.D) arg1).e;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return arg5;
                case 2:
                    iA0 = ((api.T4.d) arg2).m;
                    i0 = 0;
                    o0 = null;
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg4).setPadding(i0, i0, i0, i0);
                    return arg5;
                case 4:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    o1 = ((api.T4.d) arg2).C();
                    i1 = ((api.T4.d$a) o1).e();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.displayCutout();
                    iA0 = iA0 | i1;
                case 6:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getInsets(iA0);
                    o1 = "getInsets(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    ((api.kotlin.jvm.internal.G) arg3).e = arg1;
                    arg1 = ((api.T4.d) arg2).C();
                    iA0 = ((api.T4.d$a) arg1).f();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getInsets(iA0);
                    block = 9; continue;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                case 9:
                    o1 = ((api.T4.d) arg2).C();
                    i1 = ((api.T4.d$a) o1).b();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.kotlin.jvm.internal.G) arg3).e;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.graphics.Insets.class);
                    i1 = ((api.androidx.core.graphics.Insets) o1).left;
                    block = 12; continue;
                case 11:
                    i1 = i0;
                case 12:
                    o2 = ((api.T4.d) arg2).C();
                    i2 = ((api.T4.d$a) o2).d();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.kotlin.jvm.internal.G) arg3).e;
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.graphics.Insets.class);
                    i2 = ((api.androidx.core.graphics.Insets) o2).top;
                    block = 15; continue;
                case 14:
                    i2 = i0;
                case 15:
                    o3 = ((api.T4.d) arg2).C();
                    i3 = ((api.T4.d$a) o3).c();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.kotlin.jvm.internal.G) arg3).e;
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.graphics.Insets.class);
                    i3 = ((api.androidx.core.graphics.Insets) o3).right;
                    block = 18; continue;
                case 17:
                    i3 = i0;
                case 18:
                    arg2 = ((api.T4.d) arg2).C();
                    iA1 = ((api.T4.d$a) arg2).a();
                    if (iA1 == 0) { block = 22; continue; }
                case 19:
                    arg2 = ((api.kotlin.jvm.internal.G) arg3).e;
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.core.graphics.Insets.class);
                    iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    i0 = ((api.androidx.core.graphics.Insets) arg1).bottom;
                case 21:
                    i0 = api.java.lang.Math.max(iA1, i0);
                case 22:
                    ((api.android.view.View) arg4).setPadding(i1, i2, i3, i0);
                    return arg5;
            }
        }
    }

    /** B()Lm3/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.d) self).i;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** E()Lg5/s; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.d) self).p;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g5.s.class);
        return o0;
    }

    /** q(Lkotlin/jvm/internal/D;LT4/d;Lkotlin/jvm/internal/G;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.T4.d.A(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** x(LT4/d;)Lm3/e; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.T4.d) arg1).B();
        return arg1;
    }

    /** y(LT4/d;)Lm3/b; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.T4.d) arg1).o;
        return arg1;
    }

    /** C()LT4/d$a; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.d) self).l;
        return o0;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.T4.d) self).k;
        return i0;
    }

    /** F()LT4/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.d) self).e;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T4.b.class);
        return o0;
    }

    /** G()LT4/f; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.d) self).j;
        return o0;
    }

    /** H(Z)V */
    public static void H(Object self, int arg1) throws Throwable {
        ((api.T4.d) self).m = arg1;
        return;
    }

    /** attachBaseContext(Landroid/content/Context;)V */
    public static void attachBaseContext(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T4.d) self).G();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.T4.d) self).F();
                    ((api.T4.b) o1).j(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.T4.d) self).F();
                    arg1 = ((api.T4.b) o1).a(self, arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 5:
                    arg1 = o0;
                case 6:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$attachBaseContext(arg1);
                    o1 = ((api.T4.d) self).F();
                    o1 = ((api.T4.b) o1).d(self);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = (o3 instanceof api.T4.a$a$a ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 10:
                    o1 = api.f7.q.n0(o2);
                    o1 = bridge.Runtime.cast(o1, api.T4.a$a$a.class);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.T4.a$a$a) o1).a();
                    ((api.t7.a) arg1).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 12:
                    if (arg1 == null) { block = 15; continue; }
                case 13:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.android.content.res.Resources) arg1).getConfiguration();
                case 15:
                    ((api.android.view.ContextThemeWrapper) self).applyOverrideConfiguration(o0);
                    iA1 = 1;
                    ((api.T4.d) self).n = iA1;
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = api.k3.a.a;
                    i1 = ((api.k3.a) o0).h();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    ((api.androidx.core.splashscreen.SplashScreen$Companion) o1).installSplashScreen(self);
                case 3:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(arg1);
                    iA1 = api.i3.i.k;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(iA1);
                    iA1 = api.com.adguard.mobile.multikit.common.ui.extension.a.a(self);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.i3.g.b0;
                    ((api.T4.d) self).setContentView(iA1);
                    block = 8; continue;
                case 5:
                    iA1 = ((api.k3.a) o0).h();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.T4.d) self).E();
                    ((api.g5.s) arg1).c();
                    block = 8; continue;
                case 7:
                    iA1 = api.i3.g.a;
                    ((api.T4.d) self).setContentView(iA1);
                case 8:
                    arg1 = api.C5.c.$allocate();
                    ((api.C5.c) arg1).$init(self);
                    o0 = api.v3.d.a;
                    o1 = api.m3.N.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.v3.d) o0).f(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.m3.N.class);
                    o0 = ((api.m3.N) o0).getBackground();
                    o1 = api.T4.d$c.$allocate();
                    ((api.T4.d$c) o1).$init(self, arg1);
                    ((api.m3.P) o0).d(o1);
                    return;
                case 9:
                    o0 = ((api.T4.d) self).F();
                    o0 = ((api.T4.b) o0).f(self, arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.T4.a$c$a ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 10; continue;
                case 13:
                    o0 = api.f7.q.n0(o1);
                    o0 = bridge.Runtime.cast(o0, api.T4.a$c$a.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    arg1 = ((api.T4.a$c$a) o0).a();
                    ((api.t7.a) arg1).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 15:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(arg1);
                    o0 = ((api.T4.d) self).F();
                    o0 = ((api.T4.b) o0).e(self, arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.T4.a$b$a ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 16; continue;
                case 19:
                    o0 = api.f7.q.n0(o1);
                    o0 = bridge.Runtime.cast(o0, api.T4.a$b$a.class);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    arg1 = ((api.T4.a$b$a) o0).a();
                    ((api.t7.a) arg1).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 21:
                    ((api.T4.d) self).r(arg1);
                    return;
            }
        }
    }

    /** onNewIntent(Landroid/content/Intent;)V */
    public static void onNewIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.ComponentActivity) self).$parent$onNewIntent(arg1);
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.d) self).s(arg1);
                    o0 = ((api.T4.d) self).F();
                    ((api.T4.b) o0).b(self, arg1);
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onPause();
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.d) self).t();
                    o0 = ((api.T4.d) self).F();
                    ((api.T4.b) o0).c(self);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.android.app.Activity) self).$parent$onRestoreInstanceState(arg1);
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.d) self).u(arg1);
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onResume();
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o2 = "NEED_POST_KIT_RECREATE_PHASE3_KEY";
                    i0 = ((api.android.content.Intent) o0).getBooleanExtra(o2, i1);
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.T4.d) self).B();
                    o1 = api.com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d.a;
                    o3 = api.com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d.class;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    ((api.m3.e) o0).a(o3, o1);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.android.content.Intent) o0).removeExtra(o2);
                case 5:
                    ((api.T4.d) self).v();
                    o0 = ((api.T4.d) self).F();
                    ((api.T4.b) o0).g(self);
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        return;
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$setContentView(arg1);
                    i0 = ((api.T4.d) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.d) self).w(arg1);
                    ((api.T4.d) self).z();
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        return;
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "savedInstanceState";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        return;
    }

    /** w(I)V */
    public static void w(Object self, int arg1) throws Throwable {
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T4.d) self).D();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).k();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 0x1020002;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o1).$init();
                    o2 = api.androidx.core.graphics.Insets.NONE;
                    o3 = "NONE";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    ((api.kotlin.jvm.internal.G) o1).e = o2;
                    o2 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o2).$init();
                    o3 = api.T4.c.$allocate();
                    ((api.T4.c) o3).$init(o2, self, o1);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o3);
                    o3 = ((api.T4.d) self).C();
                    i3 = ((api.T4.d$a) o3).f();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.T4.d$b.$allocate();
                    ((api.T4.d$b) o3).$init(o2, o0, self, o1);
                    api.androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(o0, o3);
                case 8:
                    return;
            }
        }
    }
}
