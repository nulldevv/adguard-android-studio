package E1;

/** UiSettingsStorageImpl.kt */
public final class X implements E1.W {
    public final o4.b a;
    public final X3.c b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Boolean f;
    public String g;
    public Boolean h;
    public Boolean i;
    public z1.j j;
    public z1.r k;
    public Boolean l;
    public Boolean m;
    public Boolean n;
    public z1.b o;
    public java.util.Set p;
    public Boolean q;
    public java.util.List r;
    public java.util.List s;
    public Boolean t;

    public X(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c a(E1.X item) {
        return item.b;
    }

    public Boolean B3() {
        return this.e;
    }

    public void D1(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsSortedByForCompanies;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public Boolean E0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShowDeveloperToolsOnHomeScreen;
        Boolean item3 = this.q;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.storage.DatePeriod F2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsDatePeriod;
        com.adguard.android.storage.DatePeriod.Companion companion = com.adguard.android.storage.DatePeriod.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.storage.DatePeriod) item3;
    }

    public void H0(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HiddenHomeCards;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.X$g item3 = new E1.X$g(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void H3(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
        item.d((e4.c) item2, (x5.e) networkTypeForUI);
    }

    public Boolean I3() {
        return this.n;
    }

    public void J2(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public java.util.List K() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ApplicableHomeCardIds;
        java.util.List list = this.s;
        E1.X$a item3 = new E1.X$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void K3(z1.r item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.TrialExpirationNotification;
        X3.c item4 = this.b;
        E1.X$k item5 = new E1.X$k((Object) item4);
        item2.i((e4.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public void L0(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDnsOnStatisticsScreen;
        item.d((e4.c) item2, (x5.e) networkTypeForUI);
    }

    public void L3(Boolean item) {
        this.n = item;
    }

    public com.adguard.android.storage.PromoNotification M() {
        e4.a item = this.T3();
        Object object = item.a();
        return (com.adguard.android.storage.PromoNotification) object;
    }

    public void M3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ForeverDismissedHttpsFilteringCard;
        item2.m((e4.c) item3, item);
    }

    public void N0(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByOnAllSubdomainsStatisticsScreen;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public String N3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.WhatsNewDialogShownLastVersion;
        String text = this.g;
        return item.n((e4.c) item2, text);
    }

    public void O3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.IntegrationDialogWasShown;
        item2.m((e4.c) item3, item);
    }

    public Boolean P3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.MigrationOutcomeSucceeded;
        return item.s((e4.c) item2, (Boolean) null);
    }

    public Boolean Q2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.PrivateBrowserOnboardingShouldBeShown;
        Boolean item3 = this.i;
        return item.s((e4.c) item2, item3);
    }

    public void Q3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.NotificationsDialogShouldBeShown;
        item2.m((e4.c) item3, item);
    }

    public java.util.List R3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HiddenHomeCards;
        E1.X$e item3 = new E1.X$e(this);
        Object object = item.c((e4.c) item2, (Object) null, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void S(com.adguard.android.storage.PromoNotification promoNotification) {
        o4.b item = this.a;
        z1.p item2 = z1.p.PromoNotification;
        item.d((e4.c) item2, (x5.e) promoNotification);
    }

    public void S3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.PrivateBrowserOnboardingShouldBeShown;
        item2.m((e4.c) item3, item);
    }

    public void T(com.adguard.android.storage.DatePeriod datePeriod) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsDatePeriod;
        item.d((e4.c) item2, (x5.e) datePeriod);
    }

    public e4.a T3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.PromoNotification;
        com.adguard.android.storage.PromoNotification$Companion companion = com.adguard.android.storage.PromoNotification.Companion;
        return item.q((e4.c) item2, (x5.e$a) companion);
    }

    public void U1(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsSortedByForApplications;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public void U3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BackgroundActivityCardShouldBeShown;
        item2.m((e4.c) item3, item);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI V1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public void V3(Boolean item) {
        this.m = item;
    }

    public void W3(Boolean item) {
        this.l = item;
    }

    public java.util.Set X2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ProcessedFiltersUpdatesProblemsSnacks;
        java.util.Set set = this.p;
        return item.a((e4.c) item2, set);
    }

    public void X3(Boolean item) {
        this.e = item;
    }

    public Boolean Y() {
        return this.m;
    }

    public Boolean Y0() {
        return this.l;
    }

    public void Y3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ShowDeveloperToolsOnHomeScreen;
        item2.m((e4.c) item3, item);
    }

    public void Z(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForRequestsOnStatisticsScreen;
        item.d((e4.c) item2, (x5.e) networkTypeForUI);
    }

    public void Z0(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
        item.d((e4.c) item2, (x5.e) networkTypeForUI);
    }

    public void Z3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ExitDialogShouldBeShown;
        item2.m((e4.c) item3, item);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy a1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByOnAllDomainsStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public void a4(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.WhatsNewDialogShownLastVersion;
        item.j((e4.c) item2, text);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI c0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsSortedByForCompanies;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public z1.b d3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CallToBuyLicenseNotification;
        z1.b item3 = this.o;
        E1.X$c item4 = new E1.X$c(this);
        Object object = item.c((e4.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (z1.b) object;
    }

    public Boolean e0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ForeverDismissedHttpsFilteringCard;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean i() {
        o4.b item = this.a;
        z1.p item2 = z1.p.NotificationsDialogShouldBeShown;
        Boolean item3 = this.t;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy k3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByOnAllSubdomainsStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public Boolean l0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IntegrationDialogWasShown;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy n() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public void n2(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByOnAllDomainsStatisticsScreen;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI n3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForRequestsOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public Boolean p3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExitDialogShouldBeShown;
        Boolean item3 = this.f;
        return item.s((e4.c) item2, item3);
    }

    public z1.j q() {
        o4.b item = this.a;
        z1.p item2 = z1.p.LicenseExpirationNotification;
        z1.j item3 = this.j;
        E1.X$h item4 = new E1.X$h(this);
        Object object = item.c((e4.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (z1.j) object;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI q0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedNetworkTypeForDnsOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public void q1(java.util.Set set) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ProcessedFiltersUpdatesProblemsSnacks;
        item.o((e4.c) item2, set);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy r() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public Boolean r3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BackgroundActivityCardShouldBeShown;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy s() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedStatisticsSortedByForApplications;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public void s2(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ApplicableHomeCardIds;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.X$b item3 = new E1.X$b(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public z1.r t1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.TrialExpirationNotification;
        z1.r item3 = this.k;
        E1.X$j item4 = new E1.X$j(this);
        Object object = item.c((e4.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (z1.r) object;
    }

    public void u1(z1.b item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.CallToBuyLicenseNotification;
        X3.c item4 = this.b;
        E1.X$d item5 = new E1.X$d((Object) item4);
        item2.i((e4.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public void y(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
        item.d((e4.c) item2, (x5.e) groupedStatisticsSortedBy);
    }

    public java.util.List z1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HiddenHomeCards;
        java.util.List list = this.r;
        E1.X$f item3 = new E1.X$f(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void z2(z1.j item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.LicenseExpirationNotification;
        X3.c item4 = this.b;
        E1.X$i item5 = new E1.X$i((Object) item4);
        item2.i((e4.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }
}
