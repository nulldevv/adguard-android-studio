package lowered.c4;

/** c4.f */
public final class f {
    /** Lc4/f; */
    public static Object a;
    /** LF2/a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.c4.f.$allocate();
        ((api.c4.f) o0).$init();
        api.c4.f.a = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.c4.f.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.c4.f.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    i0 = arg8 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o6 = o1;
                    block = 6; continue;
                case 5:
                    o6 = arg5;
                case 6:
                    i0 = arg8 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg6;
                case 9:
                    i0 = arg8 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = 0x20000;
                    i8 = i0;
                    block = 12; continue;
                case 11:
                    i8 = arg7;
                case 12:
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.c4.f) o2).g(o3, o4, o5, o6, o7, i8);
                    return;
            }
        }
    }

    /** j(Lc4/f;Landroid/content/Context;Ljava/lang/Class;ZLandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg5 = null;
                case 2:
                    ((api.c4.f) arg1).h(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** m(Lc4/f;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V */
    public static void m(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg5 = 0;
                    oA4 = null;
                case 4:
                    ((api.c4.f) arg1).l(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** a(Landroid/content/Intent;Landroid/content/Context;)Landroid/content/Intent; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    iA2 = (arg2 instanceof api.android.app.Activity ? 1 : 0);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA2 = 0x10000000;
                    ((api.android.content.Intent) arg1).addFlags(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)Landroid/content/Intent; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = 0x10000000;
                    i1 = arg6 & i0;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i1 = 32768;
                    i1 = i1 & arg6;
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg6 = arg6 | i0;
                    block = 7; continue;
                case 6:
                    i1 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init(arg1, arg2);
                    arg1 = ((api.android.content.Intent) o0).setFlags(arg6);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    ((api.android.content.Intent) arg1).putExtras(arg3);
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    ((api.android.content.Intent) arg1).putExtras$2(arg4);
                case 11:
                    if (arg5 == null) { block = 13; continue; }
                case 12:
                    ((api.android.content.Intent) arg1).setData(arg5);
                case 13:
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        arg2 = api.android.net.Uri.parse(arg2);
        ((api.android.content.Intent) o0).$init$2(o1, arg2);
        arg1 = ((api.c4.f) self).a(o0, arg1);
        return arg1;
    }

    /** d()Landroid/content/Intent; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.b.Companion;
                    i0 = ((api.n2.b$a) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = api.android.content.ComponentName.$allocate();
                    o2 = "com.android.settings";
                    o3 = "com.android.settings.Settings$ConnectedDeviceDashboardActivity";
                    ((api.android.content.ComponentName) o1).$init$3(o2, o3);
                    o0 = ((api.android.content.Intent) o0).setComponent(o1);
                    i1 = 0x10000000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    api.kotlin.jvm.internal.p.c(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.settings.WIRELESS_SETTINGS";
                    ((api.android.content.Intent) o0).$init(o1);
                    i1 = 0x4000000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    api.kotlin.jvm.internal.p.c(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** e(Landroid/content/Context;Ljava/lang/String;Lc4/d$c;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "https://play.google.com/store/apps/details?id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.c4.f) self).c(arg1, o0);
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    o1 = ((api.android.content.Intent) o0).resolveActivity(o1);
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.android.content.ComponentName) o1).getPackageName();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "com.android.tv.frameworkpackagestubs";
                    i5 = 0;
                    o5 = null;
                    i1 = api.V7.o.P(o1, o4, i5, i2, o3);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.content.Context) arg1).startActivity(o0);
                    block = 7; continue;
                case 4:
                    arg1 = ((api.c4.d$c) arg3).a();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.B6.a) arg1).invoke();
                case 6:
                    arg1 = api.c4.f.b;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "No activity found to handle either market or web intent for packageName: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.a) arg1).error(arg2);
                case 7:
                    return;
            }
        }
    }

    /** f(Landroid/app/Activity;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.l2.a.a;
        i1 = api.l2.a.b;
        ((api.android.app.Activity) arg1).overridePendingTransition(i0, i1);
        return;
    }

    /** g(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, oA6 = null;
        int i0 = 0, iA2 = 0, iA4 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = api.n2.a.a;
                        i0 = ((api.n2.a) o0).j();
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = (arg1 instanceof api.android.service.quicksettings.TileService ? 1 : 0);
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = arg1;
                        o0 = bridge.Runtime.cast(o0, api.android.service.quicksettings.TileService.class);
                        arg3 = ((api.c4.f) self).b(arg1, arg2, arg3, arg4, arg5, arg6);
                        iA4 = 0x8000000;
                        iA4 = api.A2.s.a(iA4);
                        iA5 = 0;
                        arg5 = null;
                        arg3 = api.android.app.PendingIntent.getActivity(arg1, iA5, arg3, iA4);
                        api.c4.e.a(o0, arg3);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg3 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg3 = ((api.c4.f) self).b(arg1, arg2, arg3, arg4, arg5, arg6);
                        ((api.android.content.Context) arg1).startActivity(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg4 = api.c4.f.b;
                    arg5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg5).$init();
                    oA6 = "Failed to execute the \'startActivity\' function during the processing of \'redirect to activity\', activity: ";
                    ((api.java.lang.StringBuilder) arg5).append(oA6);
                    ((api.java.lang.StringBuilder) arg5).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg5).$toString();
                    ((api.F2.a) arg4).error(arg2, arg3);
                case 9:
                    iA2 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    ((api.c4.f) self).f(arg1);
                case 11:
                    return;
            }
        }
    }

    /** h(Landroid/content/Context;Ljava/lang/Class;ZLandroid/os/Bundle;)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = 32768;
                case 2:
                    i6 = arg3;
                    block = 4; continue;
                case 3:
                    arg3 = 0x20000;
                    block = 2; continue;
                case 4:
                    i7 = 24;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg4;
                    api.c4.f.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** k(Landroid/content/Context;Ljava/lang/String;Lc4/d;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "fallback";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "market://details?id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.c4.f) self).c(arg1, o0);
                case 1:
                    try {
                        o1 = ((api.android.content.Context) arg1).getPackageManager();
                        o1 = ((api.android.content.Intent) o0).resolveActivity(o1);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.android.content.Context) arg1).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    o0 = caughtError;
                    o1 = api.c4.f.b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to start market activity for packageName: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.a) o1).error(o2, o0);
                case 5:
                    try {
                        i0 = (arg3 instanceof api.c4.d$c ? 1 : 0);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.c4.d$c.class);
                        ((api.c4.f) self).e(arg1, arg2, arg3);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i0 = (arg3 instanceof api.c4.d$b ? 1 : 0);
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.c4.d$b.class);
                        arg1 = ((api.c4.d$b) arg3).a();
                        ((api.B6.a) arg1).invoke();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i0 = (arg3 instanceof api.c4.d$a ? 1 : 0);
                        if (i0 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.c4.d$a.class);
                        o0 = ((api.c4.d$a) o0).c();
                        o1 = arg3;
                        o1 = bridge.Runtime.cast(o1, api.c4.d$a.class);
                        o1 = ((api.c4.d$a) o1).b();
                        arg3 = bridge.Runtime.cast(arg3, api.c4.d$a.class);
                        iA3 = ((api.c4.d$a) arg3).a();
                        ((api.c4.f) self).l(arg1, o0, o1, iA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = api.c4.f.b;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to execute fallback for \'redirect to market\', packageName: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.a) arg3).error(arg2, arg1);
                case 14:
                    return;
            }
        }
    }

    /** l(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void l(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "from";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.c4.f) self).n(arg1, arg2, arg3, arg4);
        return;
    }

    /** n(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void n(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA4 = null;
        int i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.net.Uri.parse(arg2);
                        o1 = api.androidx.browser.customtabs.CustomTabsIntent$Builder.$allocate();
                        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).$init();
                        o2 = api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder.$allocate();
                        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).$init();
                        i3 = api.androidx.appcompat.R$attr.colorPrimaryDark;
                        i3 = api.B2.c.a(arg1, i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).setToolbarColor(i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).build();
                        o3 = "build(...)";
                        api.kotlin.jvm.internal.p.e(o2, o3);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).setDefaultColorSchemeParams(o2);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).build();
                        o2 = "with(...)";
                        api.kotlin.jvm.internal.p.e(o1, o2);
                        o2 = ((api.androidx.browser.customtabs.CustomTabsIntent) o1).intent;
                        i3 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                        if (i3 != 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        i3 = 0x10000000;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = 0x4000000;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.android.content.Intent) o2).addFlags(i3);
                        if (arg4 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        oA4 = ((api.androidx.browser.customtabs.CustomTabsIntent) o1).intent;
                        i2 = 0x40000000;
                        ((api.android.content.Intent) oA4).addFlags(i2);
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.browser.customtabs.CustomTabsIntent) o1).launchUrl(arg1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    oA4 = api.c4.f.b;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error while launching an URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.a) oA4).error(arg2, arg1);
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    arg1 = api.X3.g.$allocate();
                    ((api.X3.g) arg1).$init(arg3);
                    iA2 = api.l2.g.b;
                    arg1 = ((api.X3.b) arg1).q(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.X3.g.class);
                    iA2 = -1;
                    arg1 = ((api.X3.b) arg1).i(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.X3.g.class);
                    ((api.X3.b) arg1).t();
                case 10:
                    return;
            }
        }
    }
}
