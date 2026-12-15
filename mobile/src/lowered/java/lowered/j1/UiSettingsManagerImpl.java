package lowered.j1;

/** UiSettingsManagerImpl.kt (j1.d) */
public final class UiSettingsManagerImpl {
    /** LE1/W; */
    public Object storage;
    public boolean applicationUpdateSnackShownThisSession;

    /** <init>(LE1/W;)V */
    public static void initialize(Object self, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j1.UiSettingsManagerImpl) self).storage = storage;
        return;
    }

    /** B3()Z */
    public static int getIncompatibleVersionsDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).B3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getIncompatibleVersionsDialogWasShown();
                case 3:
                    return i0;
            }
        }
    }

    /** D()Lh0/a; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i12 = 0, i13 = 0, i14 = 0, i16 = 0, i18 = 0;
        o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsDatePeriod();
        o2 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForRequestsOnStatisticsScreen();
        o3 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
        o4 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsSortedByForApplications();
        o5 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsSortedByForCompanies();
        o6 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDnsOnStatisticsScreen();
        o7 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByOnAllDomainsStatisticsScreen();
        o8 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByOnAllSubdomainsStatisticsScreen();
        o9 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
        o10 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
        o11 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
        i12 = ((api.j1.UiSettingsManagerImpl) self).getForeverDismissedHttpsFilteringCard();
        i13 = ((api.j1.UiSettingsManagerImpl) self).getIntegrationDialogWasShown();
        i14 = ((api.j1.UiSettingsManagerImpl) self).getExitDialogShouldBeShown();
        o15 = ((api.j1.UiSettingsManagerImpl) self).getWhatsNewDialogShownLastVersion();
        o17 = ((api.j1.UiSettingsManagerImpl) self).getHiddenHomeCards();
        i16 = ((api.j1.UiSettingsManagerImpl) self).getPrivateBrowserOnboardingShouldBeShown();
        i18 = ((api.j1.UiSettingsManagerImpl) self).getShowDeveloperToolsOnHomeScreen();
        o19 = api.h0.UiSettingsImpExData.$allocate();
        o0 = o19;
        o12 = api.java.lang.Boolean.valueOf(i12);
        o13 = api.java.lang.Boolean.valueOf(i13);
        o14 = api.java.lang.Boolean.valueOf(i14);
        o16 = api.java.lang.Boolean.valueOf(i16);
        o18 = api.java.lang.Boolean.valueOf(i18);
        ((api.h0.UiSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
        return o19;
    }

    /** D1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedStatisticsSortedByForCompanies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).D1(arg1);
        return;
    }

    /** D6()V */
    public static void D6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).H0(o1);
        return;
    }

    /** E0()Z */
    public static int getShowDeveloperToolsOnHomeScreen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).E0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getDeveloperToolsOnHomeScreen();
                case 3:
                    return i0;
            }
        }
    }

    /** F2()Lcom/adguard/android/storage/DatePeriod; */
    public static Object getSelectedStatisticsDatePeriod(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).F2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getDatePeriod();
                case 2:
                    return o0;
            }
        }
    }

    /** F6(Z)V */
    public static void setPrivateBrowserOnboardingShouldBeShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).S3(oA1);
        return;
    }

    /** G7()Z */
    public static int G7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).getWhatsNewDialogShownLastVersion();
        o1 = api.j1.UiSettingsManagerImpl$a.a;
        o1 = ((api.j1.UiSettingsManagerImpl$a) o1).getWhatsNewDialogVersion();
        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** H0(Ljava/util/List;)V */
    public static void setHiddenHomeCards(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    i2 = ((api.com.adguard.android.model.Card) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    ((api.E1.UiSettingsStorage) o0).H0(o1);
                    return;
            }
        }
    }

    /** H3(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void setSelectedNetworkTypeForDataUsageOnStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).H3(arg1);
        return;
    }

    /** I3()Z */
    public static int getNotificationsDialogAlreadyShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).I3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNotificationsDialogAlreadyShown();
                case 3:
                    return i0;
            }
        }
    }

    /** I9(Z)V */
    public static void setLicenseOrTrialScreenExpiredShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).V3(oA1);
        return;
    }

    /** J2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedSortedByForDomainsOnCompanyStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).J2(arg1);
        return;
    }

    /** K()Ljava/util/List; */
    public static Object getApplicableHomeCardIds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).K();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.com.adguard.android.model.Card.Companion;
                    i5 = 2;
                    o3 = api.x5.Countable$a.ofOrNull$default(o4, i3, o1, i5, o1);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.Card.class);
                    if (o3 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 5:
                    o1 = o2;
                case 6:
                    return o1;
            }
        }
    }

    /** K1(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod; */
    public static Object K1(Object self, Object stored) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (stored != null) { block = 2; continue; }
                case 1:
                    stored = api.j1.UiSettingsManagerImpl$a.a;
                    stored = ((api.j1.UiSettingsManagerImpl$a) stored).getUndecodableTrialExpirationPeriod();
                case 2:
                    return stored;
            }
        }
    }

    /** K3(Lz1/r;)V */
    public static void setTrialExpirationNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).K3(arg1);
        return;
    }

    /** K6(Z)V */
    public static void setBackgroundActivityCardShouldBeShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).U3(oA1);
        return;
    }

    /** L0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void setSelectedNetworkTypeForDnsOnStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).L0(arg1);
        return;
    }

    /** M()Lcom/adguard/android/storage/PromoNotification; */
    public static Object getPromoNotification(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).T3();
                    i1 = (o0 instanceof api.e4.DecodedValue$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.e4.DecodedValue$b.class);
                    o0 = ((api.e4.DecodedValue$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.PromoNotification.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.e4.DecodedValue$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getUndecodablePromoNotification();
                    block = 6; continue;
                case 4:
                    o1 = api.e4.DecodedValue$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** M5(Z)V */
    public static void setPromoScreenShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).W3(oA1);
        return;
    }

    /** N0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedSortedByOnAllSubdomainsStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).N0(arg1);
        return;
    }

    /** P6()V */
    public static void P6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).U3(o1);
        return;
    }

    /** Pa()V */
    public static void Pa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).T(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).J2(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).y(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).Z0(o1);
        return;
    }

    /** Q2()Z */
    public static int getPrivateBrowserOnboardingShouldBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).Q2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getPrivateBrowserOnboardingShouldBeShown();
                case 3:
                    return i0;
            }
        }
    }

    /** R0()Ljava/lang/String; */
    public static Object getWhatsNewDialogShownLastVersion(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).N3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getWhatsNewDialogVersion();
                case 2:
                    return o0;
            }
        }
    }

    /** S(Lcom/adguard/android/storage/PromoNotification;)V */
    public static void setPromoNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).S(arg1);
        return;
    }

    /** T(Lcom/adguard/android/storage/DatePeriod;)V */
    public static void setSelectedStatisticsDatePeriod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).T(arg1);
        return;
    }

    /** U0(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod; */
    public static Object U0(Object self, Object stored) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (stored != null) { block = 2; continue; }
                case 1:
                    stored = api.j1.UiSettingsManagerImpl$a.a;
                    stored = ((api.j1.UiSettingsManagerImpl$a) stored).getUndecodableLicenseExpirationPeriod();
                case 2:
                    return stored;
            }
        }
    }

    /** U1(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedStatisticsSortedByForApplications(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).U1(arg1);
        return;
    }

    /** U4(Z)V */
    public static void setShowDeveloperToolsOnHomeScreen(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).Y3(oA1);
        return;
    }

    /** V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getSelectedNetworkTypeForDataUsageOnStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).V1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNetworkTypeForUI();
                case 2:
                    return o0;
            }
        }
    }

    /** W9()V */
    public static void W9(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j1.UiSettingsManagerImpl$a.a;
        o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getWhatsNewDialogVersion();
        ((api.j1.UiSettingsManagerImpl) self).setWhatsNewDialogShownLastVersion(o0);
        return;
    }

    /** Wa()V */
    public static void Wa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).M3(o1);
        return;
    }

    /** X2()Ljava/util/Set; */
    public static Object getProcessedFiltersUpdatesProblemsSnacks(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).X2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getProcessedFiltersUpdatesProblemsSnacks();
                case 2:
                    return o0;
            }
        }
    }

    /** X6(Z)V */
    public static void setIncompatibleVersionsDialogWasShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).X3(oA1);
        return;
    }

    /** Y()Z */
    public static int getLicenseOrTrialScreenExpiredShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).Y();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getLicenseOrTrialScreenExpiredShown();
                case 3:
                    return i0;
            }
        }
    }

    /** Y0()Z */
    public static int getPromoScreenShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).Y0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getPromoScreenShown();
                case 3:
                    return i0;
            }
        }
    }

    /** Y5()V */
    public static void Y5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).Z3(o1);
        return;
    }

    /** Z(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void setSelectedNetworkTypeForRequestsOnStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).Z(arg1);
        return;
    }

    /** Z0(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void setSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).Z0(arg1);
        return;
    }

    /** a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedSortedByOnAllDomainsStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).a1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** a7(Z)V */
    public static void setExitDialogShouldBeShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).Z3(oA1);
        return;
    }

    /** c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).c0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNetworkTypeForUI();
                case 2:
                    return o0;
            }
        }
    }

    /** c2(Z)V */
    public static void setForeverDismissedHttpsFilteringCard(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).M3(oA1);
        return;
    }

    /** d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedStatisticsSortedByForCompanies(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).d1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** d3()Lz1/b; */
    public static Object getCallToBuyLicenseNotification(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        o0 = ((api.E1.UiSettingsStorage) o0).d3();
        return o0;
    }

    /** db(Z)V */
    public static void setApplicationUpdateSnackShownThisSession(Object self, int arg1) throws Throwable {
        ((api.j1.UiSettingsManagerImpl) self).applicationUpdateSnackShownThisSession = arg1;
        return;
    }

    /** e0()Z */
    public static int getForeverDismissedHttpsFilteringCard(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).e0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getForeverDismissedHttpsFilteringCard();
                case 3:
                    return i0;
            }
        }
    }

    /** e2(Ljava/lang/String;)V */
    public static void setWhatsNewDialogShownLastVersion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).a4(arg1);
        return;
    }

    /** ea()V */
    public static void ea(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.j1.UiSettingsManagerImpl$a.a;
        i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getDeveloperToolsOnHomeScreen();
        ((api.j1.UiSettingsManagerImpl) self).setShowDeveloperToolsOnHomeScreen(i0);
        return;
    }

    /** h9(Z)V */
    public static void setNotificationsDialogShouldBeShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).Q3(oA1);
        return;
    }

    /** ha(Z)V */
    public static void setIntegrationDialogWasShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).O3(oA1);
        return;
    }

    /** i()Z */
    public static int getNotificationsDialogShouldBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).i();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNotificationsDialogShouldBeShown();
                case 3:
                    return i0;
            }
        }
    }

    /** i6()V */
    public static void i6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).Q3(o1);
        return;
    }

    /** k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedSortedByOnAllSubdomainsStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).k3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** l0()Z */
    public static int getIntegrationDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).l0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getIntegrationDialogWasShown();
                case 3:
                    return i0;
            }
        }
    }

    /** n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedSortedByForDomainsOnCompanyStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).n();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** n2(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedSortedByOnAllDomainsStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).n2(arg1);
        return;
    }

    /** n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getSelectedNetworkTypeForRequestsOnStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).n3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNetworkTypeForUI();
                case 2:
                    return o0;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h0.UiSettingsImpExData.class);
        ((api.j1.UiSettingsManagerImpl) self).z(arg1);
        return;
    }

    /** p3()Z */
    public static int getExitDialogShouldBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).p3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getExitDialogShouldBeShown();
                case 3:
                    return i0;
            }
        }
    }

    /** q()Lz1/j; */
    public static Object getLicenseExpirationNotification(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o1 = ((api.E1.UiSettingsStorage) o0).q();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.z1.LicenseExpirationNotification) o1).d();
                    o2 = ((api.j1.UiSettingsManagerImpl) self).U0(o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o0 = api.z1.LicenseExpirationNotification.b(o1, o2, l3, i5, o6);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getSelectedNetworkTypeForDnsOnStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).q0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getNetworkTypeForUI();
                case 2:
                    return o0;
            }
        }
    }

    /** q1(Ljava/util/Set;)V */
    public static void setProcessedFiltersUpdatesProblemsSnacks(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).q1(arg1);
        return;
    }

    /** r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedSortedByForApplicationsOnCompanyStatisticsScreen(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** r3()Z */
    public static int getBackgroundActivityCardShouldBeShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).r3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    i0 = ((api.j1.UiSettingsManagerImpl$a) o0).getBackgroundActivityCardShouldBeShown();
                case 3:
                    return i0;
            }
        }
    }

    /** s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getSelectedStatisticsSortedByForApplications(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).s();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o0 = ((api.j1.UiSettingsManagerImpl$a) o0).getGroupedStatisticsSortedBy();
                case 2:
                    return o0;
            }
        }
    }

    /** s2(Ljava/util/List;)V */
    public static void setApplicableHomeCardIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    i2 = ((api.com.adguard.android.model.Card) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.E1.UiSettingsStorage) o0).s2(o1);
                    return;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).D();
        return o0;
    }

    /** t1()Lz1/r; */
    public static Object getTrialExpirationNotification(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o1 = ((api.E1.UiSettingsStorage) o0).t1();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.z1.TrialExpirationNotification) o1).d();
                    o2 = ((api.j1.UiSettingsManagerImpl) self).K1(o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o0 = api.z1.TrialExpirationNotification.b(o1, o2, l3, i5, o6);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** t5(Z)V */
    public static void setNotificationsDialogAlreadyShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.UiSettingsStorage) o0).L3(oA1);
        return;
    }

    /** u1(Lz1/b;)V */
    public static void setCallToBuyLicenseNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).u1(arg1);
        return;
    }

    /** u6()V */
    public static void u6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.UiSettingsStorage) o0).U1(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).D1(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).Z(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).L0(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).H3(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).n2(o1);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).N0(o1);
        return;
    }

    /** vb()Z */
    public static int getApplicationUpdateSnackShownThisSession(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j1.UiSettingsManagerImpl) self).applicationUpdateSnackShownThisSession;
        return i0;
    }

    /** y(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void setSelectedSortedByForApplicationsOnCompanyStatisticsScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).y(arg1);
        return;
    }

    /** z(Lh0/a;)V */
    public static void z(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedStatisticsDatePeriod();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsDatePeriod();
                    if (o1 == o0) { block = 3; continue; }
                case 2:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedStatisticsDatePeriod(o0);
                case 3:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedNetworkTypeForRequestsOnStatisticsScreen();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForRequestsOnStatisticsScreen();
                    if (o1 == o0) { block = 6; continue; }
                case 5:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedNetworkTypeForRequestsOnStatisticsScreen(o0);
                case 6:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedNetworkTypeForDataUsageOnStatisticsScreen(o0);
                case 9:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedStatisticsSortedByForApplications();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsSortedByForApplications();
                    if (o1 == o0) { block = 12; continue; }
                case 11:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedStatisticsSortedByForApplications(o0);
                case 12:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedStatisticsSortedByForCompanies();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedStatisticsSortedByForCompanies();
                    if (o1 == o0) { block = 15; continue; }
                case 14:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedStatisticsSortedByForCompanies(o0);
                case 15:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedNetworkTypeForDnsOnStatisticsScreen();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDnsOnStatisticsScreen();
                    if (o1 == o0) { block = 18; continue; }
                case 17:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedNetworkTypeForDnsOnStatisticsScreen(o0);
                case 18:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedSortedByOnAllDomainsStatisticsScreen();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByOnAllDomainsStatisticsScreen();
                    if (o1 == o0) { block = 21; continue; }
                case 20:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedSortedByOnAllDomainsStatisticsScreen(o0);
                case 21:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedSortedByOnAllSubdomainsStatisticsScreen();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByOnAllSubdomainsStatisticsScreen();
                    if (o1 == o0) { block = 24; continue; }
                case 23:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedSortedByOnAllSubdomainsStatisticsScreen(o0);
                case 24:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
                    if (o1 == o0) { block = 27; continue; }
                case 26:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedSortedByForDomainsOnCompanyStatisticsScreen(o0);
                case 27:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
                    if (o1 == o0) { block = 30; continue; }
                case 29:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedSortedByForApplicationsOnCompanyStatisticsScreen(o0);
                case 30:
                    o0 = ((api.h0.UiSettingsImpExData) params).getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
                    if (o1 == o0) { block = 33; continue; }
                case 32:
                    ((api.j1.UiSettingsManagerImpl) self).setSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen(o0);
                case 33:
                    o0 = ((api.h0.UiSettingsImpExData) params).getForeverDismissedHttpsFilteringSnackbar();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.j1.UiSettingsManagerImpl) self).getForeverDismissedHttpsFilteringCard();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.j1.UiSettingsManagerImpl) self).setForeverDismissedHttpsFilteringCard(i0);
                case 36:
                    o0 = ((api.h0.UiSettingsImpExData) params).getIntegrationDialogWasShown();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.j1.UiSettingsManagerImpl) self).getIntegrationDialogWasShown();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.j1.UiSettingsManagerImpl) self).setIntegrationDialogWasShown(i0);
                case 39:
                    o0 = ((api.h0.UiSettingsImpExData) params).getExitDialogShouldBeShown();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.j1.UiSettingsManagerImpl) self).getExitDialogShouldBeShown();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.j1.UiSettingsManagerImpl) self).setExitDialogShouldBeShown(i0);
                case 42:
                    o0 = ((api.h0.UiSettingsImpExData) params).getWhatsNewDialogShownLastVersion();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getWhatsNewDialogShownLastVersion();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 45; continue; }
                case 44:
                    ((api.j1.UiSettingsManagerImpl) self).setWhatsNewDialogShownLastVersion(o0);
                case 45:
                    o0 = ((api.h0.UiSettingsImpExData) params).getHiddenHomeCards();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    o1 = ((api.j1.UiSettingsManagerImpl) self).getHiddenHomeCards();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 48; continue; }
                case 47:
                    ((api.j1.UiSettingsManagerImpl) self).setHiddenHomeCards(o0);
                case 48:
                    o0 = ((api.h0.UiSettingsImpExData) params).getPrivateBrowserOnboardingShouldBeShown();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.j1.UiSettingsManagerImpl) self).getPrivateBrowserOnboardingShouldBeShown();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.j1.UiSettingsManagerImpl) self).setPrivateBrowserOnboardingShouldBeShown(i0);
                case 51:
                    params = ((api.h0.UiSettingsImpExData) params).getShowDeveloperToolsOnHomeScreen();
                    if (params == null) { block = 54; continue; }
                case 52:
                    iA1 = ((api.java.lang.Boolean) params).booleanValue();
                    i0 = ((api.j1.UiSettingsManagerImpl) self).getShowDeveloperToolsOnHomeScreen();
                    if (i0 == iA1) { block = 54; continue; }
                case 53:
                    ((api.j1.UiSettingsManagerImpl) self).setShowDeveloperToolsOnHomeScreen(iA1);
                case 54:
                    return;
            }
        }
    }

    /** z1()Ljava/util/List; */
    public static Object getHiddenHomeCards(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.UiSettingsStorage) o0).z1();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = api.com.adguard.android.model.Card.Companion;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o2 = api.x5.Countable$a.ofOrNull$default(o3, i2, o5, i4, o5);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 5:
                    o0 = api.j1.UiSettingsManagerImpl$a.a;
                    o1 = ((api.j1.UiSettingsManagerImpl$a) o0).getHiddenHomeCards();
                case 6:
                    return o1;
            }
        }
    }

    /** z2(Lz1/j;)V */
    public static void setLicenseExpirationNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j1.UiSettingsManagerImpl) self).storage;
        ((api.E1.UiSettingsStorage) o0).z2(arg1);
        return;
    }
}
