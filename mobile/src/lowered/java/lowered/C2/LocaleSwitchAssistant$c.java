package lowered.C2;

/** LocaleSwitchAssistant.kt (C2.c) */
public final class LocaleSwitchAssistant$c {
    /** LC2/c$c; */
    public static Object f;
    /** LC3/a; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    /** La1/a; */
    public Object settingsManager;
    /** LD1/a; */
    public Object configurations;
    /** LF5/f; */
    public Object localization;
    /** LE2/b; */
    public Object perAppLanguageManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.C2.LocaleSwitchAssistant$c$c$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C2.LocaleSwitchAssistant$c$c$c) o0).$init(o1);
        api.C2.LocaleSwitchAssistant$c.f = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.C2.LocaleSwitchAssistant$c.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.C2.LocaleSwitchAssistant$c.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;La1/a;LD1/a;LF5/f;LE2/b;Lm3/e;)V */
    public static void initialize(Object self, Object context, Object settingsManager, Object configurations, Object localization, Object perAppLanguageManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "perAppLanguageManager";
        api.kotlin.jvm.internal.Intrinsics.g(perAppLanguageManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C2.LocaleSwitchAssistant$c) self).context = context;
        ((api.C2.LocaleSwitchAssistant$c) self).settingsManager = settingsManager;
        ((api.C2.LocaleSwitchAssistant$c) self).configurations = configurations;
        ((api.C2.LocaleSwitchAssistant$c) self).localization = localization;
        ((api.C2.LocaleSwitchAssistant$c) self).perAppLanguageManager = perAppLanguageManager;
        o6 = api.C2.LocaleSwitchAssistant$a$c$a.$allocate();
        ((api.C2.LocaleSwitchAssistant$a$c$a) o6).$init(self);
        context = api.u1.SystemLocaleChangeReceiver$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(context);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        o0 = api.C2.LocaleSwitchAssistant$b$c$b.$allocate();
        ((api.C2.LocaleSwitchAssistant$b$c$b) o0).$init(self);
        context = api.e4.StorageChanged.class;
        settingsManager = api.kotlin.jvm.internal.Reflection.b(context);
        iA3 = 1;
        iA4 = 0;
        localization = null;
        iA5 = 1;
        context = bus;
        bus = o0;
        ((api.m3.Bus$e) context).b(settingsManager, iA3, iA4, iA5, bus);
        return;
    }

    /** d(LC2/c;Le4/b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.C2.LocaleSwitchAssistant$c) arg1).n(arg2);
        return;
    }

    /** e(LC2/c;Lu1/f$b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.C2.LocaleSwitchAssistant$c) arg1).o(arg2);
        return;
    }

    /** a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context; */
    public static Object a(Object self, Object base, Object language) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "base";
                    api.kotlin.jvm.internal.Intrinsics.g(base, o0);
                    o0 = "language";
                    api.kotlin.jvm.internal.Intrinsics.g(language, o0);
                    o0 = api.C2.LocaleSwitchAssistant$c.f;
                    language = ((api.C2.LocaleSwitchAssistant$c$c$c) o0).a(language);
                    o0 = ((api.android.content.Context) base).getResources();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.content.res.Configuration) o0).setLocale(language);
                    ((api.android.content.res.Configuration) o0).setLayoutDirection(language);
                    language = ((api.android.content.Context) base).createConfigurationContext(o0);
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    language = null;
                case 4:
                    if (language != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    base = language;
                case 7:
                    return base;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).perAppLanguageManager;
                    o0 = ((api.F5.PerAppLanguageManager) o0).b();
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).g(o1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.C2.LocaleSwitchAssistant$c.g;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Writing settingsCode=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o4 = " to per-app (was ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).debug(o0);
                    ((api.C2.LocaleSwitchAssistant$c) self).m(o1);
                case 2:
                    return;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
        o0 = ((api.a1.SettingsManager) o0).getLanguageCode();
        o0 = ((api.C2.LocaleSwitchAssistant$c) self).h(o0);
        return o0;
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object languageCode) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (languageCode != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    ((api.a1.SettingsManager) o0).k6();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    ((api.a1.SettingsManager) o0).setLanguageCode(languageCode);
                case 3:
                    ((api.C2.LocaleSwitchAssistant$c) self).m(languageCode);
                    return;
            }
        }
    }

    /** g(La1/a;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.a1.SettingsManager) arg1).getLanguageCode();
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.C2.LocaleSwitchAssistant$c) self).l();
                case 2:
                    return arg1;
            }
        }
    }

    /** i(Landroid/content/Context;)Landroid/content/Context; */
    public static Object i(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.C2.LocaleSwitchAssistant$c) self).c();
        context = ((api.C2.LocaleSwitchAssistant$c) self).a(context, o0);
        return context;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object agreedCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.C2.LocaleSwitchAssistant$c.g;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The language \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(agreedCode);
        agreedCode = "\' has been cleared through the system settings, following it";
        ((api.java.lang.StringBuilder) o1).append(agreedCode);
        agreedCode = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).info(agreedCode);
        agreedCode = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
        ((api.a1.SettingsManager) agreedCode).k6();
        agreedCode = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
        i0 = 0;
        o0 = null;
        ((api.a1.SettingsManager) agreedCode).setLanguageAgreedWithSystem(o0);
        return;
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object agreedCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (agreedCode != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.C2.LocaleSwitchAssistant$c.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Both sides are on the system language, dropping the agreement on \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(agreedCode);
                    agreedCode = "\'";
                    ((api.java.lang.StringBuilder) o1).append(agreedCode);
                    agreedCode = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(agreedCode);
                    agreedCode = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    i0 = 0;
                    o0 = null;
                    ((api.a1.SettingsManager) agreedCode).setLanguageAgreedWithSystem(o0);
                    return;
            }
        }
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).localization;
                    o0 = ((api.F5.Localization) o0).b();
                    o0 = ((api.F5.LocaleInfo) o0).a();
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).localization;
                    o1 = ((api.F5.Localization) o1).b();
                    o1 = ((api.F5.LocaleInfo) o1).c();
                    o2 = ((api.C2.LocaleSwitchAssistant$c) self).configurations;
                    o2 = ((api.D1.Configurations) o2).q();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o0);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    return o3;
                case 5:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).configurations;
                    o0 = ((api.D1.Configurations) o0).h();
                    return o0;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object languageCode) throws Throwable {
        Object o0 = null;
        o0 = ((api.C2.LocaleSwitchAssistant$c) self).perAppLanguageManager;
        ((api.F5.PerAppLanguageManager) o0).e(languageCode);
        ((api.C2.LocaleSwitchAssistant$c) self).s();
        return;
    }

    /** n(Le4/b;)V */
    public static void n(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    i0 = (event instanceof api.z1.StorageKey ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.z1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    if (event != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.C2.LocaleSwitchAssistant$d.a;
                    iA1 = ((api.java.lang.Enum) event).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.C2.LocaleSwitchAssistant$c) self).s();
                case 7:
                    return;
            }
        }
    }

    /** o(Lu1/f$b;)V */
    public static void o(Object self, Object event) throws Throwable {
        ((api.C2.LocaleSwitchAssistant$c) self).q();
        ((api.C2.LocaleSwitchAssistant$c) self).s();
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        ((api.C2.LocaleSwitchAssistant$c) self).q();
        ((api.C2.LocaleSwitchAssistant$c) self).s();
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).perAppLanguageManager;
                    o0 = ((api.F5.PerAppLanguageManager) o0).b();
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).g(o1);
                    o2 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    o2 = ((api.a1.SettingsManager) o2).getLanguageAgreedWithSystem();
                    o3 = api.C2.LocaleSwitchAssistant$c.g;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Sync locale with per-app: perAppCode=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = ", stored=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o5 = ", agreed=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o4 = ((api.C2.LocaleSwitchAssistant$c) self).perAppLanguageManager;
                    i4 = ((api.E2.PerAppLanguageManager) o4).g();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o0 = "The per-app language does not match any supported one, leaving the language alone";
                    ((api.C3.AsyncLoggerDecorator) o3).warn(o0);
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    ((api.C2.LocaleSwitchAssistant$c) self).r(o0, o1);
                    block = 15; continue;
                case 6:
                    if (o0 != null) { block = 13; continue; }
                case 7:
                    o0 = api.C2.LocaleSwitchAssistant$c.f;
                    o0 = ((api.C2.LocaleSwitchAssistant$c$c$c) o0).b(o1, o2);
                    o1 = api.C2.LocaleSwitchAssistant$c$b$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.C2.LocaleSwitchAssistant$c) self).k(o2);
                    block = 15; continue;
                case 9:
                    i1 = (o0 instanceof api.C2.LocaleSwitchAssistant$a$b$a ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.C2.LocaleSwitchAssistant$a$b$a.class);
                    o0 = ((api.C2.LocaleSwitchAssistant$a$b$a) o0).a();
                    ((api.C2.LocaleSwitchAssistant$c) self).j(o0);
                    block = 15; continue;
                case 11:
                    i1 = (o0 instanceof api.C2.LocaleSwitchAssistant$b$b$b ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.C2.LocaleSwitchAssistant$b$b$b.class);
                    o0 = ((api.C2.LocaleSwitchAssistant$b$b$b) o0).a();
                    ((api.C2.LocaleSwitchAssistant$c) self).m(o0);
                    block = 15; continue;
                case 13:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Handing the language \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = "\' over to the per-app language API";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).info(o0);
                    ((api.C2.LocaleSwitchAssistant$c) self).m(o1);
                case 15:
                    return;
            }
        }
    }

    /** r(Ljava/lang/String;Ljava/lang/String;)V */
    public static void r(Object self, Object perAppCode, Object storedCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C2.LocaleSwitchAssistant$c.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Taking the language \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(perAppCode);
                    o2 = "\' the system holds";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(storedCode, perAppCode);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    storedCode = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    ((api.a1.SettingsManager) storedCode).setLanguageCode(perAppCode);
                case 2:
                    storedCode = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    ((api.a1.SettingsManager) storedCode).setLanguageAgreedWithSystem(perAppCode);
                    return;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidTOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).settingsManager;
                    o0 = ((api.a1.SettingsManager) o0).getLanguageCode();
                    o0 = ((api.C2.LocaleSwitchAssistant$c) self).h(o0);
                    o1 = api.C2.LocaleSwitchAssistant$c.f;
                    o0 = ((api.C2.LocaleSwitchAssistant$c$c$c) o1).a(o0);
                    api.java.util.Locale.setDefault(o0);
                    o1 = ((api.C2.LocaleSwitchAssistant$c) self).context;
                    o1 = ((api.android.content.Context) o1).getApplicationContext();
                    o2 = ((api.android.content.Context) o1).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                    ((api.android.content.res.Configuration) o2).setLocale(o0);
                    o0 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    ((api.android.content.res.Resources) o0).updateConfiguration(o2, o1);
                    return;
            }
        }
    }
}
