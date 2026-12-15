package lowered.F5;

/** DefaultLocaleConnector.android.kt (F5.b) */
public final class DefaultLocaleConnector {
    /** Landroid/content/Context; */
    public Object context;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.F5.BaseLocaleConnector) self).$init();
        ((api.F5.DefaultLocaleConnector) self).context = context;
        return;
    }

    /** a()LF5/e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F5.DefaultLocaleConnector) self).context;
                    o0 = api.androidx.core.app.LocaleManagerCompat.getApplicationLocales(o0);
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.core.os.LocaleListCompat) o0).get(i1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.F5.DefaultLocaleConnector) self).e(o0);
                    return o0;
                case 6:
                    o0 = api.java.util.Locale.getDefault();
                    o1 = "getDefault(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.F5.DefaultLocaleConnector) self).e(o0);
                    return o0;
            }
        }
    }

    /** b()LF5/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F5.DefaultLocaleConnector) self).context;
                    o0 = api.androidx.core.app.LocaleManagerCompat.getSystemLocales(o0);
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.core.os.LocaleListCompat) o0).get(i1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = api.android.content.res.Resources.getSystem();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    o2 = ((api.android.content.res.Configuration) o0).getLocales();
                    o1 = ((api.android.os.LocaleList) o2).get(i1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = ((api.android.content.res.Configuration) o0).locale;
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.F5.DefaultLocaleConnector) self).e(o0);
                    return o0;
            }
        }
    }

    /** e(Ljava/util/Locale;)LF5/e; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.java.util.Locale) arg1).getLanguage();
                    o0 = api.x3.StringExtensions.d(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o2);
                    o2 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.java.util.Locale) arg1).getScript();
                    o2 = api.x3.StringExtensions.d(o2);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.x3.StringExtensions.getCapitalizedWord(o2);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o3 = ((api.java.util.Locale) arg1).getCountry();
                    o3 = api.x3.StringExtensions.d(o3);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o1 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o3).toUpperCase(o1);
                    o3 = "toUpperCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                case 8:
                    o0 = ((api.F5.BaseLocaleConnector) self).d(o0, o2, o1);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = api.F5.LocaleInfo.$allocate();
                    o3 = api.F5.Locale.$allocate();
                    ((api.F5.Locale) o3).$init(arg1);
                    ((api.F5.LocaleInfo) o2).$init(o1, o0, o3);
                    return o2;
            }
        }
    }
}
