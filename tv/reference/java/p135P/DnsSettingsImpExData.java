package p135P;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p081J.DataKey;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p238a3.JsonSerializable2;
import p293e3.PrimitiveValueMapSerializer;
import p303f3.SerializedJsonView;
import p311g1.DnsFilterWithMeta;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6.MapsJVM;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bB\b\u0086\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u00019B¡\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u001c\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108Jì\u0003\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u001e\b\u0002\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010N\u0012\u0004\bQ\u0010R\u001a\u0004\bO\u0010PR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bI\u0010UR%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bH\u0010T\u001a\u0004\b^\u0010UR\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bE\u0010T\u001a\u0004\b_\u0010UR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b`\u0010T\u001a\u0004\ba\u0010UR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010D\u001a\u0004\bM\u0010FR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\ba\u0010d\u001a\u0004\bg\u0010fR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b^\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\\\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010<R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bo\u0010m\u001a\u0004\bG\u0010<R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bp\u0010h\u001a\u0004\bZ\u0010jR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bg\u0010D\u001a\u0004\bq\u0010FR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\br\u0010T\u001a\u0004\bs\u0010UR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bt\u0010T\u001a\u0004\bS\u0010UR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bX\u0010u\u001a\u0004\bV\u0010vR-\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bi\u0010T\u001a\u0004\bp\u0010UR\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bC\u0010FR\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bw\u0010FR\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bw\u0010D\u001a\u0004\bb\u0010FR\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bx\u0010D\u001a\u0004\b`\u0010FR\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u0010D\u001a\u0004\bc\u0010FR\u001f\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\by\u0010T\u001a\u0004\br\u0010UR\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bz\u0010D\u001a\u0004\bl\u0010FR\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\bo\u0010}R\u0019\u00100\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b~\u0010D\u001a\u0004\bt\u0010FR\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u007f\u0010D\u001a\u0004\bx\u0010F¨\u0006\u0081\u0001"}, m19802d2 = {"LP/c;", "La3/b;", "", "dnsModuleEnabled", "dnsFilteringEnabled", "", "selectedServerId", "Ly4/b;", "LL2/b;", "selectedServer", "", "customServers", "", "LL2/c;", "preferredServersByUser", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "fallbackUpstreamsType", "", "fallbackUpstreams", "bootstrapUpstreams", "fallbackDomains", "detectSearchDomains", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "adBlockRulesBlockingMode", "hostsRulesBlockingMode", "", "requestTimeout", "blockedResponseTtlSecs", "customBlockingIpv4", "customBlockingIpv6", "dnsCacheSize", "userFiltersEnabled", "allUserRules", "disabledUserRules", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "dnsBootstrapUpstreamsType", "Lm6/n;", "Lg1/b;", "filtersWithPaths", "blockEch", "tryHttp3ForDoH", "enableServfailOnUpstreamsFailure", "enableFallbackForNonFallbackDomains", "enableUpstreamsValidation", "outboundProxyUpstreams", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "filterSecureDnsType", "postQuantumCryptographyEnabled", "useSystemDnsResolverForAutomaticDns", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)LP/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "p", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "o", "j", "Ljava/lang/Integer;", "F", "()Ljava/lang/Integer;", "k", "Ly4/b;", "E", "()Ly4/b;", "getSelectedServer$annotations", "()V", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "Ljava/util/Map;", "C", "()Ljava/util/Map;", "n", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "v", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "u", "g", "q", "t", "r", "s", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "c", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "z", "Ljava/lang/Long;", "D", "()Ljava/lang/Long;", "f", "w", "Ljava/lang/String;", "h", "x", "y", "I", "A", DateTokenConverter.CONVERTER_KEY, "B", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "G", "H", "J", "K", "L", "Lcom/adguard/android/storage/FilterSecureDnsType;", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "M", "N", "O", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final List<String> allUserRules;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final List<String> disabledUserRules;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final List<Tuples<DnsFilterWithMeta, String>> filtersWithPaths;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final Boolean blockEch;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final Boolean tryHttp3ForDoH;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final Boolean enableServfailOnUpstreamsFailure;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final Boolean enableFallbackForNonFallbackDomains;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Boolean enableUpstreamsValidation;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final List<String> outboundProxyUpstreams;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final Boolean filterSecureDnsEnabled;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final FilterSecureDnsType filterSecureDnsType;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final Boolean postQuantumCryptographyEnabled;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final Boolean useSystemDnsResolverForAutomaticDns;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean dnsModuleEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean dnsFilteringEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer selectedServerId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final OptionalHolder<DnsServer> selectedServer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<DnsServer> customServers;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Map<Integer, DnsServerType> preferredServersByUser;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final DnsFallbackUpstreamsType fallbackUpstreamsType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final List<String> fallbackUpstreams;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final List<String> bootstrapUpstreams;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final List<String> fallbackDomains;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean detectSearchDomains;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final DnsProxySettings.BlockingMode adBlockRulesBlockingMode;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final DnsProxySettings.BlockingMode hostsRulesBlockingMode;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Long requestTimeout;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Long blockedResponseTtlSecs;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final String customBlockingIpv4;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final String customBlockingIpv6;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Long dnsCacheSize;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final Boolean userFiltersEnabled;

    /* JADX INFO: renamed from: P.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"LP/c$a;", "", "<init>", "()V", "LP/c;", "a", "()LP/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DnsSettingsImpExData m5035a() {
            return new DnsSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P.c$b */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f4243e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5036a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5036a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P.c$c */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f4244e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5037a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5037a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P.c$d */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f4245e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5038a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5038a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P.c$e */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f4246e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5039a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5039a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P.c$f */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f4247e = new f();

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5040a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5040a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P.c$g */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f4248e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5041a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m5041a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DnsSettingsImpExData(Boolean bool, Boolean bool2, Integer num, OptionalHolder<DnsServer> optionalHolder, List<? extends DnsServer> list, Map<Integer, ? extends DnsServerType> map, DnsFallbackUpstreamsType dnsFallbackUpstreamsType, List<String> list2, List<String> list3, List<String> list4, Boolean bool3, DnsProxySettings.BlockingMode blockingMode, DnsProxySettings.BlockingMode blockingMode2, Long l9, Long l10, String str, String str2, Long l11, Boolean bool4, List<String> list5, List<String> list6, DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<Tuples<DnsFilterWithMeta, String>> list7, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, List<String> list8, Boolean bool10, FilterSecureDnsType filterSecureDnsType, Boolean bool11, Boolean bool12) {
        this.dnsModuleEnabled = bool;
        this.dnsFilteringEnabled = bool2;
        this.selectedServerId = num;
        this.selectedServer = optionalHolder;
        this.customServers = list;
        this.preferredServersByUser = map;
        this.fallbackUpstreamsType = dnsFallbackUpstreamsType;
        this.fallbackUpstreams = list2;
        this.bootstrapUpstreams = list3;
        this.fallbackDomains = list4;
        this.detectSearchDomains = bool3;
        this.adBlockRulesBlockingMode = blockingMode;
        this.hostsRulesBlockingMode = blockingMode2;
        this.requestTimeout = l9;
        this.blockedResponseTtlSecs = l10;
        this.customBlockingIpv4 = str;
        this.customBlockingIpv6 = str2;
        this.dnsCacheSize = l11;
        this.userFiltersEnabled = bool4;
        this.allUserRules = list5;
        this.disabledUserRules = list6;
        this.dnsBootstrapUpstreamsType = dnsBootstrapUpstreamsType;
        this.filtersWithPaths = list7;
        this.blockEch = bool5;
        this.tryHttp3ForDoH = bool6;
        this.enableServfailOnUpstreamsFailure = bool7;
        this.enableFallbackForNonFallbackDomains = bool8;
        this.enableUpstreamsValidation = bool9;
        this.outboundProxyUpstreams = list8;
        this.filterSecureDnsEnabled = bool10;
        this.filterSecureDnsType = filterSecureDnsType;
        this.postQuantumCryptographyEnabled = bool11;
        this.useSystemDnsResolverForAutomaticDns = bool12;
    }

    /* JADX INFO: renamed from: A */
    public final List<String> m5001A() {
        return this.outboundProxyUpstreams;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Boolean getPostQuantumCryptographyEnabled() {
        return this.postQuantumCryptographyEnabled;
    }

    /* JADX INFO: renamed from: C */
    public final Map<Integer, DnsServerType> m5003C() {
        return this.preferredServersByUser;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Long getRequestTimeout() {
        return this.requestTimeout;
    }

    /* JADX INFO: renamed from: E */
    public final OptionalHolder<DnsServer> m5005E() {
        return this.selectedServer;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Integer getSelectedServerId() {
        return this.selectedServerId;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final Boolean getTryHttp3ForDoH() {
        return this.tryHttp3ForDoH;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Boolean getUseSystemDnsResolverForAutomaticDns() {
        return this.useSystemDnsResolverForAutomaticDns;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final Boolean getUserFiltersEnabled() {
        return this.userFiltersEnabled;
    }

    /* JADX INFO: renamed from: a */
    public final DnsSettingsImpExData m5010a(Boolean dnsModuleEnabled, Boolean dnsFilteringEnabled, Integer selectedServerId, OptionalHolder<DnsServer> selectedServer, List<? extends DnsServer> customServers, Map<Integer, ? extends DnsServerType> preferredServersByUser, DnsFallbackUpstreamsType fallbackUpstreamsType, List<String> fallbackUpstreams, List<String> bootstrapUpstreams, List<String> fallbackDomains, Boolean detectSearchDomains, DnsProxySettings.BlockingMode adBlockRulesBlockingMode, DnsProxySettings.BlockingMode hostsRulesBlockingMode, Long requestTimeout, Long blockedResponseTtlSecs, String customBlockingIpv4, String customBlockingIpv6, Long dnsCacheSize, Boolean userFiltersEnabled, List<String> allUserRules, List<String> disabledUserRules, DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<Tuples<DnsFilterWithMeta, String>> filtersWithPaths, Boolean blockEch, Boolean tryHttp3ForDoH, Boolean enableServfailOnUpstreamsFailure, Boolean enableFallbackForNonFallbackDomains, Boolean enableUpstreamsValidation, List<String> outboundProxyUpstreams, Boolean filterSecureDnsEnabled, FilterSecureDnsType filterSecureDnsType, Boolean postQuantumCryptographyEnabled, Boolean useSystemDnsResolverForAutomaticDns) {
        return new DnsSettingsImpExData(dnsModuleEnabled, dnsFilteringEnabled, selectedServerId, selectedServer, customServers, preferredServersByUser, fallbackUpstreamsType, fallbackUpstreams, bootstrapUpstreams, fallbackDomains, detectSearchDomains, adBlockRulesBlockingMode, hostsRulesBlockingMode, requestTimeout, blockedResponseTtlSecs, customBlockingIpv4, customBlockingIpv6, dnsCacheSize, userFiltersEnabled, allUserRules, disabledUserRules, dnsBootstrapUpstreamsType, filtersWithPaths, blockEch, tryHttp3ForDoH, enableServfailOnUpstreamsFailure, enableFallbackForNonFallbackDomains, enableUpstreamsValidation, outboundProxyUpstreams, filterSecureDnsEnabled, filterSecureDnsType, postQuantumCryptographyEnabled, useSystemDnsResolverForAutomaticDns);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DnsProxySettings.BlockingMode getAdBlockRulesBlockingMode() {
        return this.adBlockRulesBlockingMode;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m5012d() {
        return this.allUserRules;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getBlockEch() {
        return this.blockEch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsSettingsImpExData)) {
            return false;
        }
        DnsSettingsImpExData dnsSettingsImpExData = (DnsSettingsImpExData) other;
        return Intrinsics.m19854a(this.dnsModuleEnabled, dnsSettingsImpExData.dnsModuleEnabled) && Intrinsics.m19854a(this.dnsFilteringEnabled, dnsSettingsImpExData.dnsFilteringEnabled) && Intrinsics.m19854a(this.selectedServerId, dnsSettingsImpExData.selectedServerId) && Intrinsics.m19854a(this.selectedServer, dnsSettingsImpExData.selectedServer) && Intrinsics.m19854a(this.customServers, dnsSettingsImpExData.customServers) && Intrinsics.m19854a(this.preferredServersByUser, dnsSettingsImpExData.preferredServersByUser) && this.fallbackUpstreamsType == dnsSettingsImpExData.fallbackUpstreamsType && Intrinsics.m19854a(this.fallbackUpstreams, dnsSettingsImpExData.fallbackUpstreams) && Intrinsics.m19854a(this.bootstrapUpstreams, dnsSettingsImpExData.bootstrapUpstreams) && Intrinsics.m19854a(this.fallbackDomains, dnsSettingsImpExData.fallbackDomains) && Intrinsics.m19854a(this.detectSearchDomains, dnsSettingsImpExData.detectSearchDomains) && this.adBlockRulesBlockingMode == dnsSettingsImpExData.adBlockRulesBlockingMode && this.hostsRulesBlockingMode == dnsSettingsImpExData.hostsRulesBlockingMode && Intrinsics.m19854a(this.requestTimeout, dnsSettingsImpExData.requestTimeout) && Intrinsics.m19854a(this.blockedResponseTtlSecs, dnsSettingsImpExData.blockedResponseTtlSecs) && Intrinsics.m19854a(this.customBlockingIpv4, dnsSettingsImpExData.customBlockingIpv4) && Intrinsics.m19854a(this.customBlockingIpv6, dnsSettingsImpExData.customBlockingIpv6) && Intrinsics.m19854a(this.dnsCacheSize, dnsSettingsImpExData.dnsCacheSize) && Intrinsics.m19854a(this.userFiltersEnabled, dnsSettingsImpExData.userFiltersEnabled) && Intrinsics.m19854a(this.allUserRules, dnsSettingsImpExData.allUserRules) && Intrinsics.m19854a(this.disabledUserRules, dnsSettingsImpExData.disabledUserRules) && this.dnsBootstrapUpstreamsType == dnsSettingsImpExData.dnsBootstrapUpstreamsType && Intrinsics.m19854a(this.filtersWithPaths, dnsSettingsImpExData.filtersWithPaths) && Intrinsics.m19854a(this.blockEch, dnsSettingsImpExData.blockEch) && Intrinsics.m19854a(this.tryHttp3ForDoH, dnsSettingsImpExData.tryHttp3ForDoH) && Intrinsics.m19854a(this.enableServfailOnUpstreamsFailure, dnsSettingsImpExData.enableServfailOnUpstreamsFailure) && Intrinsics.m19854a(this.enableFallbackForNonFallbackDomains, dnsSettingsImpExData.enableFallbackForNonFallbackDomains) && Intrinsics.m19854a(this.enableUpstreamsValidation, dnsSettingsImpExData.enableUpstreamsValidation) && Intrinsics.m19854a(this.outboundProxyUpstreams, dnsSettingsImpExData.outboundProxyUpstreams) && Intrinsics.m19854a(this.filterSecureDnsEnabled, dnsSettingsImpExData.filterSecureDnsEnabled) && this.filterSecureDnsType == dnsSettingsImpExData.filterSecureDnsType && Intrinsics.m19854a(this.postQuantumCryptographyEnabled, dnsSettingsImpExData.postQuantumCryptographyEnabled) && Intrinsics.m19854a(this.useSystemDnsResolverForAutomaticDns, dnsSettingsImpExData.useSystemDnsResolverForAutomaticDns);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getBlockedResponseTtlSecs() {
        return this.blockedResponseTtlSecs;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m5015g() {
        return this.bootstrapUpstreams;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getCustomBlockingIpv4() {
        return this.customBlockingIpv4;
    }

    public int hashCode() {
        Boolean bool = this.dnsModuleEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.dnsFilteringEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.selectedServerId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        OptionalHolder<DnsServer> optionalHolder = this.selectedServer;
        int iHashCode4 = (iHashCode3 + (optionalHolder == null ? 0 : optionalHolder.hashCode())) * 31;
        List<DnsServer> list = this.customServers;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<Integer, DnsServerType> map = this.preferredServersByUser;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.fallbackUpstreamsType;
        int iHashCode7 = (iHashCode6 + (dnsFallbackUpstreamsType == null ? 0 : dnsFallbackUpstreamsType.hashCode())) * 31;
        List<String> list2 = this.fallbackUpstreams;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.bootstrapUpstreams;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.fallbackDomains;
        int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool3 = this.detectSearchDomains;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        DnsProxySettings.BlockingMode blockingMode = this.adBlockRulesBlockingMode;
        int iHashCode12 = (iHashCode11 + (blockingMode == null ? 0 : blockingMode.hashCode())) * 31;
        DnsProxySettings.BlockingMode blockingMode2 = this.hostsRulesBlockingMode;
        int iHashCode13 = (iHashCode12 + (blockingMode2 == null ? 0 : blockingMode2.hashCode())) * 31;
        Long l9 = this.requestTimeout;
        int iHashCode14 = (iHashCode13 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.blockedResponseTtlSecs;
        int iHashCode15 = (iHashCode14 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.customBlockingIpv4;
        int iHashCode16 = (iHashCode15 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customBlockingIpv6;
        int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l11 = this.dnsCacheSize;
        int iHashCode18 = (iHashCode17 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool4 = this.userFiltersEnabled;
        int iHashCode19 = (iHashCode18 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<String> list5 = this.allUserRules;
        int iHashCode20 = (iHashCode19 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.disabledUserRules;
        int iHashCode21 = (iHashCode20 + (list6 == null ? 0 : list6.hashCode())) * 31;
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.dnsBootstrapUpstreamsType;
        int iHashCode22 = (iHashCode21 + (dnsBootstrapUpstreamsType == null ? 0 : dnsBootstrapUpstreamsType.hashCode())) * 31;
        List<Tuples<DnsFilterWithMeta, String>> list7 = this.filtersWithPaths;
        int iHashCode23 = (iHashCode22 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Boolean bool5 = this.blockEch;
        int iHashCode24 = (iHashCode23 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.tryHttp3ForDoH;
        int iHashCode25 = (iHashCode24 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.enableServfailOnUpstreamsFailure;
        int iHashCode26 = (iHashCode25 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.enableFallbackForNonFallbackDomains;
        int iHashCode27 = (iHashCode26 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.enableUpstreamsValidation;
        int iHashCode28 = (iHashCode27 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        List<String> list8 = this.outboundProxyUpstreams;
        int iHashCode29 = (iHashCode28 + (list8 == null ? 0 : list8.hashCode())) * 31;
        Boolean bool10 = this.filterSecureDnsEnabled;
        int iHashCode30 = (iHashCode29 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        FilterSecureDnsType filterSecureDnsType = this.filterSecureDnsType;
        int iHashCode31 = (iHashCode30 + (filterSecureDnsType == null ? 0 : filterSecureDnsType.hashCode())) * 31;
        Boolean bool11 = this.postQuantumCryptographyEnabled;
        int iHashCode32 = (iHashCode31 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.useSystemDnsResolverForAutomaticDns;
        return iHashCode32 + (bool12 != null ? bool12.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getCustomBlockingIpv6() {
        return this.customBlockingIpv6;
    }

    /* JADX INFO: renamed from: j */
    public final List<DnsServer> m5018j() {
        return this.customServers;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getDetectSearchDomains() {
        return this.detectSearchDomains;
    }

    /* JADX INFO: renamed from: l */
    public final List<String> m5020l() {
        return this.disabledUserRules;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final DnsBootstrapUpstreamsType getDnsBootstrapUpstreamsType() {
        return this.dnsBootstrapUpstreamsType;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getDnsCacheSize() {
        return this.dnsCacheSize;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getDnsFilteringEnabled() {
        return this.dnsFilteringEnabled;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getDnsModuleEnabled() {
        return this.dnsModuleEnabled;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getEnableFallbackForNonFallbackDomains() {
        return this.enableFallbackForNonFallbackDomains;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Boolean getEnableServfailOnUpstreamsFailure() {
        return this.enableServfailOnUpstreamsFailure;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getEnableUpstreamsValidation() {
        return this.enableUpstreamsValidation;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.DnsModuleEnabled.getIdentifier(), this.dnsModuleEnabled);
        view.mo10246l(DataKey.DnsFilteringEnabled.getIdentifier(), this.dnsFilteringEnabled);
        view.mo10241g(DataKey.SelectedServerId.getIdentifier(), this.selectedServerId);
        Map<Integer, DnsServerType> map = this.preferredServersByUser;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(String.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m21982d(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), ((DnsServerType) entry2.getValue()).name());
            }
            view.mo10248n(DataKey.PreferredServersByUser.getIdentifier(), new PrimitiveValueMapSerializer(linkedHashMap2));
        }
        view.mo10246l(DataKey.DetectSearchDomains.getIdentifier(), this.detectSearchDomains);
        view.mo10237c(DataKey.RequestTimeout.getIdentifier(), this.requestTimeout);
        view.mo10237c(DataKey.BlockedResponseTtlSecs.getIdentifier(), this.blockedResponseTtlSecs);
        view.mo10236b(DataKey.CustomBlockingIpv4.getIdentifier(), this.customBlockingIpv4);
        view.mo10236b(DataKey.CustomBlockingIpv6.getIdentifier(), this.customBlockingIpv6);
        view.mo10237c(DataKey.DnsCacheSize.getIdentifier(), this.dnsCacheSize);
        view.mo10246l(DataKey.DnsUserFiltersEnabled.getIdentifier(), this.userFiltersEnabled);
        view.mo10246l(DataKey.DnsBlockEch.getIdentifier(), this.blockEch);
        view.mo10246l(DataKey.DnsTryHttp3ForDoH.getIdentifier(), this.tryHttp3ForDoH);
        view.mo10246l(DataKey.DnsEnableServfailOnUpstreamsFailure.getIdentifier(), this.enableServfailOnUpstreamsFailure);
        view.mo10246l(DataKey.DnsEnableFallbackForNonFallbackDomains.getIdentifier(), this.enableFallbackForNonFallbackDomains);
        view.mo10246l(DataKey.DnsEnableUpstreamsValidation.getIdentifier(), this.enableUpstreamsValidation);
        view.mo10246l(DataKey.FilterSecureDnsEnabled.getIdentifier(), this.filterSecureDnsEnabled);
        view.mo10246l(DataKey.PostQuantumCryptographyEnabled.getIdentifier(), this.postQuantumCryptographyEnabled);
        view.mo10246l(DataKey.UseSystemDnsResolverForAutomaticDns.getIdentifier(), this.useSystemDnsResolverForAutomaticDns);
        List<DnsServer> list = this.customServers;
        if (list != null) {
            view.mo10247m(DataKey.CustomServers.getIdentifier(), list);
        }
        DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.fallbackUpstreamsType;
        if (dnsFallbackUpstreamsType != null) {
            view.mo10236b(DataKey.FallbackUpstreamsType.getIdentifier(), dnsFallbackUpstreamsType.name());
        }
        DnsProxySettings.BlockingMode blockingMode = this.adBlockRulesBlockingMode;
        if (blockingMode != null) {
            view.mo10236b(DataKey.AdBlockRulesBlockingMode.getIdentifier(), blockingMode.name());
        }
        DnsProxySettings.BlockingMode blockingMode2 = this.hostsRulesBlockingMode;
        if (blockingMode2 != null) {
            view.mo10236b(DataKey.HostsRulesBlockingMode.getIdentifier(), blockingMode2.name());
        }
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.dnsBootstrapUpstreamsType;
        if (dnsBootstrapUpstreamsType != null) {
            view.mo10236b(DataKey.DnsBootstrapUpstreamsType.getIdentifier(), dnsBootstrapUpstreamsType.name());
        }
        FilterSecureDnsType filterSecureDnsType = this.filterSecureDnsType;
        if (filterSecureDnsType != null) {
            view.mo10236b(DataKey.FilterSecureDnsType.getIdentifier(), filterSecureDnsType.name());
        }
        List<String> list2 = this.fallbackUpstreams;
        if (list2 != null) {
            view.mo10239e(DataKey.FallbackUpstreams.getIdentifier(), list2, f.f4247e);
        }
        List<String> list3 = this.bootstrapUpstreams;
        if (list3 != null) {
            view.mo10239e(DataKey.BootstrapUpstreams.getIdentifier(), list3, g.f4248e);
        }
        List<String> list4 = this.fallbackDomains;
        if (list4 != null) {
            view.mo10239e(DataKey.FallbackDomains.getIdentifier(), list4, b.f4243e);
        }
        List<String> list5 = this.allUserRules;
        if (list5 != null) {
            view.mo10239e(DataKey.DnsAllUserRules.getIdentifier(), list5, c.f4244e);
        }
        List<String> list6 = this.disabledUserRules;
        if (list6 != null) {
            view.mo10239e(DataKey.DnsDisabledUserRules.getIdentifier(), list6, d.f4245e);
        }
        List<String> list7 = this.outboundProxyUpstreams;
        if (list7 != null) {
            view.mo10239e(DataKey.OutboundProxyDnsUpstreams.getIdentifier(), list7, e.f4246e);
        }
    }

    /* JADX INFO: renamed from: t */
    public final List<String> m5028t() {
        return this.fallbackDomains;
    }

    public String toString() {
        return "DnsSettingsImpExData(dnsModuleEnabled=" + this.dnsModuleEnabled + ", dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", selectedServerId=" + this.selectedServerId + ", selectedServer=" + this.selectedServer + ", customServers=" + this.customServers + ", preferredServersByUser=" + this.preferredServersByUser + ", fallbackUpstreamsType=" + this.fallbackUpstreamsType + ", fallbackUpstreams=" + this.fallbackUpstreams + ", bootstrapUpstreams=" + this.bootstrapUpstreams + ", fallbackDomains=" + this.fallbackDomains + ", detectSearchDomains=" + this.detectSearchDomains + ", adBlockRulesBlockingMode=" + this.adBlockRulesBlockingMode + ", hostsRulesBlockingMode=" + this.hostsRulesBlockingMode + ", requestTimeout=" + this.requestTimeout + ", blockedResponseTtlSecs=" + this.blockedResponseTtlSecs + ", customBlockingIpv4=" + this.customBlockingIpv4 + ", customBlockingIpv6=" + this.customBlockingIpv6 + ", dnsCacheSize=" + this.dnsCacheSize + ", userFiltersEnabled=" + this.userFiltersEnabled + ", allUserRules=" + this.allUserRules + ", disabledUserRules=" + this.disabledUserRules + ", dnsBootstrapUpstreamsType=" + this.dnsBootstrapUpstreamsType + ", filtersWithPaths=" + this.filtersWithPaths + ", blockEch=" + this.blockEch + ", tryHttp3ForDoH=" + this.tryHttp3ForDoH + ", enableServfailOnUpstreamsFailure=" + this.enableServfailOnUpstreamsFailure + ", enableFallbackForNonFallbackDomains=" + this.enableFallbackForNonFallbackDomains + ", enableUpstreamsValidation=" + this.enableUpstreamsValidation + ", outboundProxyUpstreams=" + this.outboundProxyUpstreams + ", filterSecureDnsEnabled=" + this.filterSecureDnsEnabled + ", filterSecureDnsType=" + this.filterSecureDnsType + ", postQuantumCryptographyEnabled=" + this.postQuantumCryptographyEnabled + ", useSystemDnsResolverForAutomaticDns=" + this.useSystemDnsResolverForAutomaticDns + ")";
    }

    /* JADX INFO: renamed from: u */
    public final List<String> m5029u() {
        return this.fallbackUpstreams;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final DnsFallbackUpstreamsType getFallbackUpstreamsType() {
        return this.fallbackUpstreamsType;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Boolean getFilterSecureDnsEnabled() {
        return this.filterSecureDnsEnabled;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final FilterSecureDnsType getFilterSecureDnsType() {
        return this.filterSecureDnsType;
    }

    /* JADX INFO: renamed from: y */
    public final List<Tuples<DnsFilterWithMeta, String>> m5033y() {
        return this.filtersWithPaths;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final DnsProxySettings.BlockingMode getHostsRulesBlockingMode() {
        return this.hostsRulesBlockingMode;
    }
}
