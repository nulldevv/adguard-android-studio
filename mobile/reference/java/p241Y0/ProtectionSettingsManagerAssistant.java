package p241Y0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p546z1.PortRange;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y0.d, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManagerAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010 \u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010\"\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0014\u0010$\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m34209d2 = {"LY0/d;", "", "", "Lz1/o;", "c", "()Ljava/util/List;", "LY0/f$c;", "k", "()LY0/f$c;", "", "g", "()I", "defaultProxyPort", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "defaultRemovedHtmlLogEnabled", "h", "defaultScriptletsDebuggingEnabled", "", "a", "()J", "defaultVpnRevocationRecoveryRescheduleDelay", "j", "defaultVpnRevocationRecoveryDelay", "l", "defaultIPv6FilteringEnabled", "f", "defaultTcpKeepAliveProbes", "b", "defaultTcpKeepAliveIdleTimeSeconds", "m", "defaultTcpKeepAliveTimeoutSeconds", "e", "defaultReconfigureAutoProxyOnNetworkChange", "n", "defaultLastTimeProtectionEnabled", "Lcom/adguard/android/storage/RoutingMode;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/RoutingMode;", "defaultRoutingMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ProtectionSettingsManagerAssistant {
    /* JADX INFO: renamed from: a */
    long mo13741a();

    /* JADX INFO: renamed from: b */
    int mo13742b();

    /* JADX INFO: renamed from: c */
    List<PortRange> mo13743c();

    /* JADX INFO: renamed from: d */
    RoutingMode mo13744d();

    /* JADX INFO: renamed from: e */
    boolean mo13745e();

    /* JADX INFO: renamed from: f */
    boolean mo13746f();

    /* JADX INFO: renamed from: g */
    int mo13747g();

    /* JADX INFO: renamed from: h */
    boolean mo13748h();

    /* JADX INFO: renamed from: i */
    boolean mo13749i();

    /* JADX INFO: renamed from: j */
    long mo13750j();

    /* JADX INFO: renamed from: k */
    ProtectionSettingsManagerImpl.c mo13751k();

    /* JADX INFO: renamed from: l */
    boolean mo13752l();

    /* JADX INFO: renamed from: m */
    int mo13753m();

    /* JADX INFO: renamed from: n */
    boolean mo13754n();
}
