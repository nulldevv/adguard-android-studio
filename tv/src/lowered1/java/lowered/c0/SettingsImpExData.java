package lowered.c0;

/** SettingsImpExData.kt (c0.a) */
public final class SettingsImpExData {
    /** Lc0/a$a; */
    public static Object C;
    /** Ljava/lang/Boolean; */
    public Object useSimplifiedUiMode;
    /** Lcom/adguard/android/management/protection/PauseDuration; */
    public Object pauseProtectionDuration;
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object logLevel;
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
    public String userEmail;
    /** Ljava/lang/Boolean; */
    public Object autoStart;
    /** Ljava/lang/Boolean; */
    public Object highContrastTheme;
    /** Lcom/adguard/android/storage/Theme; */
    public Object theme;
    /** Ljava/lang/Integer; */
    public Object watchdogPeriod;
    /** Ljava/lang/Boolean; */
    public Object watchdogEnabled;
    public String languageCode;
    /** Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public Object autoUpdatePeriod;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object updateChannel;
    /** Ljava/lang/Boolean; */
    public Object autoUpdateEnabled;
    /** Ljava/lang/Integer; */
    public Object updateNotificationShowsCount;
    /** Ljava/lang/Boolean; */
    public Object updateOnlyViaWiFi;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c0.SettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c0.SettingsImpExData$a) o0).$init(o1);
        api.c0.SettingsImpExData.C = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void initialize(Object self, Object logLevel, Object privacyPolicy, Object automaticCrashReporting, Object technicalAndInteractionData, Object onboardingFirstShown, Object onboardingSecondShown, Object protectionHasBeenStartedOnce, Object userEmail, Object autoStart, Object highContrastTheme, Object theme, Object watchdogPeriod, Object watchdogEnabled, Object languageCode, Object autoUpdatePeriod, Object updateChannel, Object autoUpdateEnabled, Object updateNotificationShowsCount, Object updateOnlyViaWiFi, Object useSimplifiedUiMode, Object pauseProtectionDuration) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = logLevel;
        ((api.c0.SettingsImpExData) o0).logLevel = o1;
        o1 = privacyPolicy;
        ((api.c0.SettingsImpExData) o0).privacyPolicy = o1;
        o1 = automaticCrashReporting;
        ((api.c0.SettingsImpExData) o0).automaticCrashReporting = o1;
        o1 = technicalAndInteractionData;
        ((api.c0.SettingsImpExData) o0).technicalAndInteractionData = o1;
        o1 = onboardingFirstShown;
        ((api.c0.SettingsImpExData) o0).onboardingFirstShown = o1;
        o1 = onboardingSecondShown;
        ((api.c0.SettingsImpExData) o0).onboardingSecondShown = o1;
        o1 = protectionHasBeenStartedOnce;
        ((api.c0.SettingsImpExData) o0).protectionHasBeenStartedOnce = o1;
        o1 = userEmail;
        ((api.c0.SettingsImpExData) o0).userEmail = o1;
        o1 = autoStart;
        ((api.c0.SettingsImpExData) o0).autoStart = o1;
        o1 = highContrastTheme;
        ((api.c0.SettingsImpExData) o0).highContrastTheme = o1;
        o1 = theme;
        ((api.c0.SettingsImpExData) o0).theme = o1;
        o1 = watchdogPeriod;
        ((api.c0.SettingsImpExData) o0).watchdogPeriod = o1;
        o1 = watchdogEnabled;
        ((api.c0.SettingsImpExData) o0).watchdogEnabled = o1;
        o1 = languageCode;
        ((api.c0.SettingsImpExData) o0).languageCode = o1;
        o1 = autoUpdatePeriod;
        ((api.c0.SettingsImpExData) o0).autoUpdatePeriod = o1;
        o1 = updateChannel;
        ((api.c0.SettingsImpExData) o0).updateChannel = o1;
        o1 = autoUpdateEnabled;
        ((api.c0.SettingsImpExData) o0).autoUpdateEnabled = o1;
        o1 = updateNotificationShowsCount;
        ((api.c0.SettingsImpExData) o0).updateNotificationShowsCount = o1;
        o1 = updateOnlyViaWiFi;
        ((api.c0.SettingsImpExData) o0).updateOnlyViaWiFi = o1;
        o1 = useSimplifiedUiMode;
        ((api.c0.SettingsImpExData) o0).useSimplifiedUiMode = o1;
        o1 = pauseProtectionDuration;
        ((api.c0.SettingsImpExData) o0).pauseProtectionDuration = o1;
        return;
    }

    /** b(Lc0/a;Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;ILjava/lang/Object;)Lc0/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21, Object arg22, int arg23, Object arg24) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg23;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.c0.SettingsImpExData) o0).logLevel;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.c0.SettingsImpExData) o0).privacyPolicy;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.c0.SettingsImpExData) o0).automaticCrashReporting;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.c0.SettingsImpExData) o0).technicalAndInteractionData;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.c0.SettingsImpExData) o0).onboardingFirstShown;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.c0.SettingsImpExData) o0).onboardingSecondShown;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.c0.SettingsImpExData) o0).protectionHasBeenStartedOnce;
                    block = 21; continue;
                case 20:
                    o8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.c0.SettingsImpExData) o0).userEmail;
                    block = 24; continue;
                case 23:
                    o9 = arg9;
                case 24:
                    i10 = i1 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = ((api.c0.SettingsImpExData) o0).autoStart;
                    block = 27; continue;
                case 26:
                    o10 = arg10;
                case 27:
                    i11 = i1 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.c0.SettingsImpExData) o0).highContrastTheme;
                    block = 30; continue;
                case 29:
                    o11 = arg11;
                case 30:
                    i12 = i1 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    o12 = ((api.c0.SettingsImpExData) o0).theme;
                    block = 33; continue;
                case 32:
                    o12 = arg12;
                case 33:
                    i13 = i1 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    o13 = ((api.c0.SettingsImpExData) o0).watchdogPeriod;
                    block = 36; continue;
                case 35:
                    o13 = arg13;
                case 36:
                    i14 = i1 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    o14 = ((api.c0.SettingsImpExData) o0).watchdogEnabled;
                    block = 39; continue;
                case 38:
                    o14 = arg14;
                case 39:
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.c0.SettingsImpExData) o0).languageCode;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.c0.SettingsImpExData) o0).autoUpdatePeriod;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = o15;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.c0.SettingsImpExData) o0).updateChannel;
                    block = 48; continue;
                case 47:
                    o15 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = o15;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    o15 = ((api.c0.SettingsImpExData) o0).autoUpdateEnabled;
                    block = 51; continue;
                case 50:
                    o15 = arg18;
                case 51:
                    i16 = 0x20000;
                    i16 = i1 & i16;
                    arg18 = o15;
                    if (i16 == 0) { block = 53; continue; }
                case 52:
                    o15 = ((api.c0.SettingsImpExData) o0).updateNotificationShowsCount;
                    block = 54; continue;
                case 53:
                    o15 = arg19;
                case 54:
                    i16 = 0x40000;
                    i16 = i1 & i16;
                    arg19 = o15;
                    if (i16 == 0) { block = 56; continue; }
                case 55:
                    o15 = ((api.c0.SettingsImpExData) o0).updateOnlyViaWiFi;
                    block = 57; continue;
                case 56:
                    o15 = arg20;
                case 57:
                    i16 = 0x80000;
                    i16 = i1 & i16;
                    arg20 = o15;
                    if (i16 == 0) { block = 59; continue; }
                case 58:
                    o15 = ((api.c0.SettingsImpExData) o0).useSimplifiedUiMode;
                    block = 60; continue;
                case 59:
                    o15 = arg21;
                case 60:
                    i16 = 0x100000;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 62; continue; }
                case 61:
                    o1 = ((api.c0.SettingsImpExData) o0).pauseProtectionDuration;
                    block = 63; continue;
                case 62:
                    o1 = arg22;
                case 63:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    arg12 = o12;
                    arg13 = o13;
                    arg14 = o14;
                    arg21 = o15;
                    arg22 = o1;
                    o0 = ((api.c0.SettingsImpExData) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, arg22);
                    return o0;
            }
        }
    }

    /** a(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)Lc0/a; */
    public static Object a(Object self, Object logLevel, Object privacyPolicy, Object automaticCrashReporting, Object technicalAndInteractionData, Object onboardingFirstShown, Object onboardingSecondShown, Object protectionHasBeenStartedOnce, Object userEmail, Object autoStart, Object highContrastTheme, Object theme, Object watchdogPeriod, Object watchdogEnabled, Object languageCode, Object autoUpdatePeriod, Object updateChannel, Object autoUpdateEnabled, Object updateNotificationShowsCount, Object updateOnlyViaWiFi, Object useSimplifiedUiMode, Object pauseProtectionDuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        o1 = logLevel;
        o2 = privacyPolicy;
        o3 = automaticCrashReporting;
        o4 = technicalAndInteractionData;
        o5 = onboardingFirstShown;
        o6 = onboardingSecondShown;
        o7 = protectionHasBeenStartedOnce;
        o8 = userEmail;
        o9 = autoStart;
        o10 = highContrastTheme;
        o11 = theme;
        o12 = watchdogPeriod;
        o13 = watchdogEnabled;
        o14 = languageCode;
        o15 = autoUpdatePeriod;
        o16 = updateChannel;
        o17 = autoUpdateEnabled;
        o18 = updateNotificationShowsCount;
        o19 = updateOnlyViaWiFi;
        o20 = useSimplifiedUiMode;
        o21 = pauseProtectionDuration;
        o22 = api.c0.SettingsImpExData.$allocate();
        o0 = o22;
        ((api.c0.SettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21);
        return o22;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getAutoStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).autoStart;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getAutoUpdateEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).autoUpdateEnabled;
        return o0;
    }

    /** e()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object getAutoUpdatePeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).autoUpdatePeriod;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.c0.SettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.c0.SettingsImpExData.class);
                    o1 = ((api.c0.SettingsImpExData) self).logLevel;
                    o3 = ((api.c0.SettingsImpExData) other).logLevel;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.c0.SettingsImpExData) self).privacyPolicy;
                    o3 = ((api.c0.SettingsImpExData) other).privacyPolicy;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.c0.SettingsImpExData) self).automaticCrashReporting;
                    o3 = ((api.c0.SettingsImpExData) other).automaticCrashReporting;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.c0.SettingsImpExData) self).technicalAndInteractionData;
                    o3 = ((api.c0.SettingsImpExData) other).technicalAndInteractionData;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.c0.SettingsImpExData) self).onboardingFirstShown;
                    o3 = ((api.c0.SettingsImpExData) other).onboardingFirstShown;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.c0.SettingsImpExData) self).onboardingSecondShown;
                    o3 = ((api.c0.SettingsImpExData) other).onboardingSecondShown;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.c0.SettingsImpExData) self).protectionHasBeenStartedOnce;
                    o3 = ((api.c0.SettingsImpExData) other).protectionHasBeenStartedOnce;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.c0.SettingsImpExData) self).userEmail;
                    o3 = ((api.c0.SettingsImpExData) other).userEmail;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.c0.SettingsImpExData) self).autoStart;
                    o3 = ((api.c0.SettingsImpExData) other).autoStart;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.c0.SettingsImpExData) self).highContrastTheme;
                    o3 = ((api.c0.SettingsImpExData) other).highContrastTheme;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.c0.SettingsImpExData) self).theme;
                    o3 = ((api.c0.SettingsImpExData) other).theme;
                    if (o1 == o3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.c0.SettingsImpExData) self).watchdogPeriod;
                    o3 = ((api.c0.SettingsImpExData) other).watchdogPeriod;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.c0.SettingsImpExData) self).watchdogEnabled;
                    o3 = ((api.c0.SettingsImpExData) other).watchdogEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.c0.SettingsImpExData) self).languageCode;
                    o3 = ((api.c0.SettingsImpExData) other).languageCode;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.c0.SettingsImpExData) self).autoUpdatePeriod;
                    o3 = ((api.c0.SettingsImpExData) other).autoUpdatePeriod;
                    if (o1 == o3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.c0.SettingsImpExData) self).updateChannel;
                    o3 = ((api.c0.SettingsImpExData) other).updateChannel;
                    if (o1 == o3) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.c0.SettingsImpExData) self).autoUpdateEnabled;
                    o3 = ((api.c0.SettingsImpExData) other).autoUpdateEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.c0.SettingsImpExData) self).updateNotificationShowsCount;
                    o3 = ((api.c0.SettingsImpExData) other).updateNotificationShowsCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.c0.SettingsImpExData) self).updateOnlyViaWiFi;
                    o3 = ((api.c0.SettingsImpExData) other).updateOnlyViaWiFi;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.c0.SettingsImpExData) self).useSimplifiedUiMode;
                    o3 = ((api.c0.SettingsImpExData) other).useSimplifiedUiMode;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.c0.SettingsImpExData) self).pauseProtectionDuration;
                    other = ((api.c0.SettingsImpExData) other).pauseProtectionDuration;
                    if (o1 == other) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getAutomaticCrashReporting(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).automaticCrashReporting;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getHighContrastTheme(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).highContrastTheme;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getLanguageCode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).languageCode;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c0.SettingsImpExData) self).logLevel;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).privacyPolicy;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).automaticCrashReporting;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).technicalAndInteractionData;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).onboardingFirstShown;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).onboardingSecondShown;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).protectionHasBeenStartedOnce;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).userEmail;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).autoStart;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).highContrastTheme;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).theme;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).watchdogPeriod;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).watchdogEnabled;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).languageCode;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).autoUpdatePeriod;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).updateChannel;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    i2 = i1;
                    block = 48; continue;
                case 47:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).autoUpdateEnabled;
                    if (o2 != null) { block = 50; continue; }
                case 49:
                    i2 = i1;
                    block = 51; continue;
                case 50:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 51:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).updateNotificationShowsCount;
                    if (o2 != null) { block = 53; continue; }
                case 52:
                    i2 = i1;
                    block = 54; continue;
                case 53:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 54:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).updateOnlyViaWiFi;
                    if (o2 != null) { block = 56; continue; }
                case 55:
                    i2 = i1;
                    block = 57; continue;
                case 56:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 57:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).useSimplifiedUiMode;
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    i2 = i1;
                    block = 60; continue;
                case 59:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 60:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.c0.SettingsImpExData) self).pauseProtectionDuration;
                    if (o2 != null) { block = 62; continue; }
                case 61:
                    block = 63; continue;
                case 62:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 63:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Lcom/adguard/android/storage/LogLevel; */
    public static Object getLogLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).logLevel;
        return o0;
    }

    /** j()Ljava/lang/Boolean; */
    public static Object getOnboardingFirstShown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).onboardingFirstShown;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object getOnboardingSecondShown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).onboardingSecondShown;
        return o0;
    }

    /** l()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object getPauseProtectionDuration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).pauseProtectionDuration;
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object getPrivacyPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).privacyPolicy;
        return o0;
    }

    /** n()Ljava/lang/Boolean; */
    public static Object getProtectionHasBeenStartedOnce(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).protectionHasBeenStartedOnce;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object getTechnicalAndInteractionData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).technicalAndInteractionData;
        return o0;
    }

    /** p()Lcom/adguard/android/storage/Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).theme;
        return o0;
    }

    /** q()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).updateChannel;
        return o0;
    }

    /** r()Ljava/lang/Integer; */
    public static Object getUpdateNotificationShowsCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).updateNotificationShowsCount;
        return o0;
    }

    /** s()Ljava/lang/Boolean; */
    public static Object getUpdateOnlyViaWiFi(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).updateOnlyViaWiFi;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = api.J.DataKey.PrivacyPolicy;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).privacyPolicy;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.AutomaticCrashReporting;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).automaticCrashReporting;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.TechnicalAndInteractionData;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).technicalAndInteractionData;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.OnboardingFirstShown;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).onboardingFirstShown;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.OnboardingSecondShown;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).onboardingSecondShown;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.ProtectionHasBeenStartedOnce;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).protectionHasBeenStartedOnce;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.UserEmail;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).userEmail;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = api.J.DataKey.AutoStart;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).autoStart;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.HighContrastTheme;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).highContrastTheme;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.WatchdogPeriod;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).watchdogPeriod;
                    ((api.f3.SerializedJsonView) view).g(o0, o1);
                    o0 = api.J.DataKey.WatchdogEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).watchdogEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.LanguageCode;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).languageCode;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = api.J.DataKey.AutoUpdateEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).autoUpdateEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.UpdateNotificationShowsCount;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).updateNotificationShowsCount;
                    ((api.f3.SerializedJsonView) view).g(o0, o1);
                    o0 = api.J.DataKey.UpdateOnlyViaWiFi;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).updateOnlyViaWiFi;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.UseSimplifiedUiMode;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.c0.SettingsImpExData) self).useSimplifiedUiMode;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = ((api.c0.SettingsImpExData) self).theme;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.DataKey.Theme;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 2:
                    o0 = ((api.c0.SettingsImpExData) self).updateChannel;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.J.DataKey.UpdateChannel;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 4:
                    o0 = ((api.c0.SettingsImpExData) self).autoUpdatePeriod;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.J.DataKey.AutoUpdatePeriod;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 6:
                    o0 = ((api.c0.SettingsImpExData) self).logLevel;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.J.DataKey.LogLevel;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 8:
                    o0 = ((api.c0.SettingsImpExData) self).pauseProtectionDuration;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.J.DataKey.PauseProtectionDuration;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 10:
                    return;
            }
        }
    }

    /** t()Ljava/lang/Boolean; */
    public static Object getUseSimplifiedUiMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).useSimplifiedUiMode;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        o0 = self;
        o1 = ((api.c0.SettingsImpExData) o0).logLevel;
        o2 = ((api.c0.SettingsImpExData) o0).privacyPolicy;
        o3 = ((api.c0.SettingsImpExData) o0).automaticCrashReporting;
        o4 = ((api.c0.SettingsImpExData) o0).technicalAndInteractionData;
        o5 = ((api.c0.SettingsImpExData) o0).onboardingFirstShown;
        o6 = ((api.c0.SettingsImpExData) o0).onboardingSecondShown;
        o7 = ((api.c0.SettingsImpExData) o0).protectionHasBeenStartedOnce;
        o8 = ((api.c0.SettingsImpExData) o0).userEmail;
        o9 = ((api.c0.SettingsImpExData) o0).autoStart;
        o10 = ((api.c0.SettingsImpExData) o0).highContrastTheme;
        o11 = ((api.c0.SettingsImpExData) o0).theme;
        o12 = ((api.c0.SettingsImpExData) o0).watchdogPeriod;
        o13 = ((api.c0.SettingsImpExData) o0).watchdogEnabled;
        o14 = ((api.c0.SettingsImpExData) o0).languageCode;
        o15 = ((api.c0.SettingsImpExData) o0).autoUpdatePeriod;
        o16 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).updateChannel;
        o17 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).autoUpdateEnabled;
        o18 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).updateNotificationShowsCount;
        o19 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).updateOnlyViaWiFi;
        o20 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).useSimplifiedUiMode;
        o21 = o15;
        o15 = ((api.c0.SettingsImpExData) o0).pauseProtectionDuration;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o22 = o15;
        o15 = "SettingsImpExData(logLevel=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", privacyPolicy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", automaticCrashReporting=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", technicalAndInteractionData=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", onboardingFirstShown=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", onboardingSecondShown=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o6);
        o1 = ", protectionHasBeenStartedOnce=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", userEmail=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o8);
        o1 = ", autoStart=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", highContrastTheme=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", theme=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", watchdogPeriod=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", watchdogEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", languageCode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o14);
        o1 = ", autoUpdatePeriod=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", updateChannel=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", autoUpdateEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", updateNotificationShowsCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", updateOnlyViaWiFi=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", useSimplifiedUiMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o21;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", pauseProtectionDuration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o22;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object getUserEmail(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).userEmail;
        return o0;
    }

    /** v()Ljava/lang/Boolean; */
    public static Object getWatchdogEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).watchdogEnabled;
        return o0;
    }

    /** w()Ljava/lang/Integer; */
    public static Object getWatchdogPeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c0.SettingsImpExData) self).watchdogPeriod;
        return o0;
    }
}
