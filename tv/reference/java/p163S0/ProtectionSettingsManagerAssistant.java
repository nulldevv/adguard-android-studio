package p163S0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p391o1.PortRange;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: S0.b, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManagerAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010 \u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010\"\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0014\u0010$\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m19802d2 = {"LS0/b;", "", "", "Lo1/o;", "c", "()Ljava/util/List;", "LS0/d$c;", "k", "()LS0/d$c;", "", "g", "()I", "defaultProxyPort", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "defaultRemovedHtmlLogEnabled", "h", "defaultScriptletsDebuggingEnabled", "", "a", "()J", "defaultVpnRevocationRecoveryRescheduleDelay", "j", "defaultVpnRevocationRecoveryDelay", "l", "defaultIPv6FilteringEnabled", "f", "defaultTcpKeepAliveProbes", "b", "defaultTcpKeepAliveIdleTimeSeconds", "m", "defaultTcpKeepAliveTimeoutSeconds", "e", "defaultReconfigureAutoProxyOnNetworkChange", "n", "defaultLastTimeProtectionEnabled", "Lcom/adguard/android/storage/RoutingMode;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/RoutingMode;", "defaultRoutingMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ProtectionSettingsManagerAssistant {
    /* JADX INFO: renamed from: a */
    long mo5926a();

    /* JADX INFO: renamed from: b */
    int mo5927b();

    /* JADX INFO: renamed from: c */
    List<PortRange> mo5928c();

    /* JADX INFO: renamed from: d */
    RoutingMode mo5929d();

    /* JADX INFO: renamed from: e */
    boolean mo5930e();

    /* JADX INFO: renamed from: f */
    boolean mo5931f();

    /* JADX INFO: renamed from: g */
    int mo5932g();

    /* JADX INFO: renamed from: h */
    boolean mo5933h();

    /* JADX INFO: renamed from: i */
    boolean mo5934i();

    /* JADX INFO: renamed from: j */
    long mo5935j();

    /* JADX INFO: renamed from: k */
    ProtectionSettingsManagerImpl.c mo5936k();

    /* JADX INFO: renamed from: l */
    boolean mo5937l();

    /* JADX INFO: renamed from: m */
    int mo5938m();

    /* JADX INFO: renamed from: n */
    boolean mo5939n();
}
