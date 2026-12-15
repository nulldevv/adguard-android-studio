package lowered.t1;

/** GeneralSettingsStorageImpl.kt (t1.y) */
public final class GeneralSettingsStorageImpl {
    /** Lr3/b; */
    public Object prefsAdapter;
    /** Lr3/b; */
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

    /** <init>(Lr3/b;Lr3/b;)V */
    public static void initialize(Object self, Object prefsAdapter, Object secretsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(prefsAdapter, o0);
        o0 = "secretsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(secretsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.t1.GeneralSettingsStorageImpl) self).secretsAdapter = secretsAdapter;
        return;
    }

    /** A(Ljava/lang/Integer;)V */
    public static void setCouponId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.CouponId;
        ((api.r3.PreferencesAdapter) o0).n(o1, arg1);
        return;
    }

    /** B()Ljava/lang/Boolean; */
    public static Object getAutoUpdateEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutoUpdateEnabled;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).autoUpdateEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** C()Ljava/lang/Boolean; */
    public static Object getHighContrastTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.HighContrastTheme;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).highContrastTheme;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** F()Lcom/adguard/android/storage/LogLevel; */
    public static Object getLogLevel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.StorageKey.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
                        o2 = api.com.adguard.android.storage.LogLevel.Companion;
                        o1 = ((api.r3.PreferencesAdapter) o1).j(o0, o2);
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

    /** J()Ljava/lang/Integer; */
    public static Object getWatchdogPeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.WatchdogPeriod;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).watchdogPeriod;
        o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
        return o0;
    }

    /** M()Ljava/lang/String; */
    public static Object getUserEmail(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UserEmail;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).userEmail;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** P()Ljava/lang/Integer; */
    public static Object getCouponId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.CouponId;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).couponId;
        o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
        return o0;
    }

    /** Q()Ljava/lang/String; */
    public static Object getEventsSyntheticId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.o1.StorageKey.EventsSyntheticId;
                    o2 = ((api.t1.GeneralSettingsStorageImpl) self).eventsSyntheticId;
                    o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.A2.StringExtensions.e(o0);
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

    /** T()Ljava/lang/Boolean; */
    public static Object getPrivacyPolicy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.PrivacyPolicy;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).privacyPolicy;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** V()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).getStoredUpdateChannel();
        o0 = ((api.h3.DecodedValue) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
        return o0;
    }

    /** W()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object getAutoUpdatePeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutoUpdatePeriod;
        o2 = api.com.adguard.android.storage.AutoUpdatePeriod.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.AutoUpdatePeriod.class);
        return o0;
    }

    /** Y()Ljava/lang/String; */
    public static Object getLanguageAgreedWithSystem(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LanguageAgreedWithSystem;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).languageAgreedWithSystem;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** a(Ljava/lang/String;)V */
    public static void setUserEmail(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UserEmail;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** a0()Ljava/lang/String; */
    public static Object getLanguageCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LanguageCode;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).languageCode;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** b()Ljava/lang/Long; */
    public static Object getFirstOpenTimeInMs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.FirstOpenTimeInMs;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).firstOpenTimeInMs;
        o0 = ((api.r3.PreferencesAdapter) o0).e(o1, o2);
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getUpdateBadgeActive(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateBadgeActive;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).updateBadgeActive;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** c0()Ljava/lang/Integer; */
    public static Object getUpdateNotificationShowsCount(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateNotificationShowsCount;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).updateNotificationShowsCount;
        o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getDeviceFallbackId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).secretsAdapter;
        o1 = api.o1.StorageKey.DeviceFallbackId;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).deviceFallbackId;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** d0()Ljava/lang/Boolean; */
    public static Object getWatchdogEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.WatchdogEnabled;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).watchdogEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.Theme;
        o2 = api.com.adguard.android.storage.Theme.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.Theme.class);
        return o0;
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getAutomaticCrashReporting(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutomaticCrashReporting;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).automaticCrashReporting;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** f0()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object getPauseProtectionDuration(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.PauseProtectionDuration;
        o2 = api.com.adguard.android.management.protection.PauseDuration.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.protection.PauseDuration.class);
        return o0;
    }

    /** g(Ljava/lang/Boolean;)V */
    public static void setAutoStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutoStart;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void setLastSeenUpdateVersion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LastSeenUpdateVersion;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void setEventsSyntheticId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.EventsSyntheticId;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** i0()Ljava/lang/Boolean; */
    public static Object getAutoStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutoStart;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).autoStart;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void setOnboardingFirstShown(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.OnboardingFirstShown;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** k()Ljava/lang/String; */
    public static Object getLastSeenUpdateVersion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LastSeenUpdateVersion;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).lastSeenUpdateVersion;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** l()Ljava/lang/Boolean; */
    public static Object getProtectionHasBeenStartedOnce(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.ProtectionHasBeenStartedOnce;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).protectionHasBeenStartedOnce;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object getTechnicalAndInteractionData(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.TechnicalAndInteractionData;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).technicalAndInteractionData;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** n()Ljava/lang/String; */
    public static Object getWebmasterId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.WebmasterId;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).webmasterId;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** n0(Ljava/lang/String;)V */
    public static void setLanguageCode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LanguageCode;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** o(Ljava/lang/Integer;)V */
    public static void setUpdateNotificationShowsCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateNotificationShowsCount;
        ((api.r3.PreferencesAdapter) o0).n(o1, arg1);
        return;
    }

    /** o0()Ljava/lang/Boolean; */
    public static Object getUpdateOnlyViaWiFi(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateViaWiFiOnly;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).updateOnlyViaWiFi;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** p(Ljava/lang/Boolean;)V */
    public static void setTechnicalAndInteractionData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.TechnicalAndInteractionData;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void setWebmasterId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.WebmasterId;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** r(Ljava/lang/Boolean;)V */
    public static void setUpdateBadgeActive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateBadgeActive;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void setDeviceFallbackId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).secretsAdapter;
        o1 = api.o1.StorageKey.DeviceFallbackId;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** s0()Ljava/lang/Boolean; */
    public static Object getOnboardingFirstShown(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.OnboardingFirstShown;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).onboardingFirstShown;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** t()Lh3/a; */
    public static Object getStoredUpdateChannel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateChannel;
        o2 = api.com.adguard.android.storage.UpdateChannel.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).k(o1, o2);
        return o0;
    }

    /** t0(Lcom/adguard/android/storage/LogLevel;)V */
    public static void setLogLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.StorageKey.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
                        ((api.r3.PreferencesAdapter) o1).t(o0, arg1);
                        arg1 = api.m6.Unit.a;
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

    /** u()Ljava/lang/Boolean; */
    public static Object getOnboardingSecondShown(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.OnboardingSecondShown;
        o2 = ((api.t1.GeneralSettingsStorageImpl) self).onboardingSecondShown;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** v(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void setUpdateChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.UpdateChannel;
        ((api.r3.PreferencesAdapter) o0).t(o1, arg1);
        return;
    }

    /** w(Ljava/lang/Boolean;)V */
    public static void setPrivacyPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.PrivacyPolicy;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** x(Ljava/lang/String;)V */
    public static void setLanguageAgreedWithSystem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LanguageAgreedWithSystem;
        ((api.r3.PreferencesAdapter) o0).r(o1, arg1);
        return;
    }

    /** y()Lcom/adguard/android/storage/TVTheme; */
    public static Object getTvTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.TVTheme;
        o2 = api.com.adguard.android.storage.TVTheme.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TVTheme.class);
        return o0;
    }

    /** z(Ljava/lang/Boolean;)V */
    public static void setAutomaticCrashReporting(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.GeneralSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.AutomaticCrashReporting;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }
}
