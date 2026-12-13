package p372j1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.Card;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.PromoNotification;
import java.util.List;
import java.util.Set;
import p349h0.UiSettingsImpexParamsApplier;
import p349h0.UiSettingsImpexParamsProvider;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.TrialExpirationNotification;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: j1.c, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0012\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\bR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001c\u001a\u00020\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\u00020\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010(\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010+\u001a\u00020\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR\u001c\u0010.\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u001c\u00101\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R\u001c\u00104\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$R\u001c\u00107\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\u001c\u0010:\u001a\u00020\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\u001c\u0010>\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010\u0005\"\u0004\b<\u0010=R\u001c\u0010A\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b?\u0010\u0005\"\u0004\b@\u0010=R\u001c\u0010D\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0005\"\u0004\bC\u0010=R\u001c\u0010G\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010\u0005\"\u0004\bF\u0010=R\u001c\u0010J\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0005\"\u0004\bI\u0010=R\u001c\u0010M\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010\u0005\"\u0004\bL\u0010=R\u001c\u0010P\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0005\"\u0004\bO\u0010=R\"\u0010W\u001a\b\u0012\u0004\u0012\u00020R0Q8&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010Z\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010Q8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR\u001c\u0010]\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u0010\u0005\"\u0004\b\\\u0010=R\u001e\u0010c\u001a\u0004\u0018\u00010^8&@&X¦\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001e\u0010i\u001a\u0004\u0018\u00010d8&@&X¦\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001e\u0010o\u001a\u0004\u0018\u00010j8&@&X¦\u000e¢\u0006\f\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001e\u0010u\u001a\u0004\u0018\u00010p8&@&X¦\u000e¢\u0006\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010|\u001a\b\u0012\u0004\u0012\u00020w0v8&@&X¦\u000e¢\u0006\f\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001c\u0010\u007f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b}\u0010\u0005\"\u0004\b~\u0010=R\u001f\u0010\u0082\u0001\u001a\u00020\u00038&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010\u0005\"\u0005\b\u0081\u0001\u0010=R\u001f\u0010\u0085\u0001\u001a\u00020\u00038&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010\u0005\"\u0005\b\u0084\u0001\u0010=R\u001f\u0010\u0088\u0001\u001a\u00020\u00038&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u0010\u0005\"\u0005\b\u0087\u0001\u0010=¨\u0006\u0089\u0001"}, m34209d2 = {"Lj1/c;", "Lh0/c;", "Lh0/b;", "", "G7", "()Z", "Le7/E;", "W9", "()V", "ea", "Pa", "u6", "D6", "Y5", "Wa", "P6", "i6", "Lcom/adguard/android/storage/DatePeriod;", "F2", "()Lcom/adguard/android/storage/DatePeriod;", "T", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "n3", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Z", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "V1", "H3", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "s", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "U1", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "d1", "D1", "selectedStatisticsSortedByForCompanies", "q0", "L0", "selectedNetworkTypeForDnsOnStatisticsScreen", "a1", "n2", "selectedSortedByOnAllDomainsStatisticsScreen", "k3", "N0", "selectedSortedByOnAllSubdomainsStatisticsScreen", "n", "J2", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "r", "y", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "c0", "Z0", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "e0", "setForeverDismissedHttpsFilteringCard", "(Z)V", "foreverDismissedHttpsFilteringCard", "l0", "ha", "integrationDialogWasShown", "B3", "X6", "incompatibleVersionsDialogWasShown", "p3", "a7", "exitDialogShouldBeShown", "r3", "K6", "backgroundActivityCardShouldBeShown", "vb", "db", "applicationUpdateSnackShownThisSession", "Q2", "F6", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "z1", "()Ljava/util/List;", "H0", "(Ljava/util/List;)V", "hiddenHomeCards", "K", "s2", "applicableHomeCardIds", "Y0", "M5", "promoScreenShown", "Lcom/adguard/android/storage/PromoNotification;", "M", "()Lcom/adguard/android/storage/PromoNotification;", "S", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lz1/j;", "q", "()Lz1/j;", "z2", "(Lz1/j;)V", "licenseExpirationNotification", "Lz1/r;", "t1", "()Lz1/r;", "K3", "(Lz1/r;)V", "trialExpirationNotification", "Lz1/b;", "d3", "()Lz1/b;", "u1", "(Lz1/b;)V", "callToBuyLicenseNotification", "", "", "X2", "()Ljava/util/Set;", "q1", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "Y", "I9", "licenseOrTrialScreenExpiredShown", "I3", "t5", "notificationsDialogAlreadyShown", "E0", "U4", "showDeveloperToolsOnHomeScreen", IntegerTokenConverter.CONVERTER_KEY, "h9", "notificationsDialogShouldBeShown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface UiSettingsManager extends UiSettingsImpexParamsProvider, UiSettingsImpexParamsApplier {
    /* JADX INFO: renamed from: B3 */
    boolean mo32956B3();

    /* JADX INFO: renamed from: D1 */
    void mo32957D1(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: D6 */
    void mo32958D6();

    /* JADX INFO: renamed from: E0 */
    boolean mo32959E0();

    /* JADX INFO: renamed from: F2 */
    DatePeriod mo32960F2();

    /* JADX INFO: renamed from: F6 */
    void mo32961F6(boolean z9);

    /* JADX INFO: renamed from: G7 */
    boolean mo32962G7();

    /* JADX INFO: renamed from: H0 */
    void mo32963H0(List<? extends Card> list);

    /* JADX INFO: renamed from: H3 */
    void mo32964H3(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: I3 */
    boolean mo32965I3();

    /* JADX INFO: renamed from: I9 */
    void mo32966I9(boolean z9);

    /* JADX INFO: renamed from: J2 */
    void mo32967J2(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: K */
    List<Card> mo32968K();

    /* JADX INFO: renamed from: K3 */
    void mo32969K3(TrialExpirationNotification trialExpirationNotification);

    /* JADX INFO: renamed from: K6 */
    void mo32970K6(boolean z9);

    /* JADX INFO: renamed from: L0 */
    void mo32971L0(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: M */
    PromoNotification mo32972M();

    /* JADX INFO: renamed from: M5 */
    void mo32973M5(boolean z9);

    /* JADX INFO: renamed from: N0 */
    void mo32974N0(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: P6 */
    void mo32975P6();

    /* JADX INFO: renamed from: Pa */
    void mo32976Pa();

    /* JADX INFO: renamed from: Q2 */
    boolean mo32977Q2();

    /* JADX INFO: renamed from: S */
    void mo32978S(PromoNotification promoNotification);

    /* JADX INFO: renamed from: T */
    void mo32979T(DatePeriod datePeriod);

    /* JADX INFO: renamed from: U1 */
    void mo32980U1(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: U4 */
    void mo32981U4(boolean z9);

    /* JADX INFO: renamed from: V1 */
    NetworkTypeForUI mo32982V1();

    /* JADX INFO: renamed from: W9 */
    void mo32983W9();

    /* JADX INFO: renamed from: Wa */
    void mo32984Wa();

    /* JADX INFO: renamed from: X2 */
    Set<String> mo32985X2();

    /* JADX INFO: renamed from: X6 */
    void mo32986X6(boolean z9);

    /* JADX INFO: renamed from: Y */
    boolean mo32987Y();

    /* JADX INFO: renamed from: Y0 */
    boolean mo32988Y0();

    /* JADX INFO: renamed from: Y5 */
    void mo32989Y5();

    /* JADX INFO: renamed from: Z */
    void mo32990Z(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: Z0 */
    void mo32991Z0(NetworkTypeForUI networkTypeForUI);

    /* JADX INFO: renamed from: a1 */
    GroupedStatisticsSortedBy mo32992a1();

    /* JADX INFO: renamed from: a7 */
    void mo32993a7(boolean z9);

    /* JADX INFO: renamed from: c0 */
    NetworkTypeForUI mo32994c0();

    /* JADX INFO: renamed from: d1 */
    GroupedStatisticsSortedBy mo32995d1();

    /* JADX INFO: renamed from: d3 */
    CallToBuyLicenseNotification mo32996d3();

    /* JADX INFO: renamed from: db */
    void mo32997db(boolean z9);

    /* JADX INFO: renamed from: e0 */
    boolean mo32998e0();

    /* JADX INFO: renamed from: ea */
    void mo32999ea();

    /* JADX INFO: renamed from: h9 */
    void mo33000h9(boolean z9);

    /* JADX INFO: renamed from: ha */
    void mo33001ha(boolean z9);

    /* JADX INFO: renamed from: i */
    boolean mo33002i();

    /* JADX INFO: renamed from: i6 */
    void mo33003i6();

    /* JADX INFO: renamed from: k3 */
    GroupedStatisticsSortedBy mo33004k3();

    /* JADX INFO: renamed from: l0 */
    boolean mo33005l0();

    /* JADX INFO: renamed from: n */
    GroupedStatisticsSortedBy mo33006n();

    /* JADX INFO: renamed from: n2 */
    void mo33007n2(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: n3 */
    NetworkTypeForUI mo33008n3();

    /* JADX INFO: renamed from: p3 */
    boolean mo33009p3();

    /* JADX INFO: renamed from: q */
    LicenseExpirationNotification mo33010q();

    /* JADX INFO: renamed from: q0 */
    NetworkTypeForUI mo33011q0();

    /* JADX INFO: renamed from: q1 */
    void mo33012q1(Set<String> set);

    /* JADX INFO: renamed from: r */
    GroupedStatisticsSortedBy mo33013r();

    /* JADX INFO: renamed from: r3 */
    boolean mo33014r3();

    /* JADX INFO: renamed from: s */
    GroupedStatisticsSortedBy mo33015s();

    /* JADX INFO: renamed from: s2 */
    void mo33016s2(List<? extends Card> list);

    /* JADX INFO: renamed from: t1 */
    TrialExpirationNotification mo33017t1();

    /* JADX INFO: renamed from: t5 */
    void mo33018t5(boolean z9);

    /* JADX INFO: renamed from: u1 */
    void mo33019u1(CallToBuyLicenseNotification callToBuyLicenseNotification);

    /* JADX INFO: renamed from: u6 */
    void mo33020u6();

    /* JADX INFO: renamed from: vb */
    boolean mo33021vb();

    /* JADX INFO: renamed from: y */
    void mo33022y(GroupedStatisticsSortedBy groupedStatisticsSortedBy);

    /* JADX INFO: renamed from: z1 */
    List<Card> mo33023z1();

    /* JADX INFO: renamed from: z2 */
    void mo33024z2(LicenseExpirationNotification licenseExpirationNotification);
}
