package t1;

/** UiSettingsStorageImpl.kt */
public final class X implements t1.W {
    public final r3.b a;
    public final a3.c b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public String f;
    public Boolean g;
    public Boolean h;
    public o1.j i;
    public o1.r j;
    public Boolean k;
    public o1.b l;
    public java.util.Set m;
    public Boolean n;
    public java.util.List o;
    public java.util.List p;
    public Boolean q;

    public X(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c E(t1.X item) {
        return item.b;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy A() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedSortedByOnAllSubdomainsStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI B() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedNetworkTypeForRequestsOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public Boolean C() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExitDialogShouldBeShown;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public Boolean D() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BackgroundActivityCardShouldBeShown;
        Boolean item3 = this.g;
        return item.a((h3.c) item2, item3);
    }

    public o1.r G() {
        r3.b item = this.a;
        o1.p item2 = o1.p.TrialExpirationNotification;
        o1.r item3 = this.j;
        t1.X$g item4 = new t1.X$g(this);
        Object object = item.o((h3.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (o1.r) object;
    }

    public void Z(o1.r item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.TrialExpirationNotification;
        a3.c item4 = this.b;
        t1.X$h item5 = new t1.X$h((Object) item4);
        item2.s((h3.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.NotificationsDialogShouldBeShown;
        Boolean item3 = this.q;
        return item.a((h3.c) item2, item3);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedSortedByForDomainsOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedStatisticsSortedByForApplications;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public java.util.List e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ApplicableHomeCardIds;
        java.util.List list = this.p;
        t1.X$a item3 = new t1.X$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI f() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public Boolean g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ForeverDismissedHttpsFilteringCard;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public Boolean h() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IntegrationDialogWasShown;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public o1.b h0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CallToBuyLicenseNotification;
        o1.b item3 = this.l;
        t1.X$b item4 = new t1.X$b(this);
        Object object = item.o((h3.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (o1.b) object;
    }

    public o1.j i() {
        r3.b item = this.a;
        o1.p item2 = o1.p.LicenseExpirationNotification;
        o1.j item3 = this.i;
        t1.X$e item4 = new t1.X$e(this);
        Object object = item.o((h3.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (o1.j) object;
    }

    public String j() {
        r3.b item = this.a;
        o1.p item2 = o1.p.WhatsNewDialogShownLastVersion;
        String text = this.f;
        return item.c((h3.c) item2, text);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI k() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedNetworkTypeForDnsOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public com.adguard.android.storage.PromoNotification l() {
        h3.a item = this.u();
        Object object = item.a();
        return (com.adguard.android.storage.PromoNotification) object;
    }

    public Boolean m() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ShowDeveloperToolsOnHomeScreen;
        Boolean item3 = this.n;
        return item.a((h3.c) item2, item3);
    }

    public Boolean n() {
        r3.b item = this.a;
        o1.p item2 = o1.p.MigrationOutcomeSucceeded;
        return item.a((h3.c) item2, (Boolean) null);
    }

    public void o(com.adguard.android.storage.PromoNotification promoNotification) {
        r3.b item = this.a;
        o1.p item2 = o1.p.PromoNotification;
        item.t((h3.c) item2, (t4.e) promoNotification);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy p() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedSortedByOnAllDomainsStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public void q(o1.j item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.LicenseExpirationNotification;
        a3.c item4 = this.b;
        t1.X$f item5 = new t1.X$f((Object) item4);
        item2.s((h3.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy r() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedStatisticsSortedByForCompanies;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) item3;
    }

    public java.util.List s() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HiddenHomeCards;
        java.util.List list = this.o;
        t1.X$d item3 = new t1.X$d(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI t() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedNetworkTypeForDataUsageOnStatisticsScreen;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion companion = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) item3;
    }

    public h3.a u() {
        r3.b item = this.a;
        o1.p item2 = o1.p.PromoNotification;
        com.adguard.android.storage.PromoNotification$Companion companion = com.adguard.android.storage.PromoNotification.Companion;
        return item.k((h3.c) item2, (t4.e$a) companion);
    }

    public void v(Boolean item) {
        this.k = item;
    }

    public com.adguard.android.storage.DatePeriod w() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedStatisticsDatePeriod;
        com.adguard.android.storage.DatePeriod.Companion companion = com.adguard.android.storage.DatePeriod.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.storage.DatePeriod) item3;
    }

    public Boolean x() {
        r3.b item = this.a;
        o1.p item2 = o1.p.PrivateBrowserOnboardingShouldBeShown;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public java.util.Set y() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ProcessedFiltersUpdatesProblemsSnacks;
        java.util.Set set = this.m;
        return item.d((h3.c) item2, set);
    }

    public void z(o1.b item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.CallToBuyLicenseNotification;
        a3.c item4 = this.b;
        t1.X$c item5 = new t1.X$c((Object) item4);
        item2.s((h3.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }
}
