package lowered.k0;

/** TimelineTerminal_N88.kt (k0.f) */
public final class TimelineTerminal_N88 {
    /** Lk0/f$a; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object context;
    /** Ll4/c; */
    public Object fsAdapter;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** LX3/a; */
    public Object filtersI18DtoAdapter;
    /** LX3/a; */
    public Object filtersTagI18DtoAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.TimelineTerminal_N88$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.TimelineTerminal_N88$a) o0).$init(o1);
        api.k0.TimelineTerminal_N88.o = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.k0.TimelineTerminal_N88.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.k0.TimelineTerminal_N88.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object fsAdapter, Object zipperFactory, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(zipperFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.F1.TimelinePoints$k.$allocate();
        ((api.F1.TimelinePoints$k) o0).$init();
        zipperFactory = ((api.r4.AndroidZipperFactory) zipperFactory).a(fsAdapter);
        i1 = 88;
        ((api.k0.TimelineZipTerminal) self).$init(i1, o0, zipperFactory);
        ((api.k0.TimelineTerminal_N88) self).context = context;
        ((api.k0.TimelineTerminal_N88) self).fsAdapter = fsAdapter;
        ((api.k0.TimelineTerminal_N88) self).jsonSerializer = jsonSerializer;
        ((api.k0.TimelineTerminal_N88) self).threading = threading;
        context = api.b4.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.k0.TimelineTerminal_N88$c.e;
        ((api.b4.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.k0.TimelineTerminal_N88) self).filtersI18DtoAdapter = context;
        context = api.b4.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.k0.TimelineTerminal_N88$d.e;
        ((api.b4.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.k0.TimelineTerminal_N88) self).filtersTagI18DtoAdapter = context;
        return;
    }

    /** A(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).x0(arg2, arg3, arg4);
        return iA0;
    }

    /** B(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).B0(arg2, arg3, arg4);
        return iA0;
    }

    /** B0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int B0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2010731887: block = 96; continue;
                        case -1907252965: block = 89; continue;
                        case -1514427420: block = 86; continue;
                        case -1219011918: block = 79; continue;
                        case -1154135671: block = 72; continue;
                        case -1070977254: block = 69; continue;
                        case -876440325: block = 66; continue;
                        case -405346138: block = 63; continue;
                        case -105624848: block = 56; continue;
                        case 111639402: block = 53; continue;
                        case 226787640: block = 50; continue;
                        case 302075354: block = 43; continue;
                        case 384945284: block = 36; continue;
                        case 498521688: block = 29; continue;
                        case 506030805: block = 26; continue;
                        case 1530175078: block = 23; continue;
                        case 1926977582: block = 16; continue;
                        case 2131370891: block = 9; continue;
                        case 2141713389: block = 2; continue;
                    }
                case 1:
                    block = 103; continue;
                case 2:
                    o0 = "SelectedStatisticsDatePeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 103; continue;
                case 4:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 5:
                    name = ((api.k0.TimelineTerminal_N88) self).H(name);
                    if (name == null) { block = 7; continue; }
                case 6:
                    iA2 = ((api.L1.DatePeriod_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 7:
                    if (o1 == null) { block = 103; continue; }
                case 8:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_date_period";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 9:
                    o0 = "SelectedSortedByOnAllDomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 103; continue;
                case 11:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 12:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 14; continue; }
                case 13:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 14:
                    if (o1 == null) { block = 103; continue; }
                case 15:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_on_all_domains_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 16:
                    o0 = "SelectedNetworkTypeForRequestsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 103; continue;
                case 18:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 19:
                    name = ((api.k0.TimelineTerminal_N88) self).O(name);
                    if (name == null) { block = 21; continue; }
                case 20:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 21:
                    if (o1 == null) { block = 103; continue; }
                case 22:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_requests_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 23:
                    o0 = "PrivateBrowserCardShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    block = 103; continue;
                case 25:
                    o0 = "private_browser_card_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 26:
                    o0 = "ExitDialogShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 103; continue;
                case 28:
                    o0 = "exit_dialog_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 29:
                    o0 = "SelectedSortedByForDomainsOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 103; continue;
                case 31:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 32:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 34; continue; }
                case 33:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 34:
                    if (o1 == null) { block = 103; continue; }
                case 35:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_for_domains_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 36:
                    o0 = "SelectedStatisticsSortedByForCompanies";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 103; continue;
                case 38:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 39:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 103; continue; }
                case 42:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_sorted_by_for_companies";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 43:
                    o0 = "SelectedStatisticsSortedByForApplications";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 103; continue;
                case 45:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 46:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 48; continue; }
                case 47:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 48:
                    if (o1 == null) { block = 103; continue; }
                case 49:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_sorted_by_for_applications";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 50:
                    o0 = "ShowDeveloperToolsOnHomeScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 103; continue;
                case 52:
                    o0 = "show_developer_tools_on_home_screen";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 53:
                    o0 = "WhatsNewDialogShownLastVersion";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 55; continue; }
                case 54:
                    block = 103; continue;
                case 55:
                    o0 = "whats_new_dialog_shown_last_version";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 56:
                    o0 = "SelectedSortedByForApplicationsOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 58; continue; }
                case 57:
                    block = 103; continue;
                case 58:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 59:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 61; continue; }
                case 60:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 61:
                    if (o1 == null) { block = 103; continue; }
                case 62:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_for_applications_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 63:
                    o0 = "ForeverDismissedHttpsFilteringSnackbar";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 103; continue;
                case 65:
                    o0 = "forever_dismissed_https_filtering_snackbar";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 66:
                    o0 = "PrivateBrowserOnboardingShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 103; continue;
                case 68:
                    o0 = "private_browser_onboarding_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 69:
                    o0 = "HiddenHomeCards";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 71; continue; }
                case 70:
                    block = 103; continue;
                case 71:
                    i2 = ((api.k0.TimelineTerminal_N88) self).j0(basePrefsAdapter, name, view);
                    block = 103; continue;
                case 72:
                    o0 = "SelectedNetworkTypeForDataUsageOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    block = 103; continue;
                case 74:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 75:
                    name = ((api.k0.TimelineTerminal_N88) self).O(name);
                    if (name == null) { block = 77; continue; }
                case 76:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 77:
                    if (o1 == null) { block = 103; continue; }
                case 78:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_data_usage_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 79:
                    o0 = "SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 81; continue; }
                case 80:
                    block = 103; continue;
                case 81:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 82:
                    name = ((api.k0.TimelineTerminal_N88) self).O(name);
                    if (name == null) { block = 84; continue; }
                case 83:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 84:
                    if (o1 == null) { block = 103; continue; }
                case 85:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_data_usage_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 86:
                    o0 = "IntegrationDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 88; continue; }
                case 87:
                    block = 103; continue;
                case 88:
                    o0 = "integration_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 103; continue;
                case 89:
                    o0 = "SelectedNetworkTypeForDnsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 91; continue; }
                case 90:
                    block = 103; continue;
                case 91:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 92:
                    name = ((api.k0.TimelineTerminal_N88) self).O(name);
                    if (name == null) { block = 94; continue; }
                case 93:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 94:
                    if (o1 == null) { block = 103; continue; }
                case 95:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_dns_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 103; continue;
                case 96:
                    o0 = "SelectedSortedByOnAllSubdomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 98; continue; }
                case 97:
                    block = 103; continue;
                case 98:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 103; continue; }
                case 99:
                    name = ((api.k0.TimelineTerminal_N88) self).L(name);
                    if (name == null) { block = 101; continue; }
                case 100:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 101:
                    if (o1 == null) { block = 103; continue; }
                case 102:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_on_all_subdomains_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                case 103:
                    return i2;
            }
        }
    }

    /** C(Lk0/f;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int C(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).C0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** C0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int C0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "UserscriptsEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    storageFsAdapter = "userscripts_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 11; continue;
                case 2:
                    o0 = "Userscripts";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = api.k0.TimelineTerminal_N88$V.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    iA4 = 0;
                    view = null;
                    if (name == null) { block = 5; continue; }
                case 4:
                    name = api.f7.q.i0(name);
                    block = 6; continue;
                case 5:
                    name = view;
                case 6:
                    if (name == null) { block = 8; continue; }
                case 7:
                    ((api.k0.TimelineTerminal_N88) self).D0(storageFsAdapter, basePrefsAdapter, name);
                    view = name;
                case 8:
                    if (view == null) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    block = 11; continue;
                case 10:
                    iA1 = i1;
                case 11:
                    return iA1;
            }
        }
    }

    /** D(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).F0(arg2, arg3, arg4);
        return iA0;
    }

    /** D0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void D0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object userscriptsJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        long l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = storageFsAdapter;
                    o2 = basePrefsAdapter;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.java.lang.Iterable) userscriptsJsonDto).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 18; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.L1.UserscriptJsonDto_N93_3707ec4543.class);
                    o6 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o5).a();
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o8 = ((api.L1.UserscriptMeta_N93_3707ec4543) o6).c();
                    if (o8 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o7 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o5).c();
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o5 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o5).b();
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o10 = ((api.L1.UserscriptMeta_N93_3707ec4543) o6).a();
                    if (o10 == null) { block = 1; continue; }
                case 11:
                    o9 = ((api.L1.UserscriptMeta_N93_3707ec4543) o6).d();
                    o6 = ((api.L1.UserscriptMeta_N93_3707ec4543) o6).b();
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    l11 = ((api.java.lang.Long) o6).longValue();
                    block = 14; continue;
                case 13:
                    l11 = 0L;
                case 14:
                    o6 = api.L1.StorageFileLayout_N93_3707ec4543.a;
                    o13 = ((api.L1.StorageFileLayout_N93_3707ec4543) o6).c(o5);
                    o14 = ((api.L1.StorageFileLayout_N93_3707ec4543) o6).c(o7);
                    o15 = ((api.L1.StorageFileLayout_N93_3707ec4543) o6).d(o13);
                    o6 = ((api.L1.StorageFileLayout_N93_3707ec4543) o6).e(o14);
                    i5 = ((api.k0.TimelineTerminal_N88) o0).c0(o1, o5, o15);
                    if (i5 == 0) { block = 1; continue; }
                case 15:
                    i5 = ((api.k0.TimelineTerminal_N88) o0).c0(o1, o7, o6);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    block = 1; continue;
                case 17:
                    o5 = api.L1.UserscriptInfo_N93_3707ec4543.$allocate();
                    o6 = api.java.lang.Long.valueOf(l11);
                    o7 = o5;
                    o11 = o14;
                    o12 = o13;
                    o13 = o6;
                    ((api.L1.UserscriptInfo_N93_3707ec4543) o7).$init(o8, o9, o10, o11, o12, o13);
                    ((api.java.util.ArrayList) o3).add(o5);
                    block = 1; continue;
                case 18:
                    i1 = ((api.java.util.List) userscriptsJsonDto).isEmpty();
                    o4 = "userscript_infos";
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = "[]";
                    ((api.k0.TimelineTerminal_N88) o0).y0(o2, o4, o1);
                    block = 24; continue;
                case 20:
                    o1 = api.f7.q.Z0(o3);
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    o3 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o3).$init(o1);
                    block = 23; continue;
                case 22:
                    i3 = 0;
                    o3 = null;
                case 23:
                    ((api.k0.TimelineTerminal_N88) o0).o0(o2, o4, o3);
                case 24:
                    return;
            }
        }
    }

    /** E(Ljava/lang/String;)LL1/a; */
    public static Object E(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -841968682: block = 17; continue;
                        case 68476: block = 14; continue;
                        case 2255364: block = 11; continue;
                        case 752400547: block = 8; continue;
                        case 828390253: block = 5; continue;
                        case 897966129: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "ThreeHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.ThreeHours;
                    block = 20; continue;
                case 5:
                    o0 = "SixHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.SixHours;
                    block = 20; continue;
                case 8:
                    o0 = "TwoDays";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.TwoDays;
                    block = 20; continue;
                case 11:
                    o0 = "Hour";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.Hour;
                    block = 20; continue;
                case 14:
                    o0 = "Day";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.Day;
                    block = 20; continue;
                case 17:
                    o0 = "TwelveHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.TwelveHours;
                case 20:
                    return string;
            }
        }
    }

    /** E0(LN/a;Lo4/b;)V */
    public static void E0(Object self, Object manifest, Object basePrefsAdapter) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (manifest != null) { block = 2; continue; }
                case 1:
                    manifest = api.k0.TimelineTerminal_N88.p;
                    basePrefsAdapter = "Manifest has not been parsed but should be";
                    ((api.C3.Logger) manifest).warn(basePrefsAdapter);
                    return;
                case 2:
                    manifest = ((api.N.Manifest_V2) manifest).getId();
                    if (manifest != null) { block = 4; continue; }
                case 3:
                    manifest = api.k0.TimelineTerminal_N88.p;
                    basePrefsAdapter = "Manifest doesn\'t contain ID but should";
                    ((api.C3.Logger) manifest).warn(basePrefsAdapter);
                    return;
                case 4:
                    manifest = api.e4.StorageKeyImpl.$allocate();
                    o0 = "point_id";
                    ((api.e4.StorageKeyImpl) manifest).$init(o0);
                    o0 = ((api.k0.BaseTimelineTerminal) self).getPoint();
                    i0 = ((api.n4.TimelinePoint) o0).b();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(manifest, o0);
                    return;
            }
        }
    }

    /** F(Ljava/lang/String;)LL1/b; */
    public static Object F(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -429709356: block = 10; continue;
                        case 1313264398: block = 7; continue;
                        case 1743775404: block = 4; continue;
                        case 1803529904: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    o0 = "REFUSED";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 3:
                    string = api.L1.BlockingMode_N93_3707ec4543.REFUSED;
                    block = 13; continue;
                case 4:
                    o0 = "UNSPECIFIED_ADDRESS";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.BlockingMode_N93_3707ec4543.UNSPECIFIED_ADDRESS;
                    block = 13; continue;
                case 7:
                    o0 = "NXDOMAIN";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.BlockingMode_N93_3707ec4543.NXDOMAIN;
                    block = 13; continue;
                case 10:
                    o0 = "ADDRESS";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.BlockingMode_N93_3707ec4543.ADDRESS;
                case 13:
                    return string;
            }
        }
    }

    /** F0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int F0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    switch (i0) {
                        case -1726071238: block = 23; continue;
                        case -932968223: block = 20; continue;
                        case -723014803: block = 17; continue;
                        case -134703504: block = 14; continue;
                        case 307141508: block = 11; continue;
                        case 657308277: block = 8; continue;
                        case 1029500569: block = 5; continue;
                        case 1838847195: block = 2; continue;
                    }
                case 1:
                    block = 24; continue;
                case 2:
                    o0 = "VpnIpv4Address";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 24; continue;
                case 4:
                    o0 = "ipv4_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 5:
                    o0 = "VpnIpv6Address";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 24; continue;
                case 7:
                    o0 = "ipv6_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 8:
                    o0 = "VpnForceIPv4ComplexRoute";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 24; continue;
                case 10:
                    o0 = "force_ipv4_complex_route";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 11:
                    o0 = "VpnForceIPv4DefaultRoute";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    o0 = "force_ipv4_default_route";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 14:
                    o0 = "VpnIncludeGateway";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    o0 = "include_gateway";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 17:
                    o0 = "VpnWritePcap";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 24; continue;
                case 19:
                    o0 = "write_pcap";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 20:
                    o0 = "VpnAutoPauseVpn";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    o0 = "vpn_auto_pause";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 23:
                    o0 = "VpnMtu";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    iA1 = 0;
                    basePrefsAdapter = null;
                    block = 26; continue;
                case 25:
                    o0 = "mtu";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                case 26:
                    return iA1;
            }
        }
    }

    /** G(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N93/ClientHelloSplitStrategy_N93_9cf44d868c; */
    public static Object G(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1813962579: block = 17; continue;
                        case -256157565: block = 14; continue;
                        case -120101967: block = 11; continue;
                        case 67893076: block = 8; continue;
                        case 551792564: block = 5; continue;
                        case 1310089267: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "TcpFixed";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.TcpFixed;
                    block = 20; continue;
                case 5:
                    o0 = "SniStart";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniStart;
                    block = 20; continue;
                case 8:
                    o0 = "Fixed";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.Fixed;
                    block = 20; continue;
                case 11:
                    o0 = "SniRandom";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniRandom;
                    block = 20; continue;
                case 14:
                    o0 = "SniMiddle";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniMiddle;
                    block = 20; continue;
                case 17:
                    o0 = "SniEnd";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniEnd;
                case 20:
                    return string;
            }
        }
    }

    /** G0(Ljava/util/List;)LX3/b; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k0.TimelineTerminal_N88$W.$allocate();
        ((api.k0.TimelineTerminal_N88$W) o0).$init(arg1);
        return o0;
    }

    /** H(Ljava/lang/String;)LL1/c; */
    public static Object H(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1394683958: block = 11; continue;
                        case -294458006: block = 8; continue;
                        case 80981793: block = 5; continue;
                        case 752492526: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    o0 = "AllTime";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    string = api.L1.DatePeriod_N93_3707ec4543.AllTime;
                    block = 14; continue;
                case 5:
                    o0 = "Today";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    string = api.L1.DatePeriod_N93_3707ec4543.Today;
                    block = 14; continue;
                case 8:
                    o0 = "LastMonth";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    string = api.L1.DatePeriod_N93_3707ec4543.LastMonth;
                    block = 14; continue;
                case 11:
                    o0 = "LastWeek";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    string = null;
                    block = 14; continue;
                case 13:
                    string = api.L1.DatePeriod_N93_3707ec4543.LastWeek;
                case 14:
                    return string;
            }
        }
    }

    /** I(Ljava/lang/String;)LL1/d; */
    public static Object I(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Automatic";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543.Automatic;
                    block = 5; continue;
                case 2:
                    o0 = "CustomDns";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543.CustomDns;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** J(Ljava/lang/String;)LL1/e; */
    public static Object J(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -679469096;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = -617328117;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x252358;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "None";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.None;
                    block = 12; continue;
                case 7:
                    o0 = "Automatic";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.Automatic;
                    block = 12; continue;
                case 9:
                    o0 = "CustomDns";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.CustomDns;
                case 12:
                    return string;
            }
        }
    }

    /** K(Ljava/lang/String;)LL1/o; */
    public static Object K(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "FilterOnTheFly";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.FilterSecureDnsType_N93_3707ec4543.FilterOnTheFly;
                    block = 5; continue;
                case 2:
                    o0 = "RedirectToDnsProxy";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.FilterSecureDnsType_N93_3707ec4543.RedirectToDnsProxy;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** L(Ljava/lang/String;)LL1/s; */
    public static Object L(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -2063502841;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -1017545527;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x4841ef0b;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "MostRequested";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostRequested;
                    block = 13; continue;
                case 7:
                    o0 = "MostBlocked";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostBlocked;
                    block = 13; continue;
                case 10:
                    o0 = "MostTracked";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostTracked;
                case 13:
                    return string;
            }
        }
    }

    /** M(Ljava/lang/String;)LL1/t; */
    public static Object M(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AllExceptDomainsFromList";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.HttpsFilteringMode_N93_3707ec4543.AllExceptDomainsFromList;
                    block = 5; continue;
                case 2:
                    o0 = "OnlyDomainsFromList";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.HttpsFilteringMode_N93_3707ec4543.OnlyDomainsFromList;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** O(Ljava/lang/String;)LL1/w; */
    public static Object O(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -851952246;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x101cc;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x291f55;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "WiFi";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.WiFi;
                    block = 12; continue;
                case 7:
                    o0 = "Any";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.Any;
                    block = 12; continue;
                case 9:
                    o0 = "Cellular";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.Cellular;
                case 12:
                    return string;
            }
        }
    }

    /** Q(Ljava/lang/String;)LL1/G; */
    public static Object Q(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -643608097;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x50138628;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 0x752619a9;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "LocalVpn";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 5:
                    string = api.L1.RoutingMode_N93_3707ec4543.LocalVpn;
                    block = 12; continue;
                case 6:
                    o0 = "ManualProxy";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    string = api.L1.RoutingMode_N93_3707ec4543.ManualProxy;
                    block = 12; continue;
                case 9:
                    o0 = "AutoProxy";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.RoutingMode_N93_3707ec4543.AutoProxy;
                case 12:
                    return string;
            }
        }
    }

    /** R(Ljava/lang/String;)LL1/H; */
    public static Object R(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1654014959: block = 17; continue;
                        case 2070624: block = 14; continue;
                        case 63946235: block = 11; continue;
                        case 85186592: block = 8; continue;
                        case 1774242234: block = 5; continue;
                        case 2138589785: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "Google";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.L1.SearchEngine_N93_3707ec4543.Google;
                    block = 20; continue;
                case 5:
                    o0 = "DuckDuckGo";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.L1.SearchEngine_N93_3707ec4543.DuckDuckGo;
                    block = 20; continue;
                case 8:
                    o0 = "Yahoo";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.L1.SearchEngine_N93_3707ec4543.Yahoo;
                    block = 20; continue;
                case 11:
                    o0 = "Baidu";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.L1.SearchEngine_N93_3707ec4543.Baidu;
                    block = 20; continue;
                case 14:
                    o0 = "Bing";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.L1.SearchEngine_N93_3707ec4543.Bing;
                    block = 20; continue;
                case 17:
                    o0 = "Yandex";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.L1.SearchEngine_N93_3707ec4543.Yandex;
                case 20:
                    return string;
            }
        }
    }

    /** S(Ljava/lang/String;)LL1/K; */
    public static Object S(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1803461041: block = 11; continue;
                        case 2122646: block = 8; continue;
                        case 73417974: block = 5; continue;
                        case 657699568: block = 2; continue;
                    }
                case 1:
                    block = 13; continue;
                case 2:
                    o0 = "SystemDynamic";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    string = api.L1.Theme_N93_3707ec4543.SystemDynamic;
                    block = 14; continue;
                case 5:
                    o0 = "Light";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    string = api.L1.Theme_N93_3707ec4543.Light;
                    block = 14; continue;
                case 8:
                    o0 = "Dark";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    string = api.L1.Theme_N93_3707ec4543.Dark;
                    block = 14; continue;
                case 11:
                    o0 = "System";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    string = api.L1.Theme_N93_3707ec4543.System;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    string = null;
                case 14:
                    return string;
            }
        }
    }

    /** T(Ljava/lang/String;)LL1/L; */
    public static Object T(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -1539719193;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -684760187;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x1f8a10;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "Beta";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Beta;
                    block = 13; continue;
                case 7:
                    o0 = "Nightly";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Nightly;
                    block = 13; continue;
                case 10:
                    o0 = "Release";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Release;
                case 13:
                    return string;
            }
        }
    }

    /** U(Ln4/g;Ll4/c;Lo4/b;Ljava/lang/String;)V */
    public static void U(Object self, Object adapterFactory, Object storageFsAdapter, Object basePrefsAdapter, Object json) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k0.TimelineTerminal_N88) self).jsonSerializer;
        o1 = api.k0.TimelineTerminal_N88$f.$allocate();
        ((api.k0.TimelineTerminal_N88$f) o1).$init(self, basePrefsAdapter, adapterFactory, storageFsAdapter);
        ((api.X3.JsonSerializer) o0).a(json, o1);
        return;
    }

    /** X(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int X(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AutomationEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "automation_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 5; continue;
                case 2:
                    o0 = "AutomationPinCode";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "automation_pin_code";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** Y(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z */
    public static int Y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).m(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** Z(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int Z(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ShownNotificationUniqueIds";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = api.k0.TimelineTerminal_N88$h.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 4; continue; }
                case 2:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 4; continue; }
                case 3:
                    name = api.f7.q.d1(name);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    name = null;
                case 5:
                    view = "shown_app_conflict_notifications";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).z0(basePrefsAdapter, view, name);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** a0(Lo4/b;Ll4/c;Ljava/util/List;)V */
    public static void a0(Object self, Object basePrefsAdapter, Object storageFsAdapter, Object dnsFiltersJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) dnsFiltersJsonDto).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 15; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.L1.DnsFilterJsonDto_N93_3707ec4543.class);
                    o7 = ((api.L1.DnsFilterJsonDto_N93_3707ec4543) o6).a();
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    o20 = o5;
                    block = 14; continue;
                case 4:
                    i19 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    i10 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getDisplayOrder();
                    o11 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getName();
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o12 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getDescription();
                    o13 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getVersion();
                    o8 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getGroup();
                    if (o8 != null) { block = 8; continue; }
                case 7:
                    o8 = api.L1.FilterGroup_N93_3707ec4543.Custom;
                case 8:
                    o14 = o8;
                    o15 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getSubscriptionUrl();
                    o16 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getHomepage();
                    o17 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getTags();
                    o18 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getLastTimeDownloaded();
                    o9 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getEnabled();
                    if (o9 == null) { block = 3; continue; }
                case 9:
                    o7 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getRulesCount();
                    if (o7 == null) { block = 11; continue; }
                case 10:
                    i7 = ((api.java.lang.Integer) o7).intValue();
                    block = 12; continue;
                case 11:
                    i7 = 0;
                    o7 = null;
                case 12:
                    o8 = api.L1.Filter_N93_3707ec4543.$allocate();
                    dnsFiltersJsonDto = o8;
                    o20 = o5;
                    o5 = o9;
                    i9 = i19;
                    ((api.L1.Filter_N93_3707ec4543) o8).$init(i9, i10, o11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.java.util.ArrayList) o2).add(o8);
                    o8 = api.L1.DnsFilterMeta_N93_3707ec4543.$allocate();
                    o9 = api.java.lang.Integer.valueOf(i19);
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.L1.DnsFilterMeta_N93_3707ec4543) o8).$init(o9, o5, o7);
                    ((api.java.util.ArrayList) o3).add(o8);
                    o5 = ((api.L1.DnsFilterJsonDto_N93_3707ec4543) o6).b();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    o6 = api.java.lang.Integer.valueOf(i19);
                    ((api.java.util.Map) o4).put(o6, o5);
                case 14:
                    o5 = o20;
                    block = 1; continue;
                case 15:
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 16:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o7 = api.L1.StorageFileLayout_N93_3707ec4543.a;
                    o6 = ((api.L1.StorageFileLayout_N93_3707ec4543) o7).a(i6);
                    o7 = storageFsAdapter;
                    ((api.k0.TimelineTerminal_N88) o0).c0(o7, o5, o6);
                    block = 16; continue;
                case 18:
                    i4 = ((api.java.util.ArrayList) o2).isEmpty();
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    o2 = api.L1.StorageKey_N93_3707ec4543.DnsFiltersList;
                    o3 = api.f7.q.m();
                    ((api.k0.TimelineTerminal_N88) o0).V(o1, o2, o3);
                    o2 = api.L1.StorageKey_N93_3707ec4543.DnsFiltersMeta;
                    o3 = api.f7.q.m();
                    ((api.k0.TimelineTerminal_N88) o0).V(o1, o2, o3);
                    return;
                case 20:
                    o4 = api.L1.StorageKey_N93_3707ec4543.DnsFiltersList;
                    o2 = api.f7.q.Z0(o2);
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i5 = 0;
                    o5 = null;
                    if (o2 == null) { block = 22; continue; }
                case 21:
                    o6 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o6).$init(o2);
                    block = 23; continue;
                case 22:
                    o6 = o5;
                case 23:
                    ((api.k0.TimelineTerminal_N88) o0).n0(o1, o4, o6);
                    o2 = api.L1.StorageKey_N93_3707ec4543.DnsFiltersMeta;
                    o3 = api.f7.q.Z0(o3);
                    o3 = api.x3.CollectionExtensions.b(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 25; continue; }
                case 24:
                    o5 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o5).$init(o3);
                case 25:
                    ((api.k0.TimelineTerminal_N88) o0).n0(o1, o2, o5);
                    return;
            }
        }
    }

    /** b0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int b0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    o1 = "selected_dns_server_id";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    switch (i0) {
                        case -1950346284: block = 135; continue;
                        case -1833960146: block = 132; continue;
                        case -1696832019: block = 125; continue;
                        case -1411029174: block = 120; continue;
                        case -1204975513: block = 117; continue;
                        case -1135967391: block = 114; continue;
                        case -1102267548: block = 111; continue;
                        case -966908437: block = 108; continue;
                        case -966908435: block = 105; continue;
                        case -900058323: block = 100; continue;
                        case -725490054: block = 97; continue;
                        case -697922671: block = 93; continue;
                        case -578398954: block = 88; continue;
                        case -569887324: block = 81; continue;
                        case -494443329: block = 76; continue;
                        case -399191859: block = 73; continue;
                        case -79086618: block = 70; continue;
                        case 122916850: block = 67; continue;
                        case 204817305: block = 64; continue;
                        case 417669018: block = 61; continue;
                        case 494481701: block = 54; continue;
                        case 541220049: block = 51; continue;
                        case 653609677: block = 46; continue;
                        case 680382554: block = 43; continue;
                        case 844904926: block = 40; continue;
                        case 1045458521: block = 37; continue;
                        case 1197948320: block = 34; continue;
                        case 1405309627: block = 31; continue;
                        case 1504828784: block = 24; continue;
                        case 1531300551: block = 19; continue;
                        case 1811678380: block = 16; continue;
                        case 1861950196: block = 11; continue;
                        case 1935286962: block = 5; continue;
                        case 2135564549: block = 2; continue;
                    }
                case 1:
                    block = 142; continue;
                case 2:
                    storageFsAdapter = "DnsEnableUpstreamsValidation";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 142; continue;
                case 4:
                    storageFsAdapter = "enable_upstreams_validation";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 5:
                    o0 = "DnsFilters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 142; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N88$m.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 142; continue; }
                case 8:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 142; continue; }
                case 9:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 142; continue; }
                case 10:
                    ((api.k0.TimelineTerminal_N88) self).a0(basePrefsAdapter, storageFsAdapter, name);
                    i3 = 1;
                    block = 142; continue;
                case 11:
                    storageFsAdapter = "DnsAllUserRules";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 142; continue;
                case 13:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$k.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 15; continue; }
                case 14:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 15:
                    storageFsAdapter = "dns_user_rules";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 16:
                    storageFsAdapter = "DnsModuleEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    block = 142; continue;
                case 18:
                    storageFsAdapter = "dns_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 19:
                    storageFsAdapter = "DnsDisabledUserRules";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    block = 142; continue;
                case 21:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$l.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 23; continue; }
                case 22:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 23:
                    storageFsAdapter = "disabled_dns_user_rules";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 24:
                    storageFsAdapter = "FallbackUpstreamsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    block = 142; continue;
                case 26:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 142; continue; }
                case 27:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N88) self).J(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 29; continue; }
                case 28:
                    iA1 = ((api.L1.DnsFallbackUpstreamsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 29:
                    if (o2 == null) { block = 142; continue; }
                case 30:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_fallback_upstreams_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 142; continue;
                case 31:
                    storageFsAdapter = "DnsEnableFallbackForNonFallbackDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 33; continue; }
                case 32:
                    block = 142; continue;
                case 33:
                    storageFsAdapter = "enable_fallback_for_non_fallback_domains";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 34:
                    storageFsAdapter = "DnsFilteringEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 36; continue; }
                case 35:
                    block = 142; continue;
                case 36:
                    storageFsAdapter = "dns_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 37:
                    storageFsAdapter = "DnsIgnoreUnavailableProxy";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 39; continue; }
                case 38:
                    block = 142; continue;
                case 39:
                    storageFsAdapter = "dns_ignore_unavailable_outbound_proxy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 40:
                    storageFsAdapter = "SelectedServer";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    block = 142; continue;
                case 42:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$n.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).k(name, storageFsAdapter);
                    storageFsAdapter = bridge.Runtime.cast(storageFsAdapter, api.java.lang.Integer.class);
                    i3 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o1, storageFsAdapter);
                    block = 142; continue;
                case 43:
                    storageFsAdapter = "DnsUserFiltersEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 45; continue; }
                case 44:
                    block = 142; continue;
                case 45:
                    storageFsAdapter = "dns_user_filter_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 46:
                    storageFsAdapter = "FallbackDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 48; continue; }
                case 47:
                    block = 142; continue;
                case 48:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$j.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 50; continue; }
                case 49:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 50:
                    storageFsAdapter = "dns_fallback_domains";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 51:
                    storageFsAdapter = "DnsEnableServfailOnUpstreamsFailure";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 53; continue; }
                case 52:
                    block = 142; continue;
                case 53:
                    storageFsAdapter = "enable_servfail_on_upstreams_failure";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 54:
                    storageFsAdapter = "AdBlockRulesBlockingMode";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 56; continue; }
                case 55:
                    block = 142; continue;
                case 56:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 142; continue; }
                case 57:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N88) self).F(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 59; continue; }
                case 58:
                    iA1 = ((api.L1.BlockingMode_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 59:
                    if (o2 == null) { block = 142; continue; }
                case 60:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_ad_blocking_rules_blocking_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 142; continue;
                case 61:
                    storageFsAdapter = "DnsCacheSize";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 63; continue; }
                case 62:
                    block = 142; continue;
                case 63:
                    storageFsAdapter = "dns_cache_size";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).r0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 64:
                    storageFsAdapter = "SelectedServerId";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 66; continue; }
                case 65:
                    block = 142; continue;
                case 66:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).b(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o1, storageFsAdapter);
                    block = 142; continue;
                case 67:
                    storageFsAdapter = "RequestTimeout";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 69; continue; }
                case 68:
                    block = 142; continue;
                case 69:
                    storageFsAdapter = "dns_request_timeout";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).r0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 70:
                    storageFsAdapter = "DnsBlockEch";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 72; continue; }
                case 71:
                    block = 142; continue;
                case 72:
                    storageFsAdapter = "dns_block_ech";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 73:
                    storageFsAdapter = "DnsTryHttp3ForDoH";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 75; continue; }
                case 74:
                    block = 142; continue;
                case 75:
                    storageFsAdapter = "try_http_3_for_doh";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 76:
                    storageFsAdapter = "CustomServers";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 78; continue; }
                case 77:
                    block = 142; continue;
                case 78:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$o.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 80; continue; }
                case 79:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 80:
                    storageFsAdapter = "dns_custom_servers";
                    i3 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 81:
                    storageFsAdapter = "HostsRulesBlockingMode";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 83; continue; }
                case 82:
                    block = 142; continue;
                case 83:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 142; continue; }
                case 84:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N88) self).F(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 86; continue; }
                case 85:
                    iA1 = ((api.L1.BlockingMode_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 86:
                    if (o2 == null) { block = 142; continue; }
                case 87:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_hosts_rules_blocking_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 142; continue;
                case 88:
                    storageFsAdapter = "FallbackUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 90; continue; }
                case 89:
                    block = 142; continue;
                case 90:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$q.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 92; continue; }
                case 91:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 92:
                    storageFsAdapter = "dns_fallback_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 93:
                    storageFsAdapter = "PreferredServersByUser";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 95; continue; }
                case 94:
                    block = 142; continue;
                case 95:
                    storageFsAdapter = api.b4.PrimitiveValueMapDeserializer.j;
                    storageFsAdapter = ((api.b4.PrimitiveValueMapDeserializer$a) storageFsAdapter).c();
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).q(name, storageFsAdapter);
                    storageFsAdapter = bridge.Runtime.cast(storageFsAdapter, api.java.util.Map.class);
                    if (storageFsAdapter == null) { block = 142; continue; }
                case 96:
                    name = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) name).$init(storageFsAdapter);
                    storageFsAdapter = "preferred_servers_by_user";
                    i3 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 97:
                    storageFsAdapter = "PostQuantumCryptographyEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 99; continue; }
                case 98:
                    block = 142; continue;
                case 99:
                    storageFsAdapter = "post_quantum_cryptography_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 100:
                    storageFsAdapter = "OutboundProxyDnsUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 102; continue; }
                case 101:
                    block = 142; continue;
                case 102:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$p.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 104; continue; }
                case 103:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 104:
                    storageFsAdapter = "dns_outbound_proxy_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 105:
                    storageFsAdapter = "CustomBlockingIpv6";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 107; continue; }
                case 106:
                    block = 142; continue;
                case 107:
                    storageFsAdapter = "dns_custom_blocking_ipv6";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 108:
                    storageFsAdapter = "CustomBlockingIpv4";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 110; continue; }
                case 109:
                    block = 142; continue;
                case 110:
                    storageFsAdapter = "dns_custom_blocking_ipv4";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 111:
                    storageFsAdapter = "DetectSearchDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 113; continue; }
                case 112:
                    block = 142; continue;
                case 113:
                    storageFsAdapter = "dns_detect_search_domains";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 114:
                    storageFsAdapter = "BlockedResponseTtlSecs";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 116; continue; }
                case 115:
                    block = 142; continue;
                case 116:
                    storageFsAdapter = "dns_blocked_response_ttl_secs";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).r0(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 117:
                    storageFsAdapter = "FilterSecureDnsEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 119; continue; }
                case 118:
                    block = 142; continue;
                case 119:
                    storageFsAdapter = "filter_secure_dns_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 120:
                    storageFsAdapter = "BootstrapUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 122; continue; }
                case 121:
                    block = 142; continue;
                case 122:
                    storageFsAdapter = api.k0.TimelineTerminal_N88$i.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 124; continue; }
                case 123:
                    o2 = api.f7.q.i0(storageFsAdapter);
                case 124:
                    storageFsAdapter = "dns_bootstrap_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, storageFsAdapter, o2);
                    block = 142; continue;
                case 125:
                    storageFsAdapter = "DnsBootstrapUpstreamsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 127; continue; }
                case 126:
                    block = 142; continue;
                case 127:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 142; continue; }
                case 128:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N88) self).I(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 130; continue; }
                case 129:
                    iA1 = ((api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 130:
                    if (o2 == null) { block = 142; continue; }
                case 131:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_bootstrap_upstreams_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 142; continue;
                case 132:
                    storageFsAdapter = "UseSystemDnsResolverForAutomaticDns";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 134; continue; }
                case 133:
                    block = 142; continue;
                case 134:
                    storageFsAdapter = "dns_use_system_dns_resolver_for_automatic_dns";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 142; continue;
                case 135:
                    storageFsAdapter = "FilterSecureDnsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 137; continue; }
                case 136:
                    block = 142; continue;
                case 137:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 142; continue; }
                case 138:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N88) self).K(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 140; continue; }
                case 139:
                    iA1 = ((api.L1.FilterSecureDnsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 140:
                    if (o2 == null) { block = 142; continue; }
                case 141:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "filter_secure_dns_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                case 142:
                    return i3;
            }
        }
    }

    /** c0(Ll4/c;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int c0(Object self, Object storageFsAdapter, Object zipPath, Object storagePath) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    zipPath = ((api.k0.TimelineZipTerminal) self).k(zipPath);
                    if (zipPath == null) { block = 2; continue; }
                case 1:
                    ((api.k0.BaseTimelineTerminal) self).d(storagePath, zipPath, storageFsAdapter);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    storageFsAdapter = null;
                    return iA1;
            }
        }
    }

    /** d0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int d0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = api.k0.TimelineTerminal_N88$r.$allocate();
                    ((api.k0.TimelineTerminal_N88$r) o1).$init(o0);
                    view = ((api.c4.DeserializedJsonView) view).k(name, o1);
                    view = bridge.Runtime.cast(view, api.e7.Unit.class);
                    i1 = 0;
                    o1 = null;
                    if (view != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA3 = ((api.java.lang.String) name).$hashCode();
                    i2 = -1348367499;
                    if (iA3 == i2) { block = 12; continue; }
                case 3:
                    i2 = 0x1b618063;
                    if (iA3 == i2) { block = 9; continue; }
                case 4:
                    i2 = 0x51aa268a;
                    if (iA3 == i2) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    view = "AdBlockingPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    name = api.k0.TimelineTerminal_N88$b$a.a;
                    i1 = ((api.k0.TimelineTerminal_N88) self).t0(basePrefsAdapter, name, o0);
                    block = 14; continue;
                case 9:
                    view = "HttpsFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 != 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    name = api.k0.TimelineTerminal_N88$b$b.a;
                    i1 = ((api.k0.TimelineTerminal_N88) self).t0(basePrefsAdapter, name, o0);
                    block = 14; continue;
                case 12:
                    view = "TrafficFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    name = api.k0.TimelineTerminal_N88$b$c.a;
                    i1 = ((api.k0.TimelineTerminal_N88) self).t0(basePrefsAdapter, name, o0);
                case 14:
                    return i1;
            }
        }
    }

    /** e0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int e0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.k0.TimelineTerminal_N88) self).f0(storageFsAdapter, basePrefsAdapter, name, view);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.k0.TimelineTerminal_N88) self).g0(basePrefsAdapter, name, view);
                case 2:
                    return iA1;
            }
        }
    }

    /** f0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int f0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1663608157: block = 65; continue;
                        case -1612867189: block = 62; continue;
                        case -1393523620: block = 59; continue;
                        case -1379045936: block = 48; continue;
                        case -1265279657: block = 45; continue;
                        case -1043668225: block = 42; continue;
                        case -882182084: block = 39; continue;
                        case -81652294: block = 36; continue;
                        case 480831379: block = 33; continue;
                        case 810105819: block = 26; continue;
                        case 839785282: block = 23; continue;
                        case 1359497912: block = 20; continue;
                        case 1656767113: block = 17; continue;
                        case 1679868922: block = 14; continue;
                        case 1854662715: block = 11; continue;
                        case 1882309362: block = 8; continue;
                        case 1931723278: block = 5; continue;
                        case 2090183017: block = 2; continue;
                    }
                case 1:
                    block = 66; continue;
                case 2:
                    storageFsAdapter = "CustomUserAgent";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 66; continue;
                case 4:
                    storageFsAdapter = "custom_user_agent";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 5:
                    storageFsAdapter = "ThirdPartyCookieValue";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 66; continue;
                case 7:
                    storageFsAdapter = "third_party_cookie_value";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 8:
                    storageFsAdapter = "HideRefererFromThirdParties";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 66; continue;
                case 10:
                    storageFsAdapter = "hide_referer_from_third_parties";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 11:
                    storageFsAdapter = "StealthModeEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 66; continue;
                case 13:
                    storageFsAdapter = "stealth_mode_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 14:
                    storageFsAdapter = "BrowsingSecurityEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 66; continue;
                case 16:
                    storageFsAdapter = "browsing_security_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 17:
                    storageFsAdapter = "AdBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 66; continue;
                case 19:
                    storageFsAdapter = "ad_blocking_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 20:
                    storageFsAdapter = "HideUserAgent";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 66; continue;
                case 22:
                    storageFsAdapter = "hide_user_agent";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 23:
                    storageFsAdapter = "BlockLocation";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 66; continue;
                case 25:
                    storageFsAdapter = "block_location";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 26:
                    o0 = "Filters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 66; continue;
                case 28:
                    o0 = api.k0.TimelineTerminal_N88$s.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 32; continue; }
                case 29:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 32; continue; }
                case 30:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 32; continue; }
                case 31:
                    ((api.k0.TimelineTerminal_N88) self).h0(storageFsAdapter, basePrefsAdapter, name);
                    block = 68; continue;
                case 32:
                    i1 = i2;
                    block = 68; continue;
                case 33:
                    storageFsAdapter = "AnnoyancesBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 35; continue; }
                case 34:
                    block = 66; continue;
                case 35:
                    storageFsAdapter = "annoyances_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 36:
                    storageFsAdapter = "SelfDestructingFirstPartyCookie";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 38; continue; }
                case 37:
                    block = 66; continue;
                case 38:
                    storageFsAdapter = "self_destructing_first_party_cookie";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 39:
                    storageFsAdapter = "CustomIpAddress";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 41; continue; }
                case 40:
                    block = 66; continue;
                case 41:
                    storageFsAdapter = "custom_ip_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 42:
                    storageFsAdapter = "LanguageSpecificAdBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 44; continue; }
                case 43:
                    block = 66; continue;
                case 44:
                    storageFsAdapter = "language_specific_ad_blocking";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 45:
                    storageFsAdapter = "FirstPartyCookieValue";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 47; continue; }
                case 46:
                    block = 66; continue;
                case 47:
                    storageFsAdapter = "first_party_cookie_value";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 48:
                    o0 = "AnnoyancesAndSocialFilters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 66; continue;
                case 50:
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersList;
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.o4.PreferencesAdapter) basePrefsAdapter).n(o0, o3);
                    if (o0 == null) { block = 54; continue; }
                case 51:
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersMeta;
                    o0 = ((api.o4.PreferencesAdapter) basePrefsAdapter).n(o0, o3);
                    if (o0 != null) { block = 53; continue; }
                case 52:
                    block = 54; continue;
                case 53:
                    view = o3;
                case 54:
                    if (view == null) { block = 32; continue; }
                case 55:
                    o0 = api.k0.TimelineTerminal_N88$t.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 32; continue; }
                case 56:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 32; continue; }
                case 57:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 32; continue; }
                case 58:
                    ((api.k0.TimelineTerminal_N88) self).h0(storageFsAdapter, basePrefsAdapter, name);
                    block = 68; continue;
                case 59:
                    storageFsAdapter = "CustomReferer";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 61; continue; }
                case 60:
                    block = 66; continue;
                case 61:
                    storageFsAdapter = "custom_referer";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 62:
                    storageFsAdapter = "HideIpAddress";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 64; continue; }
                case 63:
                    block = 66; continue;
                case 64:
                    storageFsAdapter = "hide_ip_address";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 65:
                    storageFsAdapter = "SelfDestructingThirdPartyCookie";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 67; continue; }
                case 66:
                    block = 32; continue;
                case 67:
                    storageFsAdapter = "self_destructing_third_party_cookie";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, storageFsAdapter, name);
                case 68:
                    return i1;
            }
        }
    }

    /** g0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int g0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1935559206: block = 80; continue;
                        case -1898873786: block = 73; continue;
                        case -1781848486: block = 70; continue;
                        case -1642086086: block = 67; continue;
                        case -1567362140: block = 64; continue;
                        case -1545023773: block = 61; continue;
                        case -1375750985: block = 58; continue;
                        case -1008458900: block = 53; continue;
                        case -931911010: block = 50; continue;
                        case -808246413: block = 47; continue;
                        case -602295978: block = 44; continue;
                        case -455568495: block = 41; continue;
                        case 265752977: block = 36; continue;
                        case 613826002: block = 33; continue;
                        case 663372976: block = 28; continue;
                        case 1151390368: block = 25; continue;
                        case 1398631983: block = 22; continue;
                        case 1535316654: block = 19; continue;
                        case 1586123627: block = 14; continue;
                        case 1618153790: block = 11; continue;
                        case 1820748095: block = 8; continue;
                        case 1941215519: block = 5; continue;
                        case 2099496388: block = 2; continue;
                    }
                case 1:
                    block = 83; continue;
                case 2:
                    o0 = "ClientHelloSplitFragmentSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 83; continue;
                case 4:
                    o0 = "client_hello_split_fragment_size";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 5:
                    o0 = "HttpSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 83; continue;
                case 7:
                    o0 = "http_split_fragment_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 8:
                    o0 = "HttpSpaceJuggling";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 83; continue;
                case 10:
                    o0 = "http_space_juggling";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 11:
                    o0 = "HideSearchQuery";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 83; continue;
                case 13:
                    o0 = "hide_search_query";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 14:
                    o0 = "AllUserRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 83; continue;
                case 16:
                    o0 = api.k0.TimelineTerminal_N88$u.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 18; continue; }
                case 17:
                    o2 = api.f7.q.i0(name);
                case 18:
                    name = "all_user_filter_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 83; continue;
                case 19:
                    o0 = "DisableThirdPartyRequestsAuthorization";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 83; continue;
                case 21:
                    o0 = "disable_third_party_requests_authorization";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 22:
                    o0 = "SplitDelayMs";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 83; continue;
                case 24:
                    o0 = "split_delay_ms";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 25:
                    o0 = "SendDoNotTrackSignals";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 83; continue;
                case 27:
                    o0 = "send_do_not_track_signals";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 28:
                    o0 = "DisabledUserRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    block = 83; continue;
                case 30:
                    o0 = api.k0.TimelineTerminal_N88$v.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 32; continue; }
                case 31:
                    o2 = api.f7.q.i0(name);
                case 32:
                    name = "disabled_user_filter_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 83; continue;
                case 33:
                    o0 = "DisableCacheForThirdPartyRequests";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 83; continue;
                case 35:
                    o0 = "disable_cache_for_third_party_requests";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 36:
                    o0 = "AllAllowListRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 83; continue;
                case 38:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 40; continue; }
                case 39:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 40:
                    name = "all_allow_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                    block = 83; continue;
                case 41:
                    o0 = "UserFiltersEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 43; continue; }
                case 42:
                    block = 83; continue;
                case 43:
                    o0 = "user_filter_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 44:
                    o0 = "RemoveXClientDataHeader";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 46; continue; }
                case 45:
                    block = 83; continue;
                case 46:
                    o0 = "remove_x_client_data_header";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 47:
                    o0 = "BlockPushApi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    block = 83; continue;
                case 49:
                    o0 = "block_push_api";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 50:
                    o0 = "ClientHelloSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 83; continue;
                case 52:
                    o0 = "client_hello_split_fragment_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 53:
                    o0 = "DisabledAllowListRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 55; continue; }
                case 54:
                    block = 83; continue;
                case 55:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 57; continue; }
                case 56:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 57:
                    name = "disabled_allow_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                    block = 83; continue;
                case 58:
                    o0 = "IncreaseFirstPacketSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    block = 83; continue;
                case 60:
                    o0 = "increase_first_packet_size";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 61:
                    o0 = "HttpSplitFragmentSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 63; continue; }
                case 62:
                    block = 83; continue;
                case 63:
                    o0 = "http_split_fragment_size";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 64:
                    o0 = "ProtectFromDpi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 66; continue; }
                case 65:
                    block = 83; continue;
                case 66:
                    o0 = "protect_from_dpi";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 67:
                    o0 = "BlockWebRtc";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 69; continue; }
                case 68:
                    block = 83; continue;
                case 69:
                    o0 = "block_web_rtc";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 70:
                    o0 = "WriteHar";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 72; continue; }
                case 71:
                    block = 83; continue;
                case 72:
                    o0 = "write_har";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 83; continue;
                case 73:
                    o0 = "ClientHelloSplitStrategy";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 75; continue; }
                case 74:
                    block = 83; continue;
                case 75:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 83; continue; }
                case 76:
                    name = ((api.k0.TimelineTerminal_N88) self).G(name);
                    if (name == null) { block = 78; continue; }
                case 77:
                    iA2 = ((api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c) name).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA2);
                case 78:
                    if (o2 == null) { block = 83; continue; }
                case 79:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "client_hello_split_strategy";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o2);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 83; continue;
                case 80:
                    o0 = "AllowListEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 82; continue; }
                case 81:
                    block = 83; continue;
                case 82:
                    o0 = "allow_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                case 83:
                    return i1;
            }
        }
    }

    /** h0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void h0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object filterJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) filterJsonDto).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 13; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.L1.FilterJsonDto_N93_3707ec4543.class);
                    o7 = ((api.L1.FilterJsonDto_N93_3707ec4543) o6).a();
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    filterJsonDto = o5;
                    block = 12; continue;
                case 4:
                    i19 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    i10 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getDisplayOrder();
                    o11 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getName();
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o12 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getDescription();
                    o13 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getVersion();
                    o14 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getGroup();
                    if (o14 != null) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    o15 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getSubscriptionUrl();
                    o16 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getHomepage();
                    o17 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getTags();
                    o18 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getLastTimeDownloaded();
                    o9 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getEnabled();
                    if (o9 == null) { block = 3; continue; }
                case 9:
                    o8 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getTrusted();
                    if (o8 == null) { block = 3; continue; }
                case 10:
                    filterJsonDto = o5;
                    o5 = api.L1.Filter_N93_3707ec4543.$allocate();
                    o1 = o8;
                    o8 = o5;
                    o0 = o9;
                    i9 = i19;
                    ((api.L1.Filter_N93_3707ec4543) o8).$init(i9, i10, o11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.java.util.ArrayList) o2).add(o5);
                    o5 = api.L1.FilterMeta_N93_3707ec4543.$allocate();
                    o8 = api.java.lang.Integer.valueOf(i19);
                    ((api.L1.FilterMeta_N93_3707ec4543) o5).$init(o8, o0, o1);
                    ((api.java.util.ArrayList) o3).add(o5);
                    o0 = ((api.L1.FilterJsonDto_N93_3707ec4543) o6).b();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i1 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o4).put(o1, o0);
                case 12:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o5 = filterJsonDto;
                    block = 1; continue;
                case 13:
                    o0 = ((api.java.util.Map) o4).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o5 = api.L1.StorageFileLayout_N93_3707ec4543.a;
                    o4 = ((api.L1.StorageFileLayout_N93_3707ec4543) o5).b(i4);
                    o5 = self;
                    o6 = storageFsAdapter;
                    ((api.k0.TimelineTerminal_N88) o5).c0(o6, o1, o4);
                    block = 14; continue;
                case 16:
                    o5 = self;
                    i0 = ((api.java.util.ArrayList) o2).isEmpty();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersList;
                    o1 = api.f7.q.m();
                    o4 = basePrefsAdapter;
                    ((api.k0.TimelineTerminal_N88) o5).V(o4, o0, o1);
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersMeta;
                    o1 = api.f7.q.m();
                    ((api.k0.TimelineTerminal_N88) o5).V(o4, o0, o1);
                    return;
                case 18:
                    o4 = basePrefsAdapter;
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersList;
                    o1 = api.f7.q.Z0(o2);
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o6 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o6).$init(o1);
                    block = 21; continue;
                case 20:
                    o6 = o2;
                case 21:
                    ((api.k0.TimelineTerminal_N88) o5).n0(o4, o0, o6);
                    o0 = api.L1.StorageKey_N93_3707ec4543.FiltersMeta;
                    o1 = api.f7.q.Z0(o3);
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o2 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o2).$init(o1);
                case 23:
                    ((api.k0.TimelineTerminal_N88) o5).n0(o4, o0, o2);
                    return;
            }
        }
    }

    /** i0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int i0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1632715263: block = 25; continue;
                        case -533922183: block = 22; continue;
                        case -140632378: block = 17; continue;
                        case 1721879490: block = 14; continue;
                        case 1826773631: block = 10; continue;
                        case 1845294900: block = 7; continue;
                        case 2078698892: block = 2; continue;
                    }
                case 1:
                    block = 27; continue;
                case 2:
                    o0 = "FirewallNotificationRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 27; continue;
                case 4:
                    o0 = api.k0.TimelineTerminal_N88$x.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 6; continue; }
                case 5:
                    o2 = api.f7.q.i0(name);
                case 6:
                    name = "firewall_notification_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, name, o2);
                    block = 27; continue;
                case 7:
                    o0 = "FirewallCustomRuleEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 27; continue;
                case 9:
                    o0 = "firewall_custom_rules_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 10:
                    o0 = "FirewallGlobalRule";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    o0 = api.L1.GlobalFirewallRule_N93_3707ec4543.m;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.L1.GlobalFirewallRule_N93_3707ec4543.class);
                    if (name == null) { block = 27; continue; }
                case 13:
                    view = "firewall_global_rule";
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 27; continue;
                case 14:
                    o0 = "FirewallGlobalRuleEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    o0 = "firewall_global_rule_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 17:
                    o0 = "FirewallCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 27; continue;
                case 19:
                    o0 = api.k0.TimelineTerminal_N88$w.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 21; continue; }
                case 20:
                    o2 = api.f7.q.i0(name);
                case 21:
                    name = "firewall_custom_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, name, o2);
                    block = 27; continue;
                case 22:
                    o0 = "FirewallNotificationsEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    o0 = "firewall_notifications_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 25:
                    o0 = "FirewallEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = "firewall_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                case 27:
                    return i1;
            }
        }
    }

    /** k0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int k0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2093848306: block = 104; continue;
                        case -2065320196: block = 99; continue;
                        case -1947366317: block = 94; continue;
                        case -1891643749: block = 89; continue;
                        case -1840795798: block = 86; continue;
                        case -1620724894: block = 81; continue;
                        case -1564895680: block = 76; continue;
                        case -1437312914: block = 71; continue;
                        case -1343830287: block = 66; continue;
                        case -1235221214: block = 63; continue;
                        case -1232157973: block = 58; continue;
                        case -770747638: block = 55; continue;
                        case -626732451: block = 50; continue;
                        case -522746526: block = 47; continue;
                        case -307987529: block = 42; continue;
                        case -68725469: block = 37; continue;
                        case -57110646: block = 32; continue;
                        case 307888925: block = 29; continue;
                        case 328948993: block = 26; continue;
                        case 439839274: block = 21; continue;
                        case 707706526: block = 16; continue;
                        case 1372288743: block = 13; continue;
                        case 1592581662: block = 10; continue;
                        case 1665844174: block = 5; continue;
                        case 2052184229: block = 2; continue;
                    }
                case 1:
                    block = 111; continue;
                case 2:
                    o0 = "HttpsAllowListEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 111; continue;
                case 4:
                    o0 = "https_allow_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 5:
                    o0 = "DisabledHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 111; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N88$E.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 9; continue; }
                case 8:
                    o2 = api.f7.q.i0(name);
                case 9:
                    name = "disabled_https_allow_list_default_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 10:
                    o0 = "ShowUniqueUrlsOnly";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 111; continue;
                case 12:
                    o0 = "show_unique_urls_only";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 13:
                    o0 = "EnableEch";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 111; continue;
                case 15:
                    o0 = "enable_ech";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 16:
                    o0 = "ExcludedSubdomainsHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 111; continue;
                case 18:
                    o0 = api.k0.TimelineTerminal_N88$J.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 20; continue; }
                case 19:
                    o2 = api.f7.q.i0(name);
                case 20:
                    name = "excluded_subdomains_https_block_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 21:
                    o0 = "FilterApps";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 111; continue;
                case 23:
                    o0 = api.k0.TimelineTerminal_N88$z.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 24:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 25:
                    view = "filter_apps";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 26:
                    o0 = "HttpsBlocklistEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 111; continue;
                case 28:
                    o0 = "https_block_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 29:
                    o0 = "HttpsFilterWithEvCertificate";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 111; continue;
                case 31:
                    o0 = "filter_with_ev_certificate";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 32:
                    o0 = "HttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    block = 111; continue;
                case 34:
                    o0 = api.k0.TimelineTerminal_N88$F.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 36; continue; }
                case 35:
                    o2 = api.f7.q.i0(name);
                case 36:
                    name = "https_allow_list_custom_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 37:
                    o0 = "FilterCompanies";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    block = 111; continue;
                case 39:
                    o0 = api.k0.TimelineTerminal_N88$A.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 40:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 41:
                    view = "filter_companies";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 42:
                    o0 = "FilterEventTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 111; continue;
                case 44:
                    o0 = api.k0.TimelineTerminal_N88$M.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 45:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 46:
                    view = "filter_event_types";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 47:
                    o0 = "HttpsFilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    block = 111; continue;
                case 49:
                    o0 = "https_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 50:
                    o0 = "FilterRequestsTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 111; continue;
                case 52:
                    o0 = api.k0.TimelineTerminal_N88$K.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 53:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 54:
                    view = "filter_requests_types";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 55:
                    o0 = "OcspCheckEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 57; continue; }
                case 56:
                    block = 111; continue;
                case 57:
                    o0 = "enable_ocsp";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 58:
                    o0 = "DeletedHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    block = 111; continue;
                case 60:
                    o0 = api.k0.TimelineTerminal_N88$D.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 62; continue; }
                case 61:
                    o2 = api.f7.q.i0(name);
                case 62:
                    name = "deleted_https_allow_list_default_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 63:
                    o0 = "Http3FilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 111; continue;
                case 65:
                    o0 = "http_3_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 66:
                    o0 = "FilterRequestsOrigins";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 111; continue;
                case 68:
                    o0 = api.k0.TimelineTerminal_N88$L.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 69:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 70:
                    view = "filter_requests_origins";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 71:
                    o0 = "DisabledHttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 73; continue; }
                case 72:
                    block = 111; continue;
                case 73:
                    o0 = api.k0.TimelineTerminal_N88$G.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 75; continue; }
                case 74:
                    o2 = api.f7.q.i0(name);
                case 75:
                    name = "disabled_https_allow_list_custom_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 76:
                    o0 = "HttpsBlockList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 78; continue; }
                case 77:
                    block = 111; continue;
                case 78:
                    o0 = api.k0.TimelineTerminal_N88$C.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 80; continue; }
                case 79:
                    o2 = api.f7.q.i0(name);
                case 80:
                    name = "https_block_list";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 81:
                    o0 = "ExcludedSubdomainsHttpsAllowlistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 83; continue; }
                case 82:
                    block = 111; continue;
                case 83:
                    o0 = api.k0.TimelineTerminal_N88$I.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 85; continue; }
                case 84:
                    o2 = api.f7.q.i0(name);
                case 85:
                    name = "excluded_subdomains_https_allow_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 86:
                    o0 = "RedirectDnsOverHttps";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 88; continue; }
                case 87:
                    block = 111; continue;
                case 88:
                    o0 = "redirect_dns_over_https";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 111; continue;
                case 89:
                    o0 = "DisabledHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 91; continue; }
                case 90:
                    block = 111; continue;
                case 91:
                    o0 = api.k0.TimelineTerminal_N88$H.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 93; continue; }
                case 92:
                    o2 = api.f7.q.i0(name);
                case 93:
                    name = "disabled_https_block_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 94:
                    o0 = "FilterResourceTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 96; continue; }
                case 95:
                    block = 111; continue;
                case 96:
                    o0 = api.k0.TimelineTerminal_N88$N.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 111; continue; }
                case 97:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 111; continue; }
                case 98:
                    view = "filter_resource_types";
                    name = ((api.k0.TimelineTerminal_N88) self).G0(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, view, name);
                    block = 111; continue;
                case 99:
                    o0 = "HttpsAllowList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 101; continue; }
                case 100:
                    block = 111; continue;
                case 101:
                    o0 = api.k0.TimelineTerminal_N88$B.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 103; continue; }
                case 102:
                    o2 = api.f7.q.i0(name);
                case 103:
                    name = "https_allow_list";
                    i1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, name, o2);
                    block = 111; continue;
                case 104:
                    o0 = "HttpsMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 106; continue; }
                case 105:
                    block = 111; continue;
                case 106:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 111; continue; }
                case 107:
                    name = ((api.k0.TimelineTerminal_N88) self).M(name);
                    if (name == null) { block = 109; continue; }
                case 108:
                    iA2 = ((api.L1.HttpsFilteringMode_N93_3707ec4543) name).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA2);
                case 109:
                    if (o2 == null) { block = 111; continue; }
                case 110:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "https_filtering_mode";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o2);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                case 111:
                    return i1;
            }
        }
    }

    /** l(Lk0/f;)LX3/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.k0.TimelineTerminal_N88) arg1).jsonSerializer;
        return arg1;
    }

    /** l0(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z */
    public static int l0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).t(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** m(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int m(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).X(arg2, arg3, arg4);
        return iA0;
    }

    /** m0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int m0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "IntegrationEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "integration_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** n(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int n(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).Z(arg2, arg3, arg4);
        return iA0;
    }

    /** o(Lk0/f;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int o(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).b0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** o0(Lo4/b;Ljava/lang/String;LX3/b;)Z */
    public static int o0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        arg2 = api.k0.TimelineTerminal_N88$O.$allocate();
        ((api.k0.TimelineTerminal_N88$O) arg2).$init(self);
        ((api.o4.PreferencesAdapter) arg1).i(o0, arg3, arg2);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** p(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).d0(arg2, arg3, arg4);
        return iA0;
    }

    /** p0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "LicenseKey";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    if (name == null) { block = 3; continue; }
                case 2:
                    view = api.L1.PlusState_N93_3707ec4543.$allocate();
                    ((api.L1.PlusState_N93_3707ec4543) view).$init(name);
                    name = "plus_cached_state";
                    ((api.k0.TimelineTerminal_N88) self).o0(basePrefsAdapter, name, view);
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** q(Lk0/f;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).e0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** q0(Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int q0(Object self, Object adapterFactory, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o4.PreferencesInfo$a.$allocate();
                    o1 = "localizations";
                    o2 = ((api.k0.TimelineTerminal_N88) self).context;
                    ((api.o4.PreferencesInfo$a) o0).$init(o1, o2);
                    adapterFactory = ((api.n4.AdapterFactory) adapterFactory).e(o0);
                    o0 = "FiltersLocalizations";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.k0.TimelineTerminal_N88) self).filtersI18DtoAdapter;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.java.util.Map.class);
                    if (name == null) { block = 31; continue; }
                case 2:
                    name = ((api.java.util.Map) name).entrySet();
                    name = ((api.java.util.Set) name).iterator();
                case 3:
                    iA3 = ((api.java.util.Iterator) name).hasNext();
                    if (iA3 == 0) { block = 31; continue; }
                case 4:
                    view = ((api.java.util.Iterator) name).next();
                    view = bridge.Runtime.cast(view, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) view).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    view = ((api.java.util.Map$Entry) view).getValue();
                    view = bridge.Runtime.cast(view, api.java.util.Map.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    view = ((api.java.util.Map) view).entrySet();
                    view = ((api.java.util.Set) view).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) view).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) view).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i5 = api.N8.o.y(o5);
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) o3).put(o5, o4);
                    block = 5; continue;
                case 8:
                    view = api.x3.MapExtensions.b(o3);
                    if (view == null) { block = 10; continue; }
                case 9:
                    o3 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o3).$init(view);
                    block = 11; continue;
                case 10:
                    o3 = o1;
                case 11:
                    ((api.k0.TimelineTerminal_N88) self).o0(adapterFactory, o0, o3);
                    block = 3; continue;
                case 12:
                    o0 = "TagsLocalizations";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 30; continue; }
                case 13:
                    o0 = ((api.k0.TimelineTerminal_N88) self).filtersTagI18DtoAdapter;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.java.util.Map.class);
                    if (name == null) { block = 31; continue; }
                case 14:
                    name = ((api.java.util.Map) name).entrySet();
                    name = ((api.java.util.Set) name).iterator();
                case 15:
                    iA3 = ((api.java.util.Iterator) name).hasNext();
                    if (iA3 == 0) { block = 31; continue; }
                case 16:
                    view = ((api.java.util.Iterator) name).next();
                    view = bridge.Runtime.cast(view, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) view).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    view = ((api.java.util.Map$Entry) view).getValue();
                    view = bridge.Runtime.cast(view, api.java.util.Map.class);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    view = ((api.java.util.Map) view).entrySet();
                    view = ((api.java.util.Set) view).iterator();
                case 17:
                    i4 = ((api.java.util.Iterator) view).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 18:
                    o4 = ((api.java.util.Iterator) view).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i5 = api.N8.o.y(o5);
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 17; continue; }
                case 19:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) o3).put(o5, o4);
                    block = 17; continue;
                case 20:
                    view = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) view).$init();
                    o3 = ((api.java.util.Map) o3).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 26; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getValue();
                    o5 = bridge.Runtime.cast(o5, api.L1.LocalizationInfo_N93_3707ec4543.class);
                    o6 = ((api.L1.LocalizationInfo_N93_3707ec4543) o5).b();
                    i6 = ((api.java.lang.CharSequence) o6).length();
                    if (i6 <= 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o5 = ((api.L1.LocalizationInfo_N93_3707ec4543) o5).a();
                    i5 = ((api.java.lang.CharSequence) o5).length();
                    if (i5 <= 0) { block = 21; continue; }
                case 25:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) view).put(o5, o4);
                    block = 21; continue;
                case 26:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "tag_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.x3.MapExtensions.b(view);
                    if (o3 == null) { block = 28; continue; }
                case 27:
                    o3 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o3).$init(view);
                    block = 29; continue;
                case 28:
                    o3 = o1;
                case 29:
                    ((api.k0.TimelineTerminal_N88) self).o0(adapterFactory, o0, o3);
                    block = 15; continue;
                case 30:
                    i2 = 0;
                    o2 = null;
                case 31:
                    return i2;
            }
        }
    }

    /** r(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).i0(arg2, arg3, arg4);
        return iA0;
    }

    /** r0(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z */
    public static int r0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).b(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** s(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int s(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).k0(arg2, arg3, arg4);
        return iA0;
    }

    /** s0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int s0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1870776082: block = 18; continue;
                        case -1813543654: block = 13; continue;
                        case -1024398301: block = 10; continue;
                        case -531851740: block = 5; continue;
                        case -485306993: block = 2; continue;
                    }
                case 1:
                    block = 19; continue;
                case 2:
                    o0 = "OutboundProxyAllowToFilterDnsRequests";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 19; continue;
                case 4:
                    o0 = "outbound_proxy_allow_to_filter_dns_requests";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 21; continue;
                case 5:
                    o0 = "OutboundProxyPermissionsList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 19; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N88$R.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 9; continue; }
                case 8:
                    o1 = api.f7.q.i0(name);
                case 9:
                    name = "outbound_proxy_permissions_list";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, name, o1);
                    block = 21; continue;
                case 10:
                    o0 = "OutboundProxyEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    o0 = "outbound_proxy_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 21; continue;
                case 13:
                    o0 = "OutboundProxiesList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    o0 = api.k0.TimelineTerminal_N88$Q.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 17; continue; }
                case 16:
                    o1 = api.f7.q.i0(name);
                case 17:
                    name = "proxies";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, name, o1);
                    block = 21; continue;
                case 18:
                    o0 = "SelectedProxyId";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    iA1 = 0;
                    basePrefsAdapter = null;
                    block = 21; continue;
                case 20:
                    o0 = "selected_proxy_id";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                case 21:
                    return iA1;
            }
        }
    }

    /** t(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int t(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).m0(arg2, arg3, arg4);
        return iA0;
    }

    /** u(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int u(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).p0(arg2, arg3, arg4);
        return iA0;
    }

    /** u0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int u0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -366887118: block = 25; continue;
                        case -275196905: block = 22; continue;
                        case -185230922: block = 19; continue;
                        case -122043862: block = 11; continue;
                        case 1340603706: block = 8; continue;
                        case 1733307273: block = 5; continue;
                        case 1848844562: block = 2; continue;
                    }
                case 1:
                    block = 28; continue;
                case 2:
                    o0 = "CanShowCreateShortcutXiaomiDialog";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 28; continue;
                case 4:
                    o0 = "can_show_create_shortcut_xiaomi_dialog";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 5:
                    o0 = "BrowserDefaultDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 28; continue;
                case 7:
                    o0 = "browser_default_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 8:
                    o0 = "SearchSuggestionsEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    o0 = "search_suggestions_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 11:
                    o0 = "SearchEngine";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 28; continue;
                case 13:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 28; continue; }
                case 14:
                    name = ((api.k0.TimelineTerminal_N88) self).R(name);
                    if (name == null) { block = 16; continue; }
                case 15:
                    iA2 = ((api.L1.SearchEngine_N93_3707ec4543) name).getCode();
                    name = api.java.lang.Integer.valueOf(iA2);
                    block = 17; continue;
                case 16:
                    iA2 = 0;
                    name = null;
                case 17:
                    if (name == null) { block = 28; continue; }
                case 18:
                    view = api.e4.StorageKeyImpl.$allocate();
                    o0 = "search_engine";
                    ((api.e4.StorageKeyImpl) view).$init(o0);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(view, name);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(view);
                    block = 28; continue;
                case 19:
                    o0 = "EnabledSearchSuggestionsDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    o0 = "enable_search_suggestion_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 22:
                    o0 = "CountOfOpeningPrivateBrowser";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    o0 = "count_of_opening_private_browser";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 25:
                    o0 = "CreateShortcutDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o0 = "create_shortcut_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                case 28:
                    return i1;
            }
        }
    }

    /** v(Lk0/f;Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int v(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).q0(arg2, arg3, arg4);
        return iA0;
    }

    /** v0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int v0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2012585053: block = 59; continue;
                        case -1909420932: block = 56; continue;
                        case -1672698893: block = 51; continue;
                        case -1655354125: block = 48; continue;
                        case -1478161482: block = 45; continue;
                        case -1207528711: block = 40; continue;
                        case -831741496: block = 37; continue;
                        case -459334018: block = 34; continue;
                        case -430185623: block = 27; continue;
                        case -260249097: block = 24; continue;
                        case 567478651: block = 19; continue;
                        case 629623186: block = 16; continue;
                        case 1162838826: block = 13; continue;
                        case 1351807813: block = 10; continue;
                        case 1527844847: block = 7; continue;
                        case 1823484631: block = 2; continue;
                    }
                case 1:
                    block = 64; continue;
                case 2:
                    o0 = "PortRanges";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 64; continue;
                case 4:
                    o0 = api.k0.TimelineTerminal_N88$U.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 6; continue; }
                case 5:
                    o2 = api.f7.q.i0(name);
                case 6:
                    name = "port_ranges";
                    i1 = ((api.k0.TimelineTerminal_N88) self).W(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 7:
                    o0 = "ProxyPort";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 64; continue;
                case 9:
                    o0 = "proxy_port";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 10:
                    o0 = "TcpKeepAliveTimeoutSeconds";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 64; continue;
                case 12:
                    o0 = "tcp_keep_alive_timeout_seconds";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 13:
                    o0 = "TcpKeepAliveProbes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 64; continue;
                case 15:
                    o0 = "tcp_keep_alive_probes";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 16:
                    o0 = "VpnRevocationRecoveryRescheduleDelay";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 64; continue;
                case 18:
                    o0 = "vpn_revocation_recovery_reschedule_delay";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).r0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 19:
                    o0 = "ExcludedIPv6Routes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 64; continue;
                case 21:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 23; continue; }
                case 22:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 23:
                    name = "excluded_ipv6_routes";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 24:
                    o0 = "TcpKeepAliveIdleTimeSeconds";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 64; continue;
                case 26:
                    o0 = "tcp_keep_alive_idle_time_seconds";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 27:
                    o0 = "RoutingMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 64; continue;
                case 29:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 64; continue; }
                case 30:
                    name = ((api.k0.TimelineTerminal_N88) self).Q(name);
                    if (name == null) { block = 32; continue; }
                case 31:
                    iA2 = ((api.L1.RoutingMode_N93_3707ec4543) name).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA2);
                case 32:
                    if (o2 == null) { block = 64; continue; }
                case 33:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "routing_mode";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o2);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 64; continue;
                case 34:
                    o0 = "IPv6FilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 36; continue; }
                case 35:
                    block = 64; continue;
                case 36:
                    o0 = "ipv6_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 37:
                    o0 = "RemovedHtmlLogEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    block = 64; continue;
                case 39:
                    o0 = "removed_html_log_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 40:
                    o0 = "ExcludedIPv4Routes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 42; continue; }
                case 41:
                    block = 64; continue;
                case 42:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 44; continue; }
                case 43:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 44:
                    name = "excluded_ipv4_routes";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 45:
                    o0 = "ScriptletsDebuggingEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    block = 64; continue;
                case 47:
                    o0 = "scriptlets_debugging_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 48:
                    o0 = "ReconfigureAutoProxyOnNetworkChange";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 64; continue;
                case 50:
                    o0 = "reconfigure_auto_proxy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 51:
                    o0 = "QuicBypassPackages";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 53; continue; }
                case 52:
                    block = 64; continue;
                case 53:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 55; continue; }
                case 54:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 55:
                    name = "quic_bypass_packages";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 56:
                    o0 = "VpnRevocationRecoveryDelay";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 58; continue; }
                case 57:
                    block = 64; continue;
                case 58:
                    o0 = "vpn_revocation_recovery_delay";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i1 = ((api.k0.TimelineTerminal_N88) self).r0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 59:
                    o0 = "ExcludedPackagesAndUids";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 61; continue; }
                case 60:
                    block = 64; continue;
                case 61:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 63; continue; }
                case 62:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 63:
                    name = "excluded_packages_and_uids";
                    i1 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, name, o2);
                case 64:
                    return i1;
            }
        }
    }

    /** w(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).s0(arg2, arg3, arg4);
        return iA0;
    }

    /** w0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int w0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "DetectSamsungPayEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "enable_samsung_pay_detection";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** x(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int x(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).u0(arg2, arg3, arg4);
        return iA0;
    }

    /** x0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int x0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1975699855: block = 82; continue;
                        case -1956897094: block = 79; continue;
                        case -1928028795: block = 76; continue;
                        case -1627612330: block = 73; continue;
                        case -1343837015: block = 70; continue;
                        case -1296960478: block = 67; continue;
                        case -640791597: block = 64; continue;
                        case -428964007: block = 57; continue;
                        case 41961434: block = 50; continue;
                        case 80774569: block = 43; continue;
                        case 280841219: block = 36; continue;
                        case 357817650: block = 33; continue;
                        case 384196909: block = 30; continue;
                        case 697002946: block = 27; continue;
                        case 768772180: block = 24; continue;
                        case 1024657998: block = 21; continue;
                        case 1088983260: block = 18; continue;
                        case 1373599342: block = 15; continue;
                        case 1963249589: block = 12; continue;
                        case 2060375744: block = 5; continue;
                        case 2094288197: block = 2; continue;
                    }
                case 1:
                    block = 85; continue;
                case 2:
                    o0 = "HighContrastTheme";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 85; continue;
                case 4:
                    o0 = "high_contrast_theme";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 5:
                    o0 = "LogLevel";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 85; continue;
                case 7:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 85; continue; }
                case 8:
                    name = ((api.k0.TimelineTerminal_N88) self).N(name);
                    if (name == null) { block = 10; continue; }
                case 9:
                    iA2 = ((api.L1.LogLevel_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 10:
                    if (o1 == null) { block = 85; continue; }
                case 11:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "log_level";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 85; continue;
                case 12:
                    o0 = "ProtectionHasBeenStartedOnce";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 85; continue;
                case 14:
                    o0 = "protection_has_been_started_once";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 15:
                    o0 = "UpdateOnlyViaWiFi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 85; continue;
                case 17:
                    o0 = "update_via_wi_fi";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 18:
                    o0 = "OnboardingFirstShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 85; continue;
                case 20:
                    o0 = "onboarding_first_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 21:
                    o0 = "WatchdogPeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 85; continue;
                case 23:
                    o0 = "watchdog_period";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 24:
                    o0 = "WatchdogEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 85; continue;
                case 26:
                    o0 = "watchdog_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 27:
                    o0 = "OnboardingSecondShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 85; continue;
                case 29:
                    o0 = "onboarding_second_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 30:
                    o0 = "UpdateNotificationShowsCount";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    block = 85; continue;
                case 32:
                    o0 = "update_notification_shows_count";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).l0(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 33:
                    o0 = "AutomaticCrashReporting";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 85; continue;
                case 35:
                    o0 = "automatic_crash_reporting";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 36:
                    o0 = "PauseProtectionDuration";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 85; continue;
                case 38:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 85; continue; }
                case 39:
                    name = ((api.k0.TimelineTerminal_N88) self).P(name);
                    if (name == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.L1.PauseDuration_N93_1cce3733dc) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 85; continue; }
                case 42:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "pause_protection_duration";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 85; continue;
                case 43:
                    o0 = "Theme";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 85; continue;
                case 45:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 85; continue; }
                case 46:
                    name = ((api.k0.TimelineTerminal_N88) self).S(name);
                    if (name == null) { block = 48; continue; }
                case 47:
                    iA2 = ((api.L1.Theme_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 48:
                    if (o1 == null) { block = 85; continue; }
                case 49:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "theme";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 85; continue;
                case 50:
                    o0 = "UpdateChannel";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 85; continue;
                case 52:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 85; continue; }
                case 53:
                    name = ((api.k0.TimelineTerminal_N88) self).T(name);
                    if (name == null) { block = 55; continue; }
                case 54:
                    iA2 = ((api.L1.UpdateChannel_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 55:
                    if (o1 == null) { block = 85; continue; }
                case 56:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "update_channel";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 85; continue;
                case 57:
                    o0 = "AutoUpdatePeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    block = 85; continue;
                case 59:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 85; continue; }
                case 60:
                    name = ((api.k0.TimelineTerminal_N88) self).E(name);
                    if (name == null) { block = 62; continue; }
                case 61:
                    iA2 = ((api.L1.AutoUpdatePeriod_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 62:
                    if (o1 == null) { block = 85; continue; }
                case 63:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "auto_update_period";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 85; continue;
                case 64:
                    o0 = "AutoStart";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 66; continue; }
                case 65:
                    block = 85; continue;
                case 66:
                    o0 = "auto_start";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 67:
                    o0 = "TechnicalAndInteractionData";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 69; continue; }
                case 68:
                    block = 85; continue;
                case 69:
                    o0 = "technical_and_interaction_data";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 70:
                    o0 = "AutoUpdateEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 72; continue; }
                case 71:
                    block = 85; continue;
                case 72:
                    o0 = "auto_update_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 73:
                    o0 = "UseSimplifiedUiMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 75; continue; }
                case 74:
                    block = 85; continue;
                case 75:
                    o0 = "simplified_ui_mode";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 76:
                    o0 = "LanguageCode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 78; continue; }
                case 77:
                    block = 85; continue;
                case 78:
                    o0 = "language_code";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 79:
                    o0 = "PrivacyPolicy";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 81; continue; }
                case 80:
                    block = 85; continue;
                case 81:
                    o0 = "privacy_policy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).Y(basePrefsAdapter, o0, name);
                    block = 85; continue;
                case 82:
                    o0 = "UserEmail";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 84; continue; }
                case 83:
                    block = 85; continue;
                case 84:
                    o0 = "user_email";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i2 = ((api.k0.TimelineTerminal_N88) self).y0(basePrefsAdapter, o0, name);
                case 85:
                    return i2;
            }
        }
    }

    /** y(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int y(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).v0(arg2, arg3, arg4);
        return iA0;
    }

    /** y0(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int y0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).j(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** z(Lk0/f;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int z(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N88) arg1).w0(arg2, arg3, arg4);
        return iA0;
    }

    /** z0(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z */
    public static int z0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).o(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** A0(Lo4/b;Ljava/lang/String;Ljava/util/List;)Z */
    public static int A0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 2:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = "[]";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).y0(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    arg3 = ((api.k0.TimelineTerminal_N88) self).G0(arg3);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).o0(arg1, arg2, arg3);
                case 5:
                    return iA1;
            }
        }
    }

    /** N(Ljava/lang/String;)LL1/v; */
    public static Object N(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Default";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.LogLevel_N93_3707ec4543.Default;
                    block = 5; continue;
                case 2:
                    o0 = "Debug";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.LogLevel_N93_3707ec4543.Debug;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** P(Ljava/lang/String;)LL1/z; */
    public static Object P(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -1876723651;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -1122530126;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = -1122530123;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    o0 = "Minutes_5";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    string = api.L1.PauseDuration_N93_1cce3733dc.Minutes_5;
                    block = 13; continue;
                case 7:
                    o0 = "Minutes_2";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    string = api.L1.PauseDuration_N93_1cce3733dc.Minutes_2;
                    block = 13; continue;
                case 10:
                    o0 = "Seconds_30";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    string = api.L1.PauseDuration_N93_1cce3733dc.Seconds_30;
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    string = null;
                case 13:
                    return string;
            }
        }
    }

    /** V(Lo4/b;LL1/J;Ljava/util/List;)Z */
    public static int V(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = "[]";
                    ((api.o4.PreferencesAdapter) arg1).j(arg2, arg3);
                    block = 3; continue;
                case 2:
                    o0 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o0).$init(arg3);
                    arg3 = api.k0.TimelineTerminal_N88$g.$allocate();
                    ((api.k0.TimelineTerminal_N88$g) arg3).$init(self);
                    ((api.o4.PreferencesAdapter) arg1).i(arg2, o0, arg3);
                case 3:
                    iA1 = ((api.o4.PreferencesAdapter) arg1).l(arg2);
                    return iA1;
            }
        }
    }

    /** W(Lo4/b;Ljava/lang/String;Ljava/util/List;)Z */
    public static int W(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 2:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = "[]";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).y0(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    o0 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o0).$init(arg3);
                    iA1 = ((api.k0.TimelineTerminal_N88) self).o0(arg1, arg2, o0);
                case 5:
                    return iA1;
            }
        }
    }

    /** c(Landroid/net/Uri;)LL/j; */
    public static Object c(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = api.L.ImpExMigrationStorageImpl.$allocate();
                    o1 = ((api.k0.TimelineTerminal_N88) self).fsAdapter;
                    o2 = ((api.k0.TimelineTerminal_N88) self).threading;
                    ((api.L.ImpExMigrationStorageImpl) o0).$init(o1, o2);
                case 1:
                    try {
                        o1 = ((api.L.ImpExMigrationStorageImpl) o0).b();
                        o2 = ((api.n4.AdapterFactory) o1).d();
                        o3 = api.o4.PreferencesInfo$a.$allocate();
                        o4 = "base";
                        o5 = ((api.k0.TimelineTerminal_N88) self).context;
                        ((api.o4.PreferencesInfo$a) o3).$init(o4, o5);
                        o3 = ((api.n4.AdapterFactory) o1).e(o3);
                        i4 = ((api.k0.TimelineZipTerminal) self).i(uri);
                        if (i4 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.k0.TimelineTerminal_N88.p;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to load ZIP structure from URI: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(uri);
                        uri = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).error(uri);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.k0.TimelineZipTerminal) self).e();
                    return o0;
                case 4:
                    uri = caughtError;
                    block = 16; continue;
                case 5:
                    try {
                        uri = api.k0.TimelineTerminal_N88$e.e;
                        uri = ((api.k0.TimelineZipTerminal) self).f(uri);
                        uri = api.f7.q.n0(uri);
                        uri = bridge.Runtime.cast(uri, api.r4.ZipEntryInfo.class);
                        if (uri == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        uri = ((api.r4.ZipEntryInfo) uri).a();
                        uri = ((api.k0.TimelineZipTerminal) self).k(uri);
                        if (uri == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.k0.TimelineTerminal_N88) self).jsonSerializer;
                        o5 = api.N.Manifest_V2.$allocate();
                        ((api.N.Manifest_V2) o5).$init();
                        uri = ((api.X3.JsonSerializer) o4).b(uri, o5);
                        uri = bridge.Runtime.cast(uri, api.N.Manifest_V2.class);
                        ((api.k0.TimelineTerminal_N88) self).E0(uri, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        uri = "json";
                        uri = ((api.k0.TimelineZipTerminal) self).g(uri);
                        uri = ((api.java.lang.Iterable) uri).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i4 = ((api.java.util.Iterator) uri).hasNext();
                        if (i4 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o4 = ((api.java.util.Iterator) uri).next();
                        o4 = bridge.Runtime.cast(o4, api.r4.ZipEntryInfo.class);
                        o5 = api.java.io.File.$allocate();
                        o6 = ((api.r4.ZipEntryInfo) o4).a();
                        ((api.java.io.File) o5).$init(o6);
                        o5 = api.q7.i.m(o5);
                        o6 = api.B5.FileType.Json;
                        o6 = ((api.B5.FileType) o6).getExtension();
                        i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                        if (i5 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.r4.ZipEntryInfo) o4).a();
                        o4 = ((api.k0.TimelineZipTerminal) self).k(o4);
                        if (o4 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        ((api.k0.TimelineTerminal_N88) self).U(o1, o2, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    block = 9; continue;
                case 15:
                    ((api.k0.TimelineZipTerminal) self).e();
                    return o0;
                case 16:
                    ((api.k0.TimelineZipTerminal) self).e();
                    throw (Throwable) uri;
            }
        }
    }

    /** j0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int j0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k0.TimelineTerminal_N88$y.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 2; continue; }
                case 1:
                    name = api.f7.q.i0(name);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    name = null;
                case 3:
                    view = "hidden_home_cards";
                    iA1 = ((api.k0.TimelineTerminal_N88) self).A0(basePrefsAdapter, view, name);
                    return iA1;
            }
        }
    }

    /** n0(Lo4/b;LL1/J;LX3/b;)Z */
    public static int n0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.k0.TimelineTerminal_N88$P.$allocate();
        ((api.k0.TimelineTerminal_N88$P) o0).$init(self);
        ((api.o4.PreferencesAdapter) arg1).i(arg2, arg3, o0);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(arg2);
        return iA1;
    }

    /** t0(Lo4/b;Lk0/f$b;Ljava/util/Map;)Z */
    public static int t0(Object self, Object basePrefsAdapter, Object strategy, Object map) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    map = api.f7.L.w(map);
                    o0 = api.L1.StorageKey_N93_3707ec4543.FilteringPermissionsList;
                    o1 = api.k0.TimelineTerminal_N88$T.$allocate();
                    ((api.k0.TimelineTerminal_N88$T) o1).$init(self);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.o4.PreferencesAdapter) basePrefsAdapter).c(o0, o2, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.f7.q.b1(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 4:
                    o1 = api.k0.TimelineTerminal_N88$S.$allocate();
                    ((api.k0.TimelineTerminal_N88$S) o1).$init(strategy);
                    strategy = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) strategy).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) strategy).next();
                    o3 = bridge.Runtime.cast(o3, api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.class);
                    o4 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o3).getPackageNames();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i6 = ((api.java.util.Map) map).containsKey(o5);
                    if (i6 == 0) { block = 7; continue; }
                case 9:
                    o4 = ((api.java.util.Map) map).get(o5);
                    block = 11; continue;
                case 10:
                    o4 = o2;
                case 11:
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(o3, o4);
                    o3 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o3).getPackageNames();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.Map) map).remove(o4);
                    block = 12; continue;
                case 14:
                    strategy = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) map).size();
                    ((api.java.util.ArrayList) strategy).$init(i2);
                    map = ((api.java.util.Map) map).entrySet();
                    map = ((api.java.util.Set) map).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) map).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) map).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    o11 = api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.$allocate();
                    o5 = api.f7.q.e(o3);
                    i9 = 14;
                    i10 = 0;
                    o10 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o4 = o11;
                    ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o4).$init(o5, o6, o7, o8, i9, o10);
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(o11, o2);
                    ((api.java.util.Collection) strategy).add(o11);
                    block = 15; continue;
                case 17:
                    ((api.java.util.List) o0).addAll(strategy);
                    strategy = api.L1.StorageKey_N93_3707ec4543.FilteringPermissionsList;
                    ((api.k0.TimelineTerminal_N88) self).V(basePrefsAdapter, strategy, o0);
                    iA1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(strategy);
                    return iA1;
            }
        }
    }
}
