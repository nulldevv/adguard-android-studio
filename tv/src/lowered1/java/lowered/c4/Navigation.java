package lowered.c4;

/** Navigation.kt (c4.f) */
public final class Navigation {
    /** Lc4/f; */
    public static Object a;
    /** LF2/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.c4.Navigation.$allocate();
        ((api.c4.Navigation) o0).$init();
        api.c4.Navigation.a = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.c4.Navigation.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.c4.Navigation.LOG = o0;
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
                    ((api.c4.Navigation) o2).g(o3, o4, o5, o6, o7, i8);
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
                    ((api.c4.Navigation) arg1).h(arg2, arg3, arg4, arg5);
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
                    ((api.c4.Navigation) arg1).l(arg2, arg3, arg4, arg5);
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
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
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
    public static Object b(Object self, Object context, Object activityClass, Object bundle, Object intent, Object data, int flags) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    context = null;
                    return context;
                case 2:
                    i0 = 0x10000000;
                    i1 = flags & i0;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i1 = 32768;
                    i1 = i1 & flags;
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    flags = flags | i0;
                    block = 7; continue;
                case 6:
                    i1 = (context instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init(context, activityClass);
                    context = ((api.android.content.Intent) o0).setFlags(flags);
                    if (bundle == null) { block = 9; continue; }
                case 8:
                    ((api.android.content.Intent) context).putExtras(bundle);
                case 9:
                    if (intent == null) { block = 11; continue; }
                case 10:
                    ((api.android.content.Intent) context).putExtras$2(intent);
                case 11:
                    if (data == null) { block = 13; continue; }
                case 12:
                    ((api.android.content.Intent) context).setData(data);
                case 13:
                    return context;
            }
        }
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object c(Object self, Object context, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        uri = api.android.net.Uri.parse(uri);
        ((api.android.content.Intent) o0).$init$2(o1, uri);
        context = ((api.c4.Navigation) self).a(o0, context);
        return context;
    }

    /** d()Landroid/content/Intent; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.DeviceName.Companion;
                    i0 = ((api.n2.DeviceName$a) o0).b();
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
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.settings.WIRELESS_SETTINGS";
                    ((api.android.content.Intent) o0).$init(o1);
                    i1 = 0x4000000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** e(Landroid/content/Context;Ljava/lang/String;Lc4/d$c;)V */
    public static void e(Object self, Object context, Object arg2, Object fallback) throws Throwable {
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
                    o0 = ((api.c4.Navigation) self).c(context, o0);
                    o1 = ((api.android.content.Context) context).getPackageManager();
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
                    ((api.android.content.Context) context).startActivity(o0);
                    block = 7; continue;
                case 4:
                    context = ((api.c4.MarketRedirectFallback$c) fallback).a();
                    if (context == null) { block = 6; continue; }
                case 5:
                    ((api.B6.Functions$a) context).invoke();
                case 6:
                    context = api.c4.Navigation.LOG;
                    fallback = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) fallback).$init();
                    o0 = "No activity found to handle either market or web intent for packageName: ";
                    ((api.java.lang.StringBuilder) fallback).append(o0);
                    ((api.java.lang.StringBuilder) fallback).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) fallback).$toString();
                    ((api.F2.AsyncLoggerDecorator) context).error(arg2);
                case 7:
                    return;
            }
        }
    }

    /** f(Landroid/app/Activity;)V */
    public static void f(Object self, Object from) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.l2.a.a;
        i1 = api.l2.a.b;
        ((api.android.app.Activity) from).overridePendingTransition(i0, i1);
        return;
    }

    /** g(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)V */
    public static void g(Object self, Object context, Object activityClass, Object bundle, Object intent, Object data, int flags) throws Throwable {
        Object o0 = null, oA6 = null;
        int i0 = 0, iA2 = 0, iA4 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.Intrinsics.f(activityClass, o0);
                    if (context != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = api.n2.AndroidVersion.a;
                        i0 = ((api.n2.AndroidVersion) o0).isAndroidUOrNewer();
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = (context instanceof api.android.service.quicksettings.TileService ? 1 : 0);
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = context;
                        o0 = bridge.Runtime.cast(o0, api.android.service.quicksettings.TileService.class);
                        bundle = ((api.c4.Navigation) self).b(context, activityClass, bundle, intent, data, flags);
                        iA4 = 0x8000000;
                        iA4 = api.A2.PendingIntentExtensions.a(iA4);
                        iA5 = 0;
                        data = null;
                        bundle = api.android.app.PendingIntent.getActivity(context, iA5, bundle, iA4);
                        api.c4.e.a(o0, bundle);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        bundle = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bundle = ((api.c4.Navigation) self).b(context, activityClass, bundle, intent, data, flags);
                        ((api.android.content.Context) context).startActivity(bundle);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    intent = api.c4.Navigation.LOG;
                    data = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) data).$init();
                    oA6 = "Failed to execute the \'startActivity\' function during the processing of \'redirect to activity\', activity: ";
                    ((api.java.lang.StringBuilder) data).append(oA6);
                    ((api.java.lang.StringBuilder) data).append$2(activityClass);
                    activityClass = ((api.java.lang.StringBuilder) data).$toString();
                    ((api.F2.AsyncLoggerDecorator) intent).error(activityClass, bundle);
                case 9:
                    iA2 = (context instanceof api.android.app.Activity ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    context = bridge.Runtime.cast(context, api.android.app.Activity.class);
                    ((api.c4.Navigation) self).f(context);
                case 11:
                    return;
            }
        }
    }

    /** h(Landroid/content/Context;Ljava/lang/Class;ZLandroid/os/Bundle;)V */
    public static void h(Object self, Object context, Object activityClass, int clearTask, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.Intrinsics.f(activityClass, o0);
                    if (clearTask == 0) { block = 3; continue; }
                case 1:
                    clearTask = 32768;
                case 2:
                    i6 = clearTask;
                    block = 4; continue;
                case 3:
                    clearTask = 0x20000;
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
                    o1 = context;
                    o2 = activityClass;
                    o3 = bundle;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** k(Landroid/content/Context;Ljava/lang/String;Lc4/d;)V */
    public static void k(Object self, Object context, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "fallback";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "market://details?id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.c4.Navigation) self).c(context, o0);
                case 1:
                    try {
                        o1 = ((api.android.content.Context) context).getPackageManager();
                        o1 = ((api.android.content.Intent) o0).resolveActivity(o1);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    o0 = caughtError;
                    o1 = api.c4.Navigation.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to start market activity for packageName: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.AsyncLoggerDecorator) o1).error(o2, o0);
                case 5:
                    try {
                        i0 = (arg3 instanceof api.c4.MarketRedirectFallback$c ? 1 : 0);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.c4.MarketRedirectFallback$c.class);
                        ((api.c4.Navigation) self).e(context, arg2, arg3);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        context = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i0 = (arg3 instanceof api.c4.MarketRedirectFallback$b ? 1 : 0);
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.c4.MarketRedirectFallback$b.class);
                        context = ((api.c4.MarketRedirectFallback$b) arg3).a();
                        ((api.B6.Functions$a) context).invoke();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i0 = (arg3 instanceof api.c4.MarketRedirectFallback$a ? 1 : 0);
                        if (i0 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.c4.MarketRedirectFallback$a.class);
                        o0 = ((api.c4.MarketRedirectFallback$a) o0).getUrl();
                        o1 = arg3;
                        o1 = bridge.Runtime.cast(o1, api.c4.MarketRedirectFallback$a.class);
                        o1 = ((api.c4.MarketRedirectFallback$a) o1).getRootView();
                        arg3 = bridge.Runtime.cast(arg3, api.c4.MarketRedirectFallback$a.class);
                        iA3 = ((api.c4.MarketRedirectFallback$a) arg3).getNoHistory();
                        ((api.c4.Navigation) self).l(context, o0, o1, iA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = api.c4.Navigation.LOG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to execute fallback for \'redirect to market\', packageName: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.AsyncLoggerDecorator) arg3).error(arg2, context);
                case 14:
                    return;
            }
        }
    }

    /** l(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void l(Object self, Object from, Object url, Object rootView, int noHistory) throws Throwable {
        Object o0 = null;
        o0 = "from";
        api.kotlin.jvm.internal.Intrinsics.f(from, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        ((api.c4.Navigation) self).n(from, url, rootView, noHistory);
        return;
    }

    /** n(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void n(Object self, Object context, Object url, Object rootView, int noHistory) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA4 = null;
        int i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.net.Uri.parse(url);
                        o1 = api.androidx.browser.customtabs.CustomTabsIntent$Builder.$allocate();
                        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).$init();
                        o2 = api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder.$allocate();
                        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).$init();
                        i3 = api.androidx.appcompat.R$attr.colorPrimaryDark;
                        i3 = api.B2.ColorExtensions.a(context, i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).setToolbarColor(i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).build();
                        o3 = "build(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).setDefaultColorSchemeParams(o2);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).build();
                        o2 = "with(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o2 = ((api.androidx.browser.customtabs.CustomTabsIntent) o1).intent;
                        i3 = (context instanceof api.android.app.Activity ? 1 : 0);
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
                        if (noHistory == 0) { block = 6; continue; }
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
                        context = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.browser.customtabs.CustomTabsIntent) o1).launchUrl(context, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    oA4 = api.c4.Navigation.LOG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error while launching an URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(url);
                    url = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.AsyncLoggerDecorator) oA4).error(url, context);
                    if (rootView == null) { block = 10; continue; }
                case 9:
                    context = api.X3.Snack.$allocate();
                    ((api.X3.Snack) context).$init(rootView);
                    iA2 = api.l2.g.b;
                    context = ((api.X3.AbstractSnackBuilder) context).q(iA2);
                    context = bridge.Runtime.cast(context, api.X3.Snack.class);
                    iA2 = -1;
                    context = ((api.X3.AbstractSnackBuilder) context).i(iA2);
                    context = bridge.Runtime.cast(context, api.X3.Snack.class);
                    ((api.X3.AbstractSnackBuilder) context).t();
                case 10:
                    return;
            }
        }
    }
}
