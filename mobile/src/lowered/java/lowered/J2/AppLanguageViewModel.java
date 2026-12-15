package lowered.J2;

/** AppLanguageViewModel.kt (J2.a) */
public final class AppLanguageViewModel {
    /** LF5/f; */
    public Object localization;
    /** La1/a; */
    public Object settingsManager;
    /** LD1/a; */
    public Object configurations;

    /** <init>(LF5/f;La1/a;LD1/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object localization, Object settingsManager, Object configurations, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "app-language";
        ((api.M5.UiStateViewModel) self).$init(eventsManager, o0, threading);
        ((api.J2.AppLanguageViewModel) self).localization = localization;
        ((api.J2.AppLanguageViewModel) self).settingsManager = settingsManager;
        ((api.J2.AppLanguageViewModel) self).configurations = configurations;
        return;
    }

    /** m(LJ2/a;)La1/a; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.J2.AppLanguageViewModel) arg1).settingsManager;
        return arg1;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J2.AppLanguageViewModel) self).k();
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J2.AppLanguageViewModel$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.J2.AppLanguageViewModel$a.class);
        ((api.J2.AppLanguageViewModel) self).l(arg1, arg2);
        return;
    }

    /** k()LJ2/a$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        o0 = ((api.J2.AppLanguageViewModel) self).configurations;
        o6 = ((api.D1.Configurations) o0).q();
        o0 = ((api.J2.AppLanguageViewModel) self).settingsManager;
        o2 = ((api.a1.SettingsManager) o0).getTheme();
        o0 = ((api.J2.AppLanguageViewModel) self).settingsManager;
        i3 = ((api.a1.SettingsManager) o0).getHighContrastTheme();
        o0 = ((api.J2.AppLanguageViewModel) self).configurations;
        o5 = ((api.D1.Configurations) o0).o();
        o0 = ((api.J2.AppLanguageViewModel) self).settingsManager;
        o4 = ((api.a1.SettingsManager) o0).getLanguageCode();
        o0 = api.J2.AppLanguageViewModel$a.$allocate();
        o1 = o0;
        ((api.J2.AppLanguageViewModel$a) o1).$init(o2, i3, o4, o5, o6);
        return o0;
    }

    /** l(LJ2/a$a;LJ2/a$a;)V */
    public static void l(Object self, Object previousConfiguration, Object configuration) throws Throwable {
        int iA1 = 0;
        previousConfiguration = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, previousConfiguration);
        previousConfiguration = ((api.J2.AppLanguageViewModel) self).configurations;
        previousConfiguration = ((api.D1.Configurations) previousConfiguration).q();
        ((api.J2.AppLanguageViewModel$a) configuration).i(previousConfiguration);
        previousConfiguration = ((api.J2.AppLanguageViewModel) self).settingsManager;
        previousConfiguration = ((api.a1.SettingsManager) previousConfiguration).getTheme();
        ((api.J2.AppLanguageViewModel$a) configuration).j(previousConfiguration);
        previousConfiguration = ((api.J2.AppLanguageViewModel) self).settingsManager;
        iA1 = ((api.a1.SettingsManager) previousConfiguration).getHighContrastTheme();
        ((api.J2.AppLanguageViewModel$a) configuration).g(iA1);
        previousConfiguration = ((api.J2.AppLanguageViewModel) self).configurations;
        previousConfiguration = ((api.D1.Configurations) previousConfiguration).o();
        ((api.J2.AppLanguageViewModel$a) configuration).f(previousConfiguration);
        previousConfiguration = ((api.J2.AppLanguageViewModel) self).settingsManager;
        previousConfiguration = ((api.a1.SettingsManager) previousConfiguration).getLanguageCode();
        ((api.J2.AppLanguageViewModel$a) configuration).h(previousConfiguration);
        return;
    }

    /** n()Ljava/lang/Integer; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J2.AppLanguageViewModel) self).localization;
                    o0 = ((api.F5.Localization) o0).b();
                    o0 = ((api.F5.LocaleInfo) o0).a();
                    o1 = ((api.J2.AppLanguageViewModel) self).localization;
                    o1 = ((api.F5.Localization) o1).b();
                    o1 = ((api.F5.LocaleInfo) o1).c();
                    o2 = ((api.J2.AppLanguageViewModel) self).configurations;
                    o2 = ((api.D1.Configurations) o2).q();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = 1;
                    i5 = api.N8.o.x(o3, o1, i4);
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    i4 = api.N8.o.x(o3, o0, i4);
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    o0 = ((api.J2.AppLanguageViewModel) self).configurations;
                    o0 = ((api.D1.Configurations) o0).q();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    return o0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.UiStateViewModel) self).getLiveData();
                    o0 = ((api.Y4.LiveData) o0).getCurrentData();
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.J2.AppLanguageViewModel$a.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = ((api.J2.AppLanguageViewModel$a) o0).c();
                    o3 = ((api.J2.AppLanguageViewModel) self).settingsManager;
                    o3 = ((api.a1.SettingsManager) o3).getLanguageCode();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.M5.UiStateViewModel) self).getLiveData();
                    ((api.Y4.LiveData) o1).e(o0);
                    o1 = api.e7.Unit.a;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    ((api.M5.UiStateViewModel) self).j();
                case 8:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object languageCode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "languageCode";
        api.kotlin.jvm.internal.Intrinsics.g(languageCode, o0);
        o0 = ((api.M5.UiStateViewModel) self).getModelAdapter();
        o1 = api.J2.AppLanguageViewModel$b.$allocate();
        ((api.J2.AppLanguageViewModel$b) o1).$init(self, languageCode);
        ((api.f5.DataModelUiAdapter) o0).d(o1);
        return;
    }
}
