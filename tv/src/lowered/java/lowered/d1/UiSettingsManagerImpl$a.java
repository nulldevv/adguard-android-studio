package lowered.d1;

/** UiSettingsManagerImpl.kt (d1.d$a) */
public final class UiSettingsManagerImpl$a {
    /** Ld1/d$a; */
    public static Object a;
    /** Lcom/adguard/android/storage/DatePeriod; */
    public static Object datePeriod;
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object networkTypeForUI;
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object groupedStatisticsSortedBy;
    /** Lcom/adguard/android/storage/PromoNotification; */
    public static Object undecodablePromoNotification;
    /** Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object undecodableLicenseExpirationPeriod;
    /** Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object undecodableTrialExpirationPeriod;
    public static boolean foreverDismissedHttpsFilteringCard;
    public static boolean integrationDialogWasShown;
    public static boolean exitDialogShouldBeShown;
    public static boolean backgroundActivityCardShouldBeShown;
    public static boolean privateBrowserOnboardingShouldBeShown;
    /** Ljava/util/List; */
    public static Object hiddenHomeCards;
    /** Ljava/util/Set; */
    public static Object processedFiltersUpdatesProblemsSnacks;
    public static boolean developerToolsOnHomeScreen;
    public static String whatsNewDialogVersion;
    public static boolean notificationsDialogShouldBeShown;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.d1.UiSettingsManagerImpl$a.$allocate();
        ((api.d1.UiSettingsManagerImpl$a) o0).$init();
        api.d1.UiSettingsManagerImpl$a.a = o0;
        o0 = api.com.adguard.android.storage.DatePeriod.AllTime;
        api.d1.UiSettingsManagerImpl$a.datePeriod = o0;
        o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Any;
        api.d1.UiSettingsManagerImpl$a.networkTypeForUI = o0;
        o0 = api.com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.MostBlocked;
        api.d1.UiSettingsManagerImpl$a.groupedStatisticsSortedBy = o0;
        o0 = api.com.adguard.android.storage.PromoNotification.FirstDay;
        api.d1.UiSettingsManagerImpl$a.undecodablePromoNotification = o0;
        o0 = api.com.adguard.android.storage.LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;
        api.d1.UiSettingsManagerImpl$a.undecodableLicenseExpirationPeriod = o0;
        o0 = api.com.adguard.android.storage.TrialExpirationPeriod.ThreeDaysBeforeExpiration;
        api.d1.UiSettingsManagerImpl$a.undecodableTrialExpirationPeriod = o0;
        i0 = 1;
        api.d1.UiSettingsManagerImpl$a.exitDialogShouldBeShown = i0;
        api.d1.UiSettingsManagerImpl$a.backgroundActivityCardShouldBeShown = i0;
        api.d1.UiSettingsManagerImpl$a.privateBrowserOnboardingShouldBeShown = i0;
        o1 = api.n6.q.m();
        api.d1.UiSettingsManagerImpl$a.hiddenHomeCards = o1;
        o1 = api.n6.V.d();
        api.d1.UiSettingsManagerImpl$a.processedFiltersUpdatesProblemsSnacks = o1;
        o1 = "4.0";
        api.d1.UiSettingsManagerImpl$a.whatsNewDialogVersion = o1;
        api.d1.UiSettingsManagerImpl$a.notificationsDialogShouldBeShown = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lcom/adguard/android/storage/DatePeriod; */
    public static Object getDatePeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.datePeriod;
        return o0;
    }

    /** b()Z */
    public static int getDeveloperToolsOnHomeScreen(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.UiSettingsManagerImpl$a.developerToolsOnHomeScreen;
        return i0;
    }

    /** c()Z */
    public static int getExitDialogShouldBeShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.UiSettingsManagerImpl$a.exitDialogShouldBeShown;
        return i0;
    }

    /** d()Z */
    public static int getForeverDismissedHttpsFilteringCard(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.UiSettingsManagerImpl$a.foreverDismissedHttpsFilteringCard;
        return i0;
    }

    /** e()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getGroupedStatisticsSortedBy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.groupedStatisticsSortedBy;
        return o0;
    }

    /** f()Ljava/util/List; */
    public static Object getHiddenHomeCards(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.hiddenHomeCards;
        return o0;
    }

    /** g()Z */
    public static int getIntegrationDialogWasShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.UiSettingsManagerImpl$a.integrationDialogWasShown;
        return i0;
    }

    /** h()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getNetworkTypeForUI(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.networkTypeForUI;
        return o0;
    }

    /** i()Z */
    public static int getPrivateBrowserOnboardingShouldBeShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.d1.UiSettingsManagerImpl$a.privateBrowserOnboardingShouldBeShown;
        return i0;
    }

    /** j()Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object getUndecodableLicenseExpirationPeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.undecodableLicenseExpirationPeriod;
        return o0;
    }

    /** k()Lcom/adguard/android/storage/PromoNotification; */
    public static Object getUndecodablePromoNotification(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.undecodablePromoNotification;
        return o0;
    }

    /** l()Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object getUndecodableTrialExpirationPeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.undecodableTrialExpirationPeriod;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object getWhatsNewDialogVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d1.UiSettingsManagerImpl$a.whatsNewDialogVersion;
        return o0;
    }
}
