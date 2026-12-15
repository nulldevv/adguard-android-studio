package y;

import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import e7.g;
import e7.h;
import f7.L;
import f7.q;
import java.util.List;
import java.util.Map;
import y.d$c;

/** DnsFilteringManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00104\u001a\u0002008\u0006\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0017\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\b5\u0010(R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010(R5\u0010:\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$ \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$\u0018\u00010#088F\u00a2\u0006\u0006\u001a\u0004\b9\u0010(R\u0011\u0010;\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0019\u0010?\u001a\n \u0005*\u0004\u0018\u00010<0<8F\u00a2\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010B\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010AR\u0019\u0010D\u001a\n \u0005*\u0004\u0018\u00010$0$8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010CR\u0019\u0010E\u001a\n \u0005*\u0004\u0018\u00010$0$8F\u00a2\u0006\u0006\u001a\u0004\b \u0010CR\u0011\u0010F\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\b1\u0010AR\u0011\u0010G\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010(R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\b+\u0010(R\u001d\u0010O\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0J8F\u00a2\u0006\u0006\u001a\u0004\bM\u0010N\u00a8\u0006P"},
    d2 = {"Ly/d$c;", "", "<init>", "()V", "Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "kotlin.jvm.PlatformType", "b", "Le7/g;", "l", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "DNS_LIBS", "", "c", "Z", "w", "()Z", "TRY_HTTP3_FOR_DOH", "d", "o", "ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE", "e", "m", "ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS", "f", "n", "ENABLE_PARALLEL_UPSTREAM_QUERIES", "Lcom/adguard/android/storage/FilterSecureDnsType;", "g", "Lcom/adguard/android/storage/FilterSecureDnsType;", "s", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "FILTER_SECURE_DNS_TYPE", "h", "u", "POST_QUANTUM_CRYPTOGRAPHY_ENABLED", "", "", "i", "Ljava/util/List;", "t", "()Ljava/util/List;", "OUTBOUND_PROXY_UPSTREAMS", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "j", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "r", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "FALLBACK_UPSTREAMS_TYPE", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "k", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "BOOTSTRAP_UPSTREAMS_TYPE", "q", "FALLBACK_UPSTREAMS", "BOOTSTRAP_UPSTREAMS", "", "p", "FALLBACK_DOMAINS", "DETECT_SEARCH_DOMAINS", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "a", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "AD_BLOCK_RULES_BLOCKING_MODE", "", "()J", "BLOCKED_RESPONSE_TTL_SECS", "()Ljava/lang/String;", "CUSTOM_BLOCKING_IPV4", "CUSTOM_BLOCKING_IPV6", "DNS_CACHE_SIZE", "BLOCK_ECH", "ALL_USER_RULES", "DISABLED_USER_RULES", "", "", "LI3/c;", "v", "()Ljava/util/Map;", "PREFERRED_SERVERS_BY_USER", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$c {
    public static final d$c a;
    public static final g b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final FilterSecureDnsType g;
    public static final boolean h;
    public static final List i;
    public static final DnsFallbackUpstreamsType j;
    public static final DnsBootstrapUpstreamsType k;

    static {
        d$c d$c;
        a = d$c = new d$c();
        b = e7.h.b((t7.a)y.d$c$a.e);
        c = d$c.l().isEnableHttp3();
        d = d$c.l().isEnableServfailOnUpstreamsFailure();
        e = d$c.l().isEnableFallbackOnUpstreamsFailure();
        f = d$c.l().isEnableParallelUpstreamQueries();
        g = FilterSecureDnsType.FilterOnTheFly;
        h = d$c.l().isEnablePostQuantumCryptography();
        i = q.p("94.140.14.140", "94.140.14.141", "[2a10:50c0::1:ff]", "[2a10:50c0::2:ff]");
        j = DnsFallbackUpstreamsType.Automatic;
        k = DnsBootstrapUpstreamsType.Automatic;
    }

    public final DnsProxySettings.BlockingMode a() {
        return this.l().getAdblockRulesBlockingMode();
    }

    public final List b() {
        return q.m();
    }

    public final long c() {
        return this.l().getBlockedResponseTtlSecs();
    }

    public final boolean d() {
        return this.l().isBlockEch();
    }

    public final List e() {
        return q.m();
    }

    public final DnsBootstrapUpstreamsType f() {
        return k;
    }

    public final String g() {
        return this.l().getCustomBlockingIpv4();
    }

    public final String h() {
        return this.l().getCustomBlockingIpv6();
    }

    public final boolean i() {
        return this.l().isDetectSearchDomains();
    }

    public final List j() {
        return q.m();
    }

    public final long k() {
        return this.l().getDnsCacheSize();
    }

    public final DnsProxySettings l() {
        return (DnsProxySettings)b.getValue();
    }

    public final boolean m() {
        return e;
    }

    public final boolean n() {
        return f;
    }

    public final boolean o() {
        return d;
    }

    public final List p() {
        return this.l().getFallbackDomains();
    }

    public final List q() {
        return q.m();
    }

    public final DnsFallbackUpstreamsType r() {
        return j;
    }

    public final FilterSecureDnsType s() {
        return g;
    }

    public final List t() {
        return i;
    }

    public final boolean u() {
        return h;
    }

    public final Map v() {
        return L.h();
    }

    public final boolean w() {
        return c;
    }
}
