package lowered.com.adguard.android.ui.viewmodel.browser;

/** com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f */
public final class BrowserViewModel$f {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.Theme.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.android.storage.Theme.Dark;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.android.storage.Theme.Light;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.com.adguard.android.storage.Theme.System;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.com.adguard.android.storage.Theme.SystemDynamic;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.a = o0;
                    o0 = api.z1.p.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 9:
                    try {
                        o5 = api.z1.p.BackgroundActivityCardShouldBeShown;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o5 = api.z1.p.PrivateBrowserOnboardingShouldBeShown;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o5 = api.z1.p.HiddenHomeCards;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o3 = api.z1.p.ApplicableHomeCardIds;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o3 = api.z1.p.ShownHomeStoryCards;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 5;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o3 = api.z1.p.LogLevel;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 6;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o3 = api.z1.p.WebmasterId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 7;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o3 = api.z1.p.CouponId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 8;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o3 = api.z1.p.PrivacyPolicy;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 9;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o3 = api.z1.p.AutomaticCrashReporting;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 10;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o3 = api.z1.p.TechnicalAndInteractionData;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 11;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o3 = api.z1.p.OnboardingFirstShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 12;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o3 = api.z1.p.OnboardingSecondShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 13;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o3 = api.z1.p.ProtectionHasBeenStartedOnce;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 14;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o3 = api.z1.p.UserEmail;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 15;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o3 = api.z1.p.AutoStart;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 16;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o3 = api.z1.p.LastTimeProtectionEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 17;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o3 = api.z1.p.HighContrastTheme;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 18;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o3 = api.z1.p.Theme;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 19;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o3 = api.z1.p.TVTheme;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 20;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o3 = api.z1.p.AutomationEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 21;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o3 = api.z1.p.AutomationPinCode;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 22;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o3 = api.z1.p.WatchdogPeriod;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 23;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o3 = api.z1.p.WatchdogEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 24;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    try {
                        o3 = api.z1.p.PostQuantumCryptographyEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 25;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 34:
                    try {
                        o3 = api.z1.p.BatteryStatistics;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 26;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o3 = api.z1.p.PauseProtectionDuration;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 27;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o3 = api.z1.p.EnableSamsungPayDetection;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 28;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    try {
                        o3 = api.z1.p.ShownAppConflictNotifications;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 29;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 38:
                    try {
                        o3 = api.z1.p.LanguageCode;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 30;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    try {
                        o3 = api.z1.p.WidgetAlpha;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 31;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 40:
                    try {
                        o3 = api.z1.p.SelectedStatisticsDatePeriod;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 32;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    try {
                        o3 = api.z1.p.SelectedNetworkTypeForRequestsOnStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 33;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 42:
                    try {
                        o3 = api.z1.p.SelectedStatisticsSortedByForApplications;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 34;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 43:
                    try {
                        o3 = api.z1.p.SelectedStatisticsSortedByForCompanies;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 35;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        o3 = api.z1.p.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 36;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o3 = api.z1.p.SelectedNetworkTypeForDnsOnStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 37;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 46:
                    try {
                        o3 = api.z1.p.SelectedSortedByOnAllDomainsStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 38;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 47:
                    try {
                        o3 = api.z1.p.SelectedSortedByOnAllSubdomainsStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 39;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 48:
                    try {
                        o3 = api.z1.p.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 40;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 49:
                    try {
                        o3 = api.z1.p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 41;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 50:
                    try {
                        o3 = api.z1.p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 42;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 51; continue;
                    }
                case 51:
                    try {
                        o3 = api.z1.p.ForeverDismissedHttpsFilteringCard;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 43;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 52:
                    try {
                        o3 = api.z1.p.IntegrationDialogWasShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 44;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 53:
                    try {
                        o3 = api.z1.p.ExitDialogShouldBeShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 45;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 54; continue;
                    }
                case 54:
                    try {
                        o3 = api.z1.p.PromoNotification;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 46;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 55:
                    try {
                        o3 = api.z1.p.LicenseExpirationNotification;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 47;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o3 = api.z1.p.TrialExpirationNotification;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 48;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 57; continue;
                    }
                case 57:
                    try {
                        o3 = api.z1.p.CallToBuyLicenseNotification;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 49;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 58; continue;
                    }
                case 58:
                    try {
                        o3 = api.z1.p.OutboundProxyAllowToFilterDnsRequests;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 50;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 59:
                    try {
                        o3 = api.z1.p.AutoUpdatePeriod;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 51;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 60; continue;
                    }
                case 60:
                    try {
                        o3 = api.z1.p.AutoUpdateEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 52;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 61; continue;
                    }
                case 61:
                    try {
                        o3 = api.z1.p.UpdateNotificationShowsCount;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 53;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 62; continue;
                    }
                case 62:
                    try {
                        o3 = api.z1.p.UpdateViaWiFiOnly;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 54;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 63:
                    try {
                        o3 = api.z1.p.UpdateChannel;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 55;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 64; continue;
                    }
                case 64:
                    try {
                        o3 = api.z1.p.DeveloperName;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 56;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 65; continue;
                    }
                case 65:
                    try {
                        o3 = api.z1.p.FilterRequestsTypes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 57;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 66; continue;
                    }
                case 66:
                    try {
                        o3 = api.z1.p.FilterRequestsOrigins;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 58;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 67; continue;
                    }
                case 67:
                    try {
                        o3 = api.z1.p.FilterEventTypes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 59;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 68; continue;
                    }
                case 68:
                    try {
                        o3 = api.z1.p.FilterResourceTypes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 60;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 69; continue;
                    }
                case 69:
                    try {
                        o3 = api.z1.p.FilterApps;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 61;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 70; continue;
                    }
                case 70:
                    try {
                        o3 = api.z1.p.FilterCompanies;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 62;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 71; continue;
                    }
                case 71:
                    try {
                        o3 = api.z1.p.ShowUniqueUrlsOnly;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 63;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 72; continue;
                    }
                case 72:
                    try {
                        o3 = api.z1.p.BrowsingSecurityRecommendedUpdateTime;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 64;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 73; continue;
                    }
                case 73:
                    try {
                        o3 = api.z1.p.CRLiteRecommendedUpdateTime;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 65;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 74; continue;
                    }
                case 74:
                    try {
                        o3 = api.z1.p.PreferredServersByUser;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 66;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 75; continue;
                    }
                case 75:
                    try {
                        o3 = api.z1.p.IntegrationEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 67;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 76:
                    try {
                        o3 = api.z1.p.RemovedHtmlLogEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 68;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 77; continue;
                    }
                case 77:
                    try {
                        o3 = api.z1.p.ScriptletsDebuggingEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 69;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 78; continue;
                    }
                case 78:
                    try {
                        o3 = api.z1.p.WhatsNewDialogShownLastVersion;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 70;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 79; continue;
                    }
                case 79:
                    try {
                        o3 = api.z1.p.EnableUpstreamsValidation;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 71;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 80; continue;
                    }
                case 80:
                    try {
                        o3 = api.z1.p.ProcessedFiltersUpdatesProblemsSnacks;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 72;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 81; continue;
                    }
                case 81:
                    try {
                        o3 = api.z1.p.ShowDeveloperToolsOnHomeScreen;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 73;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 82; continue;
                    }
                case 82:
                    try {
                        o3 = api.z1.p.DisableYoutubePlayer;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 74;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 83; continue;
                    }
                case 83:
                    try {
                        o3 = api.z1.p.AnnoyanceFilterIdsWithConsentApproved;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 75;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 84; continue;
                    }
                case 84:
                    try {
                        o3 = api.z1.p.SynchronizationLastTime;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 76;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 85; continue;
                    }
                case 85:
                    try {
                        o3 = api.z1.p.LocalizationUpdateCounter;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 77;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 86:
                    try {
                        o3 = api.z1.p.DnsLocalizationUpdateCounter;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 78;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 87; continue;
                    }
                case 87:
                    try {
                        o3 = api.z1.p.BrowserDefaultDialogWasShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 79;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 88; continue;
                    }
                case 88:
                    try {
                        o3 = api.z1.p.SearchSuggestionsEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 80;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 89; continue;
                    }
                case 89:
                    try {
                        o3 = api.z1.p.EnabledSearchSuggestionsDialogWasShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 81;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 90:
                    try {
                        o3 = api.z1.p.CreateShortcutDialogWasShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 82;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 91; continue;
                    }
                case 91:
                    try {
                        o3 = api.z1.p.CountOfOpeningPrivateBrowser;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 83;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 92; continue;
                    }
                case 92:
                    try {
                        o3 = api.z1.p.CanShowCreateShortcutXiaomiDialog;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 84;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 93; continue;
                    }
                case 93:
                    try {
                        o3 = api.z1.p.VpnRevocationRecoveryDelay;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 85;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 94; continue;
                    }
                case 94:
                    try {
                        o3 = api.z1.p.VpnRevocationRecoveryRescheduleDelay;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 86;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 95:
                    try {
                        o3 = api.z1.p.FirewallEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 87;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 96; continue;
                    }
                case 96:
                    try {
                        o3 = api.z1.p.FirewallGlobalRuleEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 88;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 97; continue;
                    }
                case 97:
                    try {
                        o3 = api.z1.p.FirewallCustomRulesEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 89;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 98; continue;
                    }
                case 98:
                    try {
                        o3 = api.z1.p.FirewallGlobalRule;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 90;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 99; continue;
                    }
                case 99:
                    try {
                        o3 = api.z1.p.FirewallNotificationsEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 91;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 100; continue;
                    }
                case 100:
                    try {
                        o3 = api.z1.p.FirewallCustomRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 92;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 101; continue;
                    }
                case 101:
                    try {
                        o3 = api.z1.p.FirewallNotificationRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 93;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 102; continue;
                    }
                case 102:
                    try {
                        o3 = api.z1.p.ReconfigureAutoProxyOnNetworkChange;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 94;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 103; continue;
                    }
                case 103:
                    try {
                        o3 = api.z1.p.ShowToastAfterProtectionRestart;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 95;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 104; continue;
                    }
                case 104:
                    try {
                        o3 = api.z1.p.ProxyPort;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 96;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 105; continue;
                    }
                case 105:
                    try {
                        o3 = api.z1.p.RoutingMode;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 97;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 106; continue;
                    }
                case 106:
                    try {
                        o3 = api.z1.p.WritePcap;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 98;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 107; continue;
                    }
                case 107:
                    try {
                        o3 = api.z1.p.FilteringPermissionsList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 99;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 108; continue;
                    }
                case 108:
                    try {
                        o3 = api.z1.p.CertKeyPairInPem;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 100;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 109; continue;
                    }
                case 109:
                    try {
                        o3 = api.z1.p.SecondaryCertKeyPairInPem;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 101;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 110; continue;
                    }
                case 110:
                    try {
                        o3 = api.z1.p.FilterWithEvCertificate;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 102;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 111; continue;
                    }
                case 111:
                    try {
                        o3 = api.z1.p.HttpsFilteringMode;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 103;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 112; continue;
                    }
                case 112:
                    try {
                        o3 = api.z1.p.HttpsAllowlistEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 104;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 113; continue;
                    }
                case 113:
                    try {
                        o3 = api.z1.p.HttpsBlocklistEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 105;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 114; continue;
                    }
                case 114:
                    try {
                        o3 = api.z1.p.HttpsAllowList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 106;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 115; continue;
                    }
                case 115:
                    try {
                        o3 = api.z1.p.HttpsBlockList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 107;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 116; continue;
                    }
                case 116:
                    try {
                        o3 = api.z1.p.DisabledHttpsBlocklistRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 108;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 117; continue;
                    }
                case 117:
                    try {
                        o3 = api.z1.p.ExcludedSubdomainsHttpsAllowlistRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 109;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 118; continue;
                    }
                case 118:
                    try {
                        o3 = api.z1.p.ExcludedSubdomainsHttpsBlocklistRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 110;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 119; continue;
                    }
                case 119:
                    try {
                        o3 = api.z1.p.DeletedHttpsAllowlistDefaultRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 111;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 120; continue;
                    }
                case 120:
                    try {
                        o3 = api.z1.p.DisabledHttpsAllowlistDefaultRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 112;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 121; continue;
                    }
                case 121:
                    try {
                        o3 = api.z1.p.HttpsAllowlistCustomRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 113;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 122; continue;
                    }
                case 122:
                    try {
                        o3 = api.z1.p.DisabledHttpsAllowlistCustomRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 114;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 123; continue;
                    }
                case 123:
                    try {
                        o3 = api.z1.p.PortRanges;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 115;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 124:
                    try {
                        o3 = api.z1.p.ExcludedPackagesAndUids;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 116;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 125; continue;
                    }
                case 125:
                    try {
                        o3 = api.z1.p.QuicBypassPackages;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 117;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 126; continue;
                    }
                case 126:
                    try {
                        o3 = api.z1.p.Mtu;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 118;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 127; continue;
                    }
                case 127:
                    try {
                        o3 = api.z1.p.IPv4Address;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 119;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 128; continue;
                    }
                case 128:
                    try {
                        o3 = api.z1.p.ExcludedIPv4Routes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 120;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 129; continue;
                    }
                case 129:
                    try {
                        o3 = api.z1.p.IncludeGateway;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 121;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 130; continue;
                    }
                case 130:
                    try {
                        o3 = api.z1.p.ForceIPv4DefaultRoute;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 122;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 131; continue;
                    }
                case 131:
                    try {
                        o3 = api.z1.p.ForceIPv4ComplexRoute;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 123;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 132; continue;
                    }
                case 132:
                    try {
                        o3 = api.z1.p.IPv6Address;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 124;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 133; continue;
                    }
                case 133:
                    try {
                        o3 = api.z1.p.IPv6FilteringEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 125;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 134; continue;
                    }
                case 134:
                    try {
                        o3 = api.z1.p.ExcludedIPv6Routes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 126;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 135; continue;
                    }
                case 135:
                    try {
                        o3 = api.z1.p.TcpKeepAliveProbes;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 127;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 136; continue;
                    }
                case 136:
                    try {
                        o3 = api.z1.p.TcpKeepAliveIdleTimeSeconds;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 128;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 137; continue;
                    }
                case 137:
                    try {
                        o3 = api.z1.p.TcpKeepAliveTimeoutSeconds;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 129;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 138; continue;
                    }
                case 138:
                    try {
                        o3 = api.z1.p.DnsEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 130;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 139; continue;
                    }
                case 139:
                    try {
                        o3 = api.z1.p.DnsFilteringEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 131;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 140; continue;
                    }
                case 140:
                    try {
                        o3 = api.z1.p.SelectedDnsServerId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 132;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 141; continue;
                    }
                case 141:
                    try {
                        o3 = api.z1.p.CustomDnsServers;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 133;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 142; continue;
                    }
                case 142:
                    try {
                        o3 = api.z1.p.DnsFallbackUpstreamsType;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 134;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 143; continue;
                    }
                case 143:
                    try {
                        o3 = api.z1.p.DnsFallbackUpstreams;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 135;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 144; continue;
                    }
                case 144:
                    try {
                        o3 = api.z1.p.DnsBootstrapUpstreamsType;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 136;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 145; continue;
                    }
                case 145:
                    try {
                        o3 = api.z1.p.DnsBootstrapUpstreams;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 137;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 146; continue;
                    }
                case 146:
                    try {
                        o3 = api.z1.p.DnsFallbackDomains;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 138;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 147; continue;
                    }
                case 147:
                    try {
                        o3 = api.z1.p.FilterSecureDnsEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 139;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 148; continue;
                    }
                case 148:
                    try {
                        o3 = api.z1.p.FilterSecureDnsType;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 140;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 149; continue;
                    }
                case 149:
                    try {
                        o3 = api.z1.p.EnableECH;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 141;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 150; continue;
                    }
                case 150:
                    try {
                        o3 = api.z1.p.Http3FilteringEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 142;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 151; continue;
                    }
                case 151:
                    try {
                        o3 = api.z1.p.EnableOSCP;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 143;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 152; continue;
                    }
                case 152:
                    try {
                        o3 = api.z1.p.DnsDetectSearchDomains;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 144;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 153; continue;
                    }
                case 153:
                    try {
                        o3 = api.z1.p.DnsAdBlockingRulesBlockingType;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 145;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 154; continue;
                    }
                case 154:
                    try {
                        o3 = api.z1.p.DnsHostsRulesBlockingType;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 146;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 155; continue;
                    }
                case 155:
                    try {
                        o3 = api.z1.p.DnsRequestTimeout;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 147;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 156; continue;
                    }
                case 156:
                    try {
                        o3 = api.z1.p.DnsFiltersList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 148;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 157; continue;
                    }
                case 157:
                    try {
                        o3 = api.z1.p.DnsFiltersMeta;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 149;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 158; continue;
                    }
                case 158:
                    try {
                        o3 = api.z1.p.DnsUserFilterEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 150;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 159:
                    try {
                        o3 = api.z1.p.DnsUserRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 151;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 160; continue;
                    }
                case 160:
                    try {
                        o3 = api.z1.p.DnsBlockedResponseTtlSecs;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 152;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 161; continue;
                    }
                case 161:
                    try {
                        o3 = api.z1.p.DnsCustomBlockingIpv4;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 153;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 162; continue;
                    }
                case 162:
                    try {
                        o3 = api.z1.p.DnsCustomBlockingIpv6;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 154;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 163; continue;
                    }
                case 163:
                    try {
                        o3 = api.z1.p.DnsCacheSize;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 155;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 164; continue;
                    }
                case 164:
                    try {
                        o3 = api.z1.p.DnsBlockEch;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 156;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 165; continue;
                    }
                case 165:
                    try {
                        o3 = api.z1.p.DnsOutboundProxyAutomaticUpstreams;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 157;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 166; continue;
                    }
                case 166:
                    try {
                        o3 = api.z1.p.TryHttp3ForDoH;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 158;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 167; continue;
                    }
                case 167:
                    try {
                        o3 = api.z1.p.EnableServfailOnUpstreamsFailure;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 159;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 168; continue;
                    }
                case 168:
                    try {
                        o3 = api.z1.p.EnableFallbackForNonFallbackDomains;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 160;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 169; continue;
                    }
                case 169:
                    try {
                        o3 = api.z1.p.DisabledDnsUserRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 161;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 170; continue;
                    }
                case 170:
                    try {
                        o3 = api.z1.p.OutboundProxyPermissionsList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 162;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 171; continue;
                    }
                case 171:
                    try {
                        o3 = api.z1.p.SearchEngine;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 163;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 172; continue;
                    }
                case 172:
                    try {
                        o3 = api.z1.p.DisableIntegration;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 164;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 173; continue;
                    }
                case 173:
                    try {
                        o3 = api.z1.p.EventsSyntheticId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 165;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 174; continue;
                    }
                case 174:
                    try {
                        o3 = api.z1.p.DeviceFallbackId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 166;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 175; continue;
                    }
                case 175:
                    try {
                        o3 = api.z1.p.FirstOpenTimeInMs;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 167;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 176; continue;
                    }
                case 176:
                    try {
                        o3 = api.z1.p.CustomTelemetryUrl;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 168;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 177; continue;
                    }
                case 177:
                    try {
                        o3 = api.z1.p.MigrationOutcomeSucceeded;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 169;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 178; continue;
                    }
                case 178:
                    try {
                        o3 = api.z1.p.NotificationsDialogShouldBeShown;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 170;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 179; continue;
                    }
                case 179:
                    try {
                        o3 = api.z1.p.SimplifiedUiMode;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 171;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 180; continue;
                    }
                case 180:
                    try {
                        o3 = api.z1.p.DisableSecurityRelatedFeatures;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 172;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 181; continue;
                    }
                case 181:
                    try {
                        o3 = api.z1.p.DisablePauseProtection;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 173;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 182; continue;
                    }
                case 182:
                    try {
                        o3 = api.z1.p.UpdateBadgeActive;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 174;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 183; continue;
                    }
                case 183:
                    try {
                        o3 = api.z1.p.LanguageAgreedWithSystem;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 175;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 184; continue;
                    }
                case 184:
                    try {
                        o3 = api.z1.p.DnsUseSystemDnsResolverForAutomaticDns;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 176;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 185; continue;
                    }
                case 185:
                    try {
                        o3 = api.z1.p.LastSeenUpdateVersion;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 177;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 186; continue;
                    }
                case 186:
                    try {
                        o3 = api.z1.p.PlusCachedState;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 178;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 187; continue;
                    }
                case 187:
                    try {
                        o3 = api.z1.p.FilteringQuality;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 179;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 188; continue;
                    }
                case 188:
                    try {
                        o3 = api.z1.p.FiltersList;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 180;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 189; continue;
                    }
                case 189:
                    try {
                        o3 = api.z1.p.FiltersMeta;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 181;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 190; continue;
                    }
                case 190:
                    try {
                        o3 = api.z1.p.UserFilterEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 182;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 191; continue;
                    }
                case 191:
                    try {
                        o3 = api.z1.p.AllUserFilterRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 183;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 192; continue;
                    }
                case 192:
                    try {
                        o3 = api.z1.p.DisabledUserFilterRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 184;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 193; continue;
                    }
                case 193:
                    try {
                        o3 = api.z1.p.AllowListEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 185;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 194; continue;
                    }
                case 194:
                    try {
                        o3 = api.z1.p.AllAllowListRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 186;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 195; continue;
                    }
                case 195:
                    try {
                        o3 = api.z1.p.DisabledAllowListRules;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 187;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 196; continue;
                    }
                case 196:
                    try {
                        o3 = api.z1.p.AdBlockingEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 188;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 197; continue;
                    }
                case 197:
                    try {
                        o3 = api.z1.p.AnnoyancesEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 189;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 198; continue;
                    }
                case 198:
                    try {
                        o3 = api.z1.p.BrowsingSecurityEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 190;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 199; continue;
                    }
                case 199:
                    try {
                        o3 = api.z1.p.LanguageSpecificAdBlockingEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 191;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 200; continue;
                    }
                case 200:
                    try {
                        o3 = api.z1.p.StealthModeEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 192;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 201; continue;
                    }
                case 201:
                    try {
                        o3 = api.z1.p.SelfDestructingFirstPartyCookie;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 193;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 202; continue;
                    }
                case 202:
                    try {
                        o3 = api.z1.p.FirstPartyCookieValue;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 194;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 203; continue;
                    }
                case 203:
                    try {
                        o3 = api.z1.p.SelfDestructingThirdPartyCookie;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 195;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 204; continue;
                    }
                case 204:
                    try {
                        o3 = api.z1.p.ThirdPartyCookieValue;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 196;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 205; continue;
                    }
                case 205:
                    try {
                        o3 = api.z1.p.HideUserAgent;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 197;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 206; continue;
                    }
                case 206:
                    try {
                        o3 = api.z1.p.CustomUserAgent;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 198;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 207; continue;
                    }
                case 207:
                    try {
                        o3 = api.z1.p.HideIpAddress;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 199;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 208; continue;
                    }
                case 208:
                    try {
                        o3 = api.z1.p.CustomIpAddress;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 200;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 209; continue;
                    }
                case 209:
                    try {
                        o3 = api.z1.p.HideRefererFromThirdParties;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 201;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 210; continue;
                    }
                case 210:
                    try {
                        o3 = api.z1.p.CustomReferer;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 202;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 211; continue;
                    }
                case 211:
                    try {
                        o3 = api.z1.p.BlockLocation;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 203;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 212; continue;
                    }
                case 212:
                    try {
                        o3 = api.z1.p.BlockPushApi;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 204;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 213; continue;
                    }
                case 213:
                    try {
                        o3 = api.z1.p.BlockWebRtc;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 205;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 214; continue;
                    }
                case 214:
                    try {
                        o3 = api.z1.p.DisableThirdPartyRequestsAuthorization;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 206;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 215; continue;
                    }
                case 215:
                    try {
                        o3 = api.z1.p.DisableCacheForThirdPartyRequests;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 207;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 216; continue;
                    }
                case 216:
                    try {
                        o3 = api.z1.p.RemoveXClientDataHeader;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 208;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 217; continue;
                    }
                case 217:
                    try {
                        o3 = api.z1.p.ProtectFromDpi;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 209;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 218; continue;
                    }
                case 218:
                    try {
                        o3 = api.z1.p.ClientHelloSplitFragmentEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 210;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 219; continue;
                    }
                case 219:
                    try {
                        o3 = api.z1.p.ClientHelloSplitFragmentSize;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 211;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 220; continue;
                    }
                case 220:
                    try {
                        o3 = api.z1.p.ClientHelloSplitStrategy;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 212;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 221; continue;
                    }
                case 221:
                    try {
                        o3 = api.z1.p.HttpSplitFragmentEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 213;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 222; continue;
                    }
                case 222:
                    try {
                        o3 = api.z1.p.HttpSplitFragmentSize;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 214;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 223; continue;
                    }
                case 223:
                    try {
                        o3 = api.z1.p.SplitDelayMs;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 215;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 224; continue;
                    }
                case 224:
                    try {
                        o3 = api.z1.p.HttpSpaceJuggling;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 216;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 225; continue;
                    }
                case 225:
                    try {
                        o3 = api.z1.p.IncreaseFirstPacketSize;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 217;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 226; continue;
                    }
                case 226:
                    try {
                        o3 = api.z1.p.SendDoNotTrackSignals;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 218;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 227; continue;
                    }
                case 227:
                    try {
                        o3 = api.z1.p.HideSearchQuery;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 219;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 228; continue;
                    }
                case 228:
                    try {
                        o3 = api.z1.p.HttpsFilteringEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 220;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 229; continue;
                    }
                case 229:
                    try {
                        o3 = api.z1.p.WriteHAR;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 221;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 230; continue;
                    }
                case 230:
                    try {
                        o3 = api.z1.p.OutboundProxyEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 222;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 231; continue;
                    }
                case 231:
                    try {
                        o3 = api.z1.p.Proxies;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 223;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 232; continue;
                    }
                case 232:
                    try {
                        o3 = api.z1.p.SelectedProxyId;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 224;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 233; continue;
                    }
                case 233:
                    try {
                        o3 = api.z1.p.ExtensionsEnabled;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 225;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 234; continue;
                    }
                case 234:
                    try {
                        o3 = api.z1.p.ExtensionInfos;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i4 = 226;
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 235; continue;
                    }
                case 235:
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.b = o0;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 236:
                    try {
                        o3 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 237; continue;
                    }
                case 237:
                    try {
                        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Remove;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 238; continue;
                    }
                case 238:
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.c = o0;
                    return;
            }
        }
    }
}
