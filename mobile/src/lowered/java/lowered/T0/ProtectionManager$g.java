package lowered.T0;

/** ProtectionManager.kt (T0.g$g) */
public final class ProtectionManager$g {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;
    /** [I */
    public static int[] e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.vpn.SupportClasses$b.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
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
                        o3 = api.com.adguard.android.service.vpn.SupportClasses$b.Started;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    api.T0.ProtectionManager$g.a = o0;
                    o0 = api.com.adguard.android.storage.RoutingMode.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 5:
                    try {
                        o3 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    i3 = 3;
                case 8:
                    try {
                        o4 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    api.T0.ProtectionManager$g.b = o0;
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 10:
                    try {
                        o4 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o4 = api.com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    api.T0.ProtectionManager$g.c = o0;
                    o0 = api.z1.StorageKey.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 13:
                    try {
                        o4 = api.z1.StorageKey.BackgroundActivityCardShouldBeShown;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o4 = api.z1.StorageKey.PrivateBrowserOnboardingShouldBeShown;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o4 = api.z1.StorageKey.LogLevel;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    i4 = 4;
                case 17:
                    try {
                        o5 = api.z1.StorageKey.WebmasterId;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    i5 = 5;
                case 19:
                    try {
                        o6 = api.z1.StorageKey.CouponId;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o6 = api.z1.StorageKey.PrivacyPolicy;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 6;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o6 = api.z1.StorageKey.AutomaticCrashReporting;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 7;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o6 = api.z1.StorageKey.TechnicalAndInteractionData;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 8;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o6 = api.z1.StorageKey.OnboardingFirstShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 9;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o6 = api.z1.StorageKey.OnboardingSecondShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 10;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o6 = api.z1.StorageKey.ProtectionHasBeenStartedOnce;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 11;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o6 = api.z1.StorageKey.UserEmail;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 12;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o6 = api.z1.StorageKey.AutoStart;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 13;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o6 = api.z1.StorageKey.LastTimeProtectionEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 14;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o6 = api.z1.StorageKey.HighContrastTheme;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 15;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o6 = api.z1.StorageKey.Theme;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 16;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o6 = api.z1.StorageKey.TVTheme;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 17;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o6 = api.z1.StorageKey.AutomationEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 18;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    try {
                        o6 = api.z1.StorageKey.AutomationPinCode;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 19;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 34:
                    try {
                        o6 = api.z1.StorageKey.WatchdogPeriod;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 20;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o6 = api.z1.StorageKey.WatchdogEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 21;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o6 = api.z1.StorageKey.BatteryStatistics;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 22;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    try {
                        o6 = api.z1.StorageKey.EnableSamsungPayDetection;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 23;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 38:
                    try {
                        o6 = api.z1.StorageKey.ShownAppConflictNotifications;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 24;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    try {
                        o6 = api.z1.StorageKey.LanguageCode;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 25;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 40:
                    try {
                        o6 = api.z1.StorageKey.WidgetAlpha;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 26;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    try {
                        o6 = api.z1.StorageKey.SelectedStatisticsDatePeriod;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 27;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 42:
                    try {
                        o6 = api.z1.StorageKey.SelectedNetworkTypeForRequestsOnStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 28;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 43:
                    try {
                        o6 = api.z1.StorageKey.SelectedStatisticsSortedByForApplications;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 29;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        o6 = api.z1.StorageKey.SelectedStatisticsSortedByForCompanies;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 30;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o6 = api.z1.StorageKey.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 31;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 46:
                    try {
                        o6 = api.z1.StorageKey.SelectedNetworkTypeForDnsOnStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 32;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 47:
                    try {
                        o6 = api.z1.StorageKey.SelectedSortedByOnAllDomainsStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 33;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 48:
                    try {
                        o6 = api.z1.StorageKey.SelectedSortedByOnAllSubdomainsStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 34;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 49:
                    try {
                        o6 = api.z1.StorageKey.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 35;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 50:
                    try {
                        o6 = api.z1.StorageKey.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 36;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 51; continue;
                    }
                case 51:
                    try {
                        o6 = api.z1.StorageKey.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 37;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 52:
                    try {
                        o6 = api.z1.StorageKey.ForeverDismissedHttpsFilteringCard;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 38;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 53:
                    try {
                        o6 = api.z1.StorageKey.IntegrationDialogWasShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 39;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 54; continue;
                    }
                case 54:
                    try {
                        o6 = api.z1.StorageKey.ExitDialogShouldBeShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 40;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 55:
                    try {
                        o6 = api.z1.StorageKey.PromoNotification;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 41;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o6 = api.z1.StorageKey.LicenseExpirationNotification;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 42;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 57; continue;
                    }
                case 57:
                    try {
                        o6 = api.z1.StorageKey.TrialExpirationNotification;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 43;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 58; continue;
                    }
                case 58:
                    try {
                        o6 = api.z1.StorageKey.CallToBuyLicenseNotification;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 44;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 59:
                    try {
                        o6 = api.z1.StorageKey.OutboundProxyAllowToFilterDnsRequests;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 45;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 60; continue;
                    }
                case 60:
                    try {
                        o6 = api.z1.StorageKey.AutoUpdatePeriod;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 46;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 61; continue;
                    }
                case 61:
                    try {
                        o6 = api.z1.StorageKey.AutoUpdateEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 47;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 62; continue;
                    }
                case 62:
                    try {
                        o6 = api.z1.StorageKey.UpdateNotificationShowsCount;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 48;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 63:
                    try {
                        o6 = api.z1.StorageKey.UpdateViaWiFiOnly;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 49;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 64; continue;
                    }
                case 64:
                    try {
                        o6 = api.z1.StorageKey.UpdateChannel;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 50;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 65; continue;
                    }
                case 65:
                    try {
                        o6 = api.z1.StorageKey.DeveloperName;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 51;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 66; continue;
                    }
                case 66:
                    try {
                        o6 = api.z1.StorageKey.FilterRequestsTypes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 52;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 67; continue;
                    }
                case 67:
                    try {
                        o6 = api.z1.StorageKey.FilterRequestsOrigins;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 53;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 68; continue;
                    }
                case 68:
                    try {
                        o6 = api.z1.StorageKey.FilterEventTypes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 54;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 69; continue;
                    }
                case 69:
                    try {
                        o6 = api.z1.StorageKey.FilterResourceTypes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 55;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 70; continue;
                    }
                case 70:
                    try {
                        o6 = api.z1.StorageKey.FilterApps;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 56;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 71; continue;
                    }
                case 71:
                    try {
                        o6 = api.z1.StorageKey.FilterCompanies;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 57;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 72; continue;
                    }
                case 72:
                    try {
                        o6 = api.z1.StorageKey.ShowUniqueUrlsOnly;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 58;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 73; continue;
                    }
                case 73:
                    try {
                        o6 = api.z1.StorageKey.BrowsingSecurityRecommendedUpdateTime;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 59;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 74; continue;
                    }
                case 74:
                    try {
                        o6 = api.z1.StorageKey.CRLiteRecommendedUpdateTime;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 60;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 75; continue;
                    }
                case 75:
                    try {
                        o6 = api.z1.StorageKey.PreferredServersByUser;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 61;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 76:
                    try {
                        o6 = api.z1.StorageKey.IntegrationEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 62;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 77; continue;
                    }
                case 77:
                    try {
                        o6 = api.z1.StorageKey.RemovedHtmlLogEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 63;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 78; continue;
                    }
                case 78:
                    try {
                        o6 = api.z1.StorageKey.ScriptletsDebuggingEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 64;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 79; continue;
                    }
                case 79:
                    try {
                        o6 = api.z1.StorageKey.WhatsNewDialogShownLastVersion;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 65;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 80; continue;
                    }
                case 80:
                    try {
                        o6 = api.z1.StorageKey.EnableUpstreamsValidation;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 66;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 81; continue;
                    }
                case 81:
                    try {
                        o6 = api.z1.StorageKey.ProcessedFiltersUpdatesProblemsSnacks;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 67;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 82; continue;
                    }
                case 82:
                    try {
                        o6 = api.z1.StorageKey.HiddenHomeCards;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 68;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 83; continue;
                    }
                case 83:
                    try {
                        o6 = api.z1.StorageKey.ApplicableHomeCardIds;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 69;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 84; continue;
                    }
                case 84:
                    try {
                        o6 = api.z1.StorageKey.ShownHomeStoryCards;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 70;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 85; continue;
                    }
                case 85:
                    try {
                        o6 = api.z1.StorageKey.ShowDeveloperToolsOnHomeScreen;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 71;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 86:
                    try {
                        o6 = api.z1.StorageKey.DisableYoutubePlayer;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 72;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 87; continue;
                    }
                case 87:
                    try {
                        o6 = api.z1.StorageKey.AnnoyanceFilterIdsWithConsentApproved;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 73;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 88; continue;
                    }
                case 88:
                    try {
                        o6 = api.z1.StorageKey.SynchronizationLastTime;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 74;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 89; continue;
                    }
                case 89:
                    try {
                        o6 = api.z1.StorageKey.LocalizationUpdateCounter;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 75;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 90:
                    try {
                        o6 = api.z1.StorageKey.DnsLocalizationUpdateCounter;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 76;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 91; continue;
                    }
                case 91:
                    try {
                        o6 = api.z1.StorageKey.BrowserDefaultDialogWasShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 77;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 92; continue;
                    }
                case 92:
                    try {
                        o6 = api.z1.StorageKey.SearchSuggestionsEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 78;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 93; continue;
                    }
                case 93:
                    try {
                        o6 = api.z1.StorageKey.EnabledSearchSuggestionsDialogWasShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 79;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 94; continue;
                    }
                case 94:
                    try {
                        o6 = api.z1.StorageKey.CreateShortcutDialogWasShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 80;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 95:
                    try {
                        o6 = api.z1.StorageKey.CountOfOpeningPrivateBrowser;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 81;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 96; continue;
                    }
                case 96:
                    try {
                        o6 = api.z1.StorageKey.CanShowCreateShortcutXiaomiDialog;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 82;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 97; continue;
                    }
                case 97:
                    try {
                        o6 = api.z1.StorageKey.SearchEngine;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 83;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 98; continue;
                    }
                case 98:
                    try {
                        o6 = api.z1.StorageKey.DisableIntegration;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 84;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 99; continue;
                    }
                case 99:
                    try {
                        o6 = api.z1.StorageKey.EventsSyntheticId;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 85;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 100; continue;
                    }
                case 100:
                    try {
                        o6 = api.z1.StorageKey.DeviceFallbackId;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 86;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 101; continue;
                    }
                case 101:
                    try {
                        o6 = api.z1.StorageKey.FirstOpenTimeInMs;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 87;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 102; continue;
                    }
                case 102:
                    try {
                        o6 = api.z1.StorageKey.CustomTelemetryUrl;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 88;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 103; continue;
                    }
                case 103:
                    try {
                        o6 = api.z1.StorageKey.MigrationOutcomeSucceeded;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 89;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 104; continue;
                    }
                case 104:
                    try {
                        o6 = api.z1.StorageKey.NotificationsDialogShouldBeShown;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 90;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 105; continue;
                    }
                case 105:
                    try {
                        o6 = api.z1.StorageKey.DisableSecurityRelatedFeatures;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 91;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 106; continue;
                    }
                case 106:
                    try {
                        o6 = api.z1.StorageKey.DisablePauseProtection;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 92;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 107; continue;
                    }
                case 107:
                    try {
                        o6 = api.z1.StorageKey.SimplifiedUiMode;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 93;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 108; continue;
                    }
                case 108:
                    try {
                        o6 = api.z1.StorageKey.UpdateBadgeActive;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 94;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 109; continue;
                    }
                case 109:
                    try {
                        o6 = api.z1.StorageKey.LanguageAgreedWithSystem;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 95;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 110; continue;
                    }
                case 110:
                    try {
                        o6 = api.z1.StorageKey.LastSeenUpdateVersion;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 96;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 111; continue;
                    }
                case 111:
                    try {
                        o6 = api.z1.StorageKey.VpnRevocationRecoveryDelay;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 97;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 112; continue;
                    }
                case 112:
                    try {
                        o6 = api.z1.StorageKey.VpnRevocationRecoveryRescheduleDelay;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 98;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 113; continue;
                    }
                case 113:
                    try {
                        o6 = api.z1.StorageKey.PauseProtectionDuration;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 99;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 114; continue;
                    }
                case 114:
                    try {
                        o6 = api.z1.StorageKey.FirewallEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 100;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 115; continue;
                    }
                case 115:
                    try {
                        o6 = api.z1.StorageKey.FirewallGlobalRuleEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 101;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 116; continue;
                    }
                case 116:
                    try {
                        o6 = api.z1.StorageKey.FirewallCustomRulesEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 102;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 117; continue;
                    }
                case 117:
                    try {
                        o6 = api.z1.StorageKey.FirewallGlobalRule;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 103;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 118; continue;
                    }
                case 118:
                    try {
                        o6 = api.z1.StorageKey.FirewallNotificationsEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 104;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 119; continue;
                    }
                case 119:
                    try {
                        o6 = api.z1.StorageKey.FirewallCustomRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 105;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 120; continue;
                    }
                case 120:
                    try {
                        o6 = api.z1.StorageKey.FirewallNotificationRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 106;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 121; continue;
                    }
                case 121:
                    try {
                        o6 = api.z1.StorageKey.ReconfigureAutoProxyOnNetworkChange;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 107;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 122; continue;
                    }
                case 122:
                    try {
                        o6 = api.z1.StorageKey.ShowToastAfterProtectionRestart;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 108;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 123; continue;
                    }
                case 123:
                    try {
                        o6 = api.z1.StorageKey.ProxyPort;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 109;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 124:
                    try {
                        o6 = api.z1.StorageKey.PlusCachedState;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 110;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 125; continue;
                    }
                case 125:
                    try {
                        o6 = api.z1.StorageKey.FilteringQuality;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 111;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 126; continue;
                    }
                case 126:
                    try {
                        o6 = api.z1.StorageKey.RoutingMode;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 112;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 127; continue;
                    }
                case 127:
                    try {
                        o6 = api.z1.StorageKey.WritePcap;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 113;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 128; continue;
                    }
                case 128:
                    try {
                        o6 = api.z1.StorageKey.FiltersList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 114;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 129; continue;
                    }
                case 129:
                    try {
                        o6 = api.z1.StorageKey.FiltersMeta;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 115;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 130; continue;
                    }
                case 130:
                    try {
                        o6 = api.z1.StorageKey.UserFilterEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 116;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 131; continue;
                    }
                case 131:
                    try {
                        o6 = api.z1.StorageKey.AllUserFilterRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 117;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 132; continue;
                    }
                case 132:
                    try {
                        o6 = api.z1.StorageKey.DisabledUserFilterRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 118;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 133; continue;
                    }
                case 133:
                    try {
                        o6 = api.z1.StorageKey.AllowListEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 119;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 134; continue;
                    }
                case 134:
                    try {
                        o6 = api.z1.StorageKey.AllAllowListRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 120;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 135; continue;
                    }
                case 135:
                    try {
                        o6 = api.z1.StorageKey.DisabledAllowListRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 121;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 136; continue;
                    }
                case 136:
                    try {
                        o6 = api.z1.StorageKey.AdBlockingEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 122;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 137; continue;
                    }
                case 137:
                    try {
                        o6 = api.z1.StorageKey.AnnoyancesEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 123;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 138; continue;
                    }
                case 138:
                    try {
                        o6 = api.z1.StorageKey.BrowsingSecurityEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 124;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 139; continue;
                    }
                case 139:
                    try {
                        o6 = api.z1.StorageKey.LanguageSpecificAdBlockingEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 125;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 140; continue;
                    }
                case 140:
                    try {
                        o6 = api.z1.StorageKey.FilteringPermissionsList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 126;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 141; continue;
                    }
                case 141:
                    try {
                        o6 = api.z1.StorageKey.StealthModeEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 127;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 142; continue;
                    }
                case 142:
                    try {
                        o6 = api.z1.StorageKey.SelfDestructingFirstPartyCookie;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 128;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 143; continue;
                    }
                case 143:
                    try {
                        o6 = api.z1.StorageKey.FirstPartyCookieValue;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 129;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 144; continue;
                    }
                case 144:
                    try {
                        o6 = api.z1.StorageKey.SelfDestructingThirdPartyCookie;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 130;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 145; continue;
                    }
                case 145:
                    try {
                        o6 = api.z1.StorageKey.ThirdPartyCookieValue;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 131;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 146; continue;
                    }
                case 146:
                    try {
                        o6 = api.z1.StorageKey.HideUserAgent;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 132;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 147; continue;
                    }
                case 147:
                    try {
                        o6 = api.z1.StorageKey.CustomUserAgent;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 133;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 148; continue;
                    }
                case 148:
                    try {
                        o6 = api.z1.StorageKey.HideIpAddress;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 134;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 149; continue;
                    }
                case 149:
                    try {
                        o6 = api.z1.StorageKey.CustomIpAddress;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 135;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 150; continue;
                    }
                case 150:
                    try {
                        o6 = api.z1.StorageKey.HideRefererFromThirdParties;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 136;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 151; continue;
                    }
                case 151:
                    try {
                        o6 = api.z1.StorageKey.CustomReferer;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 137;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 152; continue;
                    }
                case 152:
                    try {
                        o6 = api.z1.StorageKey.BlockLocation;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 138;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 153; continue;
                    }
                case 153:
                    try {
                        o6 = api.z1.StorageKey.BlockPushApi;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 139;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 154; continue;
                    }
                case 154:
                    try {
                        o6 = api.z1.StorageKey.BlockWebRtc;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 140;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 155; continue;
                    }
                case 155:
                    try {
                        o6 = api.z1.StorageKey.DisableThirdPartyRequestsAuthorization;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 141;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 156; continue;
                    }
                case 156:
                    try {
                        o6 = api.z1.StorageKey.DisableCacheForThirdPartyRequests;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 142;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 157; continue;
                    }
                case 157:
                    try {
                        o6 = api.z1.StorageKey.RemoveXClientDataHeader;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 143;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 158; continue;
                    }
                case 158:
                    try {
                        o6 = api.z1.StorageKey.ProtectFromDpi;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 144;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 159:
                    try {
                        o6 = api.z1.StorageKey.ClientHelloSplitFragmentEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 145;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 160; continue;
                    }
                case 160:
                    try {
                        o6 = api.z1.StorageKey.ClientHelloSplitFragmentSize;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 146;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 161; continue;
                    }
                case 161:
                    try {
                        o6 = api.z1.StorageKey.ClientHelloSplitStrategy;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 147;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 162; continue;
                    }
                case 162:
                    try {
                        o6 = api.z1.StorageKey.HttpSplitFragmentEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 148;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 163; continue;
                    }
                case 163:
                    try {
                        o6 = api.z1.StorageKey.HttpSplitFragmentSize;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 149;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 164; continue;
                    }
                case 164:
                    try {
                        o6 = api.z1.StorageKey.SplitDelayMs;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 150;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 165; continue;
                    }
                case 165:
                    try {
                        o6 = api.z1.StorageKey.HttpSpaceJuggling;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 151;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 166; continue;
                    }
                case 166:
                    try {
                        o6 = api.z1.StorageKey.IncreaseFirstPacketSize;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 152;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 167; continue;
                    }
                case 167:
                    try {
                        o6 = api.z1.StorageKey.SendDoNotTrackSignals;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 153;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 168; continue;
                    }
                case 168:
                    try {
                        o6 = api.z1.StorageKey.HideSearchQuery;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 154;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 169; continue;
                    }
                case 169:
                    try {
                        o6 = api.z1.StorageKey.HttpsFilteringEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 155;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 170; continue;
                    }
                case 170:
                    try {
                        o6 = api.z1.StorageKey.CertKeyPairInPem;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 156;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 171; continue;
                    }
                case 171:
                    try {
                        o6 = api.z1.StorageKey.SecondaryCertKeyPairInPem;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 157;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 172; continue;
                    }
                case 172:
                    try {
                        o6 = api.z1.StorageKey.FilterWithEvCertificate;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 158;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 173; continue;
                    }
                case 173:
                    try {
                        o6 = api.z1.StorageKey.HttpsFilteringMode;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 159;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 174; continue;
                    }
                case 174:
                    try {
                        o6 = api.z1.StorageKey.HttpsAllowlistEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 160;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 175; continue;
                    }
                case 175:
                    try {
                        o6 = api.z1.StorageKey.HttpsBlocklistEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 161;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 176; continue;
                    }
                case 176:
                    try {
                        o6 = api.z1.StorageKey.HttpsAllowList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 162;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 177; continue;
                    }
                case 177:
                    try {
                        o6 = api.z1.StorageKey.HttpsBlockList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 163;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 178; continue;
                    }
                case 178:
                    try {
                        o6 = api.z1.StorageKey.DisabledHttpsBlocklistRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 164;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 179; continue;
                    }
                case 179:
                    try {
                        o6 = api.z1.StorageKey.ExcludedSubdomainsHttpsAllowlistRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 165;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 180; continue;
                    }
                case 180:
                    try {
                        o6 = api.z1.StorageKey.ExcludedSubdomainsHttpsBlocklistRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 166;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 181; continue;
                    }
                case 181:
                    try {
                        o6 = api.z1.StorageKey.DeletedHttpsAllowlistDefaultRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 167;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 182; continue;
                    }
                case 182:
                    try {
                        o6 = api.z1.StorageKey.DisabledHttpsAllowlistDefaultRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 168;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 183; continue;
                    }
                case 183:
                    try {
                        o6 = api.z1.StorageKey.HttpsAllowlistCustomRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 169;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 184; continue;
                    }
                case 184:
                    try {
                        o6 = api.z1.StorageKey.DisabledHttpsAllowlistCustomRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 170;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 185; continue;
                    }
                case 185:
                    try {
                        o6 = api.z1.StorageKey.WriteHAR;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 171;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 186; continue;
                    }
                case 186:
                    try {
                        o6 = api.z1.StorageKey.OutboundProxyEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 172;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 187; continue;
                    }
                case 187:
                    try {
                        o6 = api.z1.StorageKey.Proxies;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 173;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 188; continue;
                    }
                case 188:
                    try {
                        o6 = api.z1.StorageKey.SelectedProxyId;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 174;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 189; continue;
                    }
                case 189:
                    try {
                        o6 = api.z1.StorageKey.PortRanges;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 175;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 190; continue;
                    }
                case 190:
                    try {
                        o6 = api.z1.StorageKey.ExcludedPackagesAndUids;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 176;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 191; continue;
                    }
                case 191:
                    try {
                        o6 = api.z1.StorageKey.QuicBypassPackages;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 177;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 192; continue;
                    }
                case 192:
                    try {
                        o6 = api.z1.StorageKey.Mtu;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 178;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 193; continue;
                    }
                case 193:
                    try {
                        o6 = api.z1.StorageKey.IPv4Address;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 179;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 194; continue;
                    }
                case 194:
                    try {
                        o6 = api.z1.StorageKey.ExcludedIPv4Routes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 180;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 195; continue;
                    }
                case 195:
                    try {
                        o6 = api.z1.StorageKey.IncludeGateway;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 181;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 196; continue;
                    }
                case 196:
                    try {
                        o6 = api.z1.StorageKey.ForceIPv4DefaultRoute;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 182;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 197; continue;
                    }
                case 197:
                    try {
                        o6 = api.z1.StorageKey.ForceIPv4ComplexRoute;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 183;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 198; continue;
                    }
                case 198:
                    try {
                        o6 = api.z1.StorageKey.IPv6Address;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 184;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 199; continue;
                    }
                case 199:
                    try {
                        o6 = api.z1.StorageKey.IPv6FilteringEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 185;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 200; continue;
                    }
                case 200:
                    try {
                        o6 = api.z1.StorageKey.ExcludedIPv6Routes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 186;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 201; continue;
                    }
                case 201:
                    try {
                        o6 = api.z1.StorageKey.TcpKeepAliveProbes;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 187;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 202; continue;
                    }
                case 202:
                    try {
                        o6 = api.z1.StorageKey.TcpKeepAliveIdleTimeSeconds;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 188;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 203; continue;
                    }
                case 203:
                    try {
                        o6 = api.z1.StorageKey.TcpKeepAliveTimeoutSeconds;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 189;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 204; continue;
                    }
                case 204:
                    try {
                        o6 = api.z1.StorageKey.DnsEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 190;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 205; continue;
                    }
                case 205:
                    try {
                        o6 = api.z1.StorageKey.DnsFilteringEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 191;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 206; continue;
                    }
                case 206:
                    try {
                        o6 = api.z1.StorageKey.SelectedDnsServerId;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 192;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 207; continue;
                    }
                case 207:
                    try {
                        o6 = api.z1.StorageKey.CustomDnsServers;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 193;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 208; continue;
                    }
                case 208:
                    try {
                        o6 = api.z1.StorageKey.DnsFallbackUpstreamsType;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 194;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 209; continue;
                    }
                case 209:
                    try {
                        o6 = api.z1.StorageKey.DnsFallbackUpstreams;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 195;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 210; continue;
                    }
                case 210:
                    try {
                        o6 = api.z1.StorageKey.DnsBootstrapUpstreamsType;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 196;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 211; continue;
                    }
                case 211:
                    try {
                        o6 = api.z1.StorageKey.DnsBootstrapUpstreams;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 197;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 212; continue;
                    }
                case 212:
                    try {
                        o6 = api.z1.StorageKey.DnsFallbackDomains;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 198;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 213; continue;
                    }
                case 213:
                    try {
                        o6 = api.z1.StorageKey.FilterSecureDnsEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 199;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 214; continue;
                    }
                case 214:
                    try {
                        o6 = api.z1.StorageKey.FilterSecureDnsType;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 200;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 215; continue;
                    }
                case 215:
                    try {
                        o6 = api.z1.StorageKey.EnableECH;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 201;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 216; continue;
                    }
                case 216:
                    try {
                        o6 = api.z1.StorageKey.Http3FilteringEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 202;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 217; continue;
                    }
                case 217:
                    try {
                        o6 = api.z1.StorageKey.EnableOSCP;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 203;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 218; continue;
                    }
                case 218:
                    try {
                        o6 = api.z1.StorageKey.DnsDetectSearchDomains;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 204;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 219; continue;
                    }
                case 219:
                    try {
                        o6 = api.z1.StorageKey.DnsAdBlockingRulesBlockingType;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 205;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 220; continue;
                    }
                case 220:
                    try {
                        o6 = api.z1.StorageKey.DnsHostsRulesBlockingType;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 206;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 221; continue;
                    }
                case 221:
                    try {
                        o6 = api.z1.StorageKey.DnsRequestTimeout;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 207;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 222; continue;
                    }
                case 222:
                    try {
                        o6 = api.z1.StorageKey.DnsFiltersList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 208;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 223; continue;
                    }
                case 223:
                    try {
                        o6 = api.z1.StorageKey.DnsFiltersMeta;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 209;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 224; continue;
                    }
                case 224:
                    try {
                        o6 = api.z1.StorageKey.DnsUserFilterEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 210;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 225; continue;
                    }
                case 225:
                    try {
                        o6 = api.z1.StorageKey.DnsUserRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 211;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 226; continue;
                    }
                case 226:
                    try {
                        o6 = api.z1.StorageKey.DnsBlockedResponseTtlSecs;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 212;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 227; continue;
                    }
                case 227:
                    try {
                        o6 = api.z1.StorageKey.DnsCustomBlockingIpv4;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 213;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 228; continue;
                    }
                case 228:
                    try {
                        o6 = api.z1.StorageKey.DnsCustomBlockingIpv6;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 214;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 229; continue;
                    }
                case 229:
                    try {
                        o6 = api.z1.StorageKey.DnsCacheSize;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 215;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 230; continue;
                    }
                case 230:
                    try {
                        o6 = api.z1.StorageKey.DnsBlockEch;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 216;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 231; continue;
                    }
                case 231:
                    try {
                        o6 = api.z1.StorageKey.DnsOutboundProxyAutomaticUpstreams;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 217;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 232; continue;
                    }
                case 232:
                    try {
                        o6 = api.z1.StorageKey.TryHttp3ForDoH;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 218;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 233; continue;
                    }
                case 233:
                    try {
                        o6 = api.z1.StorageKey.EnableServfailOnUpstreamsFailure;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 219;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 234; continue;
                    }
                case 234:
                    try {
                        o6 = api.z1.StorageKey.EnableFallbackForNonFallbackDomains;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 220;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 235; continue;
                    }
                case 235:
                    try {
                        o6 = api.z1.StorageKey.DisabledDnsUserRules;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 221;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 236; continue;
                    }
                case 236:
                    try {
                        o6 = api.z1.StorageKey.ExtensionsEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 222;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 237; continue;
                    }
                case 237:
                    try {
                        o6 = api.z1.StorageKey.OutboundProxyPermissionsList;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 223;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 238; continue;
                    }
                case 238:
                    try {
                        o6 = api.z1.StorageKey.ExtensionInfos;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 224;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 239; continue;
                    }
                case 239:
                    try {
                        o6 = api.z1.StorageKey.PostQuantumCryptographyEnabled;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 225;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 240; continue;
                    }
                case 240:
                    try {
                        o6 = api.z1.StorageKey.DnsUseSystemDnsResolverForAutomaticDns;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 226;
                        ((int[]) o0)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 241; continue;
                    }
                case 241:
                    api.T0.ProtectionManager$g.d = o0;
                    o0 = api.T0.StateInfo$d.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 242:
                    try {
                        o6 = api.T0.StateInfo$d.Stopped;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 243; continue;
                    }
                case 243:
                    try {
                        o1 = api.T0.StateInfo$d.Started;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 244; continue;
                    }
                case 244:
                    try {
                        o1 = api.T0.StateInfo$d.Paused;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 245; continue;
                    }
                case 245:
                    try {
                        o1 = api.T0.StateInfo$d.Starting;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 246; continue;
                    }
                case 246:
                    try {
                        o1 = api.T0.StateInfo$d.Restarting;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 247; continue;
                    }
                case 247:
                    api.T0.ProtectionManager$g.e = o0;
                    return;
            }
        }
    }
}
