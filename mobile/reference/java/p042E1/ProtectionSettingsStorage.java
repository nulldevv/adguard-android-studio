package p042E1;

import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p546z1.PortRange;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.P, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u001b\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u001e\u0010\"\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010(\u001a\u0004\u0018\u00010#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010+\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010\rR\u001e\u0010.\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010\rR\u001e\u00104\u001a\u0004\u0018\u00010/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00107\u001a\u0004\u0018\u00010/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u001e\u0010:\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010\u0016R\u001e\u0010=\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010\u000b\"\u0004\b<\u0010\rR\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0014\"\u0004\b?\u0010\u0016R\u001e\u0010C\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u000b\"\u0004\bB\u0010\rR\u001e\u0010F\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001e\u0010I\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010!¨\u0006J"}, m34209d2 = {"LE1/P;", "", "", "Lz1/o;", "x", "()Ljava/util/List;", "J3", "(Ljava/util/List;)V", "portRanges", "", "Q1", "()Ljava/lang/Boolean;", "E3", "(Ljava/lang/Boolean;)V", "removedHtmlLogEnabled", "T1", "A3", "scriptletsDebuggingEnabled", "", "L1", "()Ljava/lang/String;", "b2", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "X", "w0", "quicBypassPackages", "f2", "certificatesCacheDir", "", "y0", "()Ljava/lang/Integer;", "K3", "(Ljava/lang/Integer;)V", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "w3", "()Lcom/adguard/android/storage/RoutingMode;", "b3", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "u0", "x3", "reconfigureAutoProxyOnNetworkChange", "d0", "H3", "lastTimeProtectionEnabled", "", "h3", "()Ljava/lang/Long;", "B3", "(Ljava/lang/Long;)V", "vpnRevocationRecoveryDelay", "h1", "C3", "vpnRevocationRecoveryRescheduleDelay", "s1", "G3", "excludedIPv4Routes", "F1", "z3", "ipv6FilteringEnabled", "v0", "F3", "excludedIPv6Routes", "O", "I3", "tcpKeepAliveProbes", "K0", "D3", "tcpKeepAliveIdleTimeSeconds", "V", "y3", "tcpKeepAliveTimeoutSeconds", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ProtectionSettingsStorage {
    /* JADX INFO: renamed from: A3 */
    void mo2360A3(Boolean bool);

    /* JADX INFO: renamed from: B3 */
    void mo2361B3(Long l10);

    /* JADX INFO: renamed from: C3 */
    void mo2362C3(Long l10);

    /* JADX INFO: renamed from: D3 */
    void mo2363D3(Integer num);

    /* JADX INFO: renamed from: E3 */
    void mo2364E3(Boolean bool);

    /* JADX INFO: renamed from: F1 */
    Boolean mo2365F1();

    /* JADX INFO: renamed from: F3 */
    void mo2366F3(String str);

    /* JADX INFO: renamed from: G3 */
    void mo2367G3(String str);

    /* JADX INFO: renamed from: H3 */
    void mo2368H3(Boolean bool);

    /* JADX INFO: renamed from: I3 */
    void mo2369I3(Boolean bool);

    /* JADX INFO: renamed from: J3 */
    void mo2370J3(List<PortRange> list);

    /* JADX INFO: renamed from: K0 */
    Integer mo2371K0();

    /* JADX INFO: renamed from: K3 */
    void mo2372K3(Integer num);

    /* JADX INFO: renamed from: L1 */
    String mo2373L1();

    /* JADX INFO: renamed from: O */
    Boolean mo2374O();

    /* JADX INFO: renamed from: Q1 */
    Boolean mo2375Q1();

    /* JADX INFO: renamed from: T1 */
    Boolean mo2376T1();

    /* JADX INFO: renamed from: V */
    Integer mo2377V();

    /* JADX INFO: renamed from: X */
    String mo2378X();

    /* JADX INFO: renamed from: b2 */
    void mo2379b2(String str);

    /* JADX INFO: renamed from: b3 */
    void mo2380b3(RoutingMode routingMode);

    /* JADX INFO: renamed from: d0 */
    Boolean mo2381d0();

    /* JADX INFO: renamed from: f2 */
    String mo2382f2();

    /* JADX INFO: renamed from: h1 */
    Long mo2383h1();

    /* JADX INFO: renamed from: h3 */
    Long mo2384h3();

    /* JADX INFO: renamed from: s1 */
    String mo2385s1();

    /* JADX INFO: renamed from: u0 */
    Boolean mo2386u0();

    /* JADX INFO: renamed from: v0 */
    String mo2387v0();

    /* JADX INFO: renamed from: w0 */
    void mo2388w0(String str);

    /* JADX INFO: renamed from: w3 */
    RoutingMode mo2389w3();

    /* JADX INFO: renamed from: x */
    List<PortRange> mo2390x();

    /* JADX INFO: renamed from: x3 */
    void mo2391x3(Boolean bool);

    /* JADX INFO: renamed from: y0 */
    Integer mo2392y0();

    /* JADX INFO: renamed from: y3 */
    void mo2393y3(Integer num);

    /* JADX INFO: renamed from: z3 */
    void mo2394z3(Boolean bool);
}
