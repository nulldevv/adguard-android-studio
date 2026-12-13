package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.android.storage.PromoNotification;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p320e4.DecodedValue;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.StorageKey2;
import p546z1.TrialExpirationNotification;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.X, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R.\u0010 \u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R.\u0010(\u001a\u0004\u0018\u00010!2\b\u0010\r\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010\u000f\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010\u0013R.\u00100\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010\u000f\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010\u0013R.\u00108\u001a\u0004\u0018\u0001012\b\u0010\r\u001a\u0004\u0018\u0001018V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010@\u001a\u0004\u0018\u0001092\b\u0010\r\u001a\u0004\u0018\u0001098V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010D\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010\u000f\u001a\u0004\bB\u0010\u0011\"\u0004\bC\u0010\u0013R$\u0010H\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010\u000f\u001a\u0004\bF\u0010\u0011\"\u0004\bG\u0010\u0013R$\u0010L\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010\u000f\u001a\u0004\bJ\u0010\u0011\"\u0004\bK\u0010\u0013R.\u0010T\u001a\u0004\u0018\u00010M2\b\u0010\r\u001a\u0004\u0018\u00010M8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR:\u0010\\\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010U2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010U8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R.\u0010_\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010\u000f\u001a\u0004\b]\u0010\u0011\"\u0004\b^\u0010\u0013R:\u0010h\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR:\u0010l\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010c\u001a\u0004\bj\u0010e\"\u0004\bk\u0010gR.\u0010o\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010\u000f\u001a\u0004\b-\u0010\u0011\"\u0004\bn\u0010\u0013R(\u0010u\u001a\u0004\u0018\u00010p2\b\u0010\r\u001a\u0004\u0018\u00010p8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR(\u0010{\u001a\u0004\u0018\u00010v2\b\u0010\r\u001a\u0004\u0018\u00010v8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR(\u0010~\u001a\u0004\u0018\u00010v2\b\u0010\r\u001a\u0004\u0018\u00010v8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010x\"\u0004\b}\u0010zR,\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bi\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R-\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0001\u0010\u0080\u0001\"\u0006\b\u0085\u0001\u0010\u0082\u0001R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010v2\b\u0010\r\u001a\u0004\u0018\u00010v8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010x\"\u0005\b\u0088\u0001\u0010zR-\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u0080\u0001\"\u0006\b\u008b\u0001\u0010\u0082\u0001R-\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0001\u0010\u0080\u0001\"\u0006\b\u008e\u0001\u0010\u0082\u0001R,\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bI\u0010\u0080\u0001\"\u0006\b\u0090\u0001\u0010\u0082\u0001R,\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\r\u001a\u0004\u0018\u00010\u007f8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bb\u0010\u0080\u0001\"\u0006\b\u0092\u0001\u0010\u0082\u0001R+\u0010\u0096\u0001\u001a\u0004\u0018\u00010v2\b\u0010\r\u001a\u0004\u0018\u00010v8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0094\u0001\u0010x\"\u0005\b\u0095\u0001\u0010zR/\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0097\u00012\t\u0010\r\u001a\u0005\u0018\u00010\u0097\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R%\u0010 \u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0097\u0001\u0012\u0004\u0012\u00020a0\u009d\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001e\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010`8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010eR\u0018\u0010¤\u0001\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u0011¨\u0006¥\u0001"}, m34209d2 = {"LE1/X;", "LE1/W;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "value", "c", "Ljava/lang/Boolean;", "e0", "()Ljava/lang/Boolean;", "M3", "(Ljava/lang/Boolean;)V", "foreverDismissedHttpsFilteringCard", DateTokenConverter.CONVERTER_KEY, "l0", "O3", "integrationDialogWasShown", "e", "B3", "X3", "incompatibleVersionsDialogWasShown", "f", "p3", "Z3", "exitDialogShouldBeShown", "", "g", "Ljava/lang/String;", "N3", "()Ljava/lang/String;", "a4", "(Ljava/lang/String;)V", "whatsNewDialogShownLastVersion", "h", "r3", "U3", "backgroundActivityCardShouldBeShown", IntegerTokenConverter.CONVERTER_KEY, "Q2", "S3", "privateBrowserOnboardingShouldBeShown", "Lz1/j;", "j", "Lz1/j;", "q", "()Lz1/j;", "z2", "(Lz1/j;)V", "licenseExpirationNotification", "Lz1/r;", "k", "Lz1/r;", "t1", "()Lz1/r;", "K3", "(Lz1/r;)V", "trialExpirationNotification", "l", "Y0", "W3", "promoScreenShown", "m", "Y", "V3", "licenseOrTrialScreenExpiredShown", "n", "I3", "L3", "notificationsDialogAlreadyShown", "Lz1/b;", "o", "Lz1/b;", "d3", "()Lz1/b;", "u1", "(Lz1/b;)V", "callToBuyLicenseNotification", "", "p", "Ljava/util/Set;", "X2", "()Ljava/util/Set;", "q1", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "E0", "Y3", "showDeveloperToolsOnHomeScreen", "", "", "r", "Ljava/util/List;", "z1", "()Ljava/util/List;", "H0", "(Ljava/util/List;)V", "hiddenHomeCards", "s", "K", "s2", "applicableHomeCardIds", "t", "Q3", "notificationsDialogShouldBeShown", "Lcom/adguard/android/storage/DatePeriod;", "F2", "()Lcom/adguard/android/storage/DatePeriod;", "T", "(Lcom/adguard/android/storage/DatePeriod;)V", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "n3", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Z", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "selectedNetworkTypeForRequestsOnStatisticsScreen", "V1", "H3", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "U1", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "selectedStatisticsSortedByForApplications", "d1", "D1", "selectedStatisticsSortedByForCompanies", "q0", "L0", "selectedNetworkTypeForDnsOnStatisticsScreen", "a1", "n2", "selectedSortedByOnAllDomainsStatisticsScreen", "k3", "N0", "selectedSortedByOnAllSubdomainsStatisticsScreen", "J2", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "y", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "c0", "Z0", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "Lcom/adguard/android/storage/PromoNotification;", "M", "()Lcom/adguard/android/storage/PromoNotification;", "S", "(Lcom/adguard/android/storage/PromoNotification;)V", "promoNotification", "Le4/a;", "T3", "()Le4/a;", "storedPromoNotification", "R3", "hiddenHomeCardNames", "P3", "migrationOutcomeSucceeded", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public Boolean incompatibleVersionsDialogWasShown;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean exitDialogShouldBeShown;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String whatsNewDialogShownLastVersion;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean backgroundActivityCardShouldBeShown;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean privateBrowserOnboardingShouldBeShown;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public LicenseExpirationNotification licenseExpirationNotification;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TrialExpirationNotification trialExpirationNotification;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Boolean promoScreenShown;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean licenseOrTrialScreenExpiredShown;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Boolean notificationsDialogAlreadyShown;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public CallToBuyLicenseNotification callToBuyLicenseNotification;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Set<String> processedFiltersUpdatesProblemsSnacks;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean showDeveloperToolsOnHomeScreen;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<Integer> hiddenHomeCards;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public List<Integer> applicableHomeCardIds;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean notificationsDialogShouldBeShown;

    /* JADX INFO: renamed from: E1.X$a */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: E1.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10865a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final C10865a f1559e = new C10865a();

            /* JADX INFO: renamed from: E1.X$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10866a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C10866a f1560e = new C10866a();

                public C10866a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13966d();
                }
            }

            public C10865a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10866a.f1560e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) UiSettingsStorageImpl.this.jsonSerializer.mo13516a(it, C10865a.f1559e);
        }
    }

    /* JADX INFO: renamed from: E1.X$b */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "listValue", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends Integer>, String> {

        /* JADX INFO: renamed from: E1.X$b$a */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f1562e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list) {
                super(1);
                this.f1562e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2491a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1562e.iterator();
                while (it.hasNext()) {
                    jsonView.mo14001i(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2491a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<Integer> listValue) {
            Intrinsics3.m34267g(listValue, "listValue");
            return UiSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: E1.X$c */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Lz1/b;", "a", "(Ljava/lang/String;)Lz1/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, CallToBuyLicenseNotification> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallToBuyLicenseNotification invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (CallToBuyLicenseNotification) UiSettingsStorageImpl.this.jsonSerializer.mo13517b(it, CallToBuyLicenseNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: E1.X$d */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public d(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((JsonSerializer2) this.receiver).mo13518c(p10);
        }
    }

    /* JADX INFO: renamed from: E1.X$e */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "json", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.X$e$a */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1565e = new a();

            /* JADX INFO: renamed from: E1.X$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10867a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10867a f1566e = new C10867a();

                public C10867a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                    return it.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10867a.f1566e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (List) UiSettingsStorageImpl.this.jsonSerializer.mo13516a(json, a.f1565e);
        }
    }

    /* JADX INFO: renamed from: E1.X$f */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: E1.X$f$a */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final a f1568e = new a();

            /* JADX INFO: renamed from: E1.X$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10868a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C10868a f1569e = new C10868a();

                public C10868a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13966d();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10868a.f1569e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) UiSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1568e);
        }
    }

    /* JADX INFO: renamed from: E1.X$g */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "listValue", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<? extends Integer>, String> {

        /* JADX INFO: renamed from: E1.X$g$a */
        /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f1571e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list) {
                super(1);
                this.f1571e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2501a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1571e.iterator();
                while (it.hasNext()) {
                    jsonView.mo14001i(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2501a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<Integer> listValue) {
            Intrinsics3.m34267g(listValue, "listValue");
            return UiSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: E1.X$h */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "jsonString", "Lz1/j;", "a", "(Ljava/lang/String;)Lz1/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, LicenseExpirationNotification> {
        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseExpirationNotification invoke(String jsonString) {
            Intrinsics3.m34267g(jsonString, "jsonString");
            return (LicenseExpirationNotification) UiSettingsStorageImpl.this.jsonSerializer.mo13517b(jsonString, LicenseExpirationNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: E1.X$i */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public i(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((JsonSerializer2) this.receiver).mo13518c(p10);
        }
    }

    /* JADX INFO: renamed from: E1.X$j */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "jsonString", "Lz1/r;", "a", "(Ljava/lang/String;)Lz1/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<String, TrialExpirationNotification> {
        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrialExpirationNotification invoke(String jsonString) {
            Intrinsics3.m34267g(jsonString, "jsonString");
            return (TrialExpirationNotification) UiSettingsStorageImpl.this.jsonSerializer.mo13517b(jsonString, TrialExpirationNotification.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: E1.X$k */
    /* JADX INFO: compiled from: UiSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public k(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((JsonSerializer2) this.receiver).mo13518c(p10);
        }
    }

    public UiSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: B3, reason: from getter */
    public Boolean getIncompatibleVersionsDialogWasShown() {
        return this.incompatibleVersionsDialogWasShown;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: D1 */
    public void mo2424D1(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedStatisticsSortedByForCompanies, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: E0 */
    public Boolean mo2425E0() {
        return this.prefsAdapter.mo9397s(StorageKey2.ShowDeveloperToolsOnHomeScreen, this.showDeveloperToolsOnHomeScreen);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: F2 */
    public DatePeriod mo2426F2() {
        return (DatePeriod) this.prefsAdapter.mo9394p(StorageKey2.SelectedStatisticsDatePeriod, DatePeriod.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: H0 */
    public void mo2427H0(List<Integer> list) {
        this.prefsAdapter.mo9387i(StorageKey2.HiddenHomeCards, CollectionExtensions.m39815b(list), new g());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: H3 */
    public void mo2428H3(NetworkTypeForUI networkTypeForUI) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen, networkTypeForUI);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: I3, reason: from getter */
    public Boolean getNotificationsDialogAlreadyShown() {
        return this.notificationsDialogAlreadyShown;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: J2 */
    public void mo2430J2(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: K */
    public List<Integer> mo2431K() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.ApplicableHomeCardIds, this.applicableHomeCardIds, new a());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2432K3(TrialExpirationNotification trialExpirationNotification) {
        this.prefsAdapter.mo9387i(StorageKey2.TrialExpirationNotification, trialExpirationNotification, new k(this.jsonSerializer));
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: L0 */
    public void mo2433L0(NetworkTypeForUI networkTypeForUI) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen, networkTypeForUI);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: L3 */
    public void mo2434L3(Boolean bool) {
        this.notificationsDialogAlreadyShown = bool;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: M */
    public PromoNotification mo2435M() {
        return mo2447T3().m27608a();
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: M3 */
    public void mo2436M3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ForeverDismissedHttpsFilteringCard, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: N0 */
    public void mo2437N0(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: N3 */
    public String mo2438N3() {
        return this.prefsAdapter.mo9392n(StorageKey2.WhatsNewDialogShownLastVersion, this.whatsNewDialogShownLastVersion);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: O3 */
    public void mo2439O3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.IntegrationDialogWasShown, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: P3 */
    public Boolean mo2440P3() {
        return this.prefsAdapter.mo9397s(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Q2 */
    public Boolean mo2441Q2() {
        return this.prefsAdapter.mo9397s(StorageKey2.PrivateBrowserOnboardingShouldBeShown, this.privateBrowserOnboardingShouldBeShown);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Q3 */
    public void mo2442Q3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.NotificationsDialogShouldBeShown, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: R3 */
    public List<String> mo2443R3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.HiddenHomeCards, null, new e());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: S */
    public void mo2444S(PromoNotification promoNotification) {
        this.prefsAdapter.mo9382d(StorageKey2.PromoNotification, promoNotification);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: S3 */
    public void mo2445S3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.PrivateBrowserOnboardingShouldBeShown, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: T */
    public void mo2446T(DatePeriod datePeriod) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedStatisticsDatePeriod, datePeriod);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: T3 */
    public DecodedValue<PromoNotification, Integer> mo2447T3() {
        return this.prefsAdapter.mo9395q(StorageKey2.PromoNotification, PromoNotification.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: U1 */
    public void mo2448U1(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedStatisticsSortedByForApplications, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: U3 */
    public void mo2449U3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BackgroundActivityCardShouldBeShown, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: V1 */
    public NetworkTypeForUI mo2450V1() {
        return (NetworkTypeForUI) this.prefsAdapter.mo9394p(StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: V3 */
    public void mo2451V3(Boolean bool) {
        this.licenseOrTrialScreenExpiredShown = bool;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: W3 */
    public void mo2452W3(Boolean bool) {
        this.promoScreenShown = bool;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: X2 */
    public Set<String> mo2453X2() {
        return this.prefsAdapter.mo9379a(StorageKey2.ProcessedFiltersUpdatesProblemsSnacks, this.processedFiltersUpdatesProblemsSnacks);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: X3 */
    public void mo2454X3(Boolean bool) {
        this.incompatibleVersionsDialogWasShown = bool;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Y, reason: from getter */
    public Boolean getLicenseOrTrialScreenExpiredShown() {
        return this.licenseOrTrialScreenExpiredShown;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Y0, reason: from getter */
    public Boolean getPromoScreenShown() {
        return this.promoScreenShown;
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Y3 */
    public void mo2457Y3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ShowDeveloperToolsOnHomeScreen, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Z */
    public void mo2458Z(NetworkTypeForUI networkTypeForUI) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen, networkTypeForUI);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Z0 */
    public void mo2459Z0(NetworkTypeForUI networkTypeForUI) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen, networkTypeForUI);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: Z3 */
    public void mo2460Z3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ExitDialogShouldBeShown, bool);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: a1 */
    public GroupedStatisticsSortedBy mo2461a1() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: a4 */
    public void mo2462a4(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.WhatsNewDialogShownLastVersion, str);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: c0 */
    public NetworkTypeForUI mo2463c0() {
        return (NetworkTypeForUI) this.prefsAdapter.mo9394p(StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: d1 */
    public GroupedStatisticsSortedBy mo2464d1() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedStatisticsSortedByForCompanies, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: d3 */
    public CallToBuyLicenseNotification mo2465d3() {
        return (CallToBuyLicenseNotification) this.prefsAdapter.mo9381c(StorageKey2.CallToBuyLicenseNotification, this.callToBuyLicenseNotification, new c());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: e0 */
    public Boolean mo2466e0() {
        return this.prefsAdapter.mo9397s(StorageKey2.ForeverDismissedHttpsFilteringCard, this.foreverDismissedHttpsFilteringCard);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: i */
    public Boolean mo2467i() {
        return this.prefsAdapter.mo9397s(StorageKey2.NotificationsDialogShouldBeShown, this.notificationsDialogShouldBeShown);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: k3 */
    public GroupedStatisticsSortedBy mo2468k3() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: l0 */
    public Boolean mo2469l0() {
        return this.prefsAdapter.mo9397s(StorageKey2.IntegrationDialogWasShown, this.integrationDialogWasShown);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: n */
    public GroupedStatisticsSortedBy mo2470n() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: n2 */
    public void mo2471n2(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: n3 */
    public NetworkTypeForUI mo2472n3() {
        return (NetworkTypeForUI) this.prefsAdapter.mo9394p(StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: p3 */
    public Boolean mo2473p3() {
        return this.prefsAdapter.mo9397s(StorageKey2.ExitDialogShouldBeShown, this.exitDialogShouldBeShown);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: q */
    public LicenseExpirationNotification mo2474q() {
        return (LicenseExpirationNotification) this.prefsAdapter.mo9381c(StorageKey2.LicenseExpirationNotification, this.licenseExpirationNotification, new h());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: q0 */
    public NetworkTypeForUI mo2475q0() {
        return (NetworkTypeForUI) this.prefsAdapter.mo9394p(StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen, NetworkTypeForUI.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: q1 */
    public void mo2476q1(Set<String> set) {
        this.prefsAdapter.mo9393o(StorageKey2.ProcessedFiltersUpdatesProblemsSnacks, set);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: r */
    public GroupedStatisticsSortedBy mo2477r() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: r3 */
    public Boolean mo2478r3() {
        return this.prefsAdapter.mo9397s(StorageKey2.BackgroundActivityCardShouldBeShown, this.backgroundActivityCardShouldBeShown);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: s */
    public GroupedStatisticsSortedBy mo2479s() {
        return (GroupedStatisticsSortedBy) this.prefsAdapter.mo9394p(StorageKey2.SelectedStatisticsSortedByForApplications, GroupedStatisticsSortedBy.INSTANCE);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: s2 */
    public void mo2480s2(List<Integer> list) {
        this.prefsAdapter.mo9387i(StorageKey2.ApplicableHomeCardIds, CollectionExtensions.m39815b(list), new b());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: t1 */
    public TrialExpirationNotification mo2481t1() {
        return (TrialExpirationNotification) this.prefsAdapter.mo9381c(StorageKey2.TrialExpirationNotification, this.trialExpirationNotification, new j());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: u1 */
    public void mo2482u1(CallToBuyLicenseNotification callToBuyLicenseNotification) {
        this.prefsAdapter.mo9387i(StorageKey2.CallToBuyLicenseNotification, callToBuyLicenseNotification, new d(this.jsonSerializer));
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: y */
    public void mo2483y(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.prefsAdapter.mo9382d(StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen, groupedStatisticsSortedBy);
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: z1 */
    public List<Integer> mo2484z1() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.HiddenHomeCards, this.hiddenHomeCards, new f());
    }

    @Override // p042E1.UiSettingsStorage
    /* JADX INFO: renamed from: z2 */
    public void mo2485z2(LicenseExpirationNotification licenseExpirationNotification) {
        this.prefsAdapter.mo9387i(StorageKey2.LicenseExpirationNotification, licenseExpirationNotification, new i(this.jsonSerializer));
    }
}
