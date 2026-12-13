package p163S0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p235a0.ProtectionSettingsImpexParamsProvider;
import p391o1.PortRange;
import p502z2.LocalVpnRoutingProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S0.a, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001,J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u0018R\u001c\u0010%\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001c\u0010+\u001a\u00020&8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, m19802d2 = {"LS0/a;", "La0/b;", "", "Lz2/b;", "LS0/a$b;", "e0", "()LS0/a$b;", "", "S", "()Ljava/lang/String;", "certificatesCacheDir", "", "Lo1/o;", "j", "()Ljava/util/List;", "portRanges", "", "k0", "()J", "vpnRevocationRecoveryDelay", "C", "vpnRevocationRecoveryRescheduleDelay", "K", "setExcludedPackagesAndUids", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "", "r", "()Z", "V0", "(Z)V", "lastTimeProtectionEnabled", "p", "setQuicBypassPackages", "quicBypassPackages", "v", "setReconfigureAutoProxyOnNetworkChange", "reconfigureAutoProxyOnNetworkChange", "Lcom/adguard/android/storage/RoutingMode;", "q0", "()Lcom/adguard/android/storage/RoutingMode;", "setRoutingMode", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ProtectionSettingsManager extends ProtectionSettingsImpexParamsProvider, LocalVpnRoutingProvider {

    /* JADX INFO: renamed from: S0.a$a */
    /* JADX INFO: compiled from: ProtectionSettingsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m5917a(ProtectionSettingsManager protectionSettingsManager) {
            return protectionSettingsManager.mo5914q0() == RoutingMode.LocalVpn;
        }
    }

    /* JADX INFO: renamed from: S0.a$b, reason: from toString */
    /* JADX INFO: compiled from: ProtectionSettingsManager.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u0018\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001b\u0010#R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b$\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b&\u0010\u0014¨\u0006'"}, m19802d2 = {"LS0/a$b;", "", "", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "ipv6FilteringEnabled", "", "", "excludedIPv4Routes", "excludedIPv6Routes", "tcpKeepAliveProbes", "tcpKeepAliveIdleTimeSeconds", "tcpKeepAliveTimeoutSeconds", "<init>", "(ILcom/adguard/android/storage/RoutingMode;ZLjava/util/List;Ljava/util/List;ZII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Lcom/adguard/android/storage/RoutingMode;", "e", "()Lcom/adguard/android/storage/RoutingMode;", "c", "Z", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "f", "g", "h", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int proxyPort;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final RoutingMode routingMode;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean ipv6FilteringEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> excludedIPv4Routes;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<String> excludedIPv6Routes;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean tcpKeepAliveProbes;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final int tcpKeepAliveIdleTimeSeconds;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final int tcpKeepAliveTimeoutSeconds;

        public ParamsForProtection(int i9, RoutingMode routingMode, boolean z9, List<String> excludedIPv4Routes, List<String> excludedIPv6Routes, boolean z10, int i10, int i11) {
            Intrinsics.m19859f(routingMode, "routingMode");
            Intrinsics.m19859f(excludedIPv4Routes, "excludedIPv4Routes");
            Intrinsics.m19859f(excludedIPv6Routes, "excludedIPv6Routes");
            this.proxyPort = i9;
            this.routingMode = routingMode;
            this.ipv6FilteringEnabled = z9;
            this.excludedIPv4Routes = excludedIPv4Routes;
            this.excludedIPv6Routes = excludedIPv6Routes;
            this.tcpKeepAliveProbes = z10;
            this.tcpKeepAliveIdleTimeSeconds = i10;
            this.tcpKeepAliveTimeoutSeconds = i11;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m5918a() {
            return this.excludedIPv4Routes;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m5919b() {
            return this.excludedIPv6Routes;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIpv6FilteringEnabled() {
            return this.ipv6FilteringEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getProxyPort() {
            return this.proxyPort;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final RoutingMode getRoutingMode() {
            return this.routingMode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.proxyPort == paramsForProtection.proxyPort && this.routingMode == paramsForProtection.routingMode && this.ipv6FilteringEnabled == paramsForProtection.ipv6FilteringEnabled && Intrinsics.m19854a(this.excludedIPv4Routes, paramsForProtection.excludedIPv4Routes) && Intrinsics.m19854a(this.excludedIPv6Routes, paramsForProtection.excludedIPv6Routes) && this.tcpKeepAliveProbes == paramsForProtection.tcpKeepAliveProbes && this.tcpKeepAliveIdleTimeSeconds == paramsForProtection.tcpKeepAliveIdleTimeSeconds && this.tcpKeepAliveTimeoutSeconds == paramsForProtection.tcpKeepAliveTimeoutSeconds;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getTcpKeepAliveIdleTimeSeconds() {
            return this.tcpKeepAliveIdleTimeSeconds;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getTcpKeepAliveProbes() {
            return this.tcpKeepAliveProbes;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getTcpKeepAliveTimeoutSeconds() {
            return this.tcpKeepAliveTimeoutSeconds;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.proxyPort) * 31) + this.routingMode.hashCode()) * 31) + Boolean.hashCode(this.ipv6FilteringEnabled)) * 31) + this.excludedIPv4Routes.hashCode()) * 31) + this.excludedIPv6Routes.hashCode()) * 31) + Boolean.hashCode(this.tcpKeepAliveProbes)) * 31) + Integer.hashCode(this.tcpKeepAliveIdleTimeSeconds)) * 31) + Integer.hashCode(this.tcpKeepAliveTimeoutSeconds);
        }

        public String toString() {
            return "ParamsForProtection(proxyPort=" + this.proxyPort + ", routingMode=" + this.routingMode + ", ipv6FilteringEnabled=" + this.ipv6FilteringEnabled + ", excludedIPv4Routes=" + this.excludedIPv4Routes + ", excludedIPv6Routes=" + this.excludedIPv6Routes + ", tcpKeepAliveProbes=" + this.tcpKeepAliveProbes + ", tcpKeepAliveIdleTimeSeconds=" + this.tcpKeepAliveIdleTimeSeconds + ", tcpKeepAliveTimeoutSeconds=" + this.tcpKeepAliveTimeoutSeconds + ")";
        }
    }

    /* JADX INFO: renamed from: C */
    long mo5906C();

    /* JADX INFO: renamed from: K */
    String mo5907K();

    /* JADX INFO: renamed from: S */
    String mo5908S();

    /* JADX INFO: renamed from: V0 */
    void mo5909V0(boolean z9);

    /* JADX INFO: renamed from: e0 */
    ParamsForProtection mo5910e0();

    /* JADX INFO: renamed from: j */
    List<PortRange> mo5911j();

    /* JADX INFO: renamed from: k0 */
    long mo5912k0();

    /* JADX INFO: renamed from: p */
    String mo5913p();

    /* JADX INFO: renamed from: q0 */
    RoutingMode mo5914q0();

    /* JADX INFO: renamed from: r */
    boolean mo5915r();

    /* JADX INFO: renamed from: v */
    boolean mo5916v();
}
