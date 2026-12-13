package p448q0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p002A1.FilteringLogStorage;
import p042E1.AutomationSettingsStorage;
import p042E1.ConflictCaseSettingsStorage;
import p042E1.DevSettingsStorage;
import p042E1.DistributionSettingsStorage;
import p042E1.DnsFiltersStorage;
import p042E1.DnsSettingsStorage;
import p042E1.ExtensionsSettingsStorage;
import p042E1.FilteringPermissionsStorage;
import p042E1.FilteringSettingsStorage;
import p042E1.FiltersStorage;
import p042E1.FirewallSettingsStorage;
import p042E1.GeneralSettingsStorage;
import p042E1.HomeStoryCardsStorage;
import p042E1.HttpsFilteringSettingsStorage;
import p042E1.IntegrationSettingsStorage;
import p042E1.OutboundProxySettingsStorage;
import p042E1.PlusSettingsStorage;
import p042E1.PrivateBrowserSettingsStorage;
import p042E1.ProtectionSettingsStorage;
import p042E1.SamsungPaySettingsStorage;
import p042E1.UiSettingsStorage;
import p042E1.VpnServiceSettingsStorage;
import p042E1.WidgetSettingsStorage;
import p074H3.DnsServersStorage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q0.b, reason: use source file name */
/* JADX INFO: compiled from: LogDataSections.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bO\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\b6\u0010CR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b:\u0010FR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bI\u0010_\u001a\u0004\b`\u0010aR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b8\u0010b\u001a\u0004\bO\u0010cR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\b[\u0010fR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010g\u001a\u0004\bW\u0010hR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bU\u0010i\u001a\u0004\bK\u0010jR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\bY\u0010k\u001a\u0004\bD\u0010lR\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\bQ\u0010m\u001a\u0004\bG\u0010nR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b<\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b]\u0010v\u001a\u0004\br\u0010wR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b`\u0010x\u001a\u0004\b>\u0010yR\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\bt\u0010z\u001a\u0004\b{\u0010|R\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\bp\u0010}\u001a\u0004\bS\u0010~R\u0018\u00103\u001a\u0002028\u0006¢\u0006\r\n\u0004\b{\u0010\u007f\u001a\u0005\bd\u0010\u0080\u0001¨\u0006\u0081\u0001"}, m34209d2 = {"Lq0/b;", "", "LE1/x;", "generalSettings", "LE1/L;", "plusSettings", "LE1/g;", "distributionSettings", "LE1/a;", "automationSettings", "LE1/c;", "conflicts", "LE1/v;", "firewall", "LE1/B;", "httpsFilteringInfo", "LE1/p;", "permissions", "LE1/D;", "integrationSettings", "LE1/J;", "outboundProxySettings", "LE1/P;", "protectionSettings", "LE1/S;", "samsungPayDetection", "LE1/n;", "extensionsSettings", "LE1/t;", "filters", "LE1/r;", "filteringSettings", "LE1/l;", "dnsSettings", "LE1/i;", "dnsFilters", "LH3/f;", "dnsServersStorage", "LE1/Y;", "vpnServiceSettings", "LE1/W;", "uiSettings", "LE1/N;", "privateBrowserSettings", "LE1/e;", "devSettings", "LE1/a0;", "widgetSettings", "LA1/c;", "filteringLog", "LE1/z;", "homeStoryCardsStorage", "<init>", "(LE1/x;LE1/L;LE1/g;LE1/a;LE1/c;LE1/v;LE1/B;LE1/p;LE1/D;LE1/J;LE1/P;LE1/S;LE1/n;LE1/t;LE1/r;LE1/l;LE1/i;LH3/f;LE1/Y;LE1/W;LE1/N;LE1/e;LE1/a0;LA1/c;LE1/z;)V", "a", "LE1/x;", "m", "()LE1/x;", "b", "LE1/L;", "s", "()LE1/L;", "c", "LE1/g;", DateTokenConverter.CONVERTER_KEY, "()LE1/g;", "LE1/a;", "()LE1/a;", "e", "LE1/c;", "()LE1/c;", "f", "LE1/v;", "l", "()LE1/v;", "g", "LE1/B;", "o", "()LE1/B;", "h", "LE1/p;", "r", "()LE1/p;", IntegerTokenConverter.CONVERTER_KEY, "LE1/D;", "p", "()LE1/D;", "j", "LE1/J;", "q", "()LE1/J;", "k", "LE1/P;", "u", "()LE1/P;", "LE1/S;", "v", "()LE1/S;", "LE1/n;", "()LE1/n;", "n", "LE1/t;", "()LE1/t;", "LE1/r;", "()LE1/r;", "LE1/l;", "()LE1/l;", "LE1/i;", "()LE1/i;", "LH3/f;", "()LH3/f;", "LE1/Y;", "x", "()LE1/Y;", "t", "LE1/W;", "w", "()LE1/W;", "LE1/N;", "()LE1/N;", "LE1/e;", "()LE1/e;", "LE1/a0;", "y", "()LE1/a0;", "LA1/c;", "()LA1/c;", "LE1/z;", "()LE1/z;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(generalSettings, "generalSettings");
        Intrinsics3.m34267g(plusSettings, "plusSettings");
        Intrinsics3.m34267g(distributionSettings, "distributionSettings");
        Intrinsics3.m34267g(automationSettings, "automationSettings");
        Intrinsics3.m34267g(conflicts, "conflicts");
        Intrinsics3.m34267g(firewall, "firewall");
        Intrinsics3.m34267g(httpsFilteringInfo, "httpsFilteringInfo");
        Intrinsics3.m34267g(permissions, "permissions");
        Intrinsics3.m34267g(integrationSettings, "integrationSettings");
        Intrinsics3.m34267g(outboundProxySettings, "outboundProxySettings");
        Intrinsics3.m34267g(protectionSettings, "protectionSettings");
        Intrinsics3.m34267g(samsungPayDetection, "samsungPayDetection");
        Intrinsics3.m34267g(extensionsSettings, "extensionsSettings");
        Intrinsics3.m34267g(filters, "filters");
        Intrinsics3.m34267g(filteringSettings, "filteringSettings");
        Intrinsics3.m34267g(dnsSettings, "dnsSettings");
        Intrinsics3.m34267g(dnsFilters, "dnsFilters");
        Intrinsics3.m34267g(dnsServersStorage, "dnsServersStorage");
        Intrinsics3.m34267g(vpnServiceSettings, "vpnServiceSettings");
        Intrinsics3.m34267g(uiSettings, "uiSettings");
        Intrinsics3.m34267g(privateBrowserSettings, "privateBrowserSettings");
        Intrinsics3.m34267g(devSettings, "devSettings");
        Intrinsics3.m34267g(widgetSettings, "widgetSettings");
        Intrinsics3.m34267g(filteringLog, "filteringLog");
        Intrinsics3.m34267g(homeStoryCardsStorage, "homeStoryCardsStorage");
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
