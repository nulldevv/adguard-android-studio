package lowered.a1;

/** SettingsManager.kt (a1.a) */
public abstract class SettingsManager {

    /** B9()V */
    public abstract void B9();

    /** C2()Ljava/lang/String; */
    public abstract String getLanguageCode();

    /** C3(Lcom/adguard/android/storage/LogLevel;)V */
    public abstract void setLogLevel(Object arg1);

    /** E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V */
    public abstract void setAutoUpdatePeriod(Object arg1);

    /** E9()V */
    public abstract void E9();

    /** F0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public abstract void setPauseProtectionDuration(Object arg1);

    /** H5()V */
    public abstract void H5();

    /** I()Ljava/lang/String; */
    public abstract String getLastSeenUpdateVersion();

    /** I0(Ljava/lang/String;)V */
    public abstract void setLanguageAgreedWithSystem(String arg1);

    /** I1()I */
    public abstract int getWatchdogPeriod();

    /** I4()Ljava/lang/String; */
    public abstract String getApplicationId();

    /** J3()Z */
    public abstract boolean getHighContrastTheme();

    /** Ja(Z)V */
    public abstract void setUpdateOnlyViaWiFi(boolean arg1);

    /** K2()I */
    public abstract int getUpdateNotificationShowsCount();

    /** L7()V */
    public abstract void L7();

    /** M4(Z)V */
    public abstract void setHighContrastTheme(boolean arg1);

    /** M9(Z)V */
    public abstract void setWatchdogEnabled(boolean arg1);

    /** N()Z */
    public abstract boolean getTechnicalAndInteractionData();

    /** P1()Ljava/lang/String; */
    public abstract String getUserEmail();

    /** P2()Z */
    public abstract boolean getWatchdogEnabled();

    /** P3()Z */
    public abstract boolean P3();

    /** T2()Lcom/adguard/android/management/protection/PauseDuration; */
    public abstract Object getPauseProtectionDuration();

    /** T5()V */
    public abstract void T5();

    /** W3()V */
    public abstract void W3();

    /** Y3(Z)V */
    public abstract void setPrivacyPolicy(boolean arg1);

    /** Y4(Z)V */
    public abstract void setUpdateBadgeActive(boolean arg1);

    /** Z1()Ljava/lang/Integer; */
    public abstract Object getCouponId();

    /** Za(Z)V */
    public abstract void setAutoStart(boolean arg1);

    /** a0()Z */
    public abstract boolean getUpdateBadgeActive();

    /** a2()Ljava/lang/String; */
    public abstract String getEventsSyntheticId();

    /** c1()Z */
    public abstract boolean getAutoUpdateEnabled();

    /** c3(Ljava/lang/Integer;)V */
    public abstract void c3(Object value);

    /** d8(Z)V */
    public abstract void setOnboardingFirstShown(boolean arg1);

    /** e()Lcom/adguard/android/storage/Theme; */
    public abstract Object getTheme();

    /** e3()Z */
    public abstract boolean getAutoStart();

    /** e6(Z)V */
    public abstract void setProtectionHasBeenStartedOnce(boolean arg1);

    /** f()Z */
    public abstract boolean getAutomaticCrashReporting();

    /** g2()Z */
    public abstract boolean getProtectionHasBeenStartedOnce();

    /** h2()Z */
    public abstract boolean getPrivacyPolicy();

    /** h7(Z)V */
    public abstract void setAutomaticCrashReporting(boolean arg1);

    /** j5(Z)V */
    public abstract void setAutoUpdateEnabled(boolean arg1);

    /** jb()Ljava/lang/String; */
    public abstract String jb();

    /** k2()Lcom/adguard/android/storage/UpdateChannel; */
    public abstract Object getUpdateChannel();

    /** k6()V */
    public abstract void k6();

    /** kb()Z */
    public abstract boolean kb();

    /** l1()Lcom/adguard/android/storage/LogLevel; */
    public abstract Object getLogLevel();

    /** l3(Ljava/lang/String;)V */
    public abstract void setLanguageCode(String arg1);

    /** l8()V */
    public abstract void l8();

    /** la()V */
    public abstract void la();

    /** o5()V */
    public abstract void o5();

    /** o8()V */
    public abstract void o8();

    /** p(Ljava/lang/String;)V */
    public abstract void setLastSeenUpdateVersion(String arg1);

    /** p6(Z)V */
    public abstract void setTechnicalAndInteractionData(boolean arg1);

    /** q2()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public abstract Object getAutoUpdatePeriod();

    /** q3(Lcom/adguard/android/storage/UpdateChannel;)V */
    public abstract void setUpdateChannel(Object arg1);

    /** r2(Lcom/adguard/android/storage/Theme;)V */
    public abstract void setTheme(Object arg1);

    /** r7()Z */
    public abstract boolean r7();

    /** s3()Z */
    public abstract boolean getUpdateOnlyViaWiFi();

    /** t7()V */
    public abstract void t7();

    /** v6(I)V */
    public abstract void setUpdateNotificationShowsCount(int arg1);

    /** x4()V */
    public abstract void x4();

    /** x7()V */
    public abstract void x7();

    /** y2()Ljava/lang/String; */
    public abstract String getLanguageAgreedWithSystem();

    /** z3()Z */
    public abstract boolean getOnboardingFirstShown();
}
