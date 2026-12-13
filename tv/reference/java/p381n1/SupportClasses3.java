package p381n1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyConfig;
import java.util.List;
import p016B6.InterfaceC0107a;
import p118N0.NetworkRule;
import p118N0.PermissionsChecker;
import p201W2.ExcludedApps;
import p419r.ConnectionsManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n1.g, reason: use source file name */
/* JADX INFO: compiled from: SupportClasses.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b+\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b&\u0010-R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b/\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010$\u001a\u0004\b4\u0010%R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b*\u00107R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b.\u0010:R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010$\u001a\u0004\b@\u0010%R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010CR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010$\u001a\u0004\b?\u0010%R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010$\u001a\u0004\b;\u0010%R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010$\u001a\u0004\b8\u0010%R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b3\u0010)R\u0017\u0010\u001c\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bD\u0010CR\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\bE\u0010%R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\b5\u0010)R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bF\u0010I¨\u0006J"}, m19802d2 = {"Ln1/g;", "", "", "activeIPv6InterfaceExists", "", "LN0/b;", "networkRules", "LW2/a;", "excludedApps", "bypassQuicPackageExclusions", "dnsModuleEnabled", "LN0/f;", "permissionsChecker", "blockWebRtc", "Lr/c;", "connectionsManager", "Lkotlin/Function0;", "Ln1/b;", "createConnectionFilter", "", "mtu", "writePcap", "", "ipv4Address", "includeGateway", "forceIPv4DefaultRoute", "forceIPv4ComplexRoute", "excludedIPv4Routes", "ipv6Address", "ipv6FilteringEnabled", "excludedIPv6Routes", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "outboundProxyNativeConfiguration", "<init>", "(ZLjava/util/List;LW2/a;LW2/a;ZLN0/f;ZLr/c;LB6/a;IZLjava/lang/String;ZZZLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V", "a", "Z", "()Z", "b", "Ljava/util/List;", "p", "()Ljava/util/List;", "c", "LW2/a;", "f", "()LW2/a;", DateTokenConverter.CONVERTER_KEY, "e", "LN0/f;", "r", "()LN0/f;", "g", "getBlockWebRtc", "h", "Lr/c;", "()Lr/c;", IntegerTokenConverter.CONVERTER_KEY, "LB6/a;", "()LB6/a;", "j", "I", "o", "()I", "k", "s", "l", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "n", "q", "t", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "()Lcom/adguard/corelibs/network/OutboundProxyConfig;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SupportClasses3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean activeIPv6InterfaceExists;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<NetworkRule> networkRules;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ExcludedApps excludedApps;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ExcludedApps bypassQuicPackageExclusions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean dnsModuleEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PermissionsChecker permissionsChecker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean blockWebRtc;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ConnectionsManager connectionsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC0107a<ConnectionFilter> createConnectionFilter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int mtu;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean writePcap;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String ipv4Address;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final boolean includeGateway;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean forceIPv4DefaultRoute;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final boolean forceIPv4ComplexRoute;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final List<String> excludedIPv4Routes;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String ipv6Address;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final boolean ipv6FilteringEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final List<String> excludedIPv6Routes;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final OutboundProxyConfig outboundProxyNativeConfiguration;

    public SupportClasses3(boolean z9, List<NetworkRule> networkRules, ExcludedApps excludedApps, ExcludedApps bypassQuicPackageExclusions, boolean z10, PermissionsChecker permissionsChecker, boolean z11, ConnectionsManager connectionsManager, InterfaceC0107a<ConnectionFilter> createConnectionFilter, int i9, boolean z12, String ipv4Address, boolean z13, boolean z14, boolean z15, List<String> excludedIPv4Routes, String ipv6Address, boolean z16, List<String> excludedIPv6Routes, OutboundProxyConfig outboundProxyConfig) {
        Intrinsics.m19859f(networkRules, "networkRules");
        Intrinsics.m19859f(excludedApps, "excludedApps");
        Intrinsics.m19859f(bypassQuicPackageExclusions, "bypassQuicPackageExclusions");
        Intrinsics.m19859f(permissionsChecker, "permissionsChecker");
        Intrinsics.m19859f(connectionsManager, "connectionsManager");
        Intrinsics.m19859f(createConnectionFilter, "createConnectionFilter");
        Intrinsics.m19859f(ipv4Address, "ipv4Address");
        Intrinsics.m19859f(excludedIPv4Routes, "excludedIPv4Routes");
        Intrinsics.m19859f(ipv6Address, "ipv6Address");
        Intrinsics.m19859f(excludedIPv6Routes, "excludedIPv6Routes");
        this.activeIPv6InterfaceExists = z9;
        this.networkRules = networkRules;
        this.excludedApps = excludedApps;
        this.bypassQuicPackageExclusions = bypassQuicPackageExclusions;
        this.dnsModuleEnabled = z10;
        this.permissionsChecker = permissionsChecker;
        this.blockWebRtc = z11;
        this.connectionsManager = connectionsManager;
        this.createConnectionFilter = createConnectionFilter;
        this.mtu = i9;
        this.writePcap = z12;
        this.ipv4Address = ipv4Address;
        this.includeGateway = z13;
        this.forceIPv4DefaultRoute = z14;
        this.forceIPv4ComplexRoute = z15;
        this.excludedIPv4Routes = excludedIPv4Routes;
        this.ipv6Address = ipv6Address;
        this.ipv6FilteringEnabled = z16;
        this.excludedIPv6Routes = excludedIPv6Routes;
        this.outboundProxyNativeConfiguration = outboundProxyConfig;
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

    /* JADX INFO: renamed from: d */
    public final InterfaceC0107a<ConnectionFilter> m21786d() {
        return this.createConnectionFilter;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDnsModuleEnabled() {
        return this.dnsModuleEnabled;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ExcludedApps getExcludedApps() {
        return this.excludedApps;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m21789g() {
        return this.excludedIPv4Routes;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m21790h() {
        return this.excludedIPv6Routes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getForceIPv4ComplexRoute() {
        return this.forceIPv4ComplexRoute;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getForceIPv4DefaultRoute() {
        return this.forceIPv4DefaultRoute;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIncludeGateway() {
        return this.includeGateway;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getIpv4Address() {
        return this.ipv4Address;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getIpv6Address() {
        return this.ipv6Address;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIpv6FilteringEnabled() {
        return this.ipv6FilteringEnabled;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getMtu() {
        return this.mtu;
    }

    /* JADX INFO: renamed from: p */
    public final List<NetworkRule> m21798p() {
        return this.networkRules;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final OutboundProxyConfig getOutboundProxyNativeConfiguration() {
        return this.outboundProxyNativeConfiguration;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final PermissionsChecker getPermissionsChecker() {
        return this.permissionsChecker;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getWritePcap() {
        return this.writePcap;
    }
}
