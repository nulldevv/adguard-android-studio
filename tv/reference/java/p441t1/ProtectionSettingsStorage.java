package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p391o1.PortRange;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.P, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u001b\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u001e\u0010\"\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010(\u001a\u0004\u0018\u00010#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010+\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010\rR\u001e\u0010.\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010\rR\u001e\u00104\u001a\u0004\u0018\u00010/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00107\u001a\u0004\u0018\u00010/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u001e\u0010:\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010\u0016R\u001e\u0010=\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010\u000b\"\u0004\b<\u0010\rR\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0014\"\u0004\b?\u0010\u0016R\u001e\u0010C\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u000b\"\u0004\bB\u0010\rR\u001e\u0010F\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001e\u0010I\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010!¨\u0006J"}, m19802d2 = {"Lt1/P;", "", "", "Lo1/o;", "j", "()Ljava/util/List;", "setPortRanges", "(Ljava/util/List;)V", "portRanges", "", "h", "()Ljava/lang/Boolean;", "setRemovedHtmlLogEnabled", "(Ljava/lang/Boolean;)V", "removedHtmlLogEnabled", IntegerTokenConverter.CONVERTER_KEY, "setScriptletsDebuggingEnabled", "scriptletsDebuggingEnabled", "", "K", "()Ljava/lang/String;", "setExcludedPackagesAndUids", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "p", "setQuicBypassPackages", "quicBypassPackages", "S", "certificatesCacheDir", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "setProxyPort", "(Ljava/lang/Integer;)V", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "q0", "()Lcom/adguard/android/storage/RoutingMode;", "setRoutingMode", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "v", "setReconfigureAutoProxyOnNetworkChange", "reconfigureAutoProxyOnNetworkChange", "r", "k", "lastTimeProtectionEnabled", "", "k0", "()Ljava/lang/Long;", "setVpnRevocationRecoveryDelay", "(Ljava/lang/Long;)V", "vpnRevocationRecoveryDelay", "C", "setVpnRevocationRecoveryRescheduleDelay", "vpnRevocationRecoveryRescheduleDelay", "f", "setExcludedIPv4Routes", "excludedIPv4Routes", "g", "setIpv6FilteringEnabled", "ipv6FilteringEnabled", "c", "setExcludedIPv6Routes", "excludedIPv6Routes", "a", "setTcpKeepAliveProbes", "tcpKeepAliveProbes", "e", "setTcpKeepAliveIdleTimeSeconds", "tcpKeepAliveIdleTimeSeconds", "b", "setTcpKeepAliveTimeoutSeconds", "tcpKeepAliveTimeoutSeconds", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ProtectionSettingsStorage {
    /* JADX INFO: renamed from: C */
    Long mo24378C();

    /* JADX INFO: renamed from: K */
    String mo24379K();

    /* JADX INFO: renamed from: S */
    String mo24380S();

    /* JADX INFO: renamed from: a */
    Boolean mo24381a();

    /* JADX INFO: renamed from: b */
    Integer mo24382b();

    /* JADX INFO: renamed from: c */
    String mo24383c();

    /* JADX INFO: renamed from: d */
    Integer mo24384d();

    /* JADX INFO: renamed from: e */
    Integer mo24385e();

    /* JADX INFO: renamed from: f */
    String mo24386f();

    /* JADX INFO: renamed from: g */
    Boolean mo24387g();

    /* JADX INFO: renamed from: h */
    Boolean mo24388h();

    /* JADX INFO: renamed from: i */
    Boolean mo24389i();

    /* JADX INFO: renamed from: j */
    List<PortRange> mo24390j();

    /* JADX INFO: renamed from: k */
    void mo24391k(Boolean bool);

    /* JADX INFO: renamed from: k0 */
    Long mo24392k0();

    /* JADX INFO: renamed from: p */
    String mo24393p();

    /* JADX INFO: renamed from: q0 */
    RoutingMode mo24394q0();

    /* JADX INFO: renamed from: r */
    Boolean mo24395r();

    /* JADX INFO: renamed from: v */
    Boolean mo24396v();
}
