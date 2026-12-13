package p042E1;

import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.l, reason: use source file name */
/* JADX INFO: compiled from: DnsSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010&\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0004\"\u0004\b%\u0010\u0006R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0006R\u001e\u0010/\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u001e\u00108\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010;\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010C\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\u001e\u0010F\u001a\u0004\u0018\u0001038&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\u001e\u0010I\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\u0004\"\u0004\bH\u0010\u0006R\u001e\u0010L\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0004\"\u0004\bK\u0010\u0006R\u001e\u0010O\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010\u0004\"\u0004\bN\u0010\u0006R\u001e\u0010R\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010\u0004\"\u0004\bQ\u0010\u0006R\u001e\u0010U\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010\u0004\"\u0004\bT\u0010\u0006R$\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010\u0014\"\u0004\bW\u0010\u0016R\u001e\u0010[\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u0010\u0004\"\u0004\bZ\u0010\u0006R\u001e\u0010a\u001a\u0004\u0018\u00010\\8&@&X¦\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001e\u0010d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u0010\u0004\"\u0004\bc\u0010\u0006¨\u0006e"}, m34209d2 = {"LE1/l;", "", "", "d2", "()Ljava/lang/Boolean;", "T3", "(Ljava/lang/Boolean;)V", "dnsModuleEnabled", "i3", "J3", "dnsFilteringEnabled", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "X1", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "F3", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "", "", "J0", "()Ljava/util/List;", "W3", "(Ljava/util/List;)V", "fallbackUpstreams", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "A0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "i1", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "L", "N3", "bootstrapUpstreams", "P", "W0", "fallbackDomains", "x2", "M3", "detectSearchDomains", "R", "L3", "useSystemDnsResolverForAutomaticDns", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "J1", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "e1", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "m3", "n0", "hostsRulesBlockingMode", "", "t", "()Ljava/lang/Long;", "Q3", "(Ljava/lang/Long;)V", "requestTimeout", "f1", "S3", "blockedResponseTtlSecs", "W", "()Ljava/lang/String;", "H3", "(Ljava/lang/String;)V", "customBlockingIpv4", "B", "X3", "customBlockingIpv6", "W1", "I3", "dnsCacheSize", "U", "R3", "tryHttp3ForDoH", "G", "K3", "enableFallbackForNonFallbackDomains", "r1", "U3", "enableServfailOnUpstreamsFailure", "M2", "G3", "enableUpstreamsValidation", "r0", "V3", "blockEch", "i2", "U2", "outboundProxyUpstreams", "L2", "O3", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "B1", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "v", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "E3", "P3", "postQuantumCryptographyEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DnsSettingsStorage {
    /* JADX INFO: renamed from: A0 */
    DnsBootstrapUpstreamsType mo2584A0();

    /* JADX INFO: renamed from: B */
    String mo2585B();

    /* JADX INFO: renamed from: B1 */
    FilterSecureDnsType mo2586B1();

    /* JADX INFO: renamed from: E3 */
    Boolean mo2587E3();

    /* JADX INFO: renamed from: F3 */
    void mo2588F3(DnsFallbackUpstreamsType dnsFallbackUpstreamsType);

    /* JADX INFO: renamed from: G */
    Boolean mo2589G();

    /* JADX INFO: renamed from: G3 */
    void mo2590G3(Boolean bool);

    /* JADX INFO: renamed from: H3 */
    void mo2591H3(String str);

    /* JADX INFO: renamed from: I3 */
    void mo2592I3(Long l10);

    /* JADX INFO: renamed from: J0 */
    List<String> mo2593J0();

    /* JADX INFO: renamed from: J1 */
    DnsProxySettings.BlockingMode mo2594J1();

    /* JADX INFO: renamed from: J3 */
    void mo2595J3(Boolean bool);

    /* JADX INFO: renamed from: K3 */
    void mo2596K3(Boolean bool);

    /* JADX INFO: renamed from: L */
    List<String> mo2597L();

    /* JADX INFO: renamed from: L2 */
    Boolean mo2598L2();

    /* JADX INFO: renamed from: L3 */
    void mo2599L3(Boolean bool);

    /* JADX INFO: renamed from: M2 */
    Boolean mo2600M2();

    /* JADX INFO: renamed from: M3 */
    void mo2601M3(Boolean bool);

    /* JADX INFO: renamed from: N3 */
    void mo2602N3(List<String> list);

    /* JADX INFO: renamed from: O3 */
    void mo2603O3(Boolean bool);

    /* JADX INFO: renamed from: P */
    List<String> mo2604P();

    /* JADX INFO: renamed from: P3 */
    void mo2605P3(Boolean bool);

    /* JADX INFO: renamed from: Q3 */
    void mo2606Q3(Long l10);

    /* JADX INFO: renamed from: R */
    Boolean mo2607R();

    /* JADX INFO: renamed from: R3 */
    void mo2608R3(Boolean bool);

    /* JADX INFO: renamed from: S3 */
    void mo2609S3(Long l10);

    /* JADX INFO: renamed from: T3 */
    void mo2610T3(Boolean bool);

    /* JADX INFO: renamed from: U */
    Boolean mo2611U();

    /* JADX INFO: renamed from: U2 */
    void mo2612U2(List<String> list);

    /* JADX INFO: renamed from: U3 */
    void mo2613U3(Boolean bool);

    /* JADX INFO: renamed from: V3 */
    void mo2614V3(Boolean bool);

    /* JADX INFO: renamed from: W */
    String mo2615W();

    /* JADX INFO: renamed from: W0 */
    void mo2616W0(List<String> list);

    /* JADX INFO: renamed from: W1 */
    Long mo2617W1();

    /* JADX INFO: renamed from: W3 */
    void mo2618W3(List<String> list);

    /* JADX INFO: renamed from: X1 */
    DnsFallbackUpstreamsType mo2619X1();

    /* JADX INFO: renamed from: X3 */
    void mo2620X3(String str);

    /* JADX INFO: renamed from: d2 */
    Boolean mo2621d2();

    /* JADX INFO: renamed from: e1 */
    void mo2622e1(DnsProxySettings.BlockingMode blockingMode);

    /* JADX INFO: renamed from: f1 */
    Long mo2623f1();

    /* JADX INFO: renamed from: i1 */
    void mo2624i1(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType);

    /* JADX INFO: renamed from: i2 */
    List<String> mo2625i2();

    /* JADX INFO: renamed from: i3 */
    Boolean mo2626i3();

    /* JADX INFO: renamed from: m3 */
    DnsProxySettings.BlockingMode mo2627m3();

    /* JADX INFO: renamed from: n0 */
    void mo2628n0(DnsProxySettings.BlockingMode blockingMode);

    /* JADX INFO: renamed from: r0 */
    Boolean mo2629r0();

    /* JADX INFO: renamed from: r1 */
    Boolean mo2630r1();

    /* JADX INFO: renamed from: t */
    Long mo2631t();

    /* JADX INFO: renamed from: v */
    void mo2632v(FilterSecureDnsType filterSecureDnsType);

    /* JADX INFO: renamed from: x2 */
    Boolean mo2633x2();
}
