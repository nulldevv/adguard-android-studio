package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** ContextExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.e) */
public final class ContextExtensions {
    /** Ljava/util/List; */
    public static Object KNOWN_TV_BRANDS;
    /** Ljava/util/List; */
    public static Object TV_PACKAGES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o6 = "minix";
        o7 = "himedia";
        o0 = "ugoos";
        o1 = "x96";
        o2 = "beelink";
        o3 = "mecool";
        o4 = "h96";
        o5 = "tanix";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.f7.q.p(o0);
        api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.KNOWN_TV_BRANDS = o0;
        o0 = "com.google.android.tv";
        o1 = "com.android.tv.settings";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.TV_PACKAGES = o0;
        return;
    }

    /** a(Landroid/content/Context;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) arg1).screenHeightDp;
                    i0 = i0 * 2;
                    iA0 = ((api.android.content.res.Configuration) arg1).screenWidthDp;
                    if (i0 >= iA0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** b(Landroid/content/Context;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                case 1:
                    try {
                        o1 = "input_method";
                        arg1 = ((api.android.content.Context) arg1).getSystemService(o1);
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = (arg1 instanceof api.android.view.inputmethod.InputMethodManager ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.android.view.inputmethod.InputMethodManager.class);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        iA0 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg2 = ((api.android.view.View) arg2).getWindowToken();
                        i1 = 0;
                        o1 = null;
                        ((api.android.view.inputmethod.InputMethodManager) arg1).hideSoftInputFromWindow(arg2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = "The error occurred while hide a soft keyboard";
                    ((api.C3.Logger) o0).error(arg2, arg1);
                case 10:
                    return;
            }
        }
    }

    /** c(Landroid/content/Context;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    o0 = ((api.android.content.Context) arg1).getPackageManager();
                    o1 = api.android.os.Build.MANUFACTURER;
                    o2 = "";
                    o3 = "toLowerCase(...)";
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o4 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o4);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    o4 = api.android.os.Build.MODEL;
                    if (o4 == null) { block = 10; continue; }
                case 7:
                    o5 = api.java.util.Locale.ROOT;
                    o4 = ((api.java.lang.String) o4).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = o4;
                case 10:
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.KNOWN_TV_BRANDS;
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i4 == 0) { block = 13; continue; }
                case 11:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    i1 = i7;
                    block = 18; continue;
                case 13:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 15:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i8 = 2;
                    i9 = api.N8.o.P(o1, o4, i7, i8, o5);
                    if (i9 != 0) { block = 17; continue; }
                case 16:
                    i4 = api.N8.o.P(o2, o4, i7, i8, o5);
                    if (i4 == 0) { block = 14; continue; }
                case 17:
                    i1 = i6;
                case 18:
                    o2 = "android.software.leanback";
                    i2 = ((api.android.content.pm.PackageManager) o0).hasSystemFeature(o2);
                    o3 = "android.hardware.input.dpad";
                    i3 = ((api.android.content.pm.PackageManager) o0).hasSystemFeature(o3);
                    o4 = "android.hardware.touchscreen";
                    i4 = ((api.android.content.pm.PackageManager) o0).hasSystemFeature(o4);
                    o8 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.TV_PACKAGES;
                    i9 = (o8 instanceof api.java.util.Collection ? 1 : 0);
                    if (i9 == 0) { block = 21; continue; }
                case 19:
                    i9 = ((api.java.util.Collection) o8).isEmpty();
                    if (i9 == 0) { block = 21; continue; }
                case 20:
                    i0 = i7;
                    block = 29; continue;
                case 21:
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 22:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 20; continue; }
                case 23:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                case 24:
                    try {
                        o10 = api.e7.Result$o.e;
                        o9 = ((api.android.content.pm.PackageManager) o0).getPackageInfo(o9, i7);
                        o9 = api.e7.Result$o.a(o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    o9 = caughtError;
                    o10 = api.e7.Result$o.e;
                    o9 = api.e7.Result$p.a(o9);
                    o9 = api.e7.Result$o.a(o9);
                case 27:
                    i9 = api.e7.Result$o.d(o9);
                    if (i9 == 0) { block = 22; continue; }
                case 28:
                    i0 = i6;
                case 29:
                    o8 = "uimode";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o8);
                    i8 = (arg1 instanceof api.android.app.UiModeManager ? 1 : 0);
                    if (i8 == 0) { block = 31; continue; }
                case 30:
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.android.app.UiModeManager.class);
                case 31:
                    if (o5 == null) { block = 34; continue; }
                case 32:
                    iA0 = ((api.android.app.UiModeManager) o5).getCurrentModeType();
                    i5 = 4;
                    if (iA0 != i5) { block = 34; continue; }
                case 33:
                    iA0 = i6;
                    block = 35; continue;
                case 34:
                    iA0 = i7;
                case 35:
                    if (i1 != 0) { block = 43; continue; }
                case 36:
                    if (i2 != 0) { block = 43; continue; }
                case 37:
                    if (i3 == 0) { block = 39; continue; }
                case 38:
                    if (i4 == 0) { block = 43; continue; }
                case 39:
                    if (i0 != 0) { block = 43; continue; }
                case 40:
                    if (iA0 == 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i6 = i7;
                case 43:
                    return i6;
            }
        }
    }

    /** d(Landroid/content/Context;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                case 1:
                    try {
                        o1 = "input_method";
                        arg1 = ((api.android.content.Context) arg1).getSystemService(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.view.inputmethod.InputMethodManager.class);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        ((api.android.view.inputmethod.InputMethodManager) arg1).showSoftInput(arg2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = "The error occurred while show a soft keyboard";
                    ((api.C3.Logger) o0).error(arg2, arg1);
                case 5:
                    return;
            }
        }
    }

    /** e(Landroid/content/Context;Landroid/content/Context;I)Landroid/content/Context; */
    public static Object e(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "originalContext";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = api.y3.ResourceExtensions.a(arg2, arg3);
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                    arg3 = ((api.java.lang.Number) arg2).intValue();
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg2 = null;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    arg1 = api.com.google.android.material.color.DynamicColors.wrapContextIfAvailable(arg1, iA1);
                    arg2 = "wrapContextIfAvailable(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                case 7:
                    return arg1;
            }
        }
    }
}
