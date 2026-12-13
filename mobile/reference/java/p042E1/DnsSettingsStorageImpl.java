package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E1.m, reason: use source file name */
/* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\t\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u008c\u00012\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R:\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R.\u00101\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R.\u00105\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0013\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017R.\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R.\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010E\"\u0004\bK\u0010GR.\u0010S\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR.\u0010W\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR.\u0010[\u001a\u0004\u0018\u00010A2\b\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010C\u001a\u0004\bY\u0010E\"\u0004\bZ\u0010GR.\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0013\u001a\u0004\b]\u0010\u0015\"\u0004\b^\u0010\u0017R:\u0010c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010 \u001a\u0004\ba\u0010\"\"\u0004\bb\u0010$R.\u0010g\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010\u0013\u001a\u0004\be\u0010\u0015\"\u0004\bf\u0010\u0017R.\u0010j\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0013\u001a\u0004\bh\u0010\u0015\"\u0004\bi\u0010\u0017R.\u0010n\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010\u0013\u001a\u0004\bl\u0010\u0015\"\u0004\bm\u0010\u0017R.\u0010r\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0013\u001a\u0004\bp\u0010\u0015\"\u0004\bq\u0010\u0017R.\u0010v\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010\u0013\u001a\u0004\bt\u0010\u0015\"\u0004\bu\u0010\u0017R.\u0010z\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010\u0013\u001a\u0004\bx\u0010\u0015\"\u0004\by\u0010\u0017R)\u0010\u0080\u0001\u001a\u0004\u0018\u00010{2\b\u0010\u0011\u001a\u0004\u0018\u00010{8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR/\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0081\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R.\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0087\u00018V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0005\bo\u0010\u008a\u0001¨\u0006\u008d\u0001"}, m34209d2 = {"LE1/m;", "LE1/l;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "", "blockingType", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "b", "(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "a", "Lo4/b;", "LX3/c;", "", "value", "c", "Ljava/lang/Boolean;", "d2", "()Ljava/lang/Boolean;", "T3", "(Ljava/lang/Boolean;)V", "dnsModuleEnabled", DateTokenConverter.CONVERTER_KEY, "i3", "J3", "dnsFilteringEnabled", "", "", "e", "Ljava/util/List;", "J0", "()Ljava/util/List;", "W3", "(Ljava/util/List;)V", "fallbackUpstreams", "f", "L", "N3", "bootstrapUpstreams", "g", "P", "W0", "fallbackDomains", "h", "x2", "M3", "detectSearchDomains", IntegerTokenConverter.CONVERTER_KEY, "R", "L3", "useSystemDnsResolverForAutomaticDns", "j", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "J1", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "e1", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "k", "m3", "n0", "hostsRulesBlockingMode", "", "l", "Ljava/lang/Long;", "t", "()Ljava/lang/Long;", "Q3", "(Ljava/lang/Long;)V", "requestTimeout", "m", "f1", "S3", "blockedResponseTtlSecs", "n", "Ljava/lang/String;", "W", "()Ljava/lang/String;", "H3", "(Ljava/lang/String;)V", "customBlockingIpv4", "o", "B", "X3", "customBlockingIpv6", "p", "W1", "I3", "dnsCacheSize", "q", "r0", "V3", "blockEch", "r", "i2", "U2", "outboundProxyUpstreams", "s", "U", "R3", "tryHttp3ForDoH", "r1", "U3", "enableServfailOnUpstreamsFailure", "u", "G", "K3", "enableFallbackForNonFallbackDomains", "v", "M2", "G3", "enableUpstreamsValidation", "w", "L2", "O3", "filterSecureDnsEnabled", "x", "E3", "P3", "postQuantumCryptographyEnabled", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "X1", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "F3", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "A0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "i1", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "Lcom/adguard/android/storage/FilterSecureDnsType;", "B1", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "y", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsSettingsStorageImpl implements DnsSettingsStorage {

    /* JADX INFO: renamed from: z */
    public static final Logger2 f1635z = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsSettingsStorage.class));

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

    /* JADX INFO: renamed from: E1.m$b */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.m$b$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1661e = new a();

            /* JADX INFO: renamed from: E1.m$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10872a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10872a f1662e = new C10872a();

                public C10872a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10872a.f1662e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1661e);
        }
    }

    /* JADX INFO: renamed from: E1.m$c */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.m$c$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1664e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1664e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2640a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1664e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2640a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return DnsSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.m$d */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.m$d$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1666e = new a();

            /* JADX INFO: renamed from: E1.m$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10873a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10873a f1667e = new C10873a();

                public C10873a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10873a.f1667e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1666e);
        }
    }

    /* JADX INFO: renamed from: E1.m$e */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.m$e$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1669e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1669e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2645a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1669e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2645a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return DnsSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.m$f */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.m$f$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1671e = new a();

            /* JADX INFO: renamed from: E1.m$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10874a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10874a f1672e = new C10874a();

                public C10874a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10874a.f1672e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1671e);
        }
    }

    /* JADX INFO: renamed from: E1.m$g */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.m$g$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1674e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1674e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2650a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1674e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2650a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return DnsSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.m$h */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.m$h$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1676e = new a();

            /* JADX INFO: renamed from: E1.m$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "array", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10875a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10875a f1677e = new C10875a();

                public C10875a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics3.m34267g(array, "array");
                    return array.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10875a.f1677e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1676e);
        }
    }

    /* JADX INFO: renamed from: E1.m$i */
    /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.m$i$a */
        /* JADX INFO: compiled from: DnsSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1679e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1679e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2655a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1679e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2655a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return DnsSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    public DnsSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: A0 */
    public DnsBootstrapUpstreamsType mo2584A0() {
        return (DnsBootstrapUpstreamsType) this.prefsAdapter.mo9394p(StorageKey2.DnsBootstrapUpstreamsType, DnsBootstrapUpstreamsType.INSTANCE);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: B */
    public String mo2585B() {
        return this.prefsAdapter.mo9392n(StorageKey2.DnsCustomBlockingIpv6, this.customBlockingIpv6);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: B1 */
    public FilterSecureDnsType mo2586B1() {
        return (FilterSecureDnsType) this.prefsAdapter.mo9394p(StorageKey2.FilterSecureDnsType, FilterSecureDnsType.INSTANCE);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: E3 */
    public Boolean mo2587E3() {
        return this.prefsAdapter.mo9397s(StorageKey2.PostQuantumCryptographyEnabled, this.postQuantumCryptographyEnabled);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: F3 */
    public void mo2588F3(DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        this.prefsAdapter.mo9382d(StorageKey2.DnsFallbackUpstreamsType, dnsFallbackUpstreamsType);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: G */
    public Boolean mo2589G() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableFallbackForNonFallbackDomains, this.enableFallbackForNonFallbackDomains);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: G3 */
    public void mo2590G3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableUpstreamsValidation, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: H3 */
    public void mo2591H3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.DnsCustomBlockingIpv4, str);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: I3 */
    public void mo2592I3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.DnsCacheSize, l10);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: J0 */
    public List<String> mo2593J0() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsFallbackUpstreams, this.fallbackUpstreams, new f());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: J1 */
    public DnsProxySettings.BlockingMode mo2594J1() {
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.DnsAdBlockingRulesBlockingType;
        DnsProxySettings.BlockingMode blockingMode = this.adBlockRulesBlockingMode;
        return m2635b(preferencesAdapter.mo9386h(storageKey2, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null));
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: J3 */
    public void mo2595J3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsFilteringEnabled, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2596K3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableFallbackForNonFallbackDomains, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: L */
    public List<String> mo2597L() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsBootstrapUpstreams, this.bootstrapUpstreams, new b());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: L2 */
    public Boolean mo2598L2() {
        return this.prefsAdapter.mo9397s(StorageKey2.FilterSecureDnsEnabled, this.filterSecureDnsEnabled);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: L3 */
    public void mo2599L3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsUseSystemDnsResolverForAutomaticDns, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: M2 */
    public Boolean mo2600M2() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableUpstreamsValidation, this.enableUpstreamsValidation);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: M3 */
    public void mo2601M3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsDetectSearchDomains, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: N3 */
    public void mo2602N3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DnsBootstrapUpstreams, CollectionExtensions.m39815b(list), new c());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: O3 */
    public void mo2603O3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FilterSecureDnsEnabled, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: P */
    public List<String> mo2604P() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsFallbackDomains, this.fallbackDomains, new d());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: P3 */
    public void mo2605P3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.PostQuantumCryptographyEnabled, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: Q3 */
    public void mo2606Q3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.DnsRequestTimeout, l10);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: R */
    public Boolean mo2607R() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsUseSystemDnsResolverForAutomaticDns, this.useSystemDnsResolverForAutomaticDns);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: R3 */
    public void mo2608R3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.TryHttp3ForDoH, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: S3 */
    public void mo2609S3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.DnsBlockedResponseTtlSecs, l10);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: T3 */
    public void mo2610T3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsEnabled, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: U */
    public Boolean mo2611U() {
        return this.prefsAdapter.mo9397s(StorageKey2.TryHttp3ForDoH, this.tryHttp3ForDoH);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: U2 */
    public void mo2612U2(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DnsOutboundProxyAutomaticUpstreams, list, new i());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: U3 */
    public void mo2613U3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableServfailOnUpstreamsFailure, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: V3 */
    public void mo2614V3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsBlockEch, bool);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: W */
    public String mo2615W() {
        return this.prefsAdapter.mo9392n(StorageKey2.DnsCustomBlockingIpv4, this.customBlockingIpv4);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: W0 */
    public void mo2616W0(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DnsFallbackDomains, CollectionExtensions.m39815b(list), new e());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: W1 */
    public Long mo2617W1() {
        return this.prefsAdapter.mo9385g(StorageKey2.DnsCacheSize, this.dnsCacheSize);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: W3 */
    public void mo2618W3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DnsFallbackUpstreams, CollectionExtensions.m39815b(list), new g());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: X1 */
    public DnsFallbackUpstreamsType mo2619X1() {
        return (DnsFallbackUpstreamsType) this.prefsAdapter.mo9394p(StorageKey2.DnsFallbackUpstreamsType, DnsFallbackUpstreamsType.INSTANCE);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: X3 */
    public void mo2620X3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.DnsCustomBlockingIpv6, str);
    }

    /* JADX INFO: renamed from: b */
    public final DnsProxySettings.BlockingMode m2635b(Integer blockingType) {
        if (blockingType == null) {
            return null;
        }
        try {
            return DnsProxySettings.BlockingMode.fromCode(blockingType.intValue());
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: d2 */
    public Boolean mo2621d2() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsEnabled, this.dnsModuleEnabled);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: e1 */
    public void mo2622e1(DnsProxySettings.BlockingMode blockingMode) {
        this.prefsAdapter.mo9398t(StorageKey2.DnsAdBlockingRulesBlockingType, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: f1 */
    public Long mo2623f1() {
        return this.prefsAdapter.mo9385g(StorageKey2.DnsBlockedResponseTtlSecs, this.blockedResponseTtlSecs);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: i1 */
    public void mo2624i1(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
        this.prefsAdapter.mo9382d(StorageKey2.DnsBootstrapUpstreamsType, dnsBootstrapUpstreamsType);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: i2 */
    public List<String> mo2625i2() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsOutboundProxyAutomaticUpstreams, this.outboundProxyUpstreams, new h());
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: i3 */
    public Boolean mo2626i3() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsFilteringEnabled, this.dnsFilteringEnabled);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: m3 */
    public DnsProxySettings.BlockingMode mo2627m3() {
        PreferencesAdapter preferencesAdapter = this.prefsAdapter;
        StorageKey2 storageKey2 = StorageKey2.DnsHostsRulesBlockingType;
        DnsProxySettings.BlockingMode blockingMode = this.hostsRulesBlockingMode;
        return m2635b(preferencesAdapter.mo9386h(storageKey2, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null));
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: n0 */
    public void mo2628n0(DnsProxySettings.BlockingMode blockingMode) {
        this.prefsAdapter.mo9398t(StorageKey2.DnsHostsRulesBlockingType, blockingMode != null ? Integer.valueOf(blockingMode.getCode()) : null);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: r0 */
    public Boolean mo2629r0() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsBlockEch, this.blockEch);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: r1 */
    public Boolean mo2630r1() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableServfailOnUpstreamsFailure, this.enableServfailOnUpstreamsFailure);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: t */
    public Long mo2631t() {
        return this.prefsAdapter.mo9385g(StorageKey2.DnsRequestTimeout, this.requestTimeout);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: v */
    public void mo2632v(FilterSecureDnsType filterSecureDnsType) {
        this.prefsAdapter.mo9382d(StorageKey2.FilterSecureDnsType, filterSecureDnsType);
    }

    @Override // p042E1.DnsSettingsStorage
    /* JADX INFO: renamed from: x2 */
    public Boolean mo2633x2() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsDetectSearchDomains, this.detectSearchDomains);
    }
}
