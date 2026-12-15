package lowered.R1;

/** LocaleSwitchAssistant.kt (R1.b) */
public final class LocaleSwitchAssistant$b {
    /** LR1/b$c; */
    public static Object f;
    /** LF2/a; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    /** LU0/a; */
    public Object settingsManager;
    /** Ls1/a; */
    public Object configurations;
    /** LB4/f; */
    public Object localization;
    /** LT1/a; */
    public Object perAppLanguageManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.R1.LocaleSwitchAssistant$c$b$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R1.LocaleSwitchAssistant$c$b$c) o0).$init(o1);
        api.R1.LocaleSwitchAssistant$b.f = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.R1.LocaleSwitchAssistant$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.R1.LocaleSwitchAssistant$b.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LU0/a;Ls1/a;LB4/f;LT1/a;Lp2/e;)V */
    public static void initialize(Object self, Object context, Object settingsManager, Object configurations, Object localization, Object perAppLanguageManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(configurations, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "perAppLanguageManager";
        api.kotlin.jvm.internal.Intrinsics.f(perAppLanguageManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.R1.LocaleSwitchAssistant$b) self).context = context;
        ((api.R1.LocaleSwitchAssistant$b) self).settingsManager = settingsManager;
        ((api.R1.LocaleSwitchAssistant$b) self).configurations = configurations;
        ((api.R1.LocaleSwitchAssistant$b) self).localization = localization;
        ((api.R1.LocaleSwitchAssistant$b) self).perAppLanguageManager = perAppLanguageManager;
        o6 = api.R1.LocaleSwitchAssistant$a$b$a.$allocate();
        ((api.R1.LocaleSwitchAssistant$a$b$a) o6).$init(self);
        context = api.l1.SystemLocaleChangeReceiver$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(context);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.p2.Bus) o1).c(o2, i3, i4, i5, o6);
        o0 = api.R1.LocaleSwitchAssistant$b$b$b.$allocate();
        ((api.R1.LocaleSwitchAssistant$b$b$b) o0).$init(self);
        context = api.h3.StorageChanged.class;
        settingsManager = api.kotlin.jvm.internal.Reflection.b(context);
        iA3 = 1;
        iA4 = 0;
        localization = null;
        iA5 = 1;
        context = bus;
        bus = o0;
        ((api.p2.Bus) context).c(settingsManager, iA3, iA4, iA5, bus);
        return;
    }

    /** c(LR1/b;Lh3/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.R1.LocaleSwitchAssistant$b) arg1).l(arg2);
        return;
    }

    /** d(LR1/b;Ll1/f$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.R1.LocaleSwitchAssistant$b) arg1).m(arg2);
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
                    api.kotlin.jvm.internal.Intrinsics.f(base, o0);
                    o0 = "language";
                    api.kotlin.jvm.internal.Intrinsics.f(language, o0);
                    o0 = api.R1.LocaleSwitchAssistant$b.f;
                    language = ((api.R1.LocaleSwitchAssistant$c$b$c) o0).a(language);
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

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
        o0 = ((api.U0.SettingsManager) o0).a0();
        o0 = ((api.R1.LocaleSwitchAssistant$b) self).f(o0);
        return o0;
    }

    /** e(LU0/a;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U0.SettingsManager) arg1).a0();
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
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

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "system";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R1.LocaleSwitchAssistant$b) self).j();
                case 2:
                    return arg1;
            }
        }
    }

    /** g(Landroid/content/Context;)Landroid/content/Context; */
    public static Object g(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = ((api.R1.LocaleSwitchAssistant$b) self).b();
        context = ((api.R1.LocaleSwitchAssistant$b) self).a(context, o0);
        return context;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object agreedCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.R1.LocaleSwitchAssistant$b.g;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The language \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(agreedCode);
        agreedCode = "\' has been cleared through the system settings, following it";
        ((api.java.lang.StringBuilder) o1).append(agreedCode);
        agreedCode = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.AsyncLoggerDecorator) o0).info(agreedCode);
        agreedCode = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
        ((api.U0.SettingsManager) agreedCode).P0();
        agreedCode = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
        i0 = 0;
        o0 = null;
        ((api.U0.SettingsManager) agreedCode).x(o0);
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object agreedCode) throws Throwable {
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
                    o0 = api.R1.LocaleSwitchAssistant$b.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Both sides are on the system language, dropping the agreement on \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(agreedCode);
                    agreedCode = "\'";
                    ((api.java.lang.StringBuilder) o1).append(agreedCode);
                    agreedCode = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).debug(agreedCode);
                    agreedCode = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    i0 = 0;
                    o0 = null;
                    ((api.U0.SettingsManager) agreedCode).x(o0);
                    return;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R1.LocaleSwitchAssistant$b) self).localization;
                    o0 = ((api.B4.Localization) o0).b();
                    o0 = ((api.B4.LocaleInfo) o0).a();
                    o1 = ((api.R1.LocaleSwitchAssistant$b) self).localization;
                    o1 = ((api.B4.Localization) o1).b();
                    o1 = ((api.B4.LocaleInfo) o1).c();
                    o2 = ((api.R1.LocaleSwitchAssistant$b) self).configurations;
                    o2 = ((api.s1.Configurations) o2).m();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o3, o1);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o3, o0);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    return o3;
                case 5:
                    o0 = ((api.R1.LocaleSwitchAssistant$b) self).configurations;
                    o0 = ((api.s1.Configurations) o0).h();
                    return o0;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object languageCode) throws Throwable {
        Object o0 = null;
        o0 = ((api.R1.LocaleSwitchAssistant$b) self).perAppLanguageManager;
        ((api.B4.PerAppLanguageManager) o0).e(languageCode);
        ((api.R1.LocaleSwitchAssistant$b) self).q();
        return;
    }

    /** l(Lh3/b;)V */
    public static void l(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.h3.StorageChanged) event).a();
                    i0 = (event instanceof api.o1.StorageKey ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.o1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    if (event != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.R1.LocaleSwitchAssistant$d.a;
                    iA1 = ((api.java.lang.Enum) event).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.R1.LocaleSwitchAssistant$b) self).q();
                case 7:
                    return;
            }
        }
    }

    /** m(Ll1/f$b;)V */
    public static void m(Object self, Object event) throws Throwable {
        ((api.R1.LocaleSwitchAssistant$b) self).o();
        ((api.R1.LocaleSwitchAssistant$b) self).q();
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        ((api.R1.LocaleSwitchAssistant$b) self).o();
        ((api.R1.LocaleSwitchAssistant$b) self).q();
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R1.LocaleSwitchAssistant$b) self).perAppLanguageManager;
                    o0 = ((api.B4.PerAppLanguageManager) o0).b();
                    o1 = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    o1 = ((api.R1.LocaleSwitchAssistant$b) self).e(o1);
                    o2 = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    o2 = ((api.U0.SettingsManager) o2).Y();
                    o3 = api.R1.LocaleSwitchAssistant$b.g;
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
                    ((api.F2.AsyncLoggerDecorator) o3).debug(o4);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o4 = ((api.R1.LocaleSwitchAssistant$b) self).perAppLanguageManager;
                    i4 = ((api.T1.PerAppLanguageManager) o4).g();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o0 = "The per-app language does not match any supported one, leaving the language alone";
                    ((api.F2.AsyncLoggerDecorator) o3).warn(o0);
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    ((api.R1.LocaleSwitchAssistant$b) self).p(o0, o1);
                    block = 15; continue;
                case 6:
                    if (o0 != null) { block = 13; continue; }
                case 7:
                    o0 = api.R1.LocaleSwitchAssistant$b.f;
                    o0 = ((api.R1.LocaleSwitchAssistant$c$b$c) o0).b(o1, o2);
                    o1 = api.R1.LocaleSwitchAssistant$c$a$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.R1.LocaleSwitchAssistant$b) self).i(o2);
                    block = 15; continue;
                case 9:
                    i1 = (o0 instanceof api.R1.LocaleSwitchAssistant$a$a$a ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.R1.LocaleSwitchAssistant$a$a$a.class);
                    o0 = ((api.R1.LocaleSwitchAssistant$a$a$a) o0).a();
                    ((api.R1.LocaleSwitchAssistant$b) self).h(o0);
                    block = 15; continue;
                case 11:
                    i1 = (o0 instanceof api.R1.LocaleSwitchAssistant$b$a$b ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.R1.LocaleSwitchAssistant$b$a$b.class);
                    o0 = ((api.R1.LocaleSwitchAssistant$b$a$b) o0).a();
                    ((api.R1.LocaleSwitchAssistant$b) self).k(o0);
                    block = 15; continue;
                case 13:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, o0);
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
                    ((api.F2.AsyncLoggerDecorator) o3).info(o0);
                    ((api.R1.LocaleSwitchAssistant$b) self).k(o1);
                case 15:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;Ljava/lang/String;)V */
    public static void p(Object self, Object perAppCode, Object storedCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R1.LocaleSwitchAssistant$b.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Taking the language \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(perAppCode);
                    o2 = "\' the system holds";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(storedCode, perAppCode);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    storedCode = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    ((api.U0.SettingsManager) storedCode).n0(perAppCode);
                case 2:
                    storedCode = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    ((api.U0.SettingsManager) storedCode).x(perAppCode);
                    return;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.AndroidVersion.a;
                    i0 = ((api.n2.AndroidVersion) o0).isAndroidTOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.R1.LocaleSwitchAssistant$b) self).settingsManager;
                    o0 = ((api.U0.SettingsManager) o0).a0();
                    o0 = ((api.R1.LocaleSwitchAssistant$b) self).f(o0);
                    o1 = api.R1.LocaleSwitchAssistant$b.f;
                    o0 = ((api.R1.LocaleSwitchAssistant$c$b$c) o1).a(o0);
                    api.java.util.Locale.setDefault(o0);
                    o1 = ((api.R1.LocaleSwitchAssistant$b) self).context;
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
