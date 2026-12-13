package p042E1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.PromoNotification;
import java.util.List;
import java.util.Set;
import p320e4.DecodedValue;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.TrialExpirationNotification;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.W, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001e\u0010%\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001e\u0010(\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001e\u0010+\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001e\u00101\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00104\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001e\u00107\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001e\u0010:\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010C\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001e\u0010F\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010.\"\u0004\bE\u00100R\u001e\u0010I\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R\u001e\u0010O\u001a\u0004\u0018\u00010J8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020Q0P8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u001e\u0010Z\u001a\u0004\u0018\u00010U8&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001e\u0010`\u001a\u0004\u0018\u00010[8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001e\u0010f\u001a\u0004\u0018\u00010a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010l\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010o\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bm\u0010.\"\u0004\bn\u00100R\u001e\u0010r\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010.\"\u0004\bq\u00100R\u001e\u0010u\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bs\u0010.\"\u0004\bt\u00100R$\u0010{\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010v8&@&X¦\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010~\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010v8&@&X¦\u000e¢\u0006\f\u001a\u0004\b|\u0010x\"\u0004\b}\u0010zR\u001d\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010v8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010xR!\u0010\u0083\u0001\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010.\"\u0005\b\u0082\u0001\u00100R\u0018\u0010\u0085\u0001\u001a\u0004\u0018\u00010,8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010.¨\u0006\u0086\u0001"}, m34209d2 = {"LE1/W;", "", "Lcom/adguard/android/storage/DatePeriod;", "F2", "()Lcom/adguard/android/storage/DatePeriod;", "T", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "n3", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Z", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "V1", "H3", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "s", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "U1", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "d1", "D1", "selectedStatisticsSortedByForCompanies", "q0", "L0", "selectedNetworkTypeForDnsOnStatisticsScreen", "a1", "n2", "selectedSortedByOnAllDomainsStatisticsScreen", "k3", "N0", "selectedSortedByOnAllSubdomainsStatisticsScreen", "n", "J2", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "r", "y", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "c0", "Z0", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "", "e0", "()Ljava/lang/Boolean;", "M3", "(Ljava/lang/Boolean;)V", "foreverDismissedHttpsFilteringCard", "l0", "O3", "integrationDialogWasShown", "B3", "X3", "incompatibleVersionsDialogWasShown", "p3", "Z3", "exitDialogShouldBeShown", "", "N3", "()Ljava/lang/String;", "a4", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "r3", "U3", "backgroundActivityCardShouldBeShown", "Q2", "S3", "privateBrowserOnboardingShouldBeShown", "Y0", "W3", "promoScreenShown", "Lcom/adguard/android/storage/PromoNotification;", "M", "()Lcom/adguard/android/storage/PromoNotification;", "S", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Le4/a;", "", "T3", "()Le4/a;", "storedPromoNotification", "Lz1/j;", "q", "()Lz1/j;", "z2", "(Lz1/j;)V", "licenseExpirationNotification", "Lz1/r;", "t1", "()Lz1/r;", "K3", "(Lz1/r;)V", "trialExpirationNotification", "Lz1/b;", "d3", "()Lz1/b;", "u1", "(Lz1/b;)V", "callToBuyLicenseNotification", "", "X2", "()Ljava/util/Set;", "q1", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "Y", "V3", "licenseOrTrialScreenExpiredShown", "I3", "L3", "notificationsDialogAlreadyShown", "E0", "Y3", "showDeveloperToolsOnHomeScreen", "", "z1", "()Ljava/util/List;", "H0", "(Ljava/util/List;)V", "hiddenHomeCards", "K", "s2", "applicableHomeCardIds", "R3", "hiddenHomeCardNames", IntegerTokenConverter.CONVERTER_KEY, "Q3", "notificationsDialogShouldBeShown", "P3", "migrationOutcomeSucceeded", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface UiSettingsStorage {
    /* JADX INFO: renamed from: B3 */
    Boolean mo2423B3();

    /* JADX INFO: renamed from: D1 */
    void mo2424D1(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: E0 */
    Boolean mo2425E0();

    /* JADX INFO: renamed from: F2 */
    DatePeriod mo2426F2();

    /* JADX INFO: renamed from: H0 */
    void mo2427H0(List<Integer> list);

    /* JADX INFO: renamed from: H3 */
    void mo2428H3(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: I3 */
    Boolean mo2429I3();

    /* JADX INFO: renamed from: J2 */
    void mo2430J2(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: K */
    List<Integer> mo2431K();

    /* JADX INFO: renamed from: K3 */
    void mo2432K3(TrialExpirationNotification trialExpirationNotification);

    /* JADX INFO: renamed from: L0 */
    void mo2433L0(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: L3 */
    void mo2434L3(Boolean bool);

    /* JADX INFO: renamed from: M */
    PromoNotification mo2435M();

    /* JADX INFO: renamed from: M3 */
    void mo2436M3(Boolean bool);

    /* JADX INFO: renamed from: N0 */
    void mo2437N0(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: N3 */
    String mo2438N3();

    /* JADX INFO: renamed from: O3 */
    void mo2439O3(Boolean bool);

    /* JADX INFO: renamed from: P3 */
    Boolean mo2440P3();

    /* JADX INFO: renamed from: Q2 */
    Boolean mo2441Q2();

    /* JADX INFO: renamed from: Q3 */
    void mo2442Q3(Boolean bool);

    /* JADX INFO: renamed from: R3 */
    List<String> mo2443R3();

    /* JADX INFO: renamed from: S */
    void mo2444S(PromoNotification promoNotification);

    /* JADX INFO: renamed from: S3 */
    void mo2445S3(Boolean bool);

    /* JADX INFO: renamed from: T */
    void mo2446T(DatePeriod datePeriod);

    /* JADX INFO: renamed from: T3 */
    DecodedValue<PromoNotification, Integer> mo2447T3();

    /* JADX INFO: renamed from: U1 */
    void mo2448U1(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: U3 */
    void mo2449U3(Boolean bool);

    /* JADX INFO: renamed from: V1 */
    NetworkTypeForUI mo2450V1();

    /* JADX INFO: renamed from: V3 */
    void mo2451V3(Boolean bool);

    /* JADX INFO: renamed from: W3 */
    void mo2452W3(Boolean bool);

    /* JADX INFO: renamed from: X2 */
    Set<String> mo2453X2();

    /* JADX INFO: renamed from: X3 */
    void mo2454X3(Boolean bool);

    /* JADX INFO: renamed from: Y */
    Boolean mo2455Y();

    /* JADX INFO: renamed from: Y0 */
    Boolean mo2456Y0();

    /* JADX INFO: renamed from: Y3 */
    void mo2457Y3(Boolean bool);

    /* JADX INFO: renamed from: Z */
    void mo2458Z(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: Z0 */
    void mo2459Z0(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: Z3 */
    void mo2460Z3(Boolean bool);

    /* JADX INFO: renamed from: a1 */
    GroupedStatisticsSortedBy mo2461a1();

    /* JADX INFO: renamed from: a4 */
    void mo2462a4(String str);

    /* JADX INFO: renamed from: c0 */
    NetworkTypeForUI mo2463c0();

    /* JADX INFO: renamed from: d1 */
    GroupedStatisticsSortedBy mo2464d1();

    /* JADX INFO: renamed from: d3 */
    CallToBuyLicenseNotification mo2465d3();

    /* JADX INFO: renamed from: e0 */
    Boolean mo2466e0();

    /* JADX INFO: renamed from: i */
    Boolean mo2467i();

    /* JADX INFO: renamed from: k3 */
    GroupedStatisticsSortedBy mo2468k3();

    /* JADX INFO: renamed from: l0 */
    Boolean mo2469l0();

    /* JADX INFO: renamed from: n */
    GroupedStatisticsSortedBy mo2470n();

    /* JADX INFO: renamed from: n2 */
    void mo2471n2(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: n3 */
    NetworkTypeForUI mo2472n3();

    /* JADX INFO: renamed from: p3 */
    Boolean mo2473p3();

    /* JADX INFO: renamed from: q */
    LicenseExpirationNotification mo2474q();

    /* JADX INFO: renamed from: q0 */
    NetworkTypeForUI mo2475q0();

    /* JADX INFO: renamed from: q1 */
    void mo2476q1(Set<String> set);

    /* JADX INFO: renamed from: r */
    GroupedStatisticsSortedBy mo2477r();

    /* JADX INFO: renamed from: r3 */
    Boolean mo2478r3();

    /* JADX INFO: renamed from: s */
    GroupedStatisticsSortedBy mo2479s();

    /* JADX INFO: renamed from: s2 */
    void mo2480s2(List<Integer> list);

    /* JADX INFO: renamed from: t1 */
    TrialExpirationNotification mo2481t1();

    /* JADX INFO: renamed from: u1 */
    void mo2482u1(CallToBuyLicenseNotification callToBuyLicenseNotification);

    /* JADX INFO: renamed from: y */
    void mo2483y(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: z1 */
    List<Integer> mo2484z1();

    /* JADX INFO: renamed from: z2 */
    void mo2485z2(LicenseExpirationNotification licenseExpirationNotification);
}
