package lowered.a1;

/** SettingsManagerImpl.kt (a1.b$a) */
public final class SettingsManagerImpl$a {
    public boolean defaultPrivacyPolicy;
    public boolean defaultAutomaticCrashReporting;
    public boolean defaultTechnicalAndInteractionData;
    public boolean defaultOnboardingFirstShown;
    public boolean defaultOnboardingSecondShown;
    public String defaultUserEmail;
    public boolean defaultAutoStart;
    public boolean defaultHighContrastTheme;
    /** Lcom/adguard/android/storage/Theme; */
    public Object defaultTheme;
    /** Lcom/adguard/android/storage/TVTheme; */
    public Object defaultTvTheme;
    public int defaultWatchdogPeriod;
    public boolean defaultWatchdogEnabled;
    public boolean defaultProtectionHasBeenStartedOnce;
    public String defaultLanguageCode;
    /** Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public Object defaultAutoUpdatePeriod;
    public boolean defaultAutoUpdateEnabled;
    public boolean defaultUpdateOnlyViaWiFi;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object defaultUpdateChannel;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object undecodableUpdateChannel;
    public int defaultUpdateNotificationShowsCount;
    public boolean defaultUpdateBadgeActive;
    public String defaultLastSeenUpdateVersion;
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object defaultLogLevel;
    /** Lcom/adguard/android/management/protection/PauseDuration; */
    public Object defaultPauseProtectionDuration;

    /** <init>(LD1/a;)V */
    public static void initialize(Object self, Object configurations) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurations";
                    api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.a1.SettingsManagerImpl$a) self).defaultAutoStart = i0;
                    o1 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.storage.Theme.System;
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.android.storage.Theme.Light;
                case 3:
                    ((api.a1.SettingsManagerImpl$a) self).defaultTheme = o1;
                    o1 = api.com.adguard.android.storage.TVTheme.Dark;
                    ((api.a1.SettingsManagerImpl$a) self).defaultTvTheme = o1;
                    i1 = 15;
                    ((api.a1.SettingsManagerImpl$a) self).defaultWatchdogPeriod = i1;
                    o1 = "system";
                    ((api.a1.SettingsManagerImpl$a) self).defaultLanguageCode = o1;
                    o1 = api.com.adguard.android.storage.AutoUpdatePeriod.Day;
                    ((api.a1.SettingsManagerImpl$a) self).defaultAutoUpdatePeriod = o1;
                    ((api.a1.SettingsManagerImpl$a) self).defaultAutoUpdateEnabled = i0;
                    configurations = ((api.D1.Configurations) configurations).p();
                    ((api.a1.SettingsManagerImpl$a) self).defaultUpdateChannel = configurations;
                    configurations = api.com.adguard.android.storage.UpdateChannel.Release;
                    ((api.a1.SettingsManagerImpl$a) self).undecodableUpdateChannel = configurations;
                    configurations = api.com.adguard.android.storage.LogLevel.Default;
                    ((api.a1.SettingsManagerImpl$a) self).defaultLogLevel = configurations;
                    configurations = api.com.adguard.android.management.protection.PauseDuration.Minutes_2;
                    ((api.a1.SettingsManagerImpl$a) self).defaultPauseProtectionDuration = configurations;
                    return;
            }
        }
    }

    /** a()Z */
    public static int getDefaultAutoStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultAutoStart;
        return i0;
    }

    /** b()Z */
    public static int getDefaultAutoUpdateEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultAutoUpdateEnabled;
        return i0;
    }

    /** c()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object getDefaultAutoUpdatePeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultAutoUpdatePeriod;
        return o0;
    }

    /** d()Z */
    public static int getDefaultAutomaticCrashReporting(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultAutomaticCrashReporting;
        return i0;
    }

    /** e()Z */
    public static int getDefaultHighContrastTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultHighContrastTheme;
        return i0;
    }

    /** f()Ljava/lang/String; */
    public static Object getDefaultLanguageCode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultLanguageCode;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getDefaultLastSeenUpdateVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultLastSeenUpdateVersion;
        return o0;
    }

    /** h()Lcom/adguard/android/storage/LogLevel; */
    public static Object getDefaultLogLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultLogLevel;
        return o0;
    }

    /** i()Z */
    public static int getDefaultOnboardingFirstShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultOnboardingFirstShown;
        return i0;
    }

    /** j()Z */
    public static int getDefaultOnboardingSecondShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultOnboardingSecondShown;
        return i0;
    }

    /** k()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object getDefaultPauseProtectionDuration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultPauseProtectionDuration;
        return o0;
    }

    /** l()Z */
    public static int getDefaultPrivacyPolicy(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultPrivacyPolicy;
        return i0;
    }

    /** m()Z */
    public static int getDefaultProtectionHasBeenStartedOnce(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultProtectionHasBeenStartedOnce;
        return i0;
    }

    /** n()Z */
    public static int getDefaultTechnicalAndInteractionData(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultTechnicalAndInteractionData;
        return i0;
    }

    /** o()Lcom/adguard/android/storage/Theme; */
    public static Object getDefaultTheme(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultTheme;
        return o0;
    }

    /** p()Z */
    public static int getDefaultUpdateBadgeActive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultUpdateBadgeActive;
        return i0;
    }

    /** q()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getDefaultUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultUpdateChannel;
        return o0;
    }

    /** r()I */
    public static int getDefaultUpdateNotificationShowsCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultUpdateNotificationShowsCount;
        return i0;
    }

    /** s()Z */
    public static int getDefaultUpdateOnlyViaWiFi(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultUpdateOnlyViaWiFi;
        return i0;
    }

    /** t()Ljava/lang/String; */
    public static Object getDefaultUserEmail(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).defaultUserEmail;
        return o0;
    }

    /** u()Z */
    public static int getDefaultWatchdogEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultWatchdogEnabled;
        return i0;
    }

    /** v()I */
    public static int getDefaultWatchdogPeriod(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.SettingsManagerImpl$a) self).defaultWatchdogPeriod;
        return i0;
    }

    /** w()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getUndecodableUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.SettingsManagerImpl$a) self).undecodableUpdateChannel;
        return o0;
    }
}
