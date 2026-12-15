package lowered.E1;

/** GeneralSettingsStorageImpl.kt (E1.y) */
public final class GeneralSettingsStorageImpl {
    /** Lo4/b; */
    public Object prefsAdapter;
    /** Lo4/b; */
    public Object secretsAdapter;
    public String webmasterId;
    /** Ljava/lang/Integer; */
    public Object couponId;
    /** Ljava/lang/Boolean; */
    public Object privacyPolicy;
    /** Ljava/lang/Boolean; */
    public Object automaticCrashReporting;
    /** Ljava/lang/Boolean; */
    public Object technicalAndInteractionData;
    /** Ljava/lang/Boolean; */
    public Object onboardingFirstShown;
    /** Ljava/lang/Boolean; */
    public Object onboardingSecondShown;
    /** Ljava/lang/Boolean; */
    public Object protectionHasBeenStartedOnce;
    public String deviceFallbackId;
    public String userEmail;
    /** Ljava/lang/Boolean; */
    public Object autoStart;
    /** Ljava/lang/Boolean; */
    public Object highContrastTheme;
    /** Ljava/lang/Integer; */
    public Object watchdogPeriod;
    /** Ljava/lang/Boolean; */
    public Object watchdogEnabled;
    public String languageCode;
    public String languageAgreedWithSystem;
    /** Ljava/lang/Boolean; */
    public Object autoUpdateEnabled;
    /** Ljava/lang/Integer; */
    public Object updateNotificationShowsCount;
    /** Ljava/lang/Boolean; */
    public Object updateBadgeActive;
    public String lastSeenUpdateVersion;
    /** Ljava/lang/Boolean; */
    public Object updateOnlyViaWiFi;
    public String eventsSyntheticId;
    /** Ljava/lang/Long; */
    public Object firstOpenTimeInMs;

    /** <init>(Lo4/b;Lo4/b;)V */
    public static void initialize(Object self, Object prefsAdapter, Object secretsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(prefsAdapter, o0);
        o0 = "secretsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(secretsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.E1.GeneralSettingsStorageImpl) self).secretsAdapter = secretsAdapter;
        return;
    }

