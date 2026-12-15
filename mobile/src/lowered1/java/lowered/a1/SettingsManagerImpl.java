package lowered.a1;

/** SettingsManagerImpl.kt (a1.b) */
public final class SettingsManagerImpl {
    /** LE1/x; */
    public Object storage;
    /** Lx/a; */
    public Object distributionManager;
    /** LF5/f; */
    public Object localization;
    /** LE3/a; */
    public Object resolveApplicationId;
    /** Lx5/c; */
    public Object buildAuthenticity;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Le7/g; */
    public Object assistant;
    /** Le7/g; */
    public Object webmasterIdSupporter;

    /** <init>(LE1/x;LD1/a;Lx/a;LF5/f;LE3/a;Lx5/c;LX3/c;)V */
    public static void initialize(Object self, Object storage, Object configurations, Object distributionManager, Object localization, Object resolveApplicationId, Object buildAuthenticity, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "resolveApplicationId";
        api.kotlin.jvm.internal.Intrinsics.g(resolveApplicationId, o0);
        o0 = "buildAuthenticity";
        api.kotlin.jvm.internal.Intrinsics.g(buildAuthenticity, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.a1.SettingsManagerImpl) self).storage = storage;
        ((api.a1.SettingsManagerImpl) self).distributionManager = distributionManager;
        ((api.a1.SettingsManagerImpl) self).localization = localization;
        ((api.a1.SettingsManagerImpl) self).resolveApplicationId = resolveApplicationId;
        ((api.a1.SettingsManagerImpl) self).buildAuthenticity = buildAuthenticity;
        ((api.a1.SettingsManagerImpl) self).jsonSerializer = jsonSerializer;
        storage = api.a1.SettingsManagerImpl$d.$allocate();
        ((api.a1.SettingsManagerImpl$d) storage).$init(configurations);
        storage = api.e7.h.b(storage);
        ((api.a1.SettingsManagerImpl) self).assistant = storage;
        storage = api.a1.SettingsManagerImpl$e.$allocate();
        ((api.a1.SettingsManagerImpl$e) storage).$init(self);
        storage = api.e7.h.b(storage);
        ((api.a1.SettingsManagerImpl) self).webmasterIdSupporter = storage;
        return;
    }

    /** D(La1/b;)Lx5/c; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.a1.SettingsManagerImpl) arg1).buildAuthenticity;
        return arg1;
    }

    /** R0(La1/b;)LX3/c; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.a1.SettingsManagerImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** U0(La1/b;)LE1/x; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.a1.SettingsManagerImpl) arg1).storage;
        return arg1;
    }

    /** A5()Z */
    public static int A5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).localization;
                    o1 = ((api.a1.SettingsManagerImpl) self).getLanguageCode();
                    i0 = api.F5.LocalizationExtensions.d(o0, o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).localization;
                    o1 = ((api.F5.Localization) o0).b();
                    o1 = ((api.F5.LocaleInfo) o1).a();
                    i0 = api.F5.LocalizationExtensions.d(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** B9()V */
    public static void B9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).E2(o1);
        return;
    }

    /** C2()Ljava/lang/String; */
    public static Object getLanguageCode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).C2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultLanguageCode();
                case 2:
                    return o0;
            }
        }
    }

    /** C3(Lcom/adguard/android/storage/LogLevel;)V */
    public static void setLogLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).C3(arg1);
        return;
    }

    /** E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V */
    public static void setAutoUpdatePeriod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).E2(arg1);
        return;
    }

    /** E9()V */
    public static void E9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).C3(o1);
        return;
    }

    /** F0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void setPauseProtectionDuration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).F0(arg1);
        return;
    }

    /** H5()V */
    public static void H5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).F0(o1);
        return;
    }

    /** I()Ljava/lang/String; */
    public static Object getLastSeenUpdateVersion(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).I();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultLastSeenUpdateVersion();
                case 2:
                    return o0;
            }
        }
    }

    /** I0(Ljava/lang/String;)V */
    public static void setLanguageAgreedWithSystem(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).I0(arg1);
        return;
    }

    /** I1()I */
    public static int getWatchdogPeriod(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).I1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultWatchdogPeriod();
                case 3:
                    return i0;
            }
        }
    }

    /** I4()Ljava/lang/String; */
    public static Object getApplicationId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).resolveApplicationId;
        o1 = api.a1.SettingsManagerImpl$b.$allocate();
        ((api.a1.SettingsManagerImpl$b) o1).$init(self);
        o2 = api.a1.SettingsManagerImpl$c.$allocate();
        ((api.a1.SettingsManagerImpl$c) o2).$init(self);
        o0 = ((api.E3.ResolveApplicationId) o0).a(o1, o2);
        return o0;
    }

    /** J3()Z */
    public static int getHighContrastTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).J3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultHighContrastTheme();
                case 3:
                    return i0;
            }
        }
    }

    /** Ja(Z)V */
    public static void setUpdateOnlyViaWiFi(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).R3(oA1);
        return;
    }

    /** K1(Lg0/a;)V */
    public static void K1(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.g0.SettingsImpExData) params).getLogLevel();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.a1.SettingsManagerImpl) self).getLogLevel();
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    ((api.a1.SettingsManagerImpl) self).setLogLevel(o0);
                case 3:
                    o0 = ((api.g0.SettingsImpExData) params).getPrivacyPolicy();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getPrivacyPolicy();
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    ((api.a1.SettingsManagerImpl) self).setPrivacyPolicy(i0);
                case 6:
                    o0 = ((api.g0.SettingsImpExData) params).getAutomaticCrashReporting();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getAutomaticCrashReporting();
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.a1.SettingsManagerImpl) self).setAutomaticCrashReporting(i0);
                case 9:
                    o0 = ((api.g0.SettingsImpExData) params).getTechnicalAndInteractionData();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getTechnicalAndInteractionData();
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    ((api.a1.SettingsManagerImpl) self).setTechnicalAndInteractionData(i0);
                case 12:
                    o0 = ((api.g0.SettingsImpExData) params).getOnboardingFirstShown();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getOnboardingFirstShown();
                    if (i0 == i1) { block = 15; continue; }
                case 14:
                    ((api.a1.SettingsManagerImpl) self).setOnboardingFirstShown(i0);
                case 15:
                    o0 = ((api.g0.SettingsImpExData) params).getOnboardingSecondShown();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getOnboardingSecondShown();
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    ((api.a1.SettingsManagerImpl) self).setOnboardingSecondShown(i0);
                case 18:
                    o0 = ((api.g0.SettingsImpExData) params).getProtectionHasBeenStartedOnce();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getProtectionHasBeenStartedOnce();
                    if (i0 == i1) { block = 21; continue; }
                case 20:
                    ((api.a1.SettingsManagerImpl) self).setProtectionHasBeenStartedOnce(i0);
                case 21:
                    o0 = ((api.g0.SettingsImpExData) params).getUserEmail();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.a1.SettingsManagerImpl) self).getUserEmail();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.a1.SettingsManagerImpl) self).setUserEmail(o0);
                case 24:
                    o0 = ((api.g0.SettingsImpExData) params).getAutoStart();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getAutoStart();
                    if (i0 == i1) { block = 27; continue; }
                case 26:
                    ((api.a1.SettingsManagerImpl) self).setAutoStart(i0);
                case 27:
                    o0 = ((api.g0.SettingsImpExData) params).getHighContrastTheme();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getHighContrastTheme();
                    if (i0 == i1) { block = 30; continue; }
                case 29:
                    ((api.a1.SettingsManagerImpl) self).setHighContrastTheme(i0);
                case 30:
                    o0 = ((api.g0.SettingsImpExData) params).getTheme();
                    if (o0 == null) { block = 35; continue; }
                case 31:
                    o1 = ((api.a1.SettingsManagerImpl) self).getTheme();
                    if (o0 == o1) { block = 35; continue; }
                case 32:
                    o1 = api.com.adguard.android.storage.Theme.SystemDynamic;
                    if (o0 != o1) { block = 34; continue; }
                case 33:
                    i1 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    ((api.a1.SettingsManagerImpl) self).setTheme(o0);
                case 35:
                    o0 = ((api.g0.SettingsImpExData) params).getWatchdogPeriod();
                    if (o0 == null) { block = 38; continue; }
                case 36:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getWatchdogPeriod();
                    if (i0 == i1) { block = 38; continue; }
                case 37:
                    ((api.a1.SettingsManagerImpl) self).setWatchdogPeriod(i0);
                case 38:
                    o0 = ((api.g0.SettingsImpExData) params).getWatchdogEnabled();
                    if (o0 == null) { block = 41; continue; }
                case 39:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getWatchdogEnabled();
                    if (i0 == i1) { block = 41; continue; }
                case 40:
                    ((api.a1.SettingsManagerImpl) self).setWatchdogEnabled(i0);
                case 41:
                    o0 = ((api.g0.SettingsImpExData) params).getLanguageCode();
                    if (o0 == null) { block = 44; continue; }
                case 42:
                    o1 = ((api.a1.SettingsManagerImpl) self).getLanguageCode();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    ((api.a1.SettingsManagerImpl) self).setLanguageCode(o0);
                case 44:
                    o0 = ((api.g0.SettingsImpExData) params).getAutoUpdatePeriod();
                    if (o0 == null) { block = 47; continue; }
                case 45:
                    o1 = ((api.a1.SettingsManagerImpl) self).getAutoUpdatePeriod();
                    if (o0 == o1) { block = 47; continue; }
                case 46:
                    ((api.a1.SettingsManagerImpl) self).setAutoUpdatePeriod(o0);
                case 47:
                    o0 = ((api.g0.SettingsImpExData) params).getUpdateChannel();
                    if (o0 == null) { block = 50; continue; }
                case 48:
                    o1 = ((api.a1.SettingsManagerImpl) self).getUpdateChannel();
                    if (o0 == o1) { block = 50; continue; }
                case 49:
                    ((api.a1.SettingsManagerImpl) self).setUpdateChannel(o0);
                case 50:
                    o0 = ((api.g0.SettingsImpExData) params).getAutoUpdateEnabled();
                    if (o0 == null) { block = 53; continue; }
                case 51:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getAutoUpdateEnabled();
                    if (i0 == i1) { block = 53; continue; }
                case 52:
                    ((api.a1.SettingsManagerImpl) self).setAutoUpdateEnabled(i0);
                case 53:
                    o0 = ((api.g0.SettingsImpExData) params).getUpdateNotificationShowsCount();
                    if (o0 == null) { block = 56; continue; }
                case 54:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getUpdateNotificationShowsCount();
                    if (i0 == i1) { block = 56; continue; }
                case 55:
                    ((api.a1.SettingsManagerImpl) self).setUpdateNotificationShowsCount(i0);
                case 56:
                    o0 = ((api.g0.SettingsImpExData) params).getUpdateOnlyViaWiFi();
                    if (o0 == null) { block = 59; continue; }
                case 57:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.SettingsManagerImpl) self).getUpdateOnlyViaWiFi();
                    if (i0 == i1) { block = 59; continue; }
                case 58:
                    ((api.a1.SettingsManagerImpl) self).setUpdateOnlyViaWiFi(i0);
                case 59:
                    o0 = ((api.g0.SettingsImpExData) params).getUseSimplifiedUiMode();
                    if (o0 == null) { block = 62; continue; }
                case 60:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.a1.SettingsManagerImpl) self).distributionManager;
                    i1 = ((api.x.DistributionManager) o1).b();
                    if (i0 == i1) { block = 62; continue; }
                case 61:
                    o1 = ((api.a1.SettingsManagerImpl) self).distributionManager;
                    ((api.x.DistributionManager) o1).g(i0);
                case 62:
                    params = ((api.g0.SettingsImpExData) params).getPauseProtectionDuration();
                    if (params == null) { block = 65; continue; }
                case 63:
                    o0 = ((api.a1.SettingsManagerImpl) self).getPauseProtectionDuration();
                    if (o0 == params) { block = 65; continue; }
                case 64:
                    ((api.a1.SettingsManagerImpl) self).setPauseProtectionDuration(params);
                case 65:
                    return;
            }
        }
    }

    /** K2()I */
    public static int getUpdateNotificationShowsCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).K2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultUpdateNotificationShowsCount();
                case 3:
                    return i0;
            }
        }
    }

    /** L7()V */
    public static void L7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).g4(o1);
        return;
    }

    /** M4(Z)V */
    public static void setHighContrastTheme(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).M3(oA1);
        return;
    }

    /** M9(Z)V */
    public static void setWatchdogEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).T3(oA1);
        return;
    }

    /** N()Z */
    public static int getTechnicalAndInteractionData(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).N();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultTechnicalAndInteractionData();
                case 3:
                    return i0;
            }
        }
    }

    /** N6(Ljava/lang/String;)V */
    public static void setUserEmail(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).L3(arg1);
        return;
    }

    /** O2()Z */
    public static int getOnboardingSecondShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).e4();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultOnboardingSecondShown();
                case 3:
                    return i0;
            }
        }
    }

    /** P1()Ljava/lang/String; */
    public static Object getUserEmail(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).P1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultUserEmail();
                case 2:
                    return o0;
            }
        }
    }

    /** P2()Z */
    public static int getWatchdogEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).P2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultWatchdogEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** P3()Z */
    public static int P3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).getWebmasterIdSupporter();
        i0 = ((api.b1.WebmasterIdSupporter) o0).c();
        return i0;
    }

    /** S2()Lb1/a; */
    public static Object getWebmasterIdSupporter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).webmasterIdSupporter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b1.WebmasterIdSupporter.class);
        return o0;
    }

    /** T2()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object getPauseProtectionDuration(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).T2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultPauseProtectionDuration();
                case 2:
                    return o0;
            }
        }
    }

    /** T5()V */
    public static void T5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).K3(o1);
        return;
    }

    /** W3()V */
    public static void W3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).R3(o1);
        return;
    }

    /** Y3(Z)V */
    public static void setPrivacyPolicy(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).f4(oA1);
        return;
    }

    /** Y4(Z)V */
    public static void setUpdateBadgeActive(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).b4(oA1);
        return;
    }

    /** Z1()Ljava/lang/Integer; */
    public static Object getCouponId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).Z1();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = api.z1.Webmaster.j;
                    o2 = ((api.a1.SettingsManagerImpl) self).jsonSerializer;
                    o3 = "/install.id";
                    o0 = ((api.x5.AssetsProvider) o0).d(o3);
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = o3;
                    block = 4; continue;
                case 3:
                    o0 = ((api.X3.JsonSerializer) o2).b(o0, o1);
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.z1.Webmaster.class);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.z1.Webmaster) o0).b();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.a1.SettingsManagerImpl) self).storage;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.E1.GeneralSettingsStorage) o2).h4(o1);
                    block = 8; continue;
                case 7:
                    o0 = o3;
                case 8:
                    return o0;
            }
        }
    }

    /** Za(Z)V */
    public static void setAutoStart(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).P3(oA1);
        return;
    }

    /** a0()Z */
    public static int getUpdateBadgeActive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).a0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultUpdateBadgeActive();
                case 3:
                    return i0;
            }
        }
    }

    /** a2()Ljava/lang/String; */
    public static Object getEventsSyntheticId(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).a2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.J3.EventsSyntheticIdGenerator.a;
                    o0 = ((api.J3.EventsSyntheticIdGenerator) o0).a();
                    o1 = ((api.a1.SettingsManagerImpl) self).storage;
                    ((api.E1.GeneralSettingsStorage) o1).U3(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** c1()Z */
    public static int getAutoUpdateEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).c1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultAutoUpdateEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** c2()Lg0/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i17 = 0, i18 = 0, i19 = 0;
        o22 = api.g0.SettingsImpExData.$allocate();
        o0 = o22;
        o1 = ((api.a1.SettingsManagerImpl) self).getLogLevel();
        i2 = ((api.a1.SettingsManagerImpl) self).getPrivacyPolicy();
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.a1.SettingsManagerImpl) self).getAutomaticCrashReporting();
        o3 = api.java.lang.Boolean.valueOf(i3);
        i4 = ((api.a1.SettingsManagerImpl) self).getTechnicalAndInteractionData();
        o4 = api.java.lang.Boolean.valueOf(i4);
        i5 = ((api.a1.SettingsManagerImpl) self).getOnboardingFirstShown();
        o5 = api.java.lang.Boolean.valueOf(i5);
        i6 = ((api.a1.SettingsManagerImpl) self).getOnboardingSecondShown();
        o6 = api.java.lang.Boolean.valueOf(i6);
        i7 = ((api.a1.SettingsManagerImpl) self).getProtectionHasBeenStartedOnce();
        o7 = api.java.lang.Boolean.valueOf(i7);
        o8 = ((api.a1.SettingsManagerImpl) self).getUserEmail();
        i9 = ((api.a1.SettingsManagerImpl) self).getAutoStart();
        o9 = api.java.lang.Boolean.valueOf(i9);
        i10 = ((api.a1.SettingsManagerImpl) self).getHighContrastTheme();
        o10 = api.java.lang.Boolean.valueOf(i10);
        o11 = ((api.a1.SettingsManagerImpl) self).getTheme();
        i12 = ((api.a1.SettingsManagerImpl) self).getWatchdogPeriod();
        o12 = api.java.lang.Integer.valueOf(i12);
        i13 = ((api.a1.SettingsManagerImpl) self).getWatchdogEnabled();
        o13 = api.java.lang.Boolean.valueOf(i13);
        o14 = ((api.a1.SettingsManagerImpl) self).getLanguageCode();
        o15 = ((api.a1.SettingsManagerImpl) self).getAutoUpdatePeriod();
        o16 = ((api.a1.SettingsManagerImpl) self).getUpdateChannel();
        i17 = ((api.a1.SettingsManagerImpl) self).getAutoUpdateEnabled();
        o17 = api.java.lang.Boolean.valueOf(i17);
        i18 = ((api.a1.SettingsManagerImpl) self).getUpdateNotificationShowsCount();
        o18 = api.java.lang.Integer.valueOf(i18);
        i19 = ((api.a1.SettingsManagerImpl) self).getUpdateOnlyViaWiFi();
        o19 = api.java.lang.Boolean.valueOf(i19);
        o23 = o0;
        o24 = o1;
        o0 = self;
        o1 = ((api.a1.SettingsManagerImpl) o0).distributionManager;
        i1 = ((api.x.DistributionManager) o1).b();
        o20 = api.java.lang.Boolean.valueOf(i1);
        o21 = ((api.a1.SettingsManagerImpl) self).getPauseProtectionDuration();
        o0 = o23;
        o1 = o24;
        ((api.g0.SettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21);
        return o22;
    }

    /** c3(Ljava/lang/Integer;)V */
    public static void c3(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    iA1 = ((api.a1.SettingsManagerImpl$a) value).getDefaultWatchdogPeriod();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.GeneralSettingsStorage) o0).c3(value);
                    return;
            }
        }
    }

    /** d8(Z)V */
    public static void setOnboardingFirstShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).V3(oA1);
        return;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultTheme();
                case 2:
                    return o0;
            }
        }
    }

    /** e2()La1/b$a; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).assistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManagerImpl$a.class);
        return o0;
    }

    /** e3()Z */
    public static int getAutoStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).e3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultAutoStart();
                case 3:
                    return i0;
            }
        }
    }

    /** e6(Z)V */
    public static void setProtectionHasBeenStartedOnce(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).a4(oA1);
        return;
    }

    /** f()Z */
    public static int getAutomaticCrashReporting(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultAutomaticCrashReporting();
                case 3:
                    return i0;
            }
        }
    }

    /** g2()Z */
    public static int getProtectionHasBeenStartedOnce(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).g2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultProtectionHasBeenStartedOnce();
                case 3:
                    return i0;
            }
        }
    }

    /** h2()Z */
    public static int getPrivacyPolicy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).h2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultPrivacyPolicy();
                case 3:
                    return i0;
            }
        }
    }

    /** h7(Z)V */
    public static void setAutomaticCrashReporting(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).g4(oA1);
        return;
    }

    /** j5(Z)V */
    public static void setAutoUpdateEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).K3(oA1);
        return;
    }

    /** jb()Ljava/lang/String; */
    public static Object jb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).getWebmasterIdSupporter();
        o0 = ((api.b1.WebmasterIdSupporter) o0).a();
        return o0;
    }

    /** k2()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getUpdateChannel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).d4();
                    i1 = (o0 instanceof api.e4.DecodedValue$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.e4.DecodedValue$b.class);
                    o0 = ((api.e4.DecodedValue$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.e4.DecodedValue$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getUndecodableUpdateChannel();
                    block = 6; continue;
                case 4:
                    o1 = api.e4.DecodedValue$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultUpdateChannel();
                    o1 = ((api.a1.SettingsManagerImpl) self).storage;
                    ((api.E1.GeneralSettingsStorage) o1).q3(o0);
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k6()V */
    public static void k6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).l3(o1);
        return;
    }

    /** kb()Z */
    public static int kb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).getWebmasterIdSupporter();
                    i0 = ((api.b1.WebmasterIdSupporter) o0).b();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.a1.SettingsManagerImpl) self).A5();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).distributionManager;
                    i0 = ((api.x.DistributionManager) o0).c();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** l1()Lcom/adguard/android/storage/LogLevel; */
    public static Object getLogLevel(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).l1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultLogLevel();
                case 2:
                    return o0;
            }
        }
    }

    /** l3(Ljava/lang/String;)V */
    public static void setLanguageCode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).l3(arg1);
        return;
    }

    /** l8()V */
    public static void l8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).T3(o1);
        return;
    }

    /** la()V */
    public static void la(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).c3(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.g0.SettingsImpExData.class);
        ((api.a1.SettingsManagerImpl) self).K1(arg1);
        return;
    }

    /** o5()V */
    public static void o5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).q3(o1);
        return;
    }

    /** o7(I)V */
    public static void setWatchdogPeriod(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).c3(oA1);
        return;
    }

    /** o8()V */
    public static void o8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).Y3(o1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void setLastSeenUpdateVersion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).p(arg1);
        return;
    }

    /** p6(Z)V */
    public static void setTechnicalAndInteractionData(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).Y3(oA1);
        return;
    }

    /** q2()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object getAutoUpdatePeriod(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).q2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    o0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultAutoUpdatePeriod();
                case 2:
                    return o0;
            }
        }
    }

    /** q3(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void setUpdateChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).q3(arg1);
        return;
    }

    /** r2(Lcom/adguard/android/storage/Theme;)V */
    public static void setTheme(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        ((api.E1.GeneralSettingsStorage) o0).r2(arg1);
        return;
    }

    /** r7()Z */
    public static int r7(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl) self).getOnboardingFirstShown();
        return i0;
    }

    /** s3()Z */
    public static int getUpdateOnlyViaWiFi(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).s3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultUpdateOnlyViaWiFi();
                case 3:
                    return i0;
            }
        }
    }

    /** s6(Z)V */
    public static void setOnboardingSecondShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).Q3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).c2();
        return o0;
    }

    /** t7()V */
    public static void t7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).r2(o1);
        return;
    }

    /** v6(I)V */
    public static void setUpdateNotificationShowsCount(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.GeneralSettingsStorage) o0).X3(oA1);
        return;
    }

    /** x4()V */
    public static void x4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).M3(o1);
        return;
    }

    /** x7()V */
    public static void x7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).P3(o1);
        return;
    }

    /** y2()Ljava/lang/String; */
    public static Object getLanguageAgreedWithSystem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        o0 = ((api.E1.GeneralSettingsStorage) o0).y2();
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.SettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.GeneralSettingsStorage) o0).L3(o1);
        return;
    }

    /** z3()Z */
    public static int getOnboardingFirstShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.SettingsManagerImpl) self).storage;
                    o0 = ((api.E1.GeneralSettingsStorage) o0).z3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.SettingsManagerImpl) self).getAssistant();
                    i0 = ((api.a1.SettingsManagerImpl$a) o0).getDefaultOnboardingFirstShown();
                case 3:
                    return i0;
            }
        }
    }
}
