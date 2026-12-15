package lowered.q2;

/** DefaultSettingsTextResolver.kt (q2.b) */
public final class DefaultSettingsTextResolver {
    /** Lq2/b$a; */
    public static Object g;
    /** LC3/a; */
    public static Object h;
    /** Landroid/content/Context; */
    public Object context;
    /** LF5/d; */
    public Object localeConnector;
    /** Ljava/util/HashMap; */
    public Object cache;
    /** Lq2/b$b; */
    public Object localizedSource;
    public String localizedLanguage;
    /** Lq2/b$b; */
    public Object englishSource;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.q2.DefaultSettingsTextResolver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.DefaultSettingsTextResolver$a) o0).$init(o1);
        api.q2.DefaultSettingsTextResolver.g = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.q2.SettingsTextResolver.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.q2.DefaultSettingsTextResolver.h = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LF5/d;)V */
    public static void initialize(Object self, Object context, Object localeConnector) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "localeConnector";
                    api.kotlin.jvm.internal.Intrinsics.g(localeConnector, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.q2.DefaultSettingsTextResolver) self).context = context;
                    ((api.q2.DefaultSettingsTextResolver) self).localeConnector = localeConnector;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.q2.DefaultSettingsTextResolver) self).cache = o0;
                    o0 = ((api.android.content.Context) context).getResources();
                    o1 = "getResources(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).f(o0);
                    ((api.q2.DefaultSettingsTextResolver) self).localizedSource = o0;
                    localeConnector = ((api.F5.LocaleConnector) localeConnector).a();
                    localeConnector = ((api.F5.LocaleInfo) localeConnector).c();
                    ((api.q2.DefaultSettingsTextResolver) self).localizedLanguage = localeConnector;
                    context = ((api.q2.DefaultSettingsTextResolver) self).h(context);
                    if (context == null) { block = 2; continue; }
                case 1:
                    context = ((api.q2.DefaultSettingsTextResolver) self).f(context);
                    if (context != null) { block = 3; continue; }
                case 2:
                    context = ((api.q2.DefaultSettingsTextResolver) self).localizedSource;
                case 3:
                    ((api.q2.DefaultSettingsTextResolver) self).englishSource = context;
                    return;
            }
        }
    }

    /** b(Landroid/content/res/Resources;I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = api.q2.DefaultSettingsTextResolver.g(arg1, arg2, arg3);
        return arg1;
    }

    /** c(Lq2/b;)Lq2/b$b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q2.DefaultSettingsTextResolver) arg1).englishSource;
        return arg1;
    }

    /** d(Lq2/b;)Lq2/b$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.q2.DefaultSettingsTextResolver) arg1).localizedSource;
        return arg1;
    }

    /** e(Lq2/b;Lo2/F0;Lq2/b$b;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.q2.DefaultSettingsTextResolver) arg1).j(arg2, arg3);
        return arg1;
    }

    /** g(Landroid/content/res/Resources;I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object g(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_asStringSource";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "formatArgs";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                        arg1 = ((api.android.content.res.Resources) arg1).getString(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg3 = api.q2.DefaultSettingsTextResolver.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to resolve the string resource ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) arg3).warn(oA1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Lo2/F0;)Ljava/util/List; */
    public static Object a(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.g(text, o0);
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).localeConnector;
                    o0 = ((api.F5.LocaleConnector) o0).a();
                    o0 = ((api.F5.LocaleInfo) o0).c();
                    o1 = ((api.q2.DefaultSettingsTextResolver) self).localizedLanguage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.q2.DefaultSettingsTextResolver) self).localizedLanguage = o0;
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).context;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = "getResources(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).f(o0);
                    ((api.q2.DefaultSettingsTextResolver) self).localizedSource = o0;
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).cache;
                    ((api.java.util.HashMap) o0).clear();
                case 2:
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).cache;
                    o1 = ((api.java.util.Map) o0).get(text);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.q2.DefaultSettingsTextResolver) self).k(text);
                    ((api.java.util.Map) o0).put(text, o1);
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    return o1;
            }
        }
    }

    /** f(Landroid/content/res/Resources;)Lq2/b$b; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.q2.a.$allocate();
        ((api.q2.a) o0).$init(arg1);
        return o0;
    }

    /** h(Landroid/content/Context;)Landroid/content/res/Resources; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.content.res.Configuration.$allocate();
                        o1 = ((api.android.content.Context) arg1).getResources();
                        o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                        ((api.android.content.res.Configuration) o0).$init(o1);
                        o1 = api.java.util.Locale.ENGLISH;
                        ((api.android.content.res.Configuration) o0).setLocale(o1);
                        arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o0);
                        arg1 = ((api.android.content.Context) arg1).getResources();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = api.q2.DefaultSettingsTextResolver.h;
                    o1 = "Failed to create English resources, the settings search will use the app language only";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** i(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object; */
    public static Object i(Object self, Object args, Object resolve) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(args, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    args = ((api.java.lang.Iterable) args).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) args).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) args).next();
                    i2 = (o1 instanceof api.o2.SettingText ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlin.jvm.functions.Function1) resolve).invoke(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    args = null;
                    args = new api.java.lang.Object[iA1];
                    args = ((api.java.util.Collection) o0).toArray(args);
                    return args;
            }
        }
    }

    /** j(Lo2/F0;Lq2/b$b;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.o2.SettingText$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingText$g.class);
                    i0 = ((api.o2.SettingText$g) arg1).getResId();
                    arg1 = ((api.o2.SettingText$g) arg1).getArgs();
                    o1 = api.q2.DefaultSettingsTextResolver$c.$allocate();
                    ((api.q2.DefaultSettingsTextResolver$c) o1).$init(self, arg2);
                    arg1 = ((api.q2.DefaultSettingsTextResolver) self).i(arg1, o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf(arg1, i1);
                    arg1 = ((api.q2.DefaultSettingsTextResolver$b) arg2).a(i0, arg1);
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.o2.SettingText$f ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).englishSource;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingText$f.class);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.o2.SettingText$f) arg1).e();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.o2.SettingText$f) arg1).f();
                    block = 10; continue;
                case 6:
                    arg1 = arg2;
                    block = 10; continue;
                case 7:
                    i0 = (arg1 instanceof api.o2.SettingText$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingText$a.class);
                    arg1 = ((api.o2.SettingText$a) arg1).f();
                    arg1 = ((api.q2.DefaultSettingsTextResolver) self).j(arg1, arg2);
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** k(Lo2/F0;)Ljava/util/List; */
    public static Object k(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (text instanceof api.o2.SettingText$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.q2.DefaultSettingsTextResolver) self).localizedSource;
                    text = bridge.Runtime.cast(text, api.o2.SettingText$g.class);
                    i1 = ((api.o2.SettingText$g) text).getResId();
                    o2 = ((api.o2.SettingText$g) text).getArgs();
                    o3 = api.q2.DefaultSettingsTextResolver$d.$allocate();
                    ((api.q2.DefaultSettingsTextResolver$d) o3).$init(self);
                    o2 = ((api.q2.DefaultSettingsTextResolver) self).i(o2, o3);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    o0 = ((api.q2.DefaultSettingsTextResolver$b) o0).a(i1, o2);
                    o1 = ((api.q2.DefaultSettingsTextResolver) self).englishSource;
                    i2 = ((api.o2.SettingText$g) text).getResId();
                    text = ((api.o2.SettingText$g) text).getArgs();
                    o3 = api.q2.DefaultSettingsTextResolver$e.$allocate();
                    ((api.q2.DefaultSettingsTextResolver$e) o3).$init(self);
                    text = ((api.q2.DefaultSettingsTextResolver) self).i(text, o3);
                    i3 = java.lang.reflect.Array.getLength(text);
                    text = api.java.util.Arrays.copyOf(text, i3);
                    text = ((api.q2.DefaultSettingsTextResolver$b) o1).a(i2, text);
                    text = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) text};
                    text = api.f7.q.r(text);
                    block = 14; continue;
                case 2:
                    i0 = (text instanceof api.o2.SettingText$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    text = api.f7.q.m();
                    block = 14; continue;
                case 4:
                    i0 = (text instanceof api.o2.SettingText$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    text = bridge.Runtime.cast(text, api.o2.SettingText$f.class);
                    o0 = ((api.o2.SettingText$f) text).f();
                    text = ((api.o2.SettingText$f) text).e();
                    text = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) text};
                    text = api.f7.q.r(text);
                    block = 14; continue;
                case 6:
                    i0 = (text instanceof api.o2.SettingText$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    text = api.f7.q.m();
                    block = 14; continue;
                case 8:
                    i0 = (text instanceof api.o2.SettingText$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    text = api.f7.q.m();
                    block = 14; continue;
                case 10:
                    i0 = (text instanceof api.o2.SettingText$a ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    text = bridge.Runtime.cast(text, api.o2.SettingText$a.class);
                    text = ((api.o2.SettingText$a) text).f();
                    text = ((api.q2.DefaultSettingsTextResolver) self).a(text);
                    block = 14; continue;
                case 12:
                    iA1 = (text instanceof api.o2.SettingText$e ? 1 : 0);
                    if (iA1 == 0) { block = 19; continue; }
                case 13:
                    text = api.f7.q.m();
                case 14:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    text = ((api.java.lang.Iterable) text).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) text).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) text).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.N8.o.y(o2);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 15; continue;
                case 18:
                    text = api.f7.q.c0(o0);
                    return text;
                case 19:
                    text = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) text).$init();
                    throw (Throwable) text;
            }
        }
    }
}