    /** C2()Ljava/lang/String; */
    public static Object getLanguageCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LanguageCode;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).languageCode;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** C3(Lcom/adguard/android/storage/LogLevel;)V */
    public static void setLogLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.StorageKey.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
                        ((api.o4.PreferencesAdapter) o1).d(o0, arg1);
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V */
    public static void setAutoUpdatePeriod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoUpdatePeriod;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** F0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void setPauseProtectionDuration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PauseProtectionDuration;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** I()Ljava/lang/String; */
    public static Object getLastSeenUpdateVersion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LastSeenUpdateVersion;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).lastSeenUpdateVersion;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** I0(Ljava/lang/String;)V */
    public static void setLanguageAgreedWithSystem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LanguageAgreedWithSystem;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** I1()Ljava/lang/Integer; */
    public static Object getWatchdogPeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WatchdogPeriod;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).watchdogPeriod;
        o0 = ((api.o4.PreferencesAdapter) o0).h(o1, o2);
        return o0;
    }

    /** J3()Ljava/lang/Boolean; */
    public static Object getHighContrastTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.HighContrastTheme;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).highContrastTheme;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** K2()Ljava/lang/Integer; */
    public static Object getUpdateNotificationShowsCount(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateNotificationShowsCount;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).updateNotificationShowsCount;
        o0 = ((api.o4.PreferencesAdapter) o0).h(o1, o2);
        return o0;
    }

    /** K3(Ljava/lang/Boolean;)V */
    public static void setAutoUpdateEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoUpdateEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** L3(Ljava/lang/String;)V */
    public static void setUserEmail(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UserEmail;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** M3(Ljava/lang/Boolean;)V */
    public static void setHighContrastTheme(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.HighContrastTheme;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** N()Ljava/lang/Boolean; */
    public static Object getTechnicalAndInteractionData(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.TechnicalAndInteractionData;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).technicalAndInteractionData;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** N3()Ljava/lang/Long; */
    public static Object getFirstOpenTimeInMs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FirstOpenTimeInMs;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).firstOpenTimeInMs;
        o0 = ((api.o4.PreferencesAdapter) o0).g(o1, o2);
        return o0;
    }

    /** O3()Ljava/lang/String; */
    public static Object getDeviceFallbackId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).secretsAdapter;
        o1 = api.z1.StorageKey.DeviceFallbackId;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).deviceFallbackId;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** P1()Ljava/lang/String; */
    public static Object getUserEmail(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UserEmail;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).userEmail;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** P2()Ljava/lang/Boolean; */
    public static Object getWatchdogEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WatchdogEnabled;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).watchdogEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** P3(Ljava/lang/Boolean;)V */
    public static void setAutoStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoStart;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** Q3(Ljava/lang/Boolean;)V */
    public static void setOnboardingSecondShown(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.OnboardingSecondShown;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** R3(Ljava/lang/Boolean;)V */
    public static void setUpdateOnlyViaWiFi(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateViaWiFiOnly;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** S3()Lcom/adguard/android/storage/TVTheme; */
    public static Object getTvTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.TVTheme;
        o2 = api.com.adguard.android.storage.TVTheme.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TVTheme.class);
        return o0;
    }

    /** T2()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object getPauseProtectionDuration(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PauseProtectionDuration;
        o2 = api.com.adguard.android.management.protection.PauseDuration.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.protection.PauseDuration.class);
        return o0;
    }

    /** T3(Ljava/lang/Boolean;)V */
    public static void setWatchdogEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WatchdogEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** U3(Ljava/lang/String;)V */
    public static void setEventsSyntheticId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EventsSyntheticId;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** V3(Ljava/lang/Boolean;)V */
    public static void setOnboardingFirstShown(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.OnboardingFirstShown;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** W3()Ljava/lang/String; */
    public static Object getWebmasterId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WebmasterId;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).webmasterId;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** X3(Ljava/lang/Integer;)V */
    public static void setUpdateNotificationShowsCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateNotificationShowsCount;
        ((api.o4.PreferencesAdapter) o0).t(o1, arg1);
        return;
    }

    /** Y3(Ljava/lang/Boolean;)V */
    public static void setTechnicalAndInteractionData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.TechnicalAndInteractionData;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** Z1()Ljava/lang/Integer; */
    public static Object getCouponId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.CouponId;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).couponId;
        o0 = ((api.o4.PreferencesAdapter) o0).h(o1, o2);
        return o0;
    }

    /** Z3(Ljava/lang/String;)V */
    public static void setWebmasterId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WebmasterId;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** a0()Ljava/lang/Boolean; */
    public static Object getUpdateBadgeActive(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateBadgeActive;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).updateBadgeActive;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** a2()Ljava/lang/String; */
    public static Object getEventsSyntheticId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.z1.StorageKey.EventsSyntheticId;
                    o2 = ((api.E1.GeneralSettingsStorageImpl) self).eventsSyntheticId;
                    o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.x3.StringExtensions.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** a4(Ljava/lang/Boolean;)V */
    public static void setProtectionHasBeenStartedOnce(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.ProtectionHasBeenStartedOnce;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** b4(Ljava/lang/Boolean;)V */
    public static void setUpdateBadgeActive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateBadgeActive;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** c1()Ljava/lang/Boolean; */
    public static Object getAutoUpdateEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoUpdateEnabled;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).autoUpdateEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** c3(Ljava/lang/Integer;)V */
    public static void setWatchdogPeriod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.WatchdogPeriod;
        ((api.o4.PreferencesAdapter) o0).t(o1, arg1);
        return;
    }

    /** c4(Ljava/lang/String;)V */
    public static void setDeviceFallbackId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).secretsAdapter;
        o1 = api.z1.StorageKey.DeviceFallbackId;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** d4()Le4/a; */
    public static Object getStoredUpdateChannel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateChannel;
        o2 = api.com.adguard.android.storage.UpdateChannel.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).q(o1, o2);
        return o0;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.Theme;
        o2 = api.com.adguard.android.storage.Theme.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.Theme.class);
        return o0;
    }

    /** e3()Ljava/lang/Boolean; */
    public static Object getAutoStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoStart;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).autoStart;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** e4()Ljava/lang/Boolean; */
    public static Object getOnboardingSecondShown(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.OnboardingSecondShown;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).onboardingSecondShown;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getAutomaticCrashReporting(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutomaticCrashReporting;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).automaticCrashReporting;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** f4(Ljava/lang/Boolean;)V */
    public static void setPrivacyPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PrivacyPolicy;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** g2()Ljava/lang/Boolean; */
    public static Object getProtectionHasBeenStartedOnce(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.ProtectionHasBeenStartedOnce;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).protectionHasBeenStartedOnce;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** g4(Ljava/lang/Boolean;)V */
    public static void setAutomaticCrashReporting(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutomaticCrashReporting;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** h2()Ljava/lang/Boolean; */
    public static Object getPrivacyPolicy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PrivacyPolicy;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).privacyPolicy;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** h4(Ljava/lang/Integer;)V */
    public static void setCouponId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.CouponId;
        ((api.o4.PreferencesAdapter) o0).t(o1, arg1);
        return;
    }

    /** k2()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).getStoredUpdateChannel();
        o0 = ((api.e4.DecodedValue) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
        return o0;
    }

    /** l1()Lcom/adguard/android/storage/LogLevel; */
    public static Object getLogLevel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.StorageKey.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
                        o2 = api.com.adguard.android.storage.LogLevel.Companion;
                        o1 = ((api.o4.PreferencesAdapter) o1).p(o0, o2);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.android.storage.LogLevel.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** l3(Ljava/lang/String;)V */
    public static void setLanguageCode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LanguageCode;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void setLastSeenUpdateVersion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LastSeenUpdateVersion;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** q2()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object getAutoUpdatePeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.AutoUpdatePeriod;
        o2 = api.com.adguard.android.storage.AutoUpdatePeriod.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.AutoUpdatePeriod.class);
        return o0;
    }

    /** q3(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void setUpdateChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateChannel;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** r2(Lcom/adguard/android/storage/Theme;)V */
    public static void setTheme(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.Theme;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** s3()Ljava/lang/Boolean; */
    public static Object getUpdateOnlyViaWiFi(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.UpdateViaWiFiOnly;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).updateOnlyViaWiFi;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** y2()Ljava/lang/String; */
    public static Object getLanguageAgreedWithSystem(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.LanguageAgreedWithSystem;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).languageAgreedWithSystem;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** z3()Ljava/lang/Boolean; */
    public static Object getOnboardingFirstShown(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.OnboardingFirstShown;
        o2 = ((api.E1.GeneralSettingsStorageImpl) self).onboardingFirstShown;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }
}
