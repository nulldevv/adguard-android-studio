package lowered.G2;

/** ContextExtensions.kt (G2.c) */
public final class ContextExtensions {

    /** a(Landroid/content/Context;)LW3/e; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    i1 = (o0 instanceof api.com.adguard.android.AdguardApplication ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.AdguardApplication.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.v1.PlatformRespawnConfigurator.$allocate();
                    o4 = ((api.android.content.Context) arg1).getApplicationContext();
                    arg1 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, arg1);
                    arg1 = api.v3.d.a;
                    o1 = api.m3.Threading.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    arg1 = ((api.v3.d) arg1).f(o1, o2);
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.m3.Threading.class);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = o0;
                    ((api.v1.PlatformRespawnConfigurator) o3).$init(o4, o5, o6, i7, o8);
                    return o0;
                case 5:
                    arg1 = ((api.com.adguard.android.AdguardApplication) o0).getRespawnConfigurator();
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "com.android.settings";
                    o1 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = "labelIdentifier";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o1);
                    o1 = "onError";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o2 = ((api.android.content.Context) arg1).createPackageContext(o0, i2);
                        if (o2 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        arg1 = api.G2.ContextExtensions.c(o2, arg1);
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        o2 = "string";
                        iA1 = ((api.android.content.res.Resources) arg1).getIdentifier(arg2, o2, o0);
                        arg2 = api.java.lang.Integer.valueOf(iA1);
                        i0 = ((api.java.lang.Number) arg2).intValue();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        arg2 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (arg2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(arg1);
                        iA1 = ((api.java.lang.Number) arg2).intValue();
                        o1 = ((api.android.content.res.Resources) arg1).getString(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                case 10:
                    return o1;
            }
        }
    }

    /** c(Landroid/content/Context;Landroid/content/Context;)Landroid/content/Context; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.core.app.LocaleManagerCompat.getSystemLocales(arg2);
                    arg2 = ((api.androidx.core.os.LocaleListCompat) arg2).unwrap();
                    i0 = (arg2 instanceof api.android.os.LocaleList ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.android.os.LocaleList.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.android.os.LocaleList) arg2).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.android.content.res.Configuration.$allocate();
                    o1 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                    ((api.android.content.res.Configuration) o0).$init(o1);
                    ((api.android.content.res.Configuration) o0).setLocales(arg2);
                    arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o0);
                    arg2 = "createConfigurationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                case 7:
                    return arg1;
            }
        }
    }
}
