package p441t1;

import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.List;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.l, reason: use source file name */
/* JADX INFO: compiled from: DnsSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010&\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0004\"\u0004\b%\u0010\u0006R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0006R\u001e\u0010/\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u001e\u00108\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010;\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010C\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\u001e\u0010F\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\u001e\u0010I\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\u0004\"\u0004\bH\u0010\u0006R\u001e\u0010L\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0004\"\u0004\bK\u0010\u0006R\u001e\u0010O\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010\u0004\"\u0004\bN\u0010\u0006R\u001e\u0010R\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010\u0004\"\u0004\bQ\u0010\u0006R\u001e\u0010U\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010\u0004\"\u0004\bT\u0010\u0006R$\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010\u0014\"\u0004\bW\u0010\u0016R\u001e\u0010[\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u0010\u0004\"\u0004\bZ\u0010\u0006R\u001e\u0010a\u001a\u0004\u0018\u00010\\8&@&X¦\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001e\u0010d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u0010\u0004\"\u0004\bc\u0010\u0006¨\u0006e"}, m19802d2 = {"Lt1/l;", "", "", "R", "()Ljava/lang/Boolean;", "B0", "(Ljava/lang/Boolean;)V", "dnsModuleEnabled", "l0", "setDnsFilteringEnabled", "dnsFilteringEnabled", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "D0", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "setFallbackUpstreamsType", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "", "", "w0", "()Ljava/util/List;", "setFallbackUpstreams", "(Ljava/util/List;)V", "fallbackUpstreams", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "v0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "setBootstrapUpstreamsType", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "p0", "setBootstrapUpstreams", "bootstrapUpstreams", "q0", "setFallbackDomains", "fallbackDomains", "F0", "setDetectSearchDomains", "detectSearchDomains", "r0", "setUseSystemDnsResolverForAutomaticDns", "useSystemDnsResolverForAutomaticDns", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "A0", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "setAdBlockRulesBlockingMode", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "I0", "setHostsRulesBlockingMode", "hostsRulesBlockingMode", "", "m0", "()Ljava/lang/Long;", "setRequestTimeout", "(Ljava/lang/Long;)V", "requestTimeout", "x0", "setBlockedResponseTtlSecs", "blockedResponseTtlSecs", "t0", "()Ljava/lang/String;", "setCustomBlockingIpv4", "(Ljava/lang/String;)V", "customBlockingIpv4", "n0", "setCustomBlockingIpv6", "customBlockingIpv6", "C0", "setDnsCacheSize", "dnsCacheSize", "s0", "setTryHttp3ForDoH", "tryHttp3ForDoH", "o0", "setEnableFallbackForNonFallbackDomains", "enableFallbackForNonFallbackDomains", "y0", "setEnableServfailOnUpstreamsFailure", "enableServfailOnUpstreamsFailure", "H0", "setEnableUpstreamsValidation", "enableUpstreamsValidation", "u0", "setBlockEch", "blockEch", "E0", "setOutboundProxyUpstreams", "outboundProxyUpstreams", "G0", "setFilterSecureDnsEnabled", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "z0", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "setFilterSecureDnsType", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "J0", "setPostQuantumCryptographyEnabled", "postQuantumCryptographyEnabled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DnsSettingsStorage {
    /* JADX INFO: renamed from: A0 */
    DnsProxySettings.BlockingMode mo24503A0();

    /* JADX INFO: renamed from: B0 */
    void mo24504B0(Boolean bool);

    /* JADX INFO: renamed from: C0 */
    Long mo24505C0();

    /* JADX INFO: renamed from: D0 */
    DnsFallbackUpstreamsType mo24506D0();

    /* JADX INFO: renamed from: E0 */
    List<String> mo24507E0();

    /* JADX INFO: renamed from: F0 */
    Boolean mo24508F0();

    /* JADX INFO: renamed from: G0 */
    Boolean mo24509G0();

    /* JADX INFO: renamed from: H0 */
    Boolean mo24510H0();

    /* JADX INFO: renamed from: I0 */
    DnsProxySettings.BlockingMode mo24511I0();

    /* JADX INFO: renamed from: J0 */
    Boolean mo24512J0();

    /* JADX INFO: renamed from: R */
    Boolean mo24513R();

    /* JADX INFO: renamed from: l0 */
    Boolean mo24514l0();

    /* JADX INFO: renamed from: m0 */
    Long mo24515m0();

    /* JADX INFO: renamed from: n0 */
    String mo24516n0();

    /* JADX INFO: renamed from: o0 */
    Boolean mo24517o0();

    /* JADX INFO: renamed from: p0 */
    List<String> mo24518p0();

    /* JADX INFO: renamed from: q0 */
    List<String> mo24519q0();

    /* JADX INFO: renamed from: r0 */
    Boolean mo24520r0();

    /* JADX INFO: renamed from: s0 */
    Boolean mo24521s0();

    /* JADX INFO: renamed from: t0 */
    String mo24522t0();

    /* JADX INFO: renamed from: u0 */
    Boolean mo24523u0();

    /* JADX INFO: renamed from: v0 */
    DnsBootstrapUpstreamsType mo24524v0();

    /* JADX INFO: renamed from: w0 */
    List<String> mo24525w0();

    /* JADX INFO: renamed from: x0 */
    Long mo24526x0();

    /* JADX INFO: renamed from: y0 */
    Boolean mo24527y0();

    /* JADX INFO: renamed from: z0 */
    FilterSecureDnsType mo24528z0();
}
