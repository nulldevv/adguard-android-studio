package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p269ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.PromoNotification;
import java.util.List;
import java.util.Set;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p323h3.DecodedValue;
import p386n6._Collections;
import p391o1.CallToBuyLicenseNotification;
import p391o1.LicenseExpirationNotification;
import p391o1.StorageKey2;
import p391o1.TrialExpirationNotification;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.X, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R.\u0010$\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R.\u0010*\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u0013R.\u00101\u001a\u0004\u0018\u00010+2\b\u0010\r\u001a\u0004\u0018\u00010+8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R.\u00108\u001a\u0004\u0018\u0001022\b\u0010\r\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010<\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010\u000f\u001a\u0004\b:\u0010\u0011\"\u0004\b;\u0010\u0013R.\u0010D\u001a\u0004\u0018\u00010=2\b\u0010\r\u001a\u0004\u0018\u00010=8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR:\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010E2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010E8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010O\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010\u000f\u001a\u0004\bF\u0010\u0011\"\u0004\bN\u0010\u0013R:\u0010X\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR:\u0010[\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010S\u001a\u0004\b\u0019\u0010U\"\u0004\bZ\u0010WR.\u0010]\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010\u000f\u001a\u0004\b\b\u0010\u0011\"\u0004\b\\\u0010\u0013R(\u0010c\u001a\u0004\u0018\u00010^2\b\u0010\r\u001a\u0004\u0018\u00010^8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010i\u001a\u0004\u0018\u00010d2\b\u0010\r\u001a\u0004\u0018\u00010d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010l\u001a\u0004\u0018\u00010d2\b\u0010\r\u001a\u0004\u0018\u00010d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bj\u0010f\"\u0004\bk\u0010hR(\u0010q\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010n\"\u0004\bo\u0010pR(\u0010t\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR(\u0010v\u001a\u0004\u0018\u00010d2\b\u0010\r\u001a\u0004\u0018\u00010d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010f\"\u0004\bu\u0010hR(\u0010x\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010n\"\u0004\bw\u0010pR(\u0010{\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010n\"\u0004\bz\u0010pR(\u0010}\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010n\"\u0004\b|\u0010pR(\u0010\u007f\u001a\u0004\u0018\u00010m2\b\u0010\r\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010n\"\u0004\b~\u0010pR*\u0010\u0081\u0001\u001a\u0004\u0018\u00010d2\b\u0010\r\u001a\u0004\u0018\u00010d8V@VX\u0096\u000e¢\u0006\r\u001a\u0004\b\u001e\u0010f\"\u0005\b\u0080\u0001\u0010hR-\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\r\u001a\u0005\u0018\u00010\u0082\u00018V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b>\u0010\u0083\u0001\"\u0005\bR\u0010\u0084\u0001R%\u0010\u0089\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020Q0\u0086\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u008a\u0001\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0011¨\u0006\u008b\u0001"}, m19802d2 = {"Lt1/X;", "Lt1/W;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "value", "c", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "setForeverDismissedHttpsFilteringCard", "(Ljava/lang/Boolean;)V", "foreverDismissedHttpsFilteringCard", DateTokenConverter.CONVERTER_KEY, "h", "setIntegrationDialogWasShown", "integrationDialogWasShown", "e", "C", "setExitDialogShouldBeShown", "exitDialogShouldBeShown", "", "f", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "setWhatsNewDialogShownLastVersion", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "D", "setBackgroundActivityCardShouldBeShown", "backgroundActivityCardShouldBeShown", "x", "setPrivateBrowserOnboardingShouldBeShown", "privateBrowserOnboardingShouldBeShown", "Lo1/j;", IntegerTokenConverter.CONVERTER_KEY, "Lo1/j;", "()Lo1/j;", "q", "(Lo1/j;)V", "licenseExpirationNotification", "Lo1/r;", "Lo1/r;", "G", "()Lo1/r;", "Z", "(Lo1/r;)V", "trialExpirationNotification", "k", "getLicenseOrTrialScreenExpiredShown", "v", "licenseOrTrialScreenExpiredShown", "Lo1/b;", "l", "Lo1/b;", "h0", "()Lo1/b;", "z", "(Lo1/b;)V", "callToBuyLicenseNotification", "", "m", "Ljava/util/Set;", "y", "()Ljava/util/Set;", "setProcessedFiltersUpdatesProblemsSnacks", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "n", "setShowDeveloperToolsOnHomeScreen", "showDeveloperToolsOnHomeScreen", "", "", "o", "Ljava/util/List;", "s", "()Ljava/util/List;", "setHiddenHomeCards", "(Ljava/util/List;)V", "hiddenHomeCards", "p", "setApplicableHomeCardIds", "applicableHomeCardIds", "setNotificationsDialogShouldBeShown", "notificationsDialogShouldBeShown", "Lcom/adguard/android/storage/DatePeriod;", "w", "()Lcom/adguard/android/storage/DatePeriod;", "setSelectedStatisticsDatePeriod", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "B", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "setSelectedNetworkTypeForRequestsOnStatisticsScreen", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "t", "setSelectedNetworkTypeForDataUsageOnStatisticsScreen", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "setSelectedStatisticsSortedByForApplications", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "r", "setSelectedStatisticsSortedByForCompanies", "selectedStatisticsSortedByForCompanies", "setSelectedNetworkTypeForDnsOnStatisticsScreen", "selectedNetworkTypeForDnsOnStatisticsScreen", "setSelectedSortedByOnAllDomainsStatisticsScreen", "selectedSortedByOnAllDomainsStatisticsScreen", "A", "setSelectedSortedByOnAllSubdomainsStatisticsScreen", "selectedSortedByOnAllSubdomainsStatisticsScreen", "setSelectedSortedByForDomainsOnCompanyStatisticsScreen", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "setSelectedSortedByForApplicationsOnCompanyStatisticsScreen", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "setSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "Lcom/adguard/android/storage/PromoNotification;", "()Lcom/adguard/android/storage/PromoNotification;", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Lh3/a;", "u", "()Lh3/a;", "storedPromoNotification", "migrationOutcomeSucceeded", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UiSettingsStorageImpl implements UiSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean foreverDismissedHttpsFilteringCard;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean integrationDialogWasShown;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean exitDialogShouldBeShown;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String whatsNewDialogShownLastVersion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Boolean backgroundActivityCardShouldBeShown;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean privateBrowserOnboardingShouldBeShown;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LicenseExpirationNotification licenseExpirationNotification;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TrialExpirationNotification trialExpirationNotification;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Boolean licenseOrTrialScreenExpiredShown;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public CallToBuyLicenseNotification callToBuyLicenseNotification;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Set<String> processedFiltersUpdatesProblemsSnacks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Boolean showDeveloperToolsOnHomeScreen;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public List<Integer> hiddenHomeCards;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<Integer> applicableHomeCardIds;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean notificationsDialogShouldBeShown;

    /* JADX INFO: renamed from: t1.X$a */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: t1.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7889a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final C7889a f20538e = new C7889a();

            /* JADX INFO: renamed from: t1.X$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7890a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C7890a f20539e = new C7890a();

                public C7890a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10210d();
                }
            }

            public C7889a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7890a.f20539e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) UiSettingsStorageImpl.this.jsonSerializer.mo8707b(it, C7889a.f20538e);
        }
    }

    /* JADX INFO: renamed from: t1.X$b */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lo1/b;", "a", "(Ljava/lang/String;)Lo1/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, CallToBuyLicenseNotification> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallToBuyLicenseNotification invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (CallToBuyLicenseNotification) UiSettingsStorageImpl.this.jsonSerializer.mo8706a(it, CallToBuyLicenseNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: t1.X$c */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public c(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((JsonSerializer2) this.receiver).mo8708c(p9);
        }
    }

    /* JADX INFO: renamed from: t1.X$d */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: t1.X$d$a */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final a f20542e = new a();

            /* JADX INFO: renamed from: t1.X$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7891a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C7891a f20543e = new C7891a();

                public C7891a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10210d();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7891a.f20543e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) UiSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20542e);
        }
    }

    /* JADX INFO: renamed from: t1.X$e */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "jsonString", "Lo1/j;", "a", "(Ljava/lang/String;)Lo1/j;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, LicenseExpirationNotification> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseExpirationNotification invoke(String jsonString) {
            Intrinsics.m19859f(jsonString, "jsonString");
            return (LicenseExpirationNotification) UiSettingsStorageImpl.this.jsonSerializer.mo8706a(jsonString, LicenseExpirationNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: t1.X$f */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public f(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((JsonSerializer2) this.receiver).mo8708c(p9);
        }
    }

    /* JADX INFO: renamed from: t1.X$g */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "jsonString", "Lo1/r;", "a", "(Ljava/lang/String;)Lo1/r;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, TrialExpirationNotification> {
        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrialExpirationNotification invoke(String jsonString) {
            Intrinsics.m19859f(jsonString, "jsonString");
            return (TrialExpirationNotification) UiSettingsStorageImpl.this.jsonSerializer.mo8706a(jsonString, TrialExpirationNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: t1.X$h */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public h(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((JsonSerializer2) this.receiver).mo8708c(p9);
        }
    }

    public UiSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: A */
    public GroupedStatisticsSortedBy mo24401A() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: B */
    public NetworkTypeForUI mo24402B() {
        return (NetworkTypeForUI) this.prefsAdapter.mo18789j(StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: C */
    public Boolean mo24403C() {
        return this.prefsAdapter.mo18780a(StorageKey2.ExitDialogShouldBeShown, this.exitDialogShouldBeShown);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: D */
    public Boolean mo24404D() {
        return this.prefsAdapter.mo18780a(StorageKey2.BackgroundActivityCardShouldBeShown, this.backgroundActivityCardShouldBeShown);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: G */
    public TrialExpirationNotification mo24405G() {
        return (TrialExpirationNotification) this.prefsAdapter.mo18794o(StorageKey2.TrialExpirationNotification, this.trialExpirationNotification, new g());
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: Z */
    public void mo24406Z(TrialExpirationNotification trialExpirationNotification) {
        this.prefsAdapter.mo18798s(StorageKey2.TrialExpirationNotification, trialExpirationNotification, new h(this.jsonSerializer));
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24407a() {
        return this.prefsAdapter.mo18780a(StorageKey2.NotificationsDialogShouldBeShown, this.notificationsDialogShouldBeShown);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: b */
    public GroupedStatisticsSortedBy mo24408b() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: c */
    public GroupedStatisticsSortedBy mo24409c() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: d */
    public GroupedStatisticsSortedBy mo24410d() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedStatisticsSortedByForApplications, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: e */
    public List<Integer> mo24411e() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.ApplicableHomeCardIds, this.applicableHomeCardIds, new a());
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: f */
    public NetworkTypeForUI mo24412f() {
        return (NetworkTypeForUI) this.prefsAdapter.mo18789j(StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: g */
    public Boolean mo24413g() {
        return this.prefsAdapter.mo18780a(StorageKey2.ForeverDismissedHttpsFilteringCard, this.foreverDismissedHttpsFilteringCard);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: h */
    public Boolean mo24414h() {
        return this.prefsAdapter.mo18780a(StorageKey2.IntegrationDialogWasShown, this.integrationDialogWasShown);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: h0 */
    public CallToBuyLicenseNotification mo24415h0() {
        return (CallToBuyLicenseNotification) this.prefsAdapter.mo18794o(StorageKey2.CallToBuyLicenseNotification, this.callToBuyLicenseNotification, new b());
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: i */
    public LicenseExpirationNotification mo24416i() {
        return (LicenseExpirationNotification) this.prefsAdapter.mo18794o(StorageKey2.LicenseExpirationNotification, this.licenseExpirationNotification, new e());
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: j */
    public String mo24417j() {
        return this.prefsAdapter.mo18782c(StorageKey2.WhatsNewDialogShownLastVersion, this.whatsNewDialogShownLastVersion);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: k */
    public NetworkTypeForUI mo24418k() {
        return (NetworkTypeForUI) this.prefsAdapter.mo18789j(StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: l */
    public PromoNotification mo24419l() {
        return mo24428u().m15355a();
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: m */
    public Boolean mo24420m() {
        return this.prefsAdapter.mo18780a(StorageKey2.ShowDeveloperToolsOnHomeScreen, this.showDeveloperToolsOnHomeScreen);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: n */
    public Boolean mo24421n() {
        return this.prefsAdapter.mo18780a(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: o */
    public void mo24422o(PromoNotification promoNotification) {
        this.prefsAdapter.mo18799t(StorageKey2.PromoNotification, promoNotification);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: p */
    public GroupedStatisticsSortedBy mo24423p() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: q */
    public void mo24424q(LicenseExpirationNotification licenseExpirationNotification) {
        this.prefsAdapter.mo18798s(StorageKey2.LicenseExpirationNotification, licenseExpirationNotification, new f(this.jsonSerializer));
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: r */
    public GroupedStatisticsSortedBy mo24425r() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo18789j(StorageKey2.SelectedStatisticsSortedByForCompanies, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: s */
    public List<Integer> mo24426s() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.HiddenHomeCards, this.hiddenHomeCards, new d());
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: t */
    public NetworkTypeForUI mo24427t() {
        return (NetworkTypeForUI) this.prefsAdapter.mo18789j(StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: u */
    public DecodedValue<PromoNotification, Integer> mo24428u() {
        return this.prefsAdapter.mo18790k(StorageKey2.PromoNotification, PromoNotification.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: v */
    public void mo24429v(Boolean bool) {
        this.licenseOrTrialScreenExpiredShown = bool;
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: w */
    public DatePeriod mo24430w() {
        return (DatePeriod) this.prefsAdapter.mo18789j(StorageKey2.SelectedStatisticsDatePeriod, DatePeriod.INSTANCE);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: x */
    public Boolean mo24431x() {
        return this.prefsAdapter.mo18780a(StorageKey2.PrivateBrowserOnboardingShouldBeShown, this.privateBrowserOnboardingShouldBeShown);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: y */
    public Set<String> mo24432y() {
        return this.prefsAdapter.mo18783d(StorageKey2.ProcessedFiltersUpdatesProblemsSnacks, this.processedFiltersUpdatesProblemsSnacks);
    }

    @Override // p441t1.UiSettingsStorage
    /* JADX INFO: renamed from: z */
    public void mo24433z(CallToBuyLicenseNotification callToBuyLicenseNotification) {
        this.prefsAdapter.mo18798s(StorageKey2.CallToBuyLicenseNotification, callToBuyLicenseNotification, new c(this.jsonSerializer));
    }
}
