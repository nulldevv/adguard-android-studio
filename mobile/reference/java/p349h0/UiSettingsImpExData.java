package p349h0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.Card;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import java.util.List;
import p110L.DataKey;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: h0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: UiSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b'\b\u0086\b\u0018\u0000 O2\u00020\u0001:\u0001\"BÁ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!Jî\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b1\u00104R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b3\u00106\u001a\u0004\b7\u00108R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b5\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b<\u00108R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b=\u00108R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b;\u00108R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b9\u00108R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\b>\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010BR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bC\u0010%R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010BR\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b-\u0010MR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bN\u0010@\u001a\u0004\b?\u0010B¨\u0006P"}, m34209d2 = {"Lh0/a;", "LX3/b;", "Lcom/adguard/android/storage/DatePeriod;", "selectedStatisticsDatePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "selectedNetworkTypeForRequestsOnStatisticsScreen", "selectedNetworkTypeForDataUsageOnStatisticsScreen", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedStatisticsSortedByForApplications", "selectedStatisticsSortedByForCompanies", "selectedNetworkTypeForDnsOnStatisticsScreen", "selectedSortedByOnAllDomainsStatisticsScreen", "selectedSortedByOnAllSubdomainsStatisticsScreen", "selectedSortedByForDomainsOnCompanyStatisticsScreen", "selectedSortedByForApplicationsOnCompanyStatisticsScreen", "selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen", "", "foreverDismissedHttpsFilteringSnackbar", "integrationDialogWasShown", "exitDialogShouldBeShown", "", "whatsNewDialogShownLastVersion", "privateBrowserOnboardingShouldBeShown", "", "Lcom/adguard/android/model/Card;", "hiddenHomeCards", "showDeveloperToolsOnHomeScreen", "<init>", "(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)Lh0/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/storage/DatePeriod;", "p", "()Lcom/adguard/android/storage/DatePeriod;", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "k", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "j", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "q", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "l", "r", "m", "n", "o", "h", "s", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "t", "f", "u", "c", "v", "Ljava/lang/String;", "w", "g", "x", "Ljava/util/List;", "()Ljava/util/List;", "y", "z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class UiSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final DatePeriod selectedStatisticsDatePeriod;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final NetworkTypeForUI selectedNetworkTypeForRequestsOnStatisticsScreen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final NetworkTypeForUI selectedNetworkTypeForDataUsageOnStatisticsScreen;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedStatisticsSortedByForApplications;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedStatisticsSortedByForCompanies;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final NetworkTypeForUI selectedNetworkTypeForDnsOnStatisticsScreen;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedSortedByOnAllDomainsStatisticsScreen;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedSortedByOnAllSubdomainsStatisticsScreen;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedSortedByForDomainsOnCompanyStatisticsScreen;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final GroupedStatisticsSortedBy selectedSortedByForApplicationsOnCompanyStatisticsScreen;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final NetworkTypeForUI selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final Boolean foreverDismissedHttpsFilteringSnackbar;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Boolean integrationDialogWasShown;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Boolean exitDialogShouldBeShown;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final String whatsNewDialogShownLastVersion;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Boolean privateBrowserOnboardingShouldBeShown;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final List<Card> hiddenHomeCards;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Boolean showDeveloperToolsOnHomeScreen;

    /* JADX INFO: renamed from: h0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UiSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lh0/a$a;", "", "<init>", "()V", "Lh0/a;", "a", "()Lh0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final UiSettingsImpExData m29456a() {
            return new UiSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: h0.a$b */
    /* JADX INFO: compiled from: UiSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "Lcom/adguard/android/model/Card;", "card", "Le7/E;", "a", "(Lc4/b;Lcom/adguard/android/model/Card;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, Card, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f32607e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m29457a(SerializedJsonView arrayView, Card card) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(card, "card");
            arrayView.mo13999g(card.name());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, Card card) {
            m29457a(serializedJsonView, card);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiSettingsImpExData(DatePeriod datePeriod, NetworkTypeForUI networkTypeForUI, NetworkTypeForUI networkTypeForUI2, GroupedStatisticsSortedBy groupedStatisticsSortedBy, GroupedStatisticsSortedBy groupedStatisticsSortedBy2, NetworkTypeForUI networkTypeForUI3, GroupedStatisticsSortedBy groupedStatisticsSortedBy3, GroupedStatisticsSortedBy groupedStatisticsSortedBy4, GroupedStatisticsSortedBy groupedStatisticsSortedBy5, GroupedStatisticsSortedBy groupedStatisticsSortedBy6, NetworkTypeForUI networkTypeForUI4, Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4, List<? extends Card> list, Boolean bool5) {
        this.selectedStatisticsDatePeriod = datePeriod;
        this.selectedNetworkTypeForRequestsOnStatisticsScreen = networkTypeForUI;
        this.selectedNetworkTypeForDataUsageOnStatisticsScreen = networkTypeForUI2;
        this.selectedStatisticsSortedByForApplications = groupedStatisticsSortedBy;
        this.selectedStatisticsSortedByForCompanies = groupedStatisticsSortedBy2;
        this.selectedNetworkTypeForDnsOnStatisticsScreen = networkTypeForUI3;
        this.selectedSortedByOnAllDomainsStatisticsScreen = groupedStatisticsSortedBy3;
        this.selectedSortedByOnAllSubdomainsStatisticsScreen = groupedStatisticsSortedBy4;
        this.selectedSortedByForDomainsOnCompanyStatisticsScreen = groupedStatisticsSortedBy5;
        this.selectedSortedByForApplicationsOnCompanyStatisticsScreen = groupedStatisticsSortedBy6;
        this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen = networkTypeForUI4;
        this.foreverDismissedHttpsFilteringSnackbar = bool;
        this.integrationDialogWasShown = bool2;
        this.exitDialogShouldBeShown = bool3;
        this.whatsNewDialogShownLastVersion = str;
        this.privateBrowserOnboardingShouldBeShown = bool4;
        this.hiddenHomeCards = list;
        this.showDeveloperToolsOnHomeScreen = bool5;
    }

    /* JADX INFO: renamed from: a */
    public final UiSettingsImpExData m29437a(DatePeriod selectedStatisticsDatePeriod, NetworkTypeForUI selectedNetworkTypeForRequestsOnStatisticsScreen, NetworkTypeForUI selectedNetworkTypeForDataUsageOnStatisticsScreen, GroupedStatisticsSortedBy selectedStatisticsSortedByForApplications, GroupedStatisticsSortedBy selectedStatisticsSortedByForCompanies, NetworkTypeForUI selectedNetworkTypeForDnsOnStatisticsScreen, GroupedStatisticsSortedBy selectedSortedByOnAllDomainsStatisticsScreen, GroupedStatisticsSortedBy selectedSortedByOnAllSubdomainsStatisticsScreen, GroupedStatisticsSortedBy selectedSortedByForDomainsOnCompanyStatisticsScreen, GroupedStatisticsSortedBy selectedSortedByForApplicationsOnCompanyStatisticsScreen, NetworkTypeForUI selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen, Boolean foreverDismissedHttpsFilteringSnackbar, Boolean integrationDialogWasShown, Boolean exitDialogShouldBeShown, String whatsNewDialogShownLastVersion, Boolean privateBrowserOnboardingShouldBeShown, List<? extends Card> hiddenHomeCards, Boolean showDeveloperToolsOnHomeScreen) {
        return new UiSettingsImpExData(selectedStatisticsDatePeriod, selectedNetworkTypeForRequestsOnStatisticsScreen, selectedNetworkTypeForDataUsageOnStatisticsScreen, selectedStatisticsSortedByForApplications, selectedStatisticsSortedByForCompanies, selectedNetworkTypeForDnsOnStatisticsScreen, selectedSortedByOnAllDomainsStatisticsScreen, selectedSortedByOnAllSubdomainsStatisticsScreen, selectedSortedByForDomainsOnCompanyStatisticsScreen, selectedSortedByForApplicationsOnCompanyStatisticsScreen, selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen, foreverDismissedHttpsFilteringSnackbar, integrationDialogWasShown, exitDialogShouldBeShown, whatsNewDialogShownLastVersion, privateBrowserOnboardingShouldBeShown, hiddenHomeCards, showDeveloperToolsOnHomeScreen);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getExitDialogShouldBeShown() {
        return this.exitDialogShouldBeShown;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getForeverDismissedHttpsFilteringSnackbar() {
        return this.foreverDismissedHttpsFilteringSnackbar;
    }

    /* JADX INFO: renamed from: e */
    public final List<Card> m29440e() {
        return this.hiddenHomeCards;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiSettingsImpExData)) {
            return false;
        }
        UiSettingsImpExData uiSettingsImpExData = (UiSettingsImpExData) other;
        return this.selectedStatisticsDatePeriod == uiSettingsImpExData.selectedStatisticsDatePeriod && this.selectedNetworkTypeForRequestsOnStatisticsScreen == uiSettingsImpExData.selectedNetworkTypeForRequestsOnStatisticsScreen && this.selectedNetworkTypeForDataUsageOnStatisticsScreen == uiSettingsImpExData.selectedNetworkTypeForDataUsageOnStatisticsScreen && this.selectedStatisticsSortedByForApplications == uiSettingsImpExData.selectedStatisticsSortedByForApplications && this.selectedStatisticsSortedByForCompanies == uiSettingsImpExData.selectedStatisticsSortedByForCompanies && this.selectedNetworkTypeForDnsOnStatisticsScreen == uiSettingsImpExData.selectedNetworkTypeForDnsOnStatisticsScreen && this.selectedSortedByOnAllDomainsStatisticsScreen == uiSettingsImpExData.selectedSortedByOnAllDomainsStatisticsScreen && this.selectedSortedByOnAllSubdomainsStatisticsScreen == uiSettingsImpExData.selectedSortedByOnAllSubdomainsStatisticsScreen && this.selectedSortedByForDomainsOnCompanyStatisticsScreen == uiSettingsImpExData.selectedSortedByForDomainsOnCompanyStatisticsScreen && this.selectedSortedByForApplicationsOnCompanyStatisticsScreen == uiSettingsImpExData.selectedSortedByForApplicationsOnCompanyStatisticsScreen && this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen == uiSettingsImpExData.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen && Intrinsics3.m34262b(this.foreverDismissedHttpsFilteringSnackbar, uiSettingsImpExData.foreverDismissedHttpsFilteringSnackbar) && Intrinsics3.m34262b(this.integrationDialogWasShown, uiSettingsImpExData.integrationDialogWasShown) && Intrinsics3.m34262b(this.exitDialogShouldBeShown, uiSettingsImpExData.exitDialogShouldBeShown) && Intrinsics3.m34262b(this.whatsNewDialogShownLastVersion, uiSettingsImpExData.whatsNewDialogShownLastVersion) && Intrinsics3.m34262b(this.privateBrowserOnboardingShouldBeShown, uiSettingsImpExData.privateBrowserOnboardingShouldBeShown) && Intrinsics3.m34262b(this.hiddenHomeCards, uiSettingsImpExData.hiddenHomeCards) && Intrinsics3.m34262b(this.showDeveloperToolsOnHomeScreen, uiSettingsImpExData.showDeveloperToolsOnHomeScreen);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIntegrationDialogWasShown() {
        return this.integrationDialogWasShown;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getPrivateBrowserOnboardingShouldBeShown() {
        return this.privateBrowserOnboardingShouldBeShown;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NetworkTypeForUI getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen() {
        return this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
    }

    public int hashCode() {
        DatePeriod datePeriod = this.selectedStatisticsDatePeriod;
        int iHashCode = (datePeriod == null ? 0 : datePeriod.hashCode()) * 31;
        NetworkTypeForUI networkTypeForUI = this.selectedNetworkTypeForRequestsOnStatisticsScreen;
        int iHashCode2 = (iHashCode + (networkTypeForUI == null ? 0 : networkTypeForUI.hashCode())) * 31;
        NetworkTypeForUI networkTypeForUI2 = this.selectedNetworkTypeForDataUsageOnStatisticsScreen;
        int iHashCode3 = (iHashCode2 + (networkTypeForUI2 == null ? 0 : networkTypeForUI2.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.selectedStatisticsSortedByForApplications;
        int iHashCode4 = (iHashCode3 + (groupedStatisticsSortedBy == null ? 0 : groupedStatisticsSortedBy.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.selectedStatisticsSortedByForCompanies;
        int iHashCode5 = (iHashCode4 + (groupedStatisticsSortedBy2 == null ? 0 : groupedStatisticsSortedBy2.hashCode())) * 31;
        NetworkTypeForUI networkTypeForUI3 = this.selectedNetworkTypeForDnsOnStatisticsScreen;
        int iHashCode6 = (iHashCode5 + (networkTypeForUI3 == null ? 0 : networkTypeForUI3.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy3 = this.selectedSortedByOnAllDomainsStatisticsScreen;
        int iHashCode7 = (iHashCode6 + (groupedStatisticsSortedBy3 == null ? 0 : groupedStatisticsSortedBy3.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy4 = this.selectedSortedByOnAllSubdomainsStatisticsScreen;
        int iHashCode8 = (iHashCode7 + (groupedStatisticsSortedBy4 == null ? 0 : groupedStatisticsSortedBy4.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy5 = this.selectedSortedByForDomainsOnCompanyStatisticsScreen;
        int iHashCode9 = (iHashCode8 + (groupedStatisticsSortedBy5 == null ? 0 : groupedStatisticsSortedBy5.hashCode())) * 31;
        GroupedStatisticsSortedBy groupedStatisticsSortedBy6 = this.selectedSortedByForApplicationsOnCompanyStatisticsScreen;
        int iHashCode10 = (iHashCode9 + (groupedStatisticsSortedBy6 == null ? 0 : groupedStatisticsSortedBy6.hashCode())) * 31;
        NetworkTypeForUI networkTypeForUI4 = this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
        int iHashCode11 = (iHashCode10 + (networkTypeForUI4 == null ? 0 : networkTypeForUI4.hashCode())) * 31;
        Boolean bool = this.foreverDismissedHttpsFilteringSnackbar;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.integrationDialogWasShown;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.exitDialogShouldBeShown;
        int iHashCode14 = (iHashCode13 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.whatsNewDialogShownLastVersion;
        int iHashCode15 = (iHashCode14 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool4 = this.privateBrowserOnboardingShouldBeShown;
        int iHashCode16 = (iHashCode15 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<Card> list = this.hiddenHomeCards;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool5 = this.showDeveloperToolsOnHomeScreen;
        return iHashCode17 + (bool5 != null ? bool5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final NetworkTypeForUI getSelectedNetworkTypeForDataUsageOnStatisticsScreen() {
        return this.selectedNetworkTypeForDataUsageOnStatisticsScreen;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final NetworkTypeForUI getSelectedNetworkTypeForDnsOnStatisticsScreen() {
        return this.selectedNetworkTypeForDnsOnStatisticsScreen;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final NetworkTypeForUI getSelectedNetworkTypeForRequestsOnStatisticsScreen() {
        return this.selectedNetworkTypeForRequestsOnStatisticsScreen;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedSortedByForApplicationsOnCompanyStatisticsScreen() {
        return this.selectedSortedByForApplicationsOnCompanyStatisticsScreen;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedSortedByForDomainsOnCompanyStatisticsScreen() {
        return this.selectedSortedByForDomainsOnCompanyStatisticsScreen;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedSortedByOnAllDomainsStatisticsScreen() {
        return this.selectedSortedByOnAllDomainsStatisticsScreen;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedSortedByOnAllSubdomainsStatisticsScreen() {
        return this.selectedSortedByOnAllSubdomainsStatisticsScreen;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final DatePeriod getSelectedStatisticsDatePeriod() {
        return this.selectedStatisticsDatePeriod;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedStatisticsSortedByForApplications() {
        return this.selectedStatisticsSortedByForApplications;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final GroupedStatisticsSortedBy getSelectedStatisticsSortedByForCompanies() {
        return this.selectedStatisticsSortedByForCompanies;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getShowDeveloperToolsOnHomeScreen() {
        return this.showDeveloperToolsOnHomeScreen;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        DatePeriod datePeriod = this.selectedStatisticsDatePeriod;
        if (datePeriod != null) {
            view.mo13997e(DataKey.SelectedStatisticsDatePeriod.getIdentifier(), datePeriod.name());
        }
        NetworkTypeForUI networkTypeForUI = this.selectedNetworkTypeForRequestsOnStatisticsScreen;
        if (networkTypeForUI != null) {
            view.mo13997e(DataKey.SelectedNetworkTypeForRequestsOnStatisticsScreen.getIdentifier(), networkTypeForUI.name());
        }
        NetworkTypeForUI networkTypeForUI2 = this.selectedNetworkTypeForDataUsageOnStatisticsScreen;
        if (networkTypeForUI2 != null) {
            view.mo13997e(DataKey.SelectedNetworkTypeForDataUsageOnStatisticsScreen.getIdentifier(), networkTypeForUI2.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.selectedStatisticsSortedByForApplications;
        if (groupedStatisticsSortedBy != null) {
            view.mo13997e(DataKey.SelectedStatisticsSortedByForApplications.getIdentifier(), groupedStatisticsSortedBy.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.selectedStatisticsSortedByForCompanies;
        if (groupedStatisticsSortedBy2 != null) {
            view.mo13997e(DataKey.SelectedStatisticsSortedByForCompanies.getIdentifier(), groupedStatisticsSortedBy2.name());
        }
        NetworkTypeForUI networkTypeForUI3 = this.selectedNetworkTypeForDnsOnStatisticsScreen;
        if (networkTypeForUI3 != null) {
            view.mo13997e(DataKey.SelectedNetworkTypeForDnsOnStatisticsScreen.getIdentifier(), networkTypeForUI3.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy3 = this.selectedSortedByOnAllDomainsStatisticsScreen;
        if (groupedStatisticsSortedBy3 != null) {
            view.mo13997e(DataKey.SelectedSortedByOnAllDomainsStatisticsScreen.getIdentifier(), groupedStatisticsSortedBy3.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy4 = this.selectedSortedByOnAllSubdomainsStatisticsScreen;
        if (groupedStatisticsSortedBy4 != null) {
            view.mo13997e(DataKey.SelectedSortedByOnAllSubdomainsStatisticsScreen.getIdentifier(), groupedStatisticsSortedBy4.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy5 = this.selectedSortedByForDomainsOnCompanyStatisticsScreen;
        if (groupedStatisticsSortedBy5 != null) {
            view.mo13997e(DataKey.SelectedSortedByForDomainsOnCompanyStatisticsScreen.getIdentifier(), groupedStatisticsSortedBy5.name());
        }
        GroupedStatisticsSortedBy groupedStatisticsSortedBy6 = this.selectedSortedByForApplicationsOnCompanyStatisticsScreen;
        if (groupedStatisticsSortedBy6 != null) {
            view.mo13997e(DataKey.SelectedSortedByForApplicationsOnCompanyStatisticsScreen.getIdentifier(), groupedStatisticsSortedBy6.name());
        }
        NetworkTypeForUI networkTypeForUI4 = this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
        if (networkTypeForUI4 != null) {
            view.mo13997e(DataKey.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen.getIdentifier(), networkTypeForUI4.name());
        }
        List<Card> list = this.hiddenHomeCards;
        if (list != null) {
            view.mo14000h(DataKey.HiddenHomeCards.getIdentifier(), list, b.f32607e);
        }
        view.mo14007o(DataKey.ForeverDismissedHttpsFilteringSnackbar.getIdentifier(), this.foreverDismissedHttpsFilteringSnackbar);
        view.mo14007o(DataKey.IntegrationDialogWasShown.getIdentifier(), this.integrationDialogWasShown);
        view.mo14007o(DataKey.ExitDialogShouldBeShown.getIdentifier(), this.exitDialogShouldBeShown);
        view.mo13997e(DataKey.WhatsNewDialogShownLastVersion.getIdentifier(), this.whatsNewDialogShownLastVersion);
        view.mo14007o(DataKey.PrivateBrowserOnboardingShouldBeShown.getIdentifier(), this.privateBrowserOnboardingShouldBeShown);
        view.mo14007o(DataKey.ShowDeveloperToolsOnHomeScreen.getIdentifier(), this.showDeveloperToolsOnHomeScreen);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getWhatsNewDialogShownLastVersion() {
        return this.whatsNewDialogShownLastVersion;
    }

    public String toString() {
        return "UiSettingsImpExData(selectedStatisticsDatePeriod=" + this.selectedStatisticsDatePeriod + ", selectedNetworkTypeForRequestsOnStatisticsScreen=" + this.selectedNetworkTypeForRequestsOnStatisticsScreen + ", selectedNetworkTypeForDataUsageOnStatisticsScreen=" + this.selectedNetworkTypeForDataUsageOnStatisticsScreen + ", selectedStatisticsSortedByForApplications=" + this.selectedStatisticsSortedByForApplications + ", selectedStatisticsSortedByForCompanies=" + this.selectedStatisticsSortedByForCompanies + ", selectedNetworkTypeForDnsOnStatisticsScreen=" + this.selectedNetworkTypeForDnsOnStatisticsScreen + ", selectedSortedByOnAllDomainsStatisticsScreen=" + this.selectedSortedByOnAllDomainsStatisticsScreen + ", selectedSortedByOnAllSubdomainsStatisticsScreen=" + this.selectedSortedByOnAllSubdomainsStatisticsScreen + ", selectedSortedByForDomainsOnCompanyStatisticsScreen=" + this.selectedSortedByForDomainsOnCompanyStatisticsScreen + ", selectedSortedByForApplicationsOnCompanyStatisticsScreen=" + this.selectedSortedByForApplicationsOnCompanyStatisticsScreen + ", selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen=" + this.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen + ", foreverDismissedHttpsFilteringSnackbar=" + this.foreverDismissedHttpsFilteringSnackbar + ", integrationDialogWasShown=" + this.integrationDialogWasShown + ", exitDialogShouldBeShown=" + this.exitDialogShouldBeShown + ", whatsNewDialogShownLastVersion=" + this.whatsNewDialogShownLastVersion + ", privateBrowserOnboardingShouldBeShown=" + this.privateBrowserOnboardingShouldBeShown + ", hiddenHomeCards=" + this.hiddenHomeCards + ", showDeveloperToolsOnHomeScreen=" + this.showDeveloperToolsOnHomeScreen + ")";
    }
}
