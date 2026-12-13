package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.List;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t1.m, reason: use source file name */
/* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\t\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R:\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R.\u00101\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R.\u00105\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0013\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017R.\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R.\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010E\"\u0004\bK\u0010GR.\u0010S\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR.\u0010W\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR.\u0010[\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010C\u001a\u0004\bY\u0010E\"\u0004\bZ\u0010GR.\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0013\u001a\u0004\b]\u0010\u0015\"\u0004\b^\u0010\u0017R:\u0010c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010 \u001a\u0004\ba\u0010\"\"\u0004\bb\u0010$R.\u0010g\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010\u0013\u001a\u0004\be\u0010\u0015\"\u0004\bf\u0010\u0017R.\u0010k\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010\u0013\u001a\u0004\bi\u0010\u0015\"\u0004\bj\u0010\u0017R.\u0010o\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0013\u001a\u0004\bm\u0010\u0015\"\u0004\bn\u0010\u0017R.\u0010s\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010\u0013\u001a\u0004\bq\u0010\u0015\"\u0004\br\u0010\u0017R.\u0010w\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010\u0013\u001a\u0004\bu\u0010\u0015\"\u0004\bv\u0010\u0017R.\u0010{\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010\u0013\u001a\u0004\by\u0010\u0015\"\u0004\bz\u0010\u0017R*\u0010\u0081\u0001\u001a\u0004\u0018\u00010|2\b\u0010\u0011\u001a\u0004\u0018\u00010|8V@VX\u0096\u000e¢\u0006\r\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R/\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0082\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R/\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0088\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008f\u0001"}, m19802d2 = {"Lt1/m;", "Lt1/l;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "", "blockingType", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "b", "(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "a", "Lr3/b;", "La3/c;", "", "value", "c", "Ljava/lang/Boolean;", "R", "()Ljava/lang/Boolean;", "B0", "(Ljava/lang/Boolean;)V", "dnsModuleEnabled", DateTokenConverter.CONVERTER_KEY, "l0", "setDnsFilteringEnabled", "dnsFilteringEnabled", "", "", "e", "Ljava/util/List;", "w0", "()Ljava/util/List;", "setFallbackUpstreams", "(Ljava/util/List;)V", "fallbackUpstreams", "f", "p0", "setBootstrapUpstreams", "bootstrapUpstreams", "g", "q0", "setFallbackDomains", "fallbackDomains", "h", "F0", "setDetectSearchDomains", "detectSearchDomains", IntegerTokenConverter.CONVERTER_KEY, "r0", "setUseSystemDnsResolverForAutomaticDns", "useSystemDnsResolverForAutomaticDns", "j", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "A0", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "setAdBlockRulesBlockingMode", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "k", "I0", "setHostsRulesBlockingMode", "hostsRulesBlockingMode", "", "l", "Ljava/lang/Long;", "m0", "()Ljava/lang/Long;", "setRequestTimeout", "(Ljava/lang/Long;)V", "requestTimeout", "m", "x0", "setBlockedResponseTtlSecs", "blockedResponseTtlSecs", "n", "Ljava/lang/String;", "t0", "()Ljava/lang/String;", "setCustomBlockingIpv4", "(Ljava/lang/String;)V", "customBlockingIpv4", "o", "n0", "setCustomBlockingIpv6", "customBlockingIpv6", "p", "C0", "setDnsCacheSize", "dnsCacheSize", "q", "u0", "setBlockEch", "blockEch", "r", "E0", "setOutboundProxyUpstreams", "outboundProxyUpstreams", "s", "s0", "setTryHttp3ForDoH", "tryHttp3ForDoH", "t", "y0", "setEnableServfailOnUpstreamsFailure", "enableServfailOnUpstreamsFailure", "u", "o0", "setEnableFallbackForNonFallbackDomains", "enableFallbackForNonFallbackDomains", "v", "H0", "setEnableUpstreamsValidation", "enableUpstreamsValidation", "w", "G0", "setFilterSecureDnsEnabled", "filterSecureDnsEnabled", "x", "J0", "setPostQuantumCryptographyEnabled", "postQuantumCryptographyEnabled", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "D0", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "setFallbackUpstreamsType", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "v0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "setBootstrapUpstreamsType", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "Lcom/adguard/android/storage/FilterSecureDnsType;", "z0", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "setFilterSecureDnsType", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "y", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsSettingsStorageImpl implements DnsSettingsStorage {

    /* JADX INFO: renamed from: z */
    public static final Logger2 f20605z = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DnsSettingsStorage.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean dnsModuleEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean dnsFilteringEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<String> fallbackUpstreams;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> bootstrapUpstreams;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<String> fallbackDomains;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean detectSearchDomains;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean useSystemDnsResolverForAutomaticDns;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DnsProxySettings.BlockingMode adBlockRulesBlockingMode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DnsProxySettings.BlockingMode hostsRulesBlockingMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Long requestTimeout;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Long blockedResponseTtlSecs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String customBlockingIpv4;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String customBlockingIpv6;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Long dnsCacheSize;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean blockEch;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<String> outboundProxyUpstreams;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean tryHttp3ForDoH;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean enableServfailOnUpstreamsFailure;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean enableFallbackForNonFallbackDomains;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Boolean enableUpstreamsValidation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean filterSecureDnsEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Boolean postQuantumCryptographyEnabled;

    /* JADX INFO: renamed from: t1.m$b */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.m$b$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20631e = new a();

            /* JADX INFO: renamed from: t1.m$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7895a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7895a f20632e = new C7895a();

                public C7895a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7895a.f20632e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20631e);
        }
    }

    /* JADX INFO: renamed from: t1.m$c */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.m$c$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20634e = new a();

            /* JADX INFO: renamed from: t1.m$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7896a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7896a f20635e = new C7896a();

                public C7896a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7896a.f20635e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20634e);
        }
    }

    /* JADX INFO: renamed from: t1.m$d */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.m$d$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20637e = new a();

            /* JADX INFO: renamed from: t1.m$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7897a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7897a f20638e = new C7897a();

                public C7897a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7897a.f20638e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20637e);
        }
    }

    /* JADX INFO: renamed from: t1.m$e */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.m$e$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20640e = new a();

            /* JADX INFO: renamed from: t1.m$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "array", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7898a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7898a f20641e = new C7898a();

                public C7898a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics.m19859f(array, "array");
                    return array.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7898a.f20641e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20640e);
        }
    }

    public DnsSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: A0 */
    public DnsProxySettings.BlockingMode mo24503A0() {
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.DnsAdBlockingRulesBlockingType;
        DnsProxySettings.BlockingMode blockingMode = this.adBlockRulesBlockingMode;
        return m24530b(preferencesAdapter.mo18795p(storageKey2, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null));
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: B0 */
    public void mo24504B0(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.DnsEnabled, bool);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: C0 */
    public Long mo24505C0() {
        return this.prefsAdapter.mo18784e(StorageKey2.DnsCacheSize, this.dnsCacheSize);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: D0 */
    public DnsFallbackUpstreamsType mo24506D0() {
        return (DnsFallbackUpstreamsType) this.prefsAdapter.mo18789j(StorageKey2.DnsFallbackUpstreamsType, DnsFallbackUpstreamsType.INSTANCE);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: E0 */
    public List<String> mo24507E0() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsOutboundProxyAutomaticUpstreams, this.outboundProxyUpstreams, new e());
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: F0 */
    public Boolean mo24508F0() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsDetectSearchDomains, this.detectSearchDomains);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: G0 */
    public Boolean mo24509G0() {
        return this.prefsAdapter.mo18780a(StorageKey2.FilterSecureDnsEnabled, this.filterSecureDnsEnabled);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: H0 */
    public Boolean mo24510H0() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnableUpstreamsValidation, this.enableUpstreamsValidation);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: I0 */
    public DnsProxySettings.BlockingMode mo24511I0() {
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.DnsHostsRulesBlockingType;
        DnsProxySettings.BlockingMode blockingMode = this.hostsRulesBlockingMode;
        return m24530b(preferencesAdapter.mo18795p(storageKey2, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null));
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: J0 */
    public Boolean mo24512J0() {
        return this.prefsAdapter.mo18780a(StorageKey2.PostQuantumCryptographyEnabled, this.postQuantumCryptographyEnabled);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: R */
    public Boolean mo24513R() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsEnabled, this.dnsModuleEnabled);
    }

    /* JADX INFO: renamed from: b */
    public final DnsProxySettings.BlockingMode m24530b(Integer blockingType) {
        if (blockingType == null) {
            return null;
        }
        try {
            return DnsProxySettings.BlockingMode.fromCode(blockingType.intValue());
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: l0 */
    public Boolean mo24514l0() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsFilteringEnabled, this.dnsFilteringEnabled);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: m0 */
    public Long mo24515m0() {
        return this.prefsAdapter.mo18784e(StorageKey2.DnsRequestTimeout, this.requestTimeout);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: n0 */
    public String mo24516n0() {
        return this.prefsAdapter.mo18782c(StorageKey2.DnsCustomBlockingIpv6, this.customBlockingIpv6);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: o0 */
    public Boolean mo24517o0() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnableFallbackForNonFallbackDomains, this.enableFallbackForNonFallbackDomains);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: p0 */
    public List<String> mo24518p0() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsBootstrapUpstreams, this.bootstrapUpstreams, new b());
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: q0 */
    public List<String> mo24519q0() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsFallbackDomains, this.fallbackDomains, new c());
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: r0 */
    public Boolean mo24520r0() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsUseSystemDnsResolverForAutomaticDns, this.useSystemDnsResolverForAutomaticDns);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: s0 */
    public Boolean mo24521s0() {
        return this.prefsAdapter.mo18780a(StorageKey2.TryHttp3ForDoH, this.tryHttp3ForDoH);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: t0 */
    public String mo24522t0() {
        return this.prefsAdapter.mo18782c(StorageKey2.DnsCustomBlockingIpv4, this.customBlockingIpv4);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: u0 */
    public Boolean mo24523u0() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsBlockEch, this.blockEch);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: v0 */
    public DnsBootstrapUpstreamsType mo24524v0() {
        return (DnsBootstrapUpstreamsType) this.prefsAdapter.mo18789j(StorageKey2.DnsBootstrapUpstreamsType, DnsBootstrapUpstreamsType.INSTANCE);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: w0 */
    public List<String> mo24525w0() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsFallbackUpstreams, this.fallbackUpstreams, new d());
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: x0 */
    public Long mo24526x0() {
        return this.prefsAdapter.mo18784e(StorageKey2.DnsBlockedResponseTtlSecs, this.blockedResponseTtlSecs);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: y0 */
    public Boolean mo24527y0() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnableServfailOnUpstreamsFailure, this.enableServfailOnUpstreamsFailure);
    }

    @Override // p441t1.DnsSettingsStorage
    /* JADX INFO: renamed from: z0 */
    public FilterSecureDnsType mo24528z0() {
        return (FilterSecureDnsType) this.prefsAdapter.mo18789j(StorageKey2.FilterSecureDnsType, FilterSecureDnsType.INSTANCE);
    }
}
