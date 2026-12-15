package lowered.B2;

/** StyleExtensions.kt (B2.l) */
public final class StyleExtensions {
    /** Ljava/util/HashMap; */
    public static Object contexts;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.B2.StyleExtensions.contexts = o0;
        return;
    }

    /** a(Landroid/content/Context;I)Landroid/content/Context; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg2, o0, i2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.util.TypedValue) o0).data;
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) o0).$init(arg1, arg2);
                    return o0;
                case 2:
                    o1 = api.B2.ApplicationExtensions.getApplicationContextOrNull(arg1);
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.android.content.Context) o1).getTheme();
                    arg2 = ((api.android.content.res.Resources$Theme) o3).resolveAttribute(arg2, o0, i2);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    iA0 = ((api.android.util.TypedValue) o0).data;
                    oA1 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) oA1).$init(o1, iA0);
                    return oA1;
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;I)Landroid/content/Context; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B2.StyleExtensions.contexts;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o1 = ((api.java.util.HashMap) o0).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.android.content.Context.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        o1 = api.android.content.res.Configuration.$allocate();
                        o2 = ((api.android.content.Context) arg1).getResources();
                        o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                        ((api.android.content.res.Configuration) o1).$init(o2);
                        arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o1);
                        ((api.android.content.Context) arg1).setTheme(arg2);
                        o1 = api.java.lang.Integer.valueOf(arg2);
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                        ((api.java.util.Map) o0).put(o1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    o0 = api.B2.Commons.a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while creating and configuring a new style context with ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = " style ID";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).error(oA1, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;I)Landroid/content/Context; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.B2.StyleExtensions.contexts;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg2, o0, i2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    arg2 = ((api.android.util.TypedValue) o0).data;
                    oA1 = api.B2.StyleExtensions.b(arg1, arg2);
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = oA1;
                case 6:
                    return arg1;
                case 7:
                    o1 = api.B2.ApplicationExtensions.getApplicationContextOrNull(arg1);
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    o3 = ((api.android.content.Context) o1).getTheme();
                    arg2 = ((api.android.content.res.Resources$Theme) o3).resolveAttribute(arg2, o0, i2);
                    if (arg2 == 0) { block = 13; continue; }
                case 9:
                    iA0 = ((api.android.util.TypedValue) o0).data;
                    arg1 = api.B2.StyleExtensions.b(o1, iA0);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = arg1;
                case 12:
                    return o1;
                case 13:
                    return arg1;
            }
        }
    }
}
