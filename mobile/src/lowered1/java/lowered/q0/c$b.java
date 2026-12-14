package lowered.q0;

/** q0.c$b */
public final class c$b {
    /** [I */
    public static int[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.p.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.z1.p.LogLevel;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = api.z1.p.ProxyPort;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = api.z1.p.FilteringQuality;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = api.z1.p.WebmasterId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = api.z1.p.CouponId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = api.z1.p.PrivacyPolicy;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = api.z1.p.AutomaticCrashReporting;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = api.z1.p.TechnicalAndInteractionData;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o1 = api.z1.p.OnboardingFirstShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o1 = api.z1.p.OnboardingSecondShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = api.z1.p.ProtectionHasBeenStartedOnce;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o1 = api.z1.p.RoutingMode;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 12;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o1 = api.z1.p.WritePcap;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 13;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = api.z1.p.UserEmail;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 14;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o1 = api.z1.p.AutoStart;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 15;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o1 = api.z1.p.LastTimeProtectionEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 16;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o1 = api.z1.p.HighContrastTheme;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 17;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o1 = api.z1.p.Theme;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 18;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o1 = api.z1.p.TVTheme;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 19;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o1 = api.z1.p.AutomationEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 20;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o1 = api.z1.p.AutomationPinCode;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 21;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o1 = api.z1.p.WatchdogPeriod;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 22;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o1 = api.z1.p.WatchdogEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 23;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o1 = api.z1.p.LanguageCode;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 24;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o1 = api.z1.p.AutoUpdatePeriod;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 25;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o1 = api.z1.p.AutoUpdateEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 26;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o1 = api.z1.p.UpdateNotificationShowsCount;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 27;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o1 = api.z1.p.UpdateBadgeActive;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 28;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o1 = api.z1.p.LastSeenUpdateVersion;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 29;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o1 = api.z1.p.UpdateViaWiFiOnly;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 30;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o1 = api.z1.p.UpdateChannel;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 31;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o1 = api.z1.p.EventsSyntheticId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 32;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    try {
                        o1 = api.z1.p.DeviceFallbackId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 33;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 34:
                    try {
                        o1 = api.z1.p.FirstOpenTimeInMs;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 34;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o1 = api.z1.p.PauseProtectionDuration;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 35;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o1 = api.z1.p.DeveloperName;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 36;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    try {
                        o1 = api.z1.p.ShowToastAfterProtectionRestart;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 37;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 38:
                    try {
                        o1 = api.z1.p.CustomTelemetryUrl;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 38;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    try {
                        o1 = api.z1.p.CRLiteRecommendedUpdateTime;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 39;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 40:
                    try {
                        o1 = api.z1.p.DisableYoutubePlayer;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 40;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    try {
                        o1 = api.z1.p.DisableIntegration;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 41;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 42:
                    try {
                        o1 = api.z1.p.DisableSecurityRelatedFeatures;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 42;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 43:
                    try {
                        o1 = api.z1.p.DisablePauseProtection;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 43;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        o1 = api.z1.p.SimplifiedUiMode;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 44;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o1 = api.z1.p.SelectedStatisticsDatePeriod;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 45;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 46:
                    try {
                        o1 = api.z1.p.SelectedNetworkTypeForRequestsOnStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 46;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 47:
                    try {
                        o1 = api.z1.p.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 47;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 48:
                    try {
                        o1 = api.z1.p.SelectedStatisticsSortedByForApplications;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 48;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 49:
                    try {
                        o1 = api.z1.p.SelectedStatisticsSortedByForCompanies;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 49;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 50:
                    try {
                        o1 = api.z1.p.SelectedNetworkTypeForDnsOnStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 50;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 51; continue;
                    }
                case 51:
                    try {
                        o1 = api.z1.p.SelectedSortedByOnAllDomainsStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 51;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 52:
                    try {
                        o1 = api.z1.p.SelectedSortedByOnAllSubdomainsStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 52;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 53:
                    try {
                        o1 = api.z1.p.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 53;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 54; continue;
                    }
                case 54:
                    try {
                        o1 = api.z1.p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 54;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 55:
                    try {
                        o1 = api.z1.p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 55;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o1 = api.z1.p.ForeverDismissedHttpsFilteringCard;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 56;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 57; continue;
                    }
                case 57:
                    try {
                        o1 = api.z1.p.IntegrationDialogWasShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 57;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 58; continue;
                    }
                case 58:
                    try {
                        o1 = api.z1.p.ExitDialogShouldBeShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 58;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 59:
                    try {
                        o1 = api.z1.p.PromoNotification;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 59;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 60; continue;
                    }
                case 60:
                    try {
                        o1 = api.z1.p.LicenseExpirationNotification;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 60;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 61; continue;
                    }
                case 61:
                    try {
                        o1 = api.z1.p.TrialExpirationNotification;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 61;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 62; continue;
                    }
                case 62:
                    try {
                        o1 = api.z1.p.CallToBuyLicenseNotification;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 62;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 63:
                    try {
                        o1 = api.z1.p.WhatsNewDialogShownLastVersion;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 63;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 64; continue;
                    }
                case 64:
                    try {
                        o1 = api.z1.p.ProcessedFiltersUpdatesProblemsSnacks;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 64;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 65; continue;
                    }
                case 65:
                    try {
                        o1 = api.z1.p.BackgroundActivityCardShouldBeShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 65;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 66; continue;
                    }
                case 66:
                    try {
                        o1 = api.z1.p.PrivateBrowserOnboardingShouldBeShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 66;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 67; continue;
                    }
                case 67:
                    try {
                        o1 = api.z1.p.ShowDeveloperToolsOnHomeScreen;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 67;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 68; continue;
                    }
                case 68:
                    try {
                        o1 = api.z1.p.HiddenHomeCards;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 68;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 69; continue;
                    }
                case 69:
                    try {
                        o1 = api.z1.p.ApplicableHomeCardIds;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 69;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 70; continue;
                    }
                case 70:
                    try {
                        o1 = api.z1.p.ShownHomeStoryCards;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 70;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 71; continue;
                    }
                case 71:
                    try {
                        o1 = api.z1.p.NotificationsDialogShouldBeShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 71;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 72; continue;
                    }
                case 72:
                    try {
                        o1 = api.z1.p.MigrationOutcomeSucceeded;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 72;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 73; continue;
                    }
                case 73:
                    try {
                        o1 = api.z1.p.FiltersList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 73;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 74; continue;
                    }
                case 74:
                    try {
                        o1 = api.z1.p.UserFilterEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 74;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 75; continue;
                    }
                case 75:
                    try {
                        o1 = api.z1.p.AllUserFilterRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 75;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 76:
                    try {
                        o1 = api.z1.p.DisabledUserFilterRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 76;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 77; continue;
                    }
                case 77:
                    try {
                        o1 = api.z1.p.AllowListEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 77;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 78; continue;
                    }
                case 78:
                    try {
                        o1 = api.z1.p.AllAllowListRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 78;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 79; continue;
                    }
                case 79:
                    try {
                        o1 = api.z1.p.DisabledAllowListRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 79;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 80; continue;
                    }
                case 80:
                    try {
                        o1 = api.z1.p.AnnoyanceFilterIdsWithConsentApproved;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 80;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 81; continue;
                    }
                case 81:
                    try {
                        o1 = api.z1.p.AdBlockingEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 81;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 82; continue;
                    }
                case 82:
                    try {
                        o1 = api.z1.p.AnnoyancesEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 82;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 83; continue;
                    }
                case 83:
                    try {
                        o1 = api.z1.p.BrowsingSecurityEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 83;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 84; continue;
                    }
                case 84:
                    try {
                        o1 = api.z1.p.LanguageSpecificAdBlockingEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 84;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 85; continue;
                    }
                case 85:
                    try {
                        o1 = api.z1.p.BrowsingSecurityRecommendedUpdateTime;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 85;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 86:
                    try {
                        o1 = api.z1.p.FilteringPermissionsList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 86;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 87; continue;
                    }
                case 87:
                    try {
                        o1 = api.z1.p.WriteHAR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 87;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 88; continue;
                    }
                case 88:
                    try {
                        o1 = api.z1.p.StealthModeEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 88;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 89; continue;
                    }
                case 89:
                    try {
                        o1 = api.z1.p.SelfDestructingFirstPartyCookie;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 89;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 90:
                    try {
                        o1 = api.z1.p.FirstPartyCookieValue;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 90;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 91; continue;
                    }
                case 91:
                    try {
                        o1 = api.z1.p.SelfDestructingThirdPartyCookie;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 91;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 92; continue;
                    }
                case 92:
                    try {
                        o1 = api.z1.p.ThirdPartyCookieValue;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 92;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 93; continue;
                    }
                case 93:
                    try {
                        o1 = api.z1.p.HideUserAgent;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 93;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 94; continue;
                    }
                case 94:
                    try {
                        o1 = api.z1.p.CustomUserAgent;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 94;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 95:
                    try {
                        o1 = api.z1.p.HideIpAddress;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 95;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 96; continue;
                    }
                case 96:
                    try {
                        o1 = api.z1.p.CustomIpAddress;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 96;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 97; continue;
                    }
                case 97:
                    try {
                        o1 = api.z1.p.HideRefererFromThirdParties;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 97;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 98; continue;
                    }
                case 98:
                    try {
                        o1 = api.z1.p.CustomReferer;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 98;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 99; continue;
                    }
                case 99:
                    try {
                        o1 = api.z1.p.BlockLocation;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 99;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 100; continue;
                    }
                case 100:
                    try {
                        o1 = api.z1.p.BlockPushApi;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 100;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 101; continue;
                    }
                case 101:
                    try {
                        o1 = api.z1.p.BlockWebRtc;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 101;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 102; continue;
                    }
                case 102:
                    try {
                        o1 = api.z1.p.DisableThirdPartyRequestsAuthorization;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 102;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 103; continue;
                    }
                case 103:
                    try {
                        o1 = api.z1.p.DisableCacheForThirdPartyRequests;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 103;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 104; continue;
                    }
                case 104:
                    try {
                        o1 = api.z1.p.RemoveXClientDataHeader;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 104;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 105; continue;
                    }
                case 105:
                    try {
                        o1 = api.z1.p.ProtectFromDpi;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 105;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 106; continue;
                    }
                case 106:
                    try {
                        o1 = api.z1.p.ClientHelloSplitFragmentEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 106;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 107; continue;
                    }
                case 107:
                    try {
                        o1 = api.z1.p.ClientHelloSplitFragmentSize;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 107;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 108; continue;
                    }
                case 108:
                    try {
                        o1 = api.z1.p.ClientHelloSplitStrategy;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 108;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 109; continue;
                    }
                case 109:
                    try {
                        o1 = api.z1.p.HttpSplitFragmentEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 109;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 110; continue;
                    }
                case 110:
                    try {
                        o1 = api.z1.p.HttpSplitFragmentSize;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 110;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 111; continue;
                    }
                case 111:
                    try {
                        o1 = api.z1.p.SplitDelayMs;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 111;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 112; continue;
                    }
                case 112:
                    try {
                        o1 = api.z1.p.HttpSpaceJuggling;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 112;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 113; continue;
                    }
                case 113:
                    try {
                        o1 = api.z1.p.IncreaseFirstPacketSize;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 113;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 114; continue;
                    }
                case 114:
                    try {
                        o1 = api.z1.p.SendDoNotTrackSignals;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 114;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 115; continue;
                    }
                case 115:
                    try {
                        o1 = api.z1.p.HideSearchQuery;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 115;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 116; continue;
                    }
                case 116:
                    try {
                        o1 = api.z1.p.FilterWithEvCertificate;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 116;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 117; continue;
                    }
                case 117:
                    try {
                        o1 = api.z1.p.HttpsFilteringMode;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 117;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 118; continue;
                    }
                case 118:
                    try {
                        o1 = api.z1.p.HttpsAllowlistEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 118;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 119; continue;
                    }
                case 119:
                    try {
                        o1 = api.z1.p.HttpsBlocklistEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 119;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 120; continue;
                    }
                case 120:
                    try {
                        o1 = api.z1.p.DeletedHttpsAllowlistDefaultRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 120;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 121; continue;
                    }
                case 121:
                    try {
                        o1 = api.z1.p.DisabledHttpsAllowlistDefaultRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 121;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 122; continue;
                    }
                case 122:
                    try {
                        o1 = api.z1.p.DisabledHttpsAllowlistCustomRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 122;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 123; continue;
                    }
                case 123:
                    try {
                        o1 = api.z1.p.HttpsAllowlistCustomRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 123;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 124:
                    try {
                        o1 = api.z1.p.ExcludedSubdomainsHttpsAllowlistRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 124;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 125; continue;
                    }
                case 125:
                    try {
                        o1 = api.z1.p.HttpsAllowList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 125;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 126; continue;
                    }
                case 126:
                    try {
                        o1 = api.z1.p.HttpsBlockList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 126;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 127; continue;
                    }
                case 127:
                    try {
                        o1 = api.z1.p.DisabledHttpsBlocklistRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 127;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 128; continue;
                    }
                case 128:
                    try {
                        o1 = api.z1.p.ExcludedSubdomainsHttpsBlocklistRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 128;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 129; continue;
                    }
                case 129:
                    try {
                        o1 = api.z1.p.EnableECH;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 129;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 130; continue;
                    }
                case 130:
                    try {
                        o1 = api.z1.p.Http3FilteringEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 130;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 131; continue;
                    }
                case 131:
                    try {
                        o1 = api.z1.p.EnableOSCP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 131;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 132; continue;
                    }
                case 132:
                    try {
                        o1 = api.z1.p.OutboundProxyEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 132;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 133; continue;
                    }
                case 133:
                    try {
                        o1 = api.z1.p.Proxies;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 133;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 134; continue;
                    }
                case 134:
                    try {
                        o1 = api.z1.p.SelectedProxyId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 134;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 135; continue;
                    }
                case 135:
                    try {
                        o1 = api.z1.p.OutboundProxyPermissionsList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 135;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 136; continue;
                    }
                case 136:
                    try {
                        o1 = api.z1.p.OutboundProxyAllowToFilterDnsRequests;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 136;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 137; continue;
                    }
                case 137:
                    try {
                        o1 = api.z1.p.PortRanges;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 137;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 138; continue;
                    }
                case 138:
                    try {
                        o1 = api.z1.p.RemovedHtmlLogEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 138;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 139; continue;
                    }
                case 139:
                    try {
                        o1 = api.z1.p.TcpKeepAliveProbes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 139;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 140; continue;
                    }
                case 140:
                    try {
                        o1 = api.z1.p.TcpKeepAliveIdleTimeSeconds;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 140;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 141; continue;
                    }
                case 141:
                    try {
                        o1 = api.z1.p.TcpKeepAliveTimeoutSeconds;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 141;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 142; continue;
                    }
                case 142:
                    try {
                        o1 = api.z1.p.ScriptletsDebuggingEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 142;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 143; continue;
                    }
                case 143:
                    try {
                        o1 = api.z1.p.VpnRevocationRecoveryDelay;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 143;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 144; continue;
                    }
                case 144:
                    try {
                        o1 = api.z1.p.VpnRevocationRecoveryRescheduleDelay;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 144;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 145; continue;
                    }
                case 145:
                    try {
                        o1 = api.z1.p.IPv6FilteringEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 145;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 146; continue;
                    }
                case 146:
                    try {
                        o1 = api.z1.p.ReconfigureAutoProxyOnNetworkChange;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 146;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 147; continue;
                    }
                case 147:
                    try {
                        o1 = api.z1.p.QuicBypassPackages;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 147;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 148; continue;
                    }
                case 148:
                    try {
                        o1 = api.z1.p.ExcludedPackagesAndUids;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 148;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 149; continue;
                    }
                case 149:
                    try {
                        o1 = api.z1.p.ExcludedIPv4Routes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 149;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 150; continue;
                    }
                case 150:
                    try {
                        o1 = api.z1.p.ExcludedIPv6Routes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 150;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 151; continue;
                    }
                case 151:
                    try {
                        o1 = api.z1.p.EnableSamsungPayDetection;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 151;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 152; continue;
                    }
                case 152:
                    try {
                        o1 = api.z1.p.ShownAppConflictNotifications;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 152;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 153; continue;
                    }
                case 153:
                    try {
                        o1 = api.z1.p.Mtu;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 153;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 154; continue;
                    }
                case 154:
                    try {
                        o1 = api.z1.p.IPv4Address;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 154;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 155; continue;
                    }
                case 155:
                    try {
                        o1 = api.z1.p.IncludeGateway;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 155;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 156; continue;
                    }
                case 156:
                    try {
                        o1 = api.z1.p.ForceIPv4DefaultRoute;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 156;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 157; continue;
                    }
                case 157:
                    try {
                        o1 = api.z1.p.ForceIPv4ComplexRoute;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 157;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 158; continue;
                    }
                case 158:
                    try {
                        o1 = api.z1.p.IPv6Address;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 158;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 159:
                    try {
                        o1 = api.z1.p.PreferredServersByUser;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 159;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 160; continue;
                    }
                case 160:
                    try {
                        o1 = api.z1.p.DnsEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 160;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 161; continue;
                    }
                case 161:
                    try {
                        o1 = api.z1.p.DnsFilteringEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 161;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 162; continue;
                    }
                case 162:
                    try {
                        o1 = api.z1.p.SelectedDnsServerId;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 162;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 163; continue;
                    }
                case 163:
                    try {
                        o1 = api.z1.p.CustomDnsServers;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 163;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 164; continue;
                    }
                case 164:
                    try {
                        o1 = api.z1.p.DnsFallbackUpstreamsType;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 164;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 165; continue;
                    }
                case 165:
                    try {
                        o1 = api.z1.p.DnsFallbackUpstreams;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 165;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 166; continue;
                    }
                case 166:
                    try {
                        o1 = api.z1.p.DnsBootstrapUpstreams;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 166;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 167; continue;
                    }
                case 167:
                    try {
                        o1 = api.z1.p.DnsBootstrapUpstreamsType;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 167;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 168; continue;
                    }
                case 168:
                    try {
                        o1 = api.z1.p.DnsFallbackDomains;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 168;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 169; continue;
                    }
                case 169:
                    try {
                        o1 = api.z1.p.DnsDetectSearchDomains;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 169;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 170; continue;
                    }
                case 170:
                    try {
                        o1 = api.z1.p.DnsAdBlockingRulesBlockingType;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 170;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 171; continue;
                    }
                case 171:
                    try {
                        o1 = api.z1.p.DnsHostsRulesBlockingType;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 171;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 172; continue;
                    }
                case 172:
                    try {
                        o1 = api.z1.p.DnsRequestTimeout;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 172;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 173; continue;
                    }
                case 173:
                    try {
                        o1 = api.z1.p.DnsBlockedResponseTtlSecs;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 173;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 174; continue;
                    }
                case 174:
                    try {
                        o1 = api.z1.p.DnsCustomBlockingIpv4;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 174;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 175; continue;
                    }
                case 175:
                    try {
                        o1 = api.z1.p.DnsCustomBlockingIpv6;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 175;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 176; continue;
                    }
                case 176:
                    try {
                        o1 = api.z1.p.DnsCacheSize;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 176;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 177; continue;
                    }
                case 177:
                    try {
                        o1 = api.z1.p.DnsBlockEch;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 177;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 178; continue;
                    }
                case 178:
                    try {
                        o1 = api.z1.p.DnsOutboundProxyAutomaticUpstreams;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 178;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 179; continue;
                    }
                case 179:
                    try {
                        o1 = api.z1.p.TryHttp3ForDoH;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 179;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 180; continue;
                    }
                case 180:
                    try {
                        o1 = api.z1.p.EnableServfailOnUpstreamsFailure;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 180;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 181; continue;
                    }
                case 181:
                    try {
                        o1 = api.z1.p.EnableFallbackForNonFallbackDomains;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 181;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 182; continue;
                    }
                case 182:
                    try {
                        o1 = api.z1.p.EnableUpstreamsValidation;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 182;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 183; continue;
                    }
                case 183:
                    try {
                        o1 = api.z1.p.FilterSecureDnsEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 183;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 184; continue;
                    }
                case 184:
                    try {
                        o1 = api.z1.p.FilterSecureDnsType;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 184;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 185; continue;
                    }
                case 185:
                    try {
                        o1 = api.z1.p.PostQuantumCryptographyEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 185;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 186; continue;
                    }
                case 186:
                    try {
                        o1 = api.z1.p.DnsUseSystemDnsResolverForAutomaticDns;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 186;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 187; continue;
                    }
                case 187:
                    try {
                        o1 = api.z1.p.DnsFiltersList;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 187;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 188; continue;
                    }
                case 188:
                    try {
                        o1 = api.z1.p.DnsUserFilterEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 188;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 189; continue;
                    }
                case 189:
                    try {
                        o1 = api.z1.p.DnsUserRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 189;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 190; continue;
                    }
                case 190:
                    try {
                        o1 = api.z1.p.DisabledDnsUserRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 190;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 191; continue;
                    }
                case 191:
                    try {
                        o1 = api.z1.p.ExtensionInfos;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 191;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 192; continue;
                    }
                case 192:
                    try {
                        o1 = api.z1.p.ExtensionsEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 192;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 193; continue;
                    }
                case 193:
                    try {
                        o1 = api.z1.p.FilterRequestsTypes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 193;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 194; continue;
                    }
                case 194:
                    try {
                        o1 = api.z1.p.FilterRequestsOrigins;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 194;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 195; continue;
                    }
                case 195:
                    try {
                        o1 = api.z1.p.FilterEventTypes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 195;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 196; continue;
                    }
                case 196:
                    try {
                        o1 = api.z1.p.FilterResourceTypes;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 196;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 197; continue;
                    }
                case 197:
                    try {
                        o1 = api.z1.p.FilterApps;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 197;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 198; continue;
                    }
                case 198:
                    try {
                        o1 = api.z1.p.FilterCompanies;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 198;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 199; continue;
                    }
                case 199:
                    try {
                        o1 = api.z1.p.ShowUniqueUrlsOnly;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 199;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 200; continue;
                    }
                case 200:
                    try {
                        o1 = api.z1.p.FirewallEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 200;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 201; continue;
                    }
                case 201:
                    try {
                        o1 = api.z1.p.FirewallGlobalRuleEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 201;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 202; continue;
                    }
                case 202:
                    try {
                        o1 = api.z1.p.FirewallCustomRulesEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 202;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 203; continue;
                    }
                case 203:
                    try {
                        o1 = api.z1.p.FirewallGlobalRule;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 203;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 204; continue;
                    }
                case 204:
                    try {
                        o1 = api.z1.p.FirewallCustomRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 204;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 205; continue;
                    }
                case 205:
                    try {
                        o1 = api.z1.p.FirewallNotificationsEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 205;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 206; continue;
                    }
                case 206:
                    try {
                        o1 = api.z1.p.FirewallNotificationRules;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 206;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 207; continue;
                    }
                case 207:
                    try {
                        o1 = api.z1.p.WidgetAlpha;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 207;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 208; continue;
                    }
                case 208:
                    try {
                        o1 = api.z1.p.PlusCachedState;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 208;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 209; continue;
                    }
                case 209:
                    try {
                        o1 = api.z1.p.IntegrationEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 209;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 210; continue;
                    }
                case 210:
                    try {
                        o1 = api.z1.p.SynchronizationLastTime;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 210;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 211; continue;
                    }
                case 211:
                    try {
                        o1 = api.z1.p.SearchEngine;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 211;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 212; continue;
                    }
                case 212:
                    try {
                        o1 = api.z1.p.BrowserDefaultDialogWasShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 212;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 213; continue;
                    }
                case 213:
                    try {
                        o1 = api.z1.p.SearchSuggestionsEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 213;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 214; continue;
                    }
                case 214:
                    try {
                        o1 = api.z1.p.EnabledSearchSuggestionsDialogWasShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 214;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 215; continue;
                    }
                case 215:
                    try {
                        o1 = api.z1.p.CreateShortcutDialogWasShown;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 215;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 216; continue;
                    }
                case 216:
                    try {
                        o1 = api.z1.p.CountOfOpeningPrivateBrowser;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 216;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 217; continue;
                    }
                case 217:
                    try {
                        o1 = api.z1.p.CanShowCreateShortcutXiaomiDialog;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 217;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 218; continue;
                    }
                case 218:
                    try {
                        o1 = api.z1.p.FiltersMeta;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 218;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 219; continue;
                    }
                case 219:
                    try {
                        o1 = api.z1.p.DnsFiltersMeta;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 219;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 220; continue;
                    }
                case 220:
                    try {
                        o1 = api.z1.p.HttpsFilteringEnabled;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 220;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 221; continue;
                    }
                case 221:
                    try {
                        o1 = api.z1.p.CertKeyPairInPem;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 221;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 222; continue;
                    }
                case 222:
                    try {
                        o1 = api.z1.p.SecondaryCertKeyPairInPem;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 222;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 223; continue;
                    }
                case 223:
                    try {
                        o1 = api.z1.p.BatteryStatistics;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 223;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 224; continue;
                    }
                case 224:
                    try {
                        o1 = api.z1.p.LocalizationUpdateCounter;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 224;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 225; continue;
                    }
                case 225:
                    try {
                        o1 = api.z1.p.DnsLocalizationUpdateCounter;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 225;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 226; continue;
                    }
                case 226:
                    try {
                        o1 = api.z1.p.LanguageAgreedWithSystem;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 226;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 227; continue;
                    }
                case 227:
                    api.q0.c$b.a = o0;
                    return;
            }
        }
    }
}
