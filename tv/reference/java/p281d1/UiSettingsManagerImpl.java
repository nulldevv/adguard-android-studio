package p281d1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.Card;
import com.adguard.android.p269ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p269ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.LicenseExpirationPeriod;
import com.adguard.android.storage.PromoNotification;
import com.adguard.android.storage.TrialExpirationPeriod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p280d0.UiSettingsImpExData;
import p323h3.DecodedValue;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Sets2;
import p391o1.CallToBuyLicenseNotification;
import p391o1.LicenseExpirationNotification;
import p391o1.TrialExpirationNotification;
import p441t1.UiSettingsStorage;
import p444t4.Countable;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d1.d, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00105\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00108\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00102\"\u0004\b7\u00104R$\u0010;\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010)\"\u0004\b:\u0010+R$\u0010>\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u00102\"\u0004\b=\u00104R$\u0010A\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u00102\"\u0004\b@\u00104R$\u0010D\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u00102\"\u0004\bC\u00104R$\u0010G\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u00102\"\u0004\bF\u00104R$\u0010J\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010)\"\u0004\bI\u0010+R$\u0010M\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010\u0016\"\u0004\bL\u0010\u0018R$\u0010P\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0016\"\u0004\bO\u0010\u0018R$\u0010S\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u0016\"\u0004\bR\u0010\u0018R$\u0010V\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010\u0016\"\u0004\bU\u0010\u0018R0\u0010]\u001a\b\u0012\u0004\u0012\u00020X0W2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020X0W8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010c\u001a\u0004\u0018\u00010^2\b\u0010\u001b\u001a\u0004\u0018\u00010^8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010i\u001a\u0004\u0018\u00010d2\b\u0010\u001b\u001a\u0004\u0018\u00010d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010n\u001a\u0004\u0018\u00010j2\b\u0010\u001b\u001a\u0004\u0018\u00010j8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bk\u0010l\"\u0004\b\u0014\u0010mR(\u0010t\u001a\u0004\u0018\u00010o2\b\u0010\u001b\u001a\u0004\u0018\u00010o8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR$\u0010w\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u0010\u0016\"\u0004\bv\u0010\u0018R$\u0010z\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bx\u0010\u0016\"\u0004\by\u0010\u0018¨\u0006|"}, m19802d2 = {"Ld1/d;", "Ld1/c;", "Lt1/W;", "storage", "<init>", "(Lt1/W;)V", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "stored", "i2", "(Lcom/adguard/android/storage/LicenseExpirationPeriod;)Lcom/adguard/android/storage/LicenseExpirationPeriod;", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "j2", "(Lcom/adguard/android/storage/TrialExpirationPeriod;)Lcom/adguard/android/storage/TrialExpirationPeriod;", "Ld0/a;", "z0", "()Ld0/a;", "c", "Lt1/W;", "", DateTokenConverter.CONVERTER_KEY, "Z", "A1", "()Z", "B1", "(Z)V", "staleIntegrationDialogShownThisSession", "", "value", "h2", "()Ljava/lang/String;", "setWhatsNewDialogShownLastVersion", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "Lcom/adguard/android/storage/DatePeriod;", "d2", "()Lcom/adguard/android/storage/DatePeriod;", "setSelectedStatisticsDatePeriod", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Y1", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "setSelectedNetworkTypeForRequestsOnStatisticsScreen", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "W1", "setSelectedNetworkTypeForDataUsageOnStatisticsScreen", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "e2", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "setSelectedStatisticsSortedByForApplications", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "f2", "setSelectedStatisticsSortedByForCompanies", "selectedStatisticsSortedByForCompanies", "X1", "setSelectedNetworkTypeForDnsOnStatisticsScreen", "selectedNetworkTypeForDnsOnStatisticsScreen", "b2", "setSelectedSortedByOnAllDomainsStatisticsScreen", "selectedSortedByOnAllDomainsStatisticsScreen", "c2", "setSelectedSortedByOnAllSubdomainsStatisticsScreen", "selectedSortedByOnAllSubdomainsStatisticsScreen", "a2", "setSelectedSortedByForDomainsOnCompanyStatisticsScreen", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "Z1", "setSelectedSortedByForApplicationsOnCompanyStatisticsScreen", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "V1", "setSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "R1", "setForeverDismissedHttpsFilteringCard", "foreverDismissedHttpsFilteringCard", "T1", "setIntegrationDialogWasShown", "integrationDialogWasShown", "O0", "setExitDialogShouldBeShown", "exitDialogShouldBeShown", "U1", "setPrivateBrowserOnboardingShouldBeShown", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "S1", "()Ljava/util/List;", "setHiddenHomeCards", "(Ljava/util/List;)V", "hiddenHomeCards", "Lcom/adguard/android/storage/PromoNotification;", "l", "()Lcom/adguard/android/storage/PromoNotification;", "o", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lo1/j;", IntegerTokenConverter.CONVERTER_KEY, "()Lo1/j;", "q", "(Lo1/j;)V", "licenseExpirationNotification", "Lo1/r;", "G", "()Lo1/r;", "(Lo1/r;)V", "trialExpirationNotification", "Lo1/b;", "h0", "()Lo1/b;", "z", "(Lo1/b;)V", "callToBuyLicenseNotification", "getLicenseOrTrialScreenExpiredShown", "D1", "licenseOrTrialScreenExpiredShown", "g2", "setShowDeveloperToolsOnHomeScreen", "showDeveloperToolsOnHomeScreen", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UiSettingsManagerImpl implements UiSettingsManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean staleIntegrationDialogShownThisSession;

    /* JADX INFO: renamed from: d1.d$a */
    /* JADX INFO: compiled from: UiSettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b\u0011\u0010)R\u001a\u0010,\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b\"\u0010)R\u001a\u0010-\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b\u000b\u0010)R\u001a\u0010/\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b.\u0010)R\u001a\u00100\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b+\u0010)R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202018\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001c\u00105R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u000208078\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010?\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b\u0005\u0010)R\u001a\u0010C\u001a\u0002088\u0006X\u0086D¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b3\u0010BR\u001a\u0010F\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\bD\u0010(\u001a\u0004\bE\u0010)¨\u0006G"}, m19802d2 = {"Ld1/d$a;", "", "<init>", "()V", "Lcom/adguard/android/storage/DatePeriod;", "b", "Lcom/adguard/android/storage/DatePeriod;", "a", "()Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "c", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "h", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkTypeForUI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "e", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "groupedStatisticsSortedBy", "Lcom/adguard/android/storage/PromoNotification;", "Lcom/adguard/android/storage/PromoNotification;", "k", "()Lcom/adguard/android/storage/PromoNotification;", "undecodablePromoNotification", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "f", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "j", "()Lcom/adguard/android/storage/LicenseExpirationPeriod;", "undecodableLicenseExpirationPeriod", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "g", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "l", "()Lcom/adguard/android/storage/TrialExpirationPeriod;", "undecodableTrialExpirationPeriod", "", "Z", "()Z", "foreverDismissedHttpsFilteringCard", IntegerTokenConverter.CONVERTER_KEY, "integrationDialogWasShown", "exitDialogShouldBeShown", "getBackgroundActivityCardShouldBeShown", "backgroundActivityCardShouldBeShown", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "m", "Ljava/util/List;", "()Ljava/util/List;", "hiddenHomeCards", "", "", "n", "Ljava/util/Set;", "getProcessedFiltersUpdatesProblemsSnacks", "()Ljava/util/Set;", "processedFiltersUpdatesProblemsSnacks", "o", "developerToolsOnHomeScreen", "p", "Ljava/lang/String;", "()Ljava/lang/String;", "whatsNewDialogVersion", "q", "getNotificationsDialogShouldBeShown", "notificationsDialogShouldBeShown", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final boolean foreverDismissedHttpsFilteringCard = false;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final boolean integrationDialogWasShown = false;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public static final boolean developerToolsOnHomeScreen = false;

        /* JADX INFO: renamed from: a */
        public static final a f12086a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final DatePeriod datePeriod = DatePeriod.AllTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final NetworkTypeForUI networkTypeForUI = NetworkTypeForUI.Any;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final GroupedStatisticsSortedBy groupedStatisticsSortedBy = GroupedStatisticsSortedBy.MostBlocked;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final PromoNotification undecodablePromoNotification = PromoNotification.FirstDay;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final LicenseExpirationPeriod undecodableLicenseExpirationPeriod = LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final TrialExpirationPeriod undecodableTrialExpirationPeriod = TrialExpirationPeriod.ThreeDaysBeforeExpiration;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public static final boolean exitDialogShouldBeShown = true;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public static final boolean backgroundActivityCardShouldBeShown = true;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public static final boolean privateBrowserOnboardingShouldBeShown = true;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public static final List<Card> hiddenHomeCards = Collections5.m22325m();

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public static final Set<String> processedFiltersUpdatesProblemsSnacks = Sets2.m22029d();

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public static final String whatsNewDialogVersion = "4.0";

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public static final boolean notificationsDialogShouldBeShown = true;

        /* JADX INFO: renamed from: a */
        public final DatePeriod m14304a() {
            return datePeriod;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m14305b() {
            return developerToolsOnHomeScreen;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m14306c() {
            return exitDialogShouldBeShown;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m14307d() {
            return foreverDismissedHttpsFilteringCard;
        }

        /* JADX INFO: renamed from: e */
        public final GroupedStatisticsSortedBy m14308e() {
            return groupedStatisticsSortedBy;
        }

        /* JADX INFO: renamed from: f */
        public final List<Card> m14309f() {
            return hiddenHomeCards;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m14310g() {
            return integrationDialogWasShown;
        }

        /* JADX INFO: renamed from: h */
        public final NetworkTypeForUI m14311h() {
            return networkTypeForUI;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m14312i() {
            return privateBrowserOnboardingShouldBeShown;
        }

        /* JADX INFO: renamed from: j */
        public final LicenseExpirationPeriod m14313j() {
            return undecodableLicenseExpirationPeriod;
        }

        /* JADX INFO: renamed from: k */
        public final PromoNotification m14314k() {
            return undecodablePromoNotification;
        }

        /* JADX INFO: renamed from: l */
        public final TrialExpirationPeriod m14315l() {
            return undecodableTrialExpirationPeriod;
        }

        /* JADX INFO: renamed from: m */
        public final String m14316m() {
            return whatsNewDialogVersion;
        }
    }

    public UiSettingsManagerImpl(UiSettingsStorage storage) {
        Intrinsics.m19859f(storage, "storage");
        this.storage = storage;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: A1, reason: from getter */
    public boolean getStaleIntegrationDialogShownThisSession() {
        return this.staleIntegrationDialogShownThisSession;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: B1 */
    public void mo14273B1(boolean z9) {
        this.staleIntegrationDialogShownThisSession = z9;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: D1 */
    public void mo14274D1(boolean z9) {
        this.storage.mo24429v(Boolean.valueOf(z9));
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: G */
    public TrialExpirationNotification mo14275G() {
        TrialExpirationNotification trialExpirationNotificationMo24405G = this.storage.mo24405G();
        if (trialExpirationNotificationMo24405G != null) {
            return TrialExpirationNotification.m22519b(trialExpirationNotificationMo24405G, m14302j2(trialExpirationNotificationMo24405G.getType()), 0L, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m14283O0() {
        Boolean boolMo24403C = this.storage.mo24403C();
        return boolMo24403C != null ? boolMo24403C.booleanValue() : a.f12086a.m14306c();
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m14284R1() {
        Boolean boolMo24413g = this.storage.mo24413g();
        return boolMo24413g != null ? boolMo24413g.booleanValue() : a.f12086a.m14307d();
    }

    /* JADX INFO: renamed from: S1 */
    public List<Card> m14285S1() {
        List<Integer> listMo24426s = this.storage.mo24426s();
        if (listMo24426s == null) {
            return a.f12086a.m14309f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo24426s.iterator();
        while (it.hasNext()) {
            Card card = (Card) Countable.a.ofOrNull$default(Card.INSTANCE, ((Number) it.next()).intValue(), null, 2, null);
            if (card != null) {
                arrayList.add(card);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: T1 */
    public boolean m14286T1() {
        Boolean boolMo24414h = this.storage.mo24414h();
        return boolMo24414h != null ? boolMo24414h.booleanValue() : a.f12086a.m14310g();
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m14287U1() {
        Boolean boolMo24431x = this.storage.mo24431x();
        return boolMo24431x != null ? boolMo24431x.booleanValue() : a.f12086a.m14312i();
    }

    /* JADX INFO: renamed from: V1 */
    public NetworkTypeForUI m14288V1() {
        NetworkTypeForUI networkTypeForUIMo24412f = this.storage.mo24412f();
        return networkTypeForUIMo24412f == null ? a.f12086a.m14311h() : networkTypeForUIMo24412f;
    }

    /* JADX INFO: renamed from: W1 */
    public NetworkTypeForUI m14289W1() {
        NetworkTypeForUI networkTypeForUIMo24427t = this.storage.mo24427t();
        return networkTypeForUIMo24427t == null ? a.f12086a.m14311h() : networkTypeForUIMo24427t;
    }

    /* JADX INFO: renamed from: X1 */
    public NetworkTypeForUI m14290X1() {
        NetworkTypeForUI networkTypeForUIMo24418k = this.storage.mo24418k();
        return networkTypeForUIMo24418k == null ? a.f12086a.m14311h() : networkTypeForUIMo24418k;
    }

    /* JADX INFO: renamed from: Y1 */
    public NetworkTypeForUI m14291Y1() {
        NetworkTypeForUI networkTypeForUIMo24402B = this.storage.mo24402B();
        return networkTypeForUIMo24402B == null ? a.f12086a.m14311h() : networkTypeForUIMo24402B;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: Z */
    public void mo14276Z(TrialExpirationNotification trialExpirationNotification) {
        this.storage.mo24406Z(trialExpirationNotification);
    }

    /* JADX INFO: renamed from: Z1 */
    public GroupedStatisticsSortedBy m14292Z1() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24409c = this.storage.mo24409c();
        return groupedStatisticsSortedByMo24409c == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24409c;
    }

    /* JADX INFO: renamed from: a2 */
    public GroupedStatisticsSortedBy m14293a2() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24408b = this.storage.mo24408b();
        return groupedStatisticsSortedByMo24408b == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24408b;
    }

    /* JADX INFO: renamed from: b2 */
    public GroupedStatisticsSortedBy m14294b2() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24423p = this.storage.mo24423p();
        return groupedStatisticsSortedByMo24423p == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24423p;
    }

    /* JADX INFO: renamed from: c2 */
    public GroupedStatisticsSortedBy m14295c2() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24401A = this.storage.mo24401A();
        return groupedStatisticsSortedByMo24401A == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24401A;
    }

    /* JADX INFO: renamed from: d2 */
    public DatePeriod m14296d2() {
        DatePeriod datePeriodMo24430w = this.storage.mo24430w();
        return datePeriodMo24430w == null ? a.f12086a.m14304a() : datePeriodMo24430w;
    }

    /* JADX INFO: renamed from: e2 */
    public GroupedStatisticsSortedBy m14297e2() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24410d = this.storage.mo24410d();
        return groupedStatisticsSortedByMo24410d == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24410d;
    }

    /* JADX INFO: renamed from: f2 */
    public GroupedStatisticsSortedBy m14298f2() {
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo24425r = this.storage.mo24425r();
        return groupedStatisticsSortedByMo24425r == null ? a.f12086a.m14308e() : groupedStatisticsSortedByMo24425r;
    }

    /* JADX INFO: renamed from: g2 */
    public boolean m14299g2() {
        Boolean boolMo24420m = this.storage.mo24420m();
        return boolMo24420m != null ? boolMo24420m.booleanValue() : a.f12086a.m14305b();
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: h0 */
    public CallToBuyLicenseNotification mo14277h0() {
        return this.storage.mo24415h0();
    }

    /* JADX INFO: renamed from: h2 */
    public final String m14300h2() {
        String strMo24417j = this.storage.mo24417j();
        return strMo24417j == null ? a.f12086a.m14316m() : strMo24417j;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: i */
    public LicenseExpirationNotification mo14278i() {
        LicenseExpirationNotification licenseExpirationNotificationMo24416i = this.storage.mo24416i();
        if (licenseExpirationNotificationMo24416i != null) {
            return LicenseExpirationNotification.m22469b(licenseExpirationNotificationMo24416i, m14301i2(licenseExpirationNotificationMo24416i.getType()), 0L, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: i2 */
    public final LicenseExpirationPeriod m14301i2(LicenseExpirationPeriod stored) {
        return stored == null ? a.f12086a.m14313j() : stored;
    }

    /* JADX INFO: renamed from: j2 */
    public final TrialExpirationPeriod m14302j2(TrialExpirationPeriod stored) {
        return stored == null ? a.f12086a.m14315l() : stored;
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: l */
    public PromoNotification mo14279l() {
        DecodedValue<PromoNotification, Integer> decodedValueMo24428u = this.storage.mo24428u();
        if (decodedValueMo24428u instanceof DecodedValue.Recognized) {
            return (PromoNotification) ((DecodedValue.Recognized) decodedValueMo24428u).m15356b();
        }
        if (decodedValueMo24428u instanceof DecodedValue.Unrecognized) {
            return a.f12086a.m14314k();
        }
        if (Intrinsics.m19854a(decodedValueMo24428u, DecodedValue.a.f13730a)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: o */
    public void mo14280o(PromoNotification promoNotification) {
        this.storage.mo24422o(promoNotification);
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: q */
    public void mo14281q(LicenseExpirationNotification licenseExpirationNotification) {
        this.storage.mo24424q(licenseExpirationNotification);
    }

    @Override // p281d1.UiSettingsManager
    /* JADX INFO: renamed from: z */
    public void mo14282z(CallToBuyLicenseNotification callToBuyLicenseNotification) {
        this.storage.mo24433z(callToBuyLicenseNotification);
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public UiSettingsImpExData mo44P1() {
        DatePeriod datePeriodM14296d2 = m14296d2();
        NetworkTypeForUI networkTypeForUIM14291Y1 = m14291Y1();
        NetworkTypeForUI networkTypeForUIM14289W1 = m14289W1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14297e2 = m14297e2();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14298f2 = m14298f2();
        NetworkTypeForUI networkTypeForUIM14290X1 = m14290X1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14294b2 = m14294b2();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14295c2 = m14295c2();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14293a2 = m14293a2();
        GroupedStatisticsSortedBy groupedStatisticsSortedByM14292Z1 = m14292Z1();
        NetworkTypeForUI networkTypeForUIM14288V1 = m14288V1();
        boolean zM14284R1 = m14284R1();
        boolean zM14286T1 = m14286T1();
        boolean zM14283O0 = m14283O0();
        return new UiSettingsImpExData(datePeriodM14296d2, networkTypeForUIM14291Y1, networkTypeForUIM14289W1, groupedStatisticsSortedByM14297e2, groupedStatisticsSortedByM14298f2, networkTypeForUIM14290X1, groupedStatisticsSortedByM14294b2, groupedStatisticsSortedByM14295c2, groupedStatisticsSortedByM14293a2, groupedStatisticsSortedByM14292Z1, networkTypeForUIM14288V1, Boolean.valueOf(zM14284R1), Boolean.valueOf(zM14286T1), Boolean.valueOf(zM14283O0), m14300h2(), Boolean.valueOf(m14287U1()), m14285S1(), Boolean.valueOf(m14299g2()));
    }
}
