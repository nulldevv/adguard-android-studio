package p241Y0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p316e0.ProtectionSettingsImpexParamsApplier;
import p316e0.ProtectionSettingsImpexParamsProvider;
import p517w3.LocalVpnRoutingProvider;
import p546z1.PortRange;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Y0.c, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0013\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001oJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH&¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\fH&¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\fH&¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\fH&¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\fH&¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\fH&¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\fH&¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\fH&¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\fH&¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\fH&¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\fH&¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\fH&¢\u0006\u0004\b\"\u0010\u0013J\u001d\u0010&\u001a\u00020%2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020$0#H&¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020$0#H&¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020$0#H&¢\u0006\u0004\b*\u0010)J\u0019\u0010,\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010+H&¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010+H&¢\u0006\u0004\b.\u0010-R\u0014\u00101\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002050#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:R\u001c\u0010A\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u00103\"\u0004\b?\u0010@R\u001c\u0010D\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u00103\"\u0004\bC\u0010@R\u001c\u0010G\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u00103\"\u0004\bF\u0010@R\u001c\u0010K\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u00100\"\u0004\bI\u0010JR\u001c\u0010N\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u00100\"\u0004\bM\u0010JR\u001c\u0010S\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010V\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u00103\"\u0004\bU\u0010@R\u001c\u0010Y\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u00100\"\u0004\bX\u0010JR\u001c\u0010\\\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u00100\"\u0004\b[\u0010JR\u001c\u0010b\u001a\u00020]8&@&X¦\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001c\u0010e\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bc\u00100\"\u0004\bd\u0010JR\u001c\u0010h\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010P\"\u0004\bg\u0010RR\u001c\u0010k\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u00100\"\u0004\bj\u0010JR\u001c\u0010n\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010P\"\u0004\bm\u0010R¨\u0006p"}, m34209d2 = {"LY0/c;", "Le0/c;", "Le0/b;", "Lw3/b;", "", "value", "", "q7", "(I)Z", "c7", "LY0/b;", "protectionSettingsFromLink", "Le7/E;", "ma", "(LY0/b;)V", "LY0/c$b;", "R2", "()LY0/c$b;", "d4", "()V", "Ra", "w6", "O4", "Ba", "x8", "La", "y5", "Ya", "X8", "i9", "U9", "O7", "F7", "Q9", "S9", "", "", "LY0/a;", "Y8", "(Ljava/util/List;)LY0/a;", "b8", "(Ljava/util/List;)Z", "na", "", "q8", "(Ljava/lang/Long;)Z", "fb", "s0", "()Z", "routingThroughLocalVpn", "f2", "()Ljava/lang/String;", "certificatesCacheDir", "Lz1/o;", "x", "()Ljava/util/List;", "portRanges", "h3", "()J", "vpnRevocationRecoveryDelay", "h1", "vpnRevocationRecoveryRescheduleDelay", "s1", "setExcludedIPv4Routes", "(Ljava/lang/String;)V", "excludedIPv4Routes", "v0", "setExcludedIPv6Routes", "excludedIPv6Routes", "L1", "b2", "excludedPackagesAndUids", "F1", "G9", "(Z)V", "ipv6FilteringEnabled", "d0", "I6", "lastTimeProtectionEnabled", "y0", "()I", "v4", "(I)V", "proxyPort", "X", "w0", "quicBypassPackages", "u0", "ra", "reconfigureAutoProxyOnNetworkChange", "Q1", "m8", "removedHtmlLogEnabled", "Lcom/adguard/android/storage/RoutingMode;", "w3", "()Lcom/adguard/android/storage/RoutingMode;", "b3", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "T1", "N9", "scriptletsDebuggingEnabled", "K0", "setTcpKeepAliveIdleTimeSeconds", "tcpKeepAliveIdleTimeSeconds", "O", "T3", "tcpKeepAliveProbes", "V", "setTcpKeepAliveTimeoutSeconds", "tcpKeepAliveTimeoutSeconds", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ProtectionSettingsManager extends ProtectionSettingsImpexParamsProvider, ProtectionSettingsImpexParamsApplier, LocalVpnRoutingProvider {

    /* JADX INFO: renamed from: Y0.c$a */
    /* JADX INFO: compiled from: ProtectionSettingsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m13732a(ProtectionSettingsManager protectionSettingsManager) {
            return protectionSettingsManager.mo13726w3() == RoutingMode.LocalVpn;
        }
    }

    /* JADX INFO: renamed from: Y0.c$b, reason: from toString */
    /* JADX INFO: compiled from: ProtectionSettingsManager.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u0018\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001b\u0010#R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b$\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b&\u0010\u0014¨\u0006'"}, m34209d2 = {"LY0/c$b;", "", "", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "ipv6FilteringEnabled", "", "", "excludedIPv4Routes", "excludedIPv6Routes", "tcpKeepAliveProbes", "tcpKeepAliveIdleTimeSeconds", "tcpKeepAliveTimeoutSeconds", "<init>", "(ILcom/adguard/android/storage/RoutingMode;ZLjava/util/List;Ljava/util/List;ZII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Lcom/adguard/android/storage/RoutingMode;", "e", "()Lcom/adguard/android/storage/RoutingMode;", "c", "Z", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "f", "g", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public ParamsForProtection(int i10, RoutingMode routingMode, boolean z9, List<String> excludedIPv4Routes, List<String> excludedIPv6Routes, boolean z10, int i11, int i12) {
            Intrinsics3.m34267g(routingMode, "routingMode");
            Intrinsics3.m34267g(excludedIPv4Routes, "excludedIPv4Routes");
            Intrinsics3.m34267g(excludedIPv6Routes, "excludedIPv6Routes");
            this.proxyPort = i10;
            this.routingMode = routingMode;
            this.ipv6FilteringEnabled = z9;
            this.excludedIPv4Routes = excludedIPv4Routes;
            this.excludedIPv6Routes = excludedIPv6Routes;
            this.tcpKeepAliveProbes = z10;
            this.tcpKeepAliveIdleTimeSeconds = i11;
            this.tcpKeepAliveTimeoutSeconds = i12;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m13733a() {
            return this.excludedIPv4Routes;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m13734b() {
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
            return this.proxyPort == paramsForProtection.proxyPort && this.routingMode == paramsForProtection.routingMode && this.ipv6FilteringEnabled == paramsForProtection.ipv6FilteringEnabled && Intrinsics3.m34262b(this.excludedIPv4Routes, paramsForProtection.excludedIPv4Routes) && Intrinsics3.m34262b(this.excludedIPv6Routes, paramsForProtection.excludedIPv6Routes) && this.tcpKeepAliveProbes == paramsForProtection.tcpKeepAliveProbes && this.tcpKeepAliveIdleTimeSeconds == paramsForProtection.tcpKeepAliveIdleTimeSeconds && this.tcpKeepAliveTimeoutSeconds == paramsForProtection.tcpKeepAliveTimeoutSeconds;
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

    /* JADX INFO: renamed from: Ba */
    void mo13678Ba();

    /* JADX INFO: renamed from: F1 */
    boolean mo13679F1();

    /* JADX INFO: renamed from: F7 */
    void mo13680F7();

    /* JADX INFO: renamed from: G9 */
    void mo13681G9(boolean z9);

    /* JADX INFO: renamed from: I6 */
    void mo13682I6(boolean z9);

    /* JADX INFO: renamed from: K0 */
    int mo13683K0();

    /* JADX INFO: renamed from: L1 */
    String mo13684L1();

    /* JADX INFO: renamed from: La */
    void mo13685La();

    /* JADX INFO: renamed from: N9 */
    void mo13686N9(boolean z9);

    /* JADX INFO: renamed from: O */
    boolean mo13687O();

    /* JADX INFO: renamed from: O4 */
    void mo13688O4();

    /* JADX INFO: renamed from: O7 */
    void mo13689O7();

    /* JADX INFO: renamed from: Q1 */
    boolean mo13690Q1();

    /* JADX INFO: renamed from: Q9 */
    void mo13691Q9();

    /* JADX INFO: renamed from: R2 */
    ParamsForProtection mo13692R2();

    /* JADX INFO: renamed from: Ra */
    void mo13693Ra();

    /* JADX INFO: renamed from: S9 */
    void mo13694S9();

    /* JADX INFO: renamed from: T1 */
    boolean mo13695T1();

    /* JADX INFO: renamed from: T3 */
    void mo13696T3(boolean z9);

    /* JADX INFO: renamed from: U9 */
    void mo13697U9();

    /* JADX INFO: renamed from: V */
    int mo13698V();

    /* JADX INFO: renamed from: X */
    String mo13699X();

    /* JADX INFO: renamed from: X8 */
    void mo13700X8();

    /* JADX INFO: renamed from: Y8 */
    PortRangesWriteResult mo13701Y8(List<String> value);

    /* JADX INFO: renamed from: Ya */
    void mo13702Ya();

    /* JADX INFO: renamed from: b2 */
    void mo13703b2(String str);

    /* JADX INFO: renamed from: b3 */
    void mo13704b3(RoutingMode routingMode);

    /* JADX INFO: renamed from: b8 */
    boolean mo13705b8(List<String> value);

    /* JADX INFO: renamed from: c7 */
    boolean mo13706c7(int value);

    /* JADX INFO: renamed from: d0 */
    boolean mo13707d0();

    /* JADX INFO: renamed from: d4 */
    void mo13708d4();

    /* JADX INFO: renamed from: f2 */
    String mo13709f2();

    /* JADX INFO: renamed from: fb */
    boolean mo13710fb(Long value);

    /* JADX INFO: renamed from: h1 */
    long mo13711h1();

    /* JADX INFO: renamed from: h3 */
    long mo13712h3();

    /* JADX INFO: renamed from: i9 */
    void mo13713i9();

    /* JADX INFO: renamed from: m8 */
    void mo13714m8(boolean z9);

    /* JADX INFO: renamed from: ma */
    void mo13715ma(ProtectionSettingsFromLink protectionSettingsFromLink);

    /* JADX INFO: renamed from: na */
    boolean mo13716na(List<String> value);

    /* JADX INFO: renamed from: q7 */
    boolean mo13717q7(int value);

    /* JADX INFO: renamed from: q8 */
    boolean mo13718q8(Long value);

    /* JADX INFO: renamed from: ra */
    void mo13719ra(boolean z9);

    @Override // p517w3.LocalVpnRoutingProvider
    /* JADX INFO: renamed from: s0 */
    boolean mo13720s0();

    /* JADX INFO: renamed from: s1 */
    String mo13721s1();

    /* JADX INFO: renamed from: u0 */
    boolean mo13722u0();

    /* JADX INFO: renamed from: v0 */
    String mo13723v0();

    /* JADX INFO: renamed from: v4 */
    void mo13724v4(int i10);

    /* JADX INFO: renamed from: w0 */
    void mo13725w0(String str);

    /* JADX INFO: renamed from: w3 */
    RoutingMode mo13726w3();

    /* JADX INFO: renamed from: w6 */
    void mo13727w6();

    /* JADX INFO: renamed from: x */
    List<PortRange> mo13728x();

    /* JADX INFO: renamed from: x8 */
    void mo13729x8();

    /* JADX INFO: renamed from: y0 */
    int mo13730y0();

    /* JADX INFO: renamed from: y5 */
    void mo13731y5();
}
