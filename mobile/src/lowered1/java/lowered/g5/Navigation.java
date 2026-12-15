package lowered.g5;

/** Navigation.kt (g5.k) */
public final class Navigation {
    /** Lg5/k; */
    public static Object a;
    /** LC3/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.g5.Navigation.$allocate();
        ((api.g5.Navigation) o0).$init();
        api.g5.Navigation.a = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.g5.Navigation.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.g5.Navigation.LOG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** B(Lg5/k;Landroid/content/Context;Ljava/lang/Class;[IILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 16;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    iA5 = 0;
                    arg6 = null;
                case 2:
                    o5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    i4 = arg5;
                    ((api.g5.Navigation) o0).A(o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** D(Lg5/k;Landroid/content/Context;Ljava/lang/String;Lg5/d;ILjava/lang/Object;)V */
    public static void D(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.g5.MarketRedirectFallback$c.$allocate();
                    arg5 = 1;
                    iA5 = 0;
                    arg6 = null;
                    ((api.g5.MarketRedirectFallback$c) arg4).$init(arg6, arg5, arg6);
                case 2:
                    ((api.g5.Navigation) arg1).C(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V */
    public static void F(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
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
                    ((api.g5.Navigation) arg1).E(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** c(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)Landroid/content/Intent; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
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
                    o0 = ((api.g5.Navigation) o2).b(o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** i(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.g5.Navigation$a.e;
                case 2:
                    ((api.g5.Navigation) arg1).h(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** n(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V */
    public static void n(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.g5.Navigation$c.e;
                case 2:
                    ((api.g5.Navigation) arg1).m(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** t(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V */
    public static void t(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.g5.Navigation$d.e;
                case 2:
                    ((api.g5.Navigation) arg1).s(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V */
    public static void x(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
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
                    ((api.g5.Navigation) o2).w(o3, o4, o5, o6, o7, i8);
                    return;
            }
        }
    }

    /** A(Landroid/content/Context;Ljava/lang/Class;[IILandroid/os/Bundle;)V */
    public static void A(Object self, Object context, Object activityClass, Object intermediateWaypoints, int arg4, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.Intrinsics.g(activityClass, o0);
                    o0 = "intermediateWaypoints";
                    api.kotlin.jvm.internal.Intrinsics.g(intermediateWaypoints, o0);
                    if (args != null) { block = 2; continue; }
                case 1:
                    args = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) args).$init();
                case 2:
                    o3 = args;
                    args = "intermediate way points";
                    ((api.android.os.BaseBundle) o3).putIntArray(args, intermediateWaypoints);
                    intermediateWaypoints = "destination extra";
                    ((api.android.os.BaseBundle) o3).putInt(intermediateWaypoints, arg4);
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o1 = context;
                    o2 = activityClass;
                    api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** C(Landroid/content/Context;Ljava/lang/String;Lg5/d;)V */
    public static void C(Object self, Object context, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "fallback";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "market://details?id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.g5.Navigation) self).d(context, o0);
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
                    o1 = api.g5.Navigation.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to start market activity for packageName: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                case 5:
                    try {
                        i0 = (arg3 instanceof api.g5.MarketRedirectFallback$c ? 1 : 0);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.g5.MarketRedirectFallback$c.class);
                        ((api.g5.Navigation) self).f(context, arg2, arg3);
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
                        i0 = (arg3 instanceof api.g5.MarketRedirectFallback$b ? 1 : 0);
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.g5.MarketRedirectFallback$b.class);
                        context = ((api.g5.MarketRedirectFallback$b) arg3).getAction();
                        ((api.t7.Functions$a) context).invoke();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i0 = (arg3 instanceof api.g5.MarketRedirectFallback$a ? 1 : 0);
                        if (i0 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.g5.MarketRedirectFallback$a.class);
                        o0 = ((api.g5.MarketRedirectFallback$a) o0).c();
                        o1 = arg3;
                        o1 = bridge.Runtime.cast(o1, api.g5.MarketRedirectFallback$a.class);
                        o1 = ((api.g5.MarketRedirectFallback$a) o1).b();
                        arg3 = bridge.Runtime.cast(arg3, api.g5.MarketRedirectFallback$a.class);
                        iA3 = ((api.g5.MarketRedirectFallback$a) arg3).a();
                        ((api.g5.Navigation) self).E(context, o0, o1, iA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = api.g5.Navigation.LOG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to execute fallback for \'redirect to market\', packageName: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) arg3).error(arg2, context);
                case 14:
                    return;
            }
        }
    }

    /** E(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void E(Object self, Object from, Object url, Object rootView, int noHistory) throws Throwable {
        Object o0 = null;
        o0 = "from";
        api.kotlin.jvm.internal.Intrinsics.g(from, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        ((api.g5.Navigation) self).G(from, url, rootView, noHistory);
        return;
    }

    /** G(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V */
    public static void G(Object self, Object context, Object url, Object rootView, int noHistory) throws Throwable {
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
                        i3 = api.y3.ColorExtensions.a(context, i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).setToolbarColor(i3);
                        o2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o2).build();
                        o3 = "build(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).setDefaultColorSchemeParams(o2);
                        o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) o1).build();
                        o2 = "with(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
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
                    oA4 = api.g5.Navigation.LOG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error while launching an URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(url);
                    url = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA4).error(url, context);
                    if (rootView == null) { block = 10; continue; }
                case 9:
                    context = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) context).$init(rootView);
                    iA2 = api.i3.h.d;
                    context = ((api.a5.AbstractSnackBuilder) context).r(iA2);
                    context = bridge.Runtime.cast(context, api.a5.Snack$h.class);
                    iA2 = -1;
                    context = ((api.a5.AbstractSnackBuilder) context).k(iA2);
                    context = bridge.Runtime.cast(context, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) context).y();
                case 10:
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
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

    /** d(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object d(Object self, Object context, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        uri = api.android.net.Uri.parse(uri);
        ((api.android.content.Intent) o0).$init$2(o1, uri);
        context = ((api.g5.Navigation) self).a(o0, context);
        return context;
    }

    /** e()Landroid/content/Intent; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.DeviceName.Companion;
                    i0 = ((api.k3.DeviceName$a) o0).b();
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
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.settings.WIRELESS_SETTINGS";
                    ((api.android.content.Intent) o0).$init(o1);
                    i1 = 0x4000000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** f(Landroid/content/Context;Ljava/lang/String;Lg5/d$c;)V */
    public static void f(Object self, Object context, Object arg2, Object fallback) throws Throwable {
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
                    o0 = ((api.g5.Navigation) self).d(context, o0);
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
                    i1 = api.N8.o.P(o1, o4, i5, i2, o3);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.content.Context) context).startActivity(o0);
                    block = 7; continue;
                case 4:
                    context = ((api.g5.MarketRedirectFallback$c) fallback).a();
                    if (context == null) { block = 6; continue; }
                case 5:
                    ((api.t7.Functions$a) context).invoke();
                case 6:
                    context = api.g5.Navigation.LOG;
                    fallback = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) fallback).$init();
                    o0 = "No activity found to handle either market or web intent for packageName: ";
                    ((api.java.lang.StringBuilder) fallback).append(o0);
                    ((api.java.lang.StringBuilder) fallback).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) fallback).$toString();
                    ((api.C3.AsyncLoggerDecorator) context).error(arg2);
                case 7:
                    return;
            }
        }
    }

    /** g(Landroid/content/Context;)Z */
    public static int g(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "http://";
                    o1 = api.android.net.Uri.parse(o1);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o2, o1);
                    o1 = ((api.android.content.Context) context).getPackageManager();
                    i2 = 0x10000;
                    o0 = ((api.android.content.pm.PackageManager) o1).resolveActivity(o0, i2);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.content.pm.ResolveInfo) o0).activityInfo;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.content.pm.ActivityInfo) o0).packageName;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    context = ((api.android.content.Context) context).getPackageName();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, context);
                    return iA1;
            }
        }
    }

    /** h(Landroid/content/Context;Lt7/a;Lt7/a;)V */
    public static void h(Object self, Object context, Object fallbackBehavior, Object defaultBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                    o0 = "defaultBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(defaultBehavior, o0);
                    o0 = ((api.android.content.Context) context).getPackageName();
                case 1:
                    try {
                        o1 = api.android.content.Intent.$allocate();
                        o2 = "android.settings.REQUEST_SCHEDULE_EXACT_ALARM";
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "package:";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        o3 = api.android.net.Uri.parse(o3);
                        ((api.android.content.Intent) o1).$init$2(o2, o3);
                        i2 = 0x10000000;
                        o1 = ((api.android.content.Intent) o1).addFlags(i2);
                        o2 = "addFlags(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        ((api.android.content.Context) context).startActivity(o1);
                        ((api.t7.Functions$a) defaultBehavior).invoke();
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    context = caughtError;
                    block = 5; continue;
                case 4:
                    context = caughtError;
                    block = 6; continue;
                case 5:
                    defaultBehavior = api.g5.Navigation.LOG;
                    o0 = "Failed to execute the \'startActivity\' function during the processing of \'open alarm settings\'";
                    ((api.C3.AsyncLoggerDecorator) defaultBehavior).error(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 7; continue;
                case 6:
                    defaultBehavior = api.g5.Navigation.LOG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No Activity found for ACTION_REQUEST_SCHEDULE_EXACT_ALARM for package:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) defaultBehavior).warn(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 7:
                    return;
            }
        }
    }

    /** j(Landroid/content/Context;Lt7/a;)V */
    public static void j(Object self, Object context, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.android.content.Context) context).getPackageName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "package:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = api.android.net.Uri.parse(o1);
                    o2 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
                    ((api.android.content.Intent) o0).$init$2(o2, o1);
                    i1 = 0x4000000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    o1 = "setFlags(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 1:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'open battery optimization settings\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 4:
                    return;
            }
        }
    }

    /** k(Landroidx/activity/ComponentActivity;Landroidx/activity/result/ActivityResultLauncher;Lt7/a;)V */
    public static void k(Object self, Object activity, Object backgroundResultLauncher, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
                        activity = ((api.android.content.Context) activity).getPackageName();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "package:";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(activity);
                        activity = ((api.java.lang.StringBuilder) o2).$toString();
                        activity = api.android.net.Uri.parse(activity);
                        ((api.android.content.Intent) o0).$init$2(o1, activity);
                        if (backgroundResultLauncher == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.activity.result.ActivityResultLauncher) backgroundResultLauncher).launch(o0);
                        activity = api.e7.Unit.a;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        iA1 = 0;
                        activity = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        if (activity != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.t7.Functions$a) fallbackBehavior).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 8:
                    return;
            }
        }
    }

    /** l(Landroid/app/Activity;Lt7/a;)V */
    public static void l(Object self, Object activity, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.app.role.BROWSER";
                    o1 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o1);
                    o1 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o1);
                case 1:
                    try {
                        o1 = api.android.content.Intent.$allocate();
                        o2 = "android.settings.MANAGE_DEFAULT_APPS_SETTINGS";
                        ((api.android.content.Intent) o1).$init(o2);
                        i2 = 0x10000000;
                        ((api.android.content.Intent) o1).addFlags(i2);
                        o2 = api.g5.Navigation$b.$allocate();
                        ((api.g5.Navigation$b) o2).$init(activity, o1);
                        o1 = api.k3.AndroidVersion.a;
                        i1 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                        if (i1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = "role";
                        o1 = ((api.android.app.Activity) activity).getSystemService(o1);
                        i3 = api.g5.f.a(o1);
                        i4 = 0;
                        o4 = null;
                        if (i3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.g5.g.a(o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        activity = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        i3 = api.g5.h.a(o1, o0);
                        if (i3 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i3 = api.g5.i.a(o1, o0);
                        if (i3 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o1 = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o0 = api.g5.j.a(o1, o0);
                        i1 = 69;
                        api.androidx.core.app.ActivityCompat.startActivityForResult(activity, o0, i1, o4);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        ((api.t7.Functions$a) o2).invoke();
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        ((api.t7.Functions$a) o2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'open default browser dialog\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, activity);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 17:
                    return;
            }
        }
    }

    /** m(Landroid/content/Context;Lt7/a;Lt7/a;)V */
    public static void m(Object self, Object context, Object fallbackBehavior, Object defaultBehavior) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                    o0 = "defaultBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(defaultBehavior, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.settings.USAGE_ACCESS_SETTINGS";
                        ((api.android.content.Intent) o0).$init(o1);
                        i1 = 0x10000000;
                        o0 = ((api.android.content.Intent) o0).addFlags(i1);
                        o1 = "addFlags(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        ((api.android.content.Context) context).startActivity(o0);
                        ((api.t7.Functions$a) defaultBehavior).invoke();
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    context = caughtError;
                    block = 5; continue;
                case 4:
                    context = caughtError;
                    block = 6; continue;
                case 5:
                    defaultBehavior = api.g5.Navigation.LOG;
                    o0 = "Failed to execute the \'startActivity\' function during the processing of \'open general usage access settings\'";
                    ((api.C3.AsyncLoggerDecorator) defaultBehavior).error(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 7; continue;
                case 6:
                    defaultBehavior = api.g5.Navigation.LOG;
                    o0 = "No Activity found for ACTION_USAGE_ACCESS_SETTINGS";
                    ((api.C3.AsyncLoggerDecorator) defaultBehavior).warn(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 7:
                    return;
            }
        }
    }

    /** o(Landroid/content/Context;[Le7/n;Lt7/a;)V */
    public static void o(Object self, Object context, Object extras, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "extras";
                    api.kotlin.jvm.internal.Intrinsics.g(extras, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.settings.APP_NOTIFICATION_SETTINGS";
                        ((api.android.content.Intent) o0).$init(o1);
                        o1 = "android.provider.extra.APP_PACKAGE";
                        o2 = ((api.android.content.Context) context).getPackageName();
                        o0 = ((api.android.content.Intent) o0).putExtra$2(o1, o2);
                        o1 = "putExtra(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        i1 = java.lang.reflect.Array.getLength(extras);
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 5; continue; }
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o3 = ((Object[]) extras)[i2];
                        o4 = ((api.e7.Tuples$n) o3).a();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o3 = ((api.e7.Tuples$n) o3).b();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        ((api.android.content.Intent) o0).putExtra$2(o4, o3);
                        i2 = i2 + 1;
                        block = 2; continue;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        context = caughtError;
                        block = 9; continue;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        extras = ((api.android.content.Context) context).getPackageManager();
                        extras = ((api.android.content.Intent) o0).resolveActivity(extras);
                        if (extras != null) { block = 7; continue; }
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        extras = api.g5.Navigation.LOG;
                        o0 = "No activity found for ACTION_APP_NOTIFICATION_SETTINGS. Opening ACTION_SETTINGS";
                        ((api.C3.AsyncLoggerDecorator) extras).debug(o0);
                        ((api.g5.Navigation) self).q(context, fallbackBehavior);
                        return;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA2 = 0x10000000;
                        ((api.android.content.Intent) o0).setFlags(iA2);
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    extras = api.g5.Navigation.LOG;
                    o0 = "Failed to execute the \'startActivity\' function during the processing of \'open notifications settings\'";
                    ((api.C3.AsyncLoggerDecorator) extras).error(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 11; continue;
                case 10:
                    context = api.g5.Navigation.LOG;
                    extras = "No Activity found for ACTION_APP_NOTIFICATION_SETTINGS";
                    ((api.C3.AsyncLoggerDecorator) context).warn(extras);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 11:
                    return;
            }
        }
    }

    /** p(Landroid/content/Context;Lt7/a;)V */
    public static void p(Object self, Object context, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.settings.SECURITY_SETTINGS";
                        ((api.android.content.Intent) o0).$init(o1);
                        o1 = ((api.android.content.Context) context).getPackageManager();
                        o1 = ((api.android.content.Intent) o0).resolveActivity(o1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.g5.Navigation.LOG;
                        o1 = "No activity found for ACTION_SECURITY_SETTINGS. Opening ACTION_SETTINGS";
                        ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                        ((api.g5.Navigation) self).q(context, fallbackBehavior);
                        return;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        context = caughtError;
                        block = 6; continue;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0x10000000;
                        ((api.android.content.Intent) o0).setFlags(i1);
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'open security settings\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 8; continue;
                case 7:
                    context = api.g5.Navigation.LOG;
                    o0 = "No Activity found for ACTION_SECURITY_SETTINGS";
                    ((api.C3.AsyncLoggerDecorator) context).warn(o0);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 8:
                    return;
            }
        }
    }

    /** q(Landroid/content/Context;Lt7/a;)V */
    public static void q(Object self, Object context, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.settings.SETTINGS";
                        ((api.android.content.Intent) o0).$init(o1);
                        i1 = 0x10000000;
                        ((api.android.content.Intent) o0).setFlags(i1);
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    context = caughtError;
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'open settings\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 5; continue;
                case 4:
                    context = api.g5.Navigation.LOG;
                    o0 = "No Activity found for ACTION_SETTINGS";
                    ((api.C3.AsyncLoggerDecorator) context).warn(o0);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 5:
                    return;
            }
        }
    }

    /** r(Landroid/content/Context;Ljava/lang/String;)V */
    public static void r(Object self, Object from, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "from";
                    api.kotlin.jvm.internal.Intrinsics.g(from, o0);
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = "android.intent.action.VIEW";
                        ((api.android.content.Intent) o0).$init(o1);
                        o1 = api.android.net.Uri.parse(arg2);
                        o0 = ((api.android.content.Intent) o0).setData(o1);
                        i1 = 0x10000000;
                        o0 = ((api.android.content.Intent) o0).addFlags(i1);
                        o1 = "addFlags(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        ((api.android.content.Context) from).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    from = caughtError;
                    o0 = api.g5.Navigation.LOG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute the \'startActivity\' function during the processing of \'open url\', url: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(arg2, from);
                    block = 5; continue;
                case 4:
                    from = api.g5.Navigation.LOG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Tried to open an url, but it seems like there is no application to open the url, url: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) from).warn(arg2);
                case 5:
                    return;
            }
        }
    }

    /** s(Landroid/content/Context;Lt7/a;Lt7/a;)V */
    public static void s(Object self, Object context, Object fallbackBehavior, Object defaultBehavior) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                    o0 = "defaultBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(defaultBehavior, o0);
                    o0 = ((api.android.content.Context) context).getPackageName();
                case 1:
                    try {
                        o1 = api.android.content.Intent.$allocate();
                        o2 = "android.settings.USAGE_ACCESS_SETTINGS";
                        ((api.android.content.Intent) o1).$init(o2);
                        i2 = 0x10000000;
                        o1 = ((api.android.content.Intent) o1).addFlags(i2);
                        o2 = "addFlags(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "package:";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        o2 = api.android.net.Uri.parse(o2);
                        ((api.android.content.Intent) o1).setData(o2);
                        ((api.android.content.Context) context).startActivity(o1);
                        ((api.t7.Functions$a) defaultBehavior).invoke();
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    context = caughtError;
                    block = 5; continue;
                case 4:
                    defaultBehavior = caughtError;
                    block = 6; continue;
                case 5:
                    defaultBehavior = api.g5.Navigation.LOG;
                    o0 = "Failed to execute the \'startActivity\' function during the processing of \'open AdGuard usage access settings\'";
                    ((api.C3.AsyncLoggerDecorator) defaultBehavior).error(o0, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 7; continue;
                case 6:
                    o1 = api.g5.Navigation.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No Activity found for ACTION_USAGE_ACCESS_SETTINGS for package:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).warn(o0, defaultBehavior);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    o3 = context;
                    o4 = fallbackBehavior;
                    api.g5.Navigation.n(o2, o3, o4, o5, i6, o7);
                case 7:
                    return;
            }
        }
    }

    /** u(Landroid/content/Context;Lt7/a;)V */
    public static void u(Object self, Object context, Object fallbackBehavior) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(fallbackBehavior, o0);
                case 1:
                    try {
                        o0 = ((api.g5.Navigation) self).e();
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    context = caughtError;
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'open wireless settings\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                    block = 5; continue;
                case 4:
                    context = api.g5.Navigation.LOG;
                    o0 = "No Activity found for ACTION_WIRELESS_SETTINGS";
                    ((api.C3.AsyncLoggerDecorator) context).warn(o0);
                    ((api.t7.Functions$a) fallbackBehavior).invoke();
                case 5:
                    return;
            }
        }
    }

    /** v(Landroid/app/Activity;)V */
    public static void v(Object self, Object from) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.i3.a.a;
        i1 = api.i3.a.b;
        ((api.android.app.Activity) from).overridePendingTransition(i0, i1);
        return;
    }

    /** w(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)V */
    public static void w(Object self, Object context, Object activityClass, Object bundle, Object intent, Object data, int flags) throws Throwable {
        Object o0 = null, oA6 = null;
        int i0 = 0, iA2 = 0, iA4 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.Intrinsics.g(activityClass, o0);
                    if (context != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = api.k3.AndroidVersion.a;
                        i0 = ((api.k3.AndroidVersion) o0).isAndroidUOrNewer();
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
                        bundle = ((api.g5.Navigation) self).b(context, activityClass, bundle, intent, data, flags);
                        iA4 = 0x8000000;
                        iA4 = api.x3.PendingIntentExtensions.a(iA4);
                        iA5 = 0;
                        data = null;
                        bundle = api.android.app.PendingIntent.getActivity(context, iA5, bundle, iA4);
                        api.g5.e.a(o0, bundle);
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
                        bundle = ((api.g5.Navigation) self).b(context, activityClass, bundle, intent, data, flags);
                        ((api.android.content.Context) context).startActivity(bundle);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    intent = api.g5.Navigation.LOG;
                    data = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) data).$init();
                    oA6 = "Failed to execute the \'startActivity\' function during the processing of \'redirect to activity\', activity: ";
                    ((api.java.lang.StringBuilder) data).append(oA6);
                    ((api.java.lang.StringBuilder) data).append$2(activityClass);
                    activityClass = ((api.java.lang.StringBuilder) data).$toString();
                    ((api.C3.AsyncLoggerDecorator) intent).error(activityClass, bundle);
                case 9:
                    iA2 = (context instanceof api.android.app.Activity ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    context = bridge.Runtime.cast(context, api.android.app.Activity.class);
                    ((api.g5.Navigation) self).v(context);
                case 11:
                    return;
            }
        }
    }

    /** y(Landroidx/fragment/app/Fragment;Ljava/lang/Class;I)V */
    public static void y(Object self, Object fragment, Object activityClass, int requestCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA3 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
                    o0 = "activityClass";
                    api.kotlin.jvm.internal.Intrinsics.g(activityClass, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) fragment).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o2 = o0;
                    o3 = activityClass;
                case 3:
                    try {
                        o1 = api.g5.Navigation.c(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.fragment.app.Fragment) fragment).startActivityForResult(o1, requestCode);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    fragment = caughtError;
                    oA3 = api.g5.Navigation.LOG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute the \'startActivityForResult\' function during the processing of \'redirect to activity for result\', activity: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(activityClass);
                    activityClass = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA3).error(activityClass, fragment);
                case 8:
                    iA1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    ((api.g5.Navigation) self).v(o0);
                case 10:
                    return;
            }
        }
    }

    /** z(Landroid/content/Context;)V */
    public static void z(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = "android.settings.APPLICATION_DETAILS_SETTINGS";
                    ((api.android.content.Intent) o0).setAction(o1);
                    o1 = "android.intent.category.DEFAULT";
                    ((api.android.content.Intent) o0).addCategory(o1);
                    o1 = ((api.android.content.Context) context).getPackageName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "package:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = api.android.net.Uri.parse(o1);
                    ((api.android.content.Intent) o0).setData(o1);
                    o1 = api.g5.Navigation.a;
                    ((api.g5.Navigation) o1).a(o0, context);
                case 1:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o0 = api.g5.Navigation.LOG;
                    o1 = "Failed to execute the \'startActivity\' function during the processing of \'redirect to application settings\'";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                case 4:
                    return;
            }
        }
    }
}
