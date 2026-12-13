package p191T0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.List;
import p020C.ExtensionsManager;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p194T3.ExcludedApps;
import p241Y0.ProtectionSettingsManager;
import p334f7.Collections4;
import p361i1.RoutingManager;
import p394l1.VpnSettingsManager;
import p415n0.ProtectionFunctionalityState;
import p480t.ConnectionsManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T0.a, reason: use source file name */
/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\bD\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bE\u0010_R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b`\u0010)\u001a\u0004\b?\u0010*R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b/\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bG\u0010d\u001a\u0004\b9\u0010eR\u0017\u0010\u001b\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b5\u0010d\u001a\u0004\b-\u0010eR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bS\u0010f\u001a\u0004\b3\u0010gR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010h\u001a\u0004\b`\u0010iR(\u0010p\u001a\b\u0012\u0004\u0012\u00020k0j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010l\u001a\u0004\b]\u0010m\"\u0004\bn\u0010oR$\u0010u\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010q\u001a\u0004\bK\u0010r\"\u0004\bs\u0010tR$\u0010w\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010q\u001a\u0004\bW\u0010r\"\u0004\bv\u0010tR$\u0010y\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010q\u001a\u0004\bQ\u0010r\"\u0004\bx\u0010t¨\u0006z"}, m34209d2 = {"LT0/a;", "", "", "activeIPv6InterfaceExists", "Ly/c$e;", "paramsFromDnsFiltering", "Lcom/adguard/android/management/filtering/a$c;", "paramsFromFiltering", "LY0/c$b;", "paramsFromProtectionSettings", "Ll1/a$a;", "paramsFromVpnSettings", "LC/d$d;", "paramsFromExtensions", "LI0/d$b;", "paramsFromOutboundProxy", "LJ/i$e;", "paramsFromHttpsFiltering", "Li1/h$b;", "paramsFromRouting", "Ln0/d;", "functionalityState", "fullFunctionalityAvailable", "LT0/f;", "permissionsChecker", "LT3/a;", "excludedApps", "bypassQuicPackageExclusions", "Lt/c;", "connectionsManager", "LI0/c;", "outboundProxyConfiguration", "<init>", "(ZLy/c$e;Lcom/adguard/android/management/filtering/a$c;LY0/c$b;Ll1/a$a;LC/d$d;LI0/d$b;LJ/i$e;Li1/h$b;Ln0/d;ZLT0/f;LT3/a;LT3/a;Lt/c;LI0/c;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "()Z", "u", "(Z)V", "b", "Ly/c$e;", "l", "()Ly/c$e;", "z", "(Ly/c$e;)V", "c", "Lcom/adguard/android/management/filtering/a$c;", "n", "()Lcom/adguard/android/management/filtering/a$c;", "setParamsFromFiltering", "(Lcom/adguard/android/management/filtering/a$c;)V", DateTokenConverter.CONVERTER_KEY, "LY0/c$b;", "q", "()LY0/c$b;", "setParamsFromProtectionSettings", "(LY0/c$b;)V", "e", "Ll1/a$a;", "s", "()Ll1/a$a;", "setParamsFromVpnSettings", "(Ll1/a$a;)V", "f", "LC/d$d;", "m", "()LC/d$d;", "setParamsFromExtensions", "(LC/d$d;)V", "g", "LI0/d$b;", "p", "()LI0/d$b;", "setParamsFromOutboundProxy", "(LI0/d$b;)V", "h", "LJ/i$e;", "o", "()LJ/i$e;", "setParamsFromHttpsFiltering", "(LJ/i$e;)V", IntegerTokenConverter.CONVERTER_KEY, "Li1/h$b;", "r", "()Li1/h$b;", "setParamsFromRouting", "(Li1/h$b;)V", "j", "Ln0/d;", "()Ln0/d;", "k", "LT0/f;", "t", "()LT0/f;", "LT3/a;", "()LT3/a;", "Lt/c;", "()Lt/c;", "LI0/c;", "()LI0/c;", "", "LT0/b;", "Ljava/util/List;", "()Ljava/util/List;", "y", "(Ljava/util/List;)V", "networkRules", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "v", "(Ljava/lang/Integer;)V", "localDnsProxyTcpPort", "x", "localDnsProxyTcpPortForFilterSecureDns", "w", "localDnsProxyTcpPortForEchClient", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Configuration2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean activeIPv6InterfaceExists;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FilteringManager.ParamsForProtection paramsFromFiltering;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ProtectionSettingsManager.ParamsForProtection paramsFromProtectionSettings;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public VpnSettingsManager.ParamsForProtection paramsFromVpnSettings;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ExtensionsManager.ParamsForProtection paramsFromExtensions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public OutboundProxyManager.ParamsForProtection paramsFromOutboundProxy;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public HttpsFilteringManager.ParamsForProtection paramsFromHttpsFiltering;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public RoutingManager.ParamsForProtection paramsFromRouting;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ProtectionFunctionalityState functionalityState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean fullFunctionalityAvailable;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final PermissionsChecker permissionsChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ExcludedApps excludedApps;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final ExcludedApps bypassQuicPackageExclusions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ConnectionsManager connectionsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final OutboundProxy outboundProxyConfiguration;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List<NetworkRule> networkRules;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Integer localDnsProxyTcpPort;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Integer localDnsProxyTcpPortForFilterSecureDns;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Integer localDnsProxyTcpPortForEchClient;

    public Configuration2(boolean z9, DnsFilteringManager.ParamsForProtection paramsForProtection, FilteringManager.ParamsForProtection paramsFromFiltering, ProtectionSettingsManager.ParamsForProtection paramsFromProtectionSettings, VpnSettingsManager.ParamsForProtection paramsForProtection2, ExtensionsManager.ParamsForProtection paramsForProtection3, OutboundProxyManager.ParamsForProtection paramsFromOutboundProxy, HttpsFilteringManager.ParamsForProtection paramsForProtection4, RoutingManager.ParamsForProtection paramsFromRouting, ProtectionFunctionalityState protectionFunctionalityState, boolean z10, PermissionsChecker permissionsChecker, ExcludedApps excludedApps, ExcludedApps bypassQuicPackageExclusions, ConnectionsManager connectionsManager, OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(paramsFromFiltering, "paramsFromFiltering");
        Intrinsics3.m34267g(paramsFromProtectionSettings, "paramsFromProtectionSettings");
        Intrinsics3.m34267g(paramsFromOutboundProxy, "paramsFromOutboundProxy");
        Intrinsics3.m34267g(paramsFromRouting, "paramsFromRouting");
        Intrinsics3.m34267g(permissionsChecker, "permissionsChecker");
        Intrinsics3.m34267g(excludedApps, "excludedApps");
        Intrinsics3.m34267g(bypassQuicPackageExclusions, "bypassQuicPackageExclusions");
        Intrinsics3.m34267g(connectionsManager, "connectionsManager");
        this.activeIPv6InterfaceExists = z9;
        this.paramsFromDnsFiltering = paramsForProtection;
        this.paramsFromFiltering = paramsFromFiltering;
        this.paramsFromProtectionSettings = paramsFromProtectionSettings;
        this.paramsFromVpnSettings = paramsForProtection2;
        this.paramsFromExtensions = paramsForProtection3;
        this.paramsFromOutboundProxy = paramsFromOutboundProxy;
        this.paramsFromHttpsFiltering = paramsForProtection4;
        this.paramsFromRouting = paramsFromRouting;
        this.functionalityState = protectionFunctionalityState;
        this.fullFunctionalityAvailable = z10;
        this.permissionsChecker = permissionsChecker;
        this.excludedApps = excludedApps;
        this.bypassQuicPackageExclusions = bypassQuicPackageExclusions;
        this.connectionsManager = connectionsManager;
        this.outboundProxyConfiguration = outboundProxy;
        this.networkRules = Collections4.m28624m();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getActiveIPv6InterfaceExists() {
        return this.activeIPv6InterfaceExists;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExcludedApps getBypassQuicPackageExclusions() {
        return this.bypassQuicPackageExclusions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ConnectionsManager getConnectionsManager() {
        return this.connectionsManager;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExcludedApps getExcludedApps() {
        return this.excludedApps;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getFullFunctionalityAvailable() {
        return this.fullFunctionalityAvailable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(Configuration2.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.android.management.protection.Configuration");
        Configuration2 configuration2 = (Configuration2) other;
        return this.activeIPv6InterfaceExists == configuration2.activeIPv6InterfaceExists && Intrinsics3.m34262b(this.paramsFromDnsFiltering, configuration2.paramsFromDnsFiltering) && Intrinsics3.m34262b(this.paramsFromFiltering, configuration2.paramsFromFiltering) && Intrinsics3.m34262b(this.paramsFromProtectionSettings, configuration2.paramsFromProtectionSettings) && Intrinsics3.m34262b(this.paramsFromVpnSettings, configuration2.paramsFromVpnSettings) && Intrinsics3.m34262b(this.paramsFromExtensions, configuration2.paramsFromExtensions) && Intrinsics3.m34262b(this.paramsFromOutboundProxy, configuration2.paramsFromOutboundProxy) && Intrinsics3.m34262b(this.paramsFromHttpsFiltering, configuration2.paramsFromHttpsFiltering) && Intrinsics3.m34262b(this.paramsFromRouting, configuration2.paramsFromRouting) && Intrinsics3.m34262b(this.functionalityState, configuration2.functionalityState) && this.fullFunctionalityAvailable == configuration2.fullFunctionalityAvailable && Intrinsics3.m34262b(this.permissionsChecker, configuration2.permissionsChecker) && Intrinsics3.m34262b(this.excludedApps, configuration2.excludedApps) && Intrinsics3.m34262b(this.bypassQuicPackageExclusions, configuration2.bypassQuicPackageExclusions) && Intrinsics3.m34262b(this.networkRules, configuration2.networkRules);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ProtectionFunctionalityState getFunctionalityState() {
        return this.functionalityState;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getLocalDnsProxyTcpPort() {
        return this.localDnsProxyTcpPort;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getLocalDnsProxyTcpPortForEchClient() {
        return this.localDnsProxyTcpPortForEchClient;
    }

    public int hashCode() {
        DnsFilteringManager.ParamsForProtection paramsForProtection = this.paramsFromDnsFiltering;
        int iHashCode = (((((((paramsForProtection != null ? paramsForProtection.hashCode() : 0) * 31) + Boolean.hashCode(this.activeIPv6InterfaceExists)) * 31) + this.paramsFromFiltering.hashCode()) * 31) + this.paramsFromProtectionSettings.hashCode()) * 31;
        VpnSettingsManager.ParamsForProtection paramsForProtection2 = this.paramsFromVpnSettings;
        int iHashCode2 = (iHashCode + (paramsForProtection2 != null ? paramsForProtection2.hashCode() : 0)) * 31;
        ExtensionsManager.ParamsForProtection paramsForProtection3 = this.paramsFromExtensions;
        int iHashCode3 = (((iHashCode2 + (paramsForProtection3 != null ? paramsForProtection3.hashCode() : 0)) * 31) + this.paramsFromOutboundProxy.hashCode()) * 31;
        HttpsFilteringManager.ParamsForProtection paramsForProtection4 = this.paramsFromHttpsFiltering;
        int iHashCode4 = (((iHashCode3 + (paramsForProtection4 != null ? paramsForProtection4.hashCode() : 0)) * 31) + this.paramsFromRouting.hashCode()) * 31;
        ProtectionFunctionalityState protectionFunctionalityState = this.functionalityState;
        return ((((((((((iHashCode4 + (protectionFunctionalityState != null ? protectionFunctionalityState.hashCode() : 0)) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + this.permissionsChecker.hashCode()) * 31) + this.excludedApps.hashCode()) * 31) + this.bypassQuicPackageExclusions.hashCode()) * 31) + this.networkRules.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getLocalDnsProxyTcpPortForFilterSecureDns() {
        return this.localDnsProxyTcpPortForFilterSecureDns;
    }

    /* JADX INFO: renamed from: j */
    public final List<NetworkRule> m11180j() {
        return this.networkRules;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final OutboundProxy getOutboundProxyConfiguration() {
        return this.outboundProxyConfiguration;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final DnsFilteringManager.ParamsForProtection getParamsFromDnsFiltering() {
        return this.paramsFromDnsFiltering;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ExtensionsManager.ParamsForProtection getParamsFromExtensions() {
        return this.paramsFromExtensions;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final FilteringManager.ParamsForProtection getParamsFromFiltering() {
        return this.paramsFromFiltering;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final HttpsFilteringManager.ParamsForProtection getParamsFromHttpsFiltering() {
        return this.paramsFromHttpsFiltering;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final OutboundProxyManager.ParamsForProtection getParamsFromOutboundProxy() {
        return this.paramsFromOutboundProxy;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ProtectionSettingsManager.ParamsForProtection getParamsFromProtectionSettings() {
        return this.paramsFromProtectionSettings;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final RoutingManager.ParamsForProtection getParamsFromRouting() {
        return this.paramsFromRouting;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final VpnSettingsManager.ParamsForProtection getParamsFromVpnSettings() {
        return this.paramsFromVpnSettings;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final PermissionsChecker getPermissionsChecker() {
        return this.permissionsChecker;
    }

    /* JADX INFO: renamed from: u */
    public final void m11191u(boolean z9) {
        this.activeIPv6InterfaceExists = z9;
    }

    /* JADX INFO: renamed from: v */
    public final void m11192v(Integer num) {
        this.localDnsProxyTcpPort = num;
    }

    /* JADX INFO: renamed from: w */
    public final void m11193w(Integer num) {
        this.localDnsProxyTcpPortForEchClient = num;
    }

    /* JADX INFO: renamed from: x */
    public final void m11194x(Integer num) {
        this.localDnsProxyTcpPortForFilterSecureDns = num;
    }

    /* JADX INFO: renamed from: y */
    public final void m11195y(List<NetworkRule> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.networkRules = list;
    }

    /* JADX INFO: renamed from: z */
    public final void m11196z(DnsFilteringManager.ParamsForProtection paramsForProtection) {
        this.paramsFromDnsFiltering = paramsForProtection;
    }
}
