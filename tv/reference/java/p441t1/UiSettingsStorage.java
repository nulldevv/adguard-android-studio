package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p269ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.PromoNotification;
import java.util.List;
import java.util.Set;
import p323h3.DecodedValue;
import p391o1.CallToBuyLicenseNotification;
import p391o1.LicenseExpirationNotification;
import p391o1.TrialExpirationNotification;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.W, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001e\u0010%\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001e\u0010(\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001e\u0010+\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001e\u00101\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00104\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001e\u00107\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001e\u0010=\u001a\u0004\u0018\u0001088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010@\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R\u001e\u0010C\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001e\u0010I\u001a\u0004\u0018\u00010D8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020K0J8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001e\u0010T\u001a\u0004\u0018\u00010O8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010Z\u001a\u0004\u0018\u00010U8&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001e\u0010`\u001a\u0004\u0018\u00010[8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010f\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001e\u0010i\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010.\"\u0004\bh\u00100R\u001e\u0010l\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bj\u0010.\"\u0004\bk\u00100R$\u0010r\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010m8&@&X¦\u000e¢\u0006\f\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010u\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010m8&@&X¦\u000e¢\u0006\f\u001a\u0004\bs\u0010o\"\u0004\bt\u0010qR\u001e\u0010x\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u0010.\"\u0004\bw\u00100R\u0016\u0010z\u001a\u0004\u0018\u00010,8&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010.¨\u0006{"}, m19802d2 = {"Lt1/W;", "", "Lcom/adguard/android/storage/DatePeriod;", "w", "()Lcom/adguard/android/storage/DatePeriod;", "setSelectedStatisticsDatePeriod", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "B", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "setSelectedNetworkTypeForRequestsOnStatisticsScreen", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "t", "setSelectedNetworkTypeForDataUsageOnStatisticsScreen", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "setSelectedStatisticsSortedByForApplications", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "r", "setSelectedStatisticsSortedByForCompanies", "selectedStatisticsSortedByForCompanies", "k", "setSelectedNetworkTypeForDnsOnStatisticsScreen", "selectedNetworkTypeForDnsOnStatisticsScreen", "p", "setSelectedSortedByOnAllDomainsStatisticsScreen", "selectedSortedByOnAllDomainsStatisticsScreen", "A", "setSelectedSortedByOnAllSubdomainsStatisticsScreen", "selectedSortedByOnAllSubdomainsStatisticsScreen", "b", "setSelectedSortedByForDomainsOnCompanyStatisticsScreen", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "c", "setSelectedSortedByForApplicationsOnCompanyStatisticsScreen", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "f", "setSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "", "g", "()Ljava/lang/Boolean;", "setForeverDismissedHttpsFilteringCard", "(Ljava/lang/Boolean;)V", "foreverDismissedHttpsFilteringCard", "h", "setIntegrationDialogWasShown", "integrationDialogWasShown", "C", "setExitDialogShouldBeShown", "exitDialogShouldBeShown", "", "j", "()Ljava/lang/String;", "setWhatsNewDialogShownLastVersion", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "D", "setBackgroundActivityCardShouldBeShown", "backgroundActivityCardShouldBeShown", "x", "setPrivateBrowserOnboardingShouldBeShown", "privateBrowserOnboardingShouldBeShown", "Lcom/adguard/android/storage/PromoNotification;", "l", "()Lcom/adguard/android/storage/PromoNotification;", "o", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lh3/a;", "", "u", "()Lh3/a;", "storedPromoNotification", "Lo1/j;", IntegerTokenConverter.CONVERTER_KEY, "()Lo1/j;", "q", "(Lo1/j;)V", "licenseExpirationNotification", "Lo1/r;", "G", "()Lo1/r;", "Z", "(Lo1/r;)V", "trialExpirationNotification", "Lo1/b;", "h0", "()Lo1/b;", "z", "(Lo1/b;)V", "callToBuyLicenseNotification", "", "y", "()Ljava/util/Set;", "setProcessedFiltersUpdatesProblemsSnacks", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "getLicenseOrTrialScreenExpiredShown", "v", "licenseOrTrialScreenExpiredShown", "m", "setShowDeveloperToolsOnHomeScreen", "showDeveloperToolsOnHomeScreen", "", "s", "()Ljava/util/List;", "setHiddenHomeCards", "(Ljava/util/List;)V", "hiddenHomeCards", "e", "setApplicableHomeCardIds", "applicableHomeCardIds", "a", "setNotificationsDialogShouldBeShown", "notificationsDialogShouldBeShown", "n", "migrationOutcomeSucceeded", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface UiSettingsStorage {
    /* JADX INFO: renamed from: A */
    GroupedStatisticsSortedBy mo24401A();

    /* JADX INFO: renamed from: B */
    NetworkTypeForUI mo24402B();

    /* JADX INFO: renamed from: C */
    Boolean mo24403C();

    /* JADX INFO: renamed from: D */
    Boolean mo24404D();

    /* JADX INFO: renamed from: G */
    TrialExpirationNotification mo24405G();

    /* JADX INFO: renamed from: Z */
    void mo24406Z(TrialExpirationNotification trialExpirationNotification);

    /* JADX INFO: renamed from: a */
    Boolean mo24407a();

    /* JADX INFO: renamed from: b */
    GroupedStatisticsSortedBy mo24408b();

    /* JADX INFO: renamed from: c */
    GroupedStatisticsSortedBy mo24409c();

    /* JADX INFO: renamed from: d */
    GroupedStatisticsSortedBy mo24410d();

    /* JADX INFO: renamed from: e */
    List<Integer> mo24411e();

    /* JADX INFO: renamed from: f */
    NetworkTypeForUI mo24412f();

    /* JADX INFO: renamed from: g */
    Boolean mo24413g();

    /* JADX INFO: renamed from: h */
    Boolean mo24414h();

    /* JADX INFO: renamed from: h0 */
    CallToBuyLicenseNotification mo24415h0();

    /* JADX INFO: renamed from: i */
    LicenseExpirationNotification mo24416i();

    /* JADX INFO: renamed from: j */
    String mo24417j();

    /* JADX INFO: renamed from: k */
    NetworkTypeForUI mo24418k();

    /* JADX INFO: renamed from: l */
    PromoNotification mo24419l();

    /* JADX INFO: renamed from: m */
    Boolean mo24420m();

    /* JADX INFO: renamed from: n */
    Boolean mo24421n();

    /* JADX INFO: renamed from: o */
    void mo24422o(PromoNotification promoNotification);

    /* JADX INFO: renamed from: p */
    GroupedStatisticsSortedBy mo24423p();

    /* JADX INFO: renamed from: q */
    void mo24424q(LicenseExpirationNotification licenseExpirationNotification);

    /* JADX INFO: renamed from: r */
    GroupedStatisticsSortedBy mo24425r();

    /* JADX INFO: renamed from: s */
    List<Integer> mo24426s();

    /* JADX INFO: renamed from: t */
    NetworkTypeForUI mo24427t();

    /* JADX INFO: renamed from: u */
    DecodedValue<PromoNotification, Integer> mo24428u();

    /* JADX INFO: renamed from: v */
    void mo24429v(Boolean bool);

    /* JADX INFO: renamed from: w */
    DatePeriod mo24430w();

    /* JADX INFO: renamed from: x */
    Boolean mo24431x();

    /* JADX INFO: renamed from: y */
    Set<String> mo24432y();

    /* JADX INFO: renamed from: z */
    void mo24433z(CallToBuyLicenseNotification callToBuyLicenseNotification);
}
