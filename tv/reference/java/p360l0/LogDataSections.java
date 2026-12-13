package p360l0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p093K2.DnsServersStorage;
import p401p1.FilteringLogStorage;
import p441t1.AutomationSettingsStorage;
import p441t1.ConflictCaseSettingsStorage;
import p441t1.DevSettingsStorage;
import p441t1.DistributionSettingsStorage;
import p441t1.DnsFiltersStorage;
import p441t1.DnsSettingsStorage;
import p441t1.ExtensionsSettingsStorage;
import p441t1.FilteringPermissionsStorage;
import p441t1.FilteringSettingsStorage;
import p441t1.FiltersStorage;
import p441t1.FirewallSettingsStorage;
import p441t1.GeneralSettingsStorage;
import p441t1.HomeStoryCardsStorage;
import p441t1.HttpsFilteringSettingsStorage;
import p441t1.IntegrationSettingsStorage;
import p441t1.OutboundProxySettingsStorage;
import p441t1.PlusSettingsStorage;
import p441t1.PrivateBrowserSettingsStorage;
import p441t1.ProtectionSettingsStorage;
import p441t1.SamsungPaySettingsStorage;
import p441t1.UiSettingsStorage;
import p441t1.VpnServiceSettingsStorage;
import p441t1.WidgetSettingsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l0.b, reason: use source file name */
/* JADX INFO: compiled from: LogDataSections.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bO\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\b6\u0010CR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b:\u0010FR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bI\u0010_\u001a\u0004\b`\u0010aR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b8\u0010b\u001a\u0004\bO\u0010cR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\b[\u0010fR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010g\u001a\u0004\bW\u0010hR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bU\u0010i\u001a\u0004\bK\u0010jR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\bY\u0010k\u001a\u0004\bD\u0010lR\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\bQ\u0010m\u001a\u0004\bG\u0010nR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b<\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b]\u0010v\u001a\u0004\br\u0010wR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b`\u0010x\u001a\u0004\b>\u0010yR\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\bt\u0010z\u001a\u0004\b{\u0010|R\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\bp\u0010}\u001a\u0004\bS\u0010~R\u0018\u00103\u001a\u0002028\u0006¢\u0006\r\n\u0004\b{\u0010\u007f\u001a\u0005\bd\u0010\u0080\u0001¨\u0006\u0081\u0001"}, m19802d2 = {"Ll0/b;", "", "Lt1/x;", "generalSettings", "Lt1/L;", "plusSettings", "Lt1/g;", "distributionSettings", "Lt1/a;", "automationSettings", "Lt1/c;", "conflicts", "Lt1/v;", "firewall", "Lt1/B;", "httpsFilteringInfo", "Lt1/p;", "permissions", "Lt1/D;", "integrationSettings", "Lt1/J;", "outboundProxySettings", "Lt1/P;", "protectionSettings", "Lt1/S;", "samsungPayDetection", "Lt1/n;", "extensionsSettings", "Lt1/t;", "filters", "Lt1/r;", "filteringSettings", "Lt1/l;", "dnsSettings", "Lt1/i;", "dnsFilters", "LK2/f;", "dnsServersStorage", "Lt1/Y;", "vpnServiceSettings", "Lt1/W;", "uiSettings", "Lt1/N;", "privateBrowserSettings", "Lt1/e;", "devSettings", "Lt1/a0;", "widgetSettings", "Lp1/c;", "filteringLog", "Lt1/z;", "homeStoryCardsStorage", "<init>", "(Lt1/x;Lt1/L;Lt1/g;Lt1/a;Lt1/c;Lt1/v;Lt1/B;Lt1/p;Lt1/D;Lt1/J;Lt1/P;Lt1/S;Lt1/n;Lt1/t;Lt1/r;Lt1/l;Lt1/i;LK2/f;Lt1/Y;Lt1/W;Lt1/N;Lt1/e;Lt1/a0;Lp1/c;Lt1/z;)V", "a", "Lt1/x;", "m", "()Lt1/x;", "b", "Lt1/L;", "s", "()Lt1/L;", "c", "Lt1/g;", DateTokenConverter.CONVERTER_KEY, "()Lt1/g;", "Lt1/a;", "()Lt1/a;", "e", "Lt1/c;", "()Lt1/c;", "f", "Lt1/v;", "l", "()Lt1/v;", "g", "Lt1/B;", "o", "()Lt1/B;", "h", "Lt1/p;", "r", "()Lt1/p;", IntegerTokenConverter.CONVERTER_KEY, "Lt1/D;", "p", "()Lt1/D;", "j", "Lt1/J;", "q", "()Lt1/J;", "k", "Lt1/P;", "u", "()Lt1/P;", "Lt1/S;", "v", "()Lt1/S;", "Lt1/n;", "()Lt1/n;", "n", "Lt1/t;", "()Lt1/t;", "Lt1/r;", "()Lt1/r;", "Lt1/l;", "()Lt1/l;", "Lt1/i;", "()Lt1/i;", "LK2/f;", "()LK2/f;", "Lt1/Y;", "x", "()Lt1/Y;", "t", "Lt1/W;", "w", "()Lt1/W;", "Lt1/N;", "()Lt1/N;", "Lt1/e;", "()Lt1/e;", "Lt1/a0;", "y", "()Lt1/a0;", "Lp1/c;", "()Lp1/c;", "Lt1/z;", "()Lt1/z;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogDataSections {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final GeneralSettingsStorage generalSettings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusSettingsStorage plusSettings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DistributionSettingsStorage distributionSettings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AutomationSettingsStorage automationSettings;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ConflictCaseSettingsStorage conflicts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FirewallSettingsStorage firewall;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HttpsFilteringSettingsStorage httpsFilteringInfo;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final FilteringPermissionsStorage permissions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final IntegrationSettingsStorage integrationSettings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OutboundProxySettingsStorage outboundProxySettings;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ProtectionSettingsStorage protectionSettings;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SamsungPaySettingsStorage samsungPayDetection;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ExtensionsSettingsStorage extensionsSettings;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final FiltersStorage filters;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final FilteringSettingsStorage filteringSettings;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final DnsSettingsStorage dnsSettings;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final DnsFiltersStorage dnsFilters;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final DnsServersStorage dnsServersStorage;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final VpnServiceSettingsStorage vpnServiceSettings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final UiSettingsStorage uiSettings;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final PrivateBrowserSettingsStorage privateBrowserSettings;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final DevSettingsStorage devSettings;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final WidgetSettingsStorage widgetSettings;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final FilteringLogStorage filteringLog;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final HomeStoryCardsStorage homeStoryCardsStorage;

    public LogDataSections(GeneralSettingsStorage generalSettings, PlusSettingsStorage plusSettings, DistributionSettingsStorage distributionSettings, AutomationSettingsStorage automationSettings, ConflictCaseSettingsStorage conflicts, FirewallSettingsStorage firewall, HttpsFilteringSettingsStorage httpsFilteringInfo, FilteringPermissionsStorage permissions, IntegrationSettingsStorage integrationSettings, OutboundProxySettingsStorage outboundProxySettings, ProtectionSettingsStorage protectionSettings, SamsungPaySettingsStorage samsungPayDetection, ExtensionsSettingsStorage extensionsSettings, FiltersStorage filters, FilteringSettingsStorage filteringSettings, DnsSettingsStorage dnsSettings, DnsFiltersStorage dnsFilters, DnsServersStorage dnsServersStorage, VpnServiceSettingsStorage vpnServiceSettings, UiSettingsStorage uiSettings, PrivateBrowserSettingsStorage privateBrowserSettings, DevSettingsStorage devSettings, WidgetSettingsStorage widgetSettings, FilteringLogStorage filteringLog, HomeStoryCardsStorage homeStoryCardsStorage) {
        Intrinsics.m19859f(generalSettings, "generalSettings");
        Intrinsics.m19859f(plusSettings, "plusSettings");
        Intrinsics.m19859f(distributionSettings, "distributionSettings");
        Intrinsics.m19859f(automationSettings, "automationSettings");
        Intrinsics.m19859f(conflicts, "conflicts");
        Intrinsics.m19859f(firewall, "firewall");
        Intrinsics.m19859f(httpsFilteringInfo, "httpsFilteringInfo");
        Intrinsics.m19859f(permissions, "permissions");
        Intrinsics.m19859f(integrationSettings, "integrationSettings");
        Intrinsics.m19859f(outboundProxySettings, "outboundProxySettings");
        Intrinsics.m19859f(protectionSettings, "protectionSettings");
        Intrinsics.m19859f(samsungPayDetection, "samsungPayDetection");
        Intrinsics.m19859f(extensionsSettings, "extensionsSettings");
        Intrinsics.m19859f(filters, "filters");
        Intrinsics.m19859f(filteringSettings, "filteringSettings");
        Intrinsics.m19859f(dnsSettings, "dnsSettings");
        Intrinsics.m19859f(dnsFilters, "dnsFilters");
        Intrinsics.m19859f(dnsServersStorage, "dnsServersStorage");
        Intrinsics.m19859f(vpnServiceSettings, "vpnServiceSettings");
        Intrinsics.m19859f(uiSettings, "uiSettings");
        Intrinsics.m19859f(privateBrowserSettings, "privateBrowserSettings");
        Intrinsics.m19859f(devSettings, "devSettings");
        Intrinsics.m19859f(widgetSettings, "widgetSettings");
        Intrinsics.m19859f(filteringLog, "filteringLog");
        Intrinsics.m19859f(homeStoryCardsStorage, "homeStoryCardsStorage");
        this.generalSettings = generalSettings;
        this.plusSettings = plusSettings;
        this.distributionSettings = distributionSettings;
        this.automationSettings = automationSettings;
        this.conflicts = conflicts;
        this.firewall = firewall;
        this.httpsFilteringInfo = httpsFilteringInfo;
        this.permissions = permissions;
        this.integrationSettings = integrationSettings;
        this.outboundProxySettings = outboundProxySettings;
        this.protectionSettings = protectionSettings;
        this.samsungPayDetection = samsungPayDetection;
        this.extensionsSettings = extensionsSettings;
        this.filters = filters;
        this.filteringSettings = filteringSettings;
        this.dnsSettings = dnsSettings;
        this.dnsFilters = dnsFilters;
        this.dnsServersStorage = dnsServersStorage;
        this.vpnServiceSettings = vpnServiceSettings;
        this.uiSettings = uiSettings;
        this.privateBrowserSettings = privateBrowserSettings;
        this.devSettings = devSettings;
        this.widgetSettings = widgetSettings;
        this.filteringLog = filteringLog;
        this.homeStoryCardsStorage = homeStoryCardsStorage;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AutomationSettingsStorage getAutomationSettings() {
        return this.automationSettings;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConflictCaseSettingsStorage getConflicts() {
        return this.conflicts;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DevSettingsStorage getDevSettings() {
        return this.devSettings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DistributionSettingsStorage getDistributionSettings() {
        return this.distributionSettings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DnsFiltersStorage getDnsFilters() {
        return this.dnsFilters;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DnsServersStorage getDnsServersStorage() {
        return this.dnsServersStorage;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DnsSettingsStorage getDnsSettings() {
        return this.dnsSettings;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ExtensionsSettingsStorage getExtensionsSettings() {
        return this.extensionsSettings;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final FilteringLogStorage getFilteringLog() {
        return this.filteringLog;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final FilteringSettingsStorage getFilteringSettings() {
        return this.filteringSettings;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final FiltersStorage getFilters() {
        return this.filters;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final FirewallSettingsStorage getFirewall() {
        return this.firewall;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final GeneralSettingsStorage getGeneralSettings() {
        return this.generalSettings;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final HomeStoryCardsStorage getHomeStoryCardsStorage() {
        return this.homeStoryCardsStorage;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final HttpsFilteringSettingsStorage getHttpsFilteringInfo() {
        return this.httpsFilteringInfo;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final IntegrationSettingsStorage getIntegrationSettings() {
        return this.integrationSettings;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final OutboundProxySettingsStorage getOutboundProxySettings() {
        return this.outboundProxySettings;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final FilteringPermissionsStorage getPermissions() {
        return this.permissions;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final PlusSettingsStorage getPlusSettings() {
        return this.plusSettings;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final PrivateBrowserSettingsStorage getPrivateBrowserSettings() {
        return this.privateBrowserSettings;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final ProtectionSettingsStorage getProtectionSettings() {
        return this.protectionSettings;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final SamsungPaySettingsStorage getSamsungPayDetection() {
        return this.samsungPayDetection;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final UiSettingsStorage getUiSettings() {
        return this.uiSettings;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final VpnServiceSettingsStorage getVpnServiceSettings() {
        return this.vpnServiceSettings;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final WidgetSettingsStorage getWidgetSettings() {
        return this.widgetSettings;
    }
}
