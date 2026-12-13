package p190T;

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
import p026C5.OptionalHolder;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p110L.DataKey;
import p234X3.JsonSerializable2;
import p280b4.PrimitiveValueMapSerializer;
import p291c4.SerializedJsonView;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.MapsJVM;
import p427o1.DnsFilterWithMeta;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bB\b\u0086\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u00019B¡\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u001c\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108Jì\u0003\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u001e\b\u0002\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010N\u0012\u0004\bQ\u0010R\u001a\u0004\bO\u0010PR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bI\u0010UR%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bH\u0010T\u001a\u0004\b^\u0010UR\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bE\u0010T\u001a\u0004\b_\u0010UR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b`\u0010T\u001a\u0004\ba\u0010UR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010D\u001a\u0004\bM\u0010FR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\ba\u0010d\u001a\u0004\bg\u0010fR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b^\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\\\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010<R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bo\u0010m\u001a\u0004\bG\u0010<R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bp\u0010h\u001a\u0004\bZ\u0010jR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bg\u0010D\u001a\u0004\bq\u0010FR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\br\u0010T\u001a\u0004\bs\u0010UR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bt\u0010T\u001a\u0004\bS\u0010UR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bX\u0010u\u001a\u0004\bV\u0010vR-\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u00110$\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bi\u0010T\u001a\u0004\bp\u0010UR\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bC\u0010FR\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bw\u0010FR\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bw\u0010D\u001a\u0004\bb\u0010FR\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bx\u0010D\u001a\u0004\b`\u0010FR\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u0010D\u001a\u0004\bc\u0010FR\u001f\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\by\u0010T\u001a\u0004\br\u0010UR\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bz\u0010D\u001a\u0004\bl\u0010FR\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\bo\u0010}R\u0019\u00100\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b~\u0010D\u001a\u0004\bt\u0010FR\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u007f\u0010D\u001a\u0004\bx\u0010F¨\u0006\u0081\u0001"}, m34209d2 = {"LT/c;", "LX3/b;", "", "dnsModuleEnabled", "dnsFilteringEnabled", "", "selectedServerId", "LC5/b;", "LI3/b;", "selectedServer", "", "customServers", "", "LI3/c;", "preferredServersByUser", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "fallbackUpstreamsType", "", "fallbackUpstreams", "bootstrapUpstreams", "fallbackDomains", "detectSearchDomains", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "adBlockRulesBlockingMode", "hostsRulesBlockingMode", "", "requestTimeout", "blockedResponseTtlSecs", "customBlockingIpv4", "customBlockingIpv6", "dnsCacheSize", "userFiltersEnabled", "allUserRules", "disabledUserRules", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "dnsBootstrapUpstreamsType", "Le7/n;", "Lo1/b;", "filtersWithPaths", "blockEch", "tryHttp3ForDoH", "enableServfailOnUpstreamsFailure", "enableFallbackForNonFallbackDomains", "enableUpstreamsValidation", "outboundProxyUpstreams", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "filterSecureDnsType", "postQuantumCryptographyEnabled", "useSystemDnsResolverForAutomaticDns", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;LC5/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;LC5/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)LT/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "p", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "o", "j", "Ljava/lang/Integer;", "F", "()Ljava/lang/Integer;", "k", "LC5/b;", "E", "()LC5/b;", "getSelectedServer$annotations", "()V", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "Ljava/util/Map;", "C", "()Ljava/util/Map;", "n", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "v", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "u", "g", "q", "t", "r", "s", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "c", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "z", "Ljava/lang/Long;", "D", "()Ljava/lang/Long;", "f", "w", "Ljava/lang/String;", "h", "x", "y", "I", "A", DateTokenConverter.CONVERTER_KEY, "B", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "G", "H", "J", "K", "L", "Lcom/adguard/android/storage/FilterSecureDnsType;", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "M", "N", "O", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: T.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LT/c$a;", "", "<init>", "()V", "LT/c;", "a", "()LT/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DnsSettingsImpExData m11164a() {
            return new DnsSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: T.c$b */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f9674e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11165a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11165a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T.c$c */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f9675e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11166a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11166a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T.c$d */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f9676e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11167a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11167a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T.c$e */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f9677e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11168a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11168a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T.c$f */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f9678e = new f();

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11169a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11169a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T.c$g */
    /* JADX INFO: compiled from: DnsSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f9679e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m11170a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m11170a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DnsSettingsImpExData(Boolean bool, Boolean bool2, Integer num, OptionalHolder<DnsServer> optionalHolder, List<? extends DnsServer> list, Map<Integer, ? extends DnsServerType> map, DnsFallbackUpstreamsType dnsFallbackUpstreamsType, List<String> list2, List<String> list3, List<String> list4, Boolean bool3, DnsProxySettings.BlockingMode blockingMode, DnsProxySettings.BlockingMode blockingMode2, Long l10, Long l11, String str, String str2, Long l12, Boolean bool4, List<String> list5, List<String> list6, DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<Tuples<DnsFilterWithMeta, String>> list7, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, List<String> list8, Boolean bool10, FilterSecureDnsType filterSecureDnsType, Boolean bool11, Boolean bool12) {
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
        this.requestTimeout = l10;
        this.blockedResponseTtlSecs = l11;
        this.customBlockingIpv4 = str;
        this.customBlockingIpv6 = str2;
        this.dnsCacheSize = l12;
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
    public final List<String> m11130A() {
        return this.outboundProxyUpstreams;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Boolean getPostQuantumCryptographyEnabled() {
        return this.postQuantumCryptographyEnabled;
    }

    /* JADX INFO: renamed from: C */
    public final Map<Integer, DnsServerType> m11132C() {
        return this.preferredServersByUser;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Long getRequestTimeout() {
        return this.requestTimeout;
    }

    /* JADX INFO: renamed from: E */
    public final OptionalHolder<DnsServer> m11134E() {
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
    public final DnsSettingsImpExData m11139a(Boolean dnsModuleEnabled, Boolean dnsFilteringEnabled, Integer selectedServerId, OptionalHolder<DnsServer> selectedServer, List<? extends DnsServer> customServers, Map<Integer, ? extends DnsServerType> preferredServersByUser, DnsFallbackUpstreamsType fallbackUpstreamsType, List<String> fallbackUpstreams, List<String> bootstrapUpstreams, List<String> fallbackDomains, Boolean detectSearchDomains, DnsProxySettings.BlockingMode adBlockRulesBlockingMode, DnsProxySettings.BlockingMode hostsRulesBlockingMode, Long requestTimeout, Long blockedResponseTtlSecs, String customBlockingIpv4, String customBlockingIpv6, Long dnsCacheSize, Boolean userFiltersEnabled, List<String> allUserRules, List<String> disabledUserRules, DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<Tuples<DnsFilterWithMeta, String>> filtersWithPaths, Boolean blockEch, Boolean tryHttp3ForDoH, Boolean enableServfailOnUpstreamsFailure, Boolean enableFallbackForNonFallbackDomains, Boolean enableUpstreamsValidation, List<String> outboundProxyUpstreams, Boolean filterSecureDnsEnabled, FilterSecureDnsType filterSecureDnsType, Boolean postQuantumCryptographyEnabled, Boolean useSystemDnsResolverForAutomaticDns) {
        return new DnsSettingsImpExData(dnsModuleEnabled, dnsFilteringEnabled, selectedServerId, selectedServer, customServers, preferredServersByUser, fallbackUpstreamsType, fallbackUpstreams, bootstrapUpstreams, fallbackDomains, detectSearchDomains, adBlockRulesBlockingMode, hostsRulesBlockingMode, requestTimeout, blockedResponseTtlSecs, customBlockingIpv4, customBlockingIpv6, dnsCacheSize, userFiltersEnabled, allUserRules, disabledUserRules, dnsBootstrapUpstreamsType, filtersWithPaths, blockEch, tryHttp3ForDoH, enableServfailOnUpstreamsFailure, enableFallbackForNonFallbackDomains, enableUpstreamsValidation, outboundProxyUpstreams, filterSecureDnsEnabled, filterSecureDnsType, postQuantumCryptographyEnabled, useSystemDnsResolverForAutomaticDns);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DnsProxySettings.BlockingMode getAdBlockRulesBlockingMode() {
        return this.adBlockRulesBlockingMode;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m11141d() {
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
        return Intrinsics3.m34262b(this.dnsModuleEnabled, dnsSettingsImpExData.dnsModuleEnabled) && Intrinsics3.m34262b(this.dnsFilteringEnabled, dnsSettingsImpExData.dnsFilteringEnabled) && Intrinsics3.m34262b(this.selectedServerId, dnsSettingsImpExData.selectedServerId) && Intrinsics3.m34262b(this.selectedServer, dnsSettingsImpExData.selectedServer) && Intrinsics3.m34262b(this.customServers, dnsSettingsImpExData.customServers) && Intrinsics3.m34262b(this.preferredServersByUser, dnsSettingsImpExData.preferredServersByUser) && this.fallbackUpstreamsType == dnsSettingsImpExData.fallbackUpstreamsType && Intrinsics3.m34262b(this.fallbackUpstreams, dnsSettingsImpExData.fallbackUpstreams) && Intrinsics3.m34262b(this.bootstrapUpstreams, dnsSettingsImpExData.bootstrapUpstreams) && Intrinsics3.m34262b(this.fallbackDomains, dnsSettingsImpExData.fallbackDomains) && Intrinsics3.m34262b(this.detectSearchDomains, dnsSettingsImpExData.detectSearchDomains) && this.adBlockRulesBlockingMode == dnsSettingsImpExData.adBlockRulesBlockingMode && this.hostsRulesBlockingMode == dnsSettingsImpExData.hostsRulesBlockingMode && Intrinsics3.m34262b(this.requestTimeout, dnsSettingsImpExData.requestTimeout) && Intrinsics3.m34262b(this.blockedResponseTtlSecs, dnsSettingsImpExData.blockedResponseTtlSecs) && Intrinsics3.m34262b(this.customBlockingIpv4, dnsSettingsImpExData.customBlockingIpv4) && Intrinsics3.m34262b(this.customBlockingIpv6, dnsSettingsImpExData.customBlockingIpv6) && Intrinsics3.m34262b(this.dnsCacheSize, dnsSettingsImpExData.dnsCacheSize) && Intrinsics3.m34262b(this.userFiltersEnabled, dnsSettingsImpExData.userFiltersEnabled) && Intrinsics3.m34262b(this.allUserRules, dnsSettingsImpExData.allUserRules) && Intrinsics3.m34262b(this.disabledUserRules, dnsSettingsImpExData.disabledUserRules) && this.dnsBootstrapUpstreamsType == dnsSettingsImpExData.dnsBootstrapUpstreamsType && Intrinsics3.m34262b(this.filtersWithPaths, dnsSettingsImpExData.filtersWithPaths) && Intrinsics3.m34262b(this.blockEch, dnsSettingsImpExData.blockEch) && Intrinsics3.m34262b(this.tryHttp3ForDoH, dnsSettingsImpExData.tryHttp3ForDoH) && Intrinsics3.m34262b(this.enableServfailOnUpstreamsFailure, dnsSettingsImpExData.enableServfailOnUpstreamsFailure) && Intrinsics3.m34262b(this.enableFallbackForNonFallbackDomains, dnsSettingsImpExData.enableFallbackForNonFallbackDomains) && Intrinsics3.m34262b(this.enableUpstreamsValidation, dnsSettingsImpExData.enableUpstreamsValidation) && Intrinsics3.m34262b(this.outboundProxyUpstreams, dnsSettingsImpExData.outboundProxyUpstreams) && Intrinsics3.m34262b(this.filterSecureDnsEnabled, dnsSettingsImpExData.filterSecureDnsEnabled) && this.filterSecureDnsType == dnsSettingsImpExData.filterSecureDnsType && Intrinsics3.m34262b(this.postQuantumCryptographyEnabled, dnsSettingsImpExData.postQuantumCryptographyEnabled) && Intrinsics3.m34262b(this.useSystemDnsResolverForAutomaticDns, dnsSettingsImpExData.useSystemDnsResolverForAutomaticDns);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getBlockedResponseTtlSecs() {
        return this.blockedResponseTtlSecs;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m11144g() {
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
        Long l10 = this.requestTimeout;
        int iHashCode14 = (iHashCode13 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.blockedResponseTtlSecs;
        int iHashCode15 = (iHashCode14 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.customBlockingIpv4;
        int iHashCode16 = (iHashCode15 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customBlockingIpv6;
        int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l12 = this.dnsCacheSize;
        int iHashCode18 = (iHashCode17 + (l12 == null ? 0 : l12.hashCode())) * 31;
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
    public final List<DnsServer> m11147j() {
        return this.customServers;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getDetectSearchDomains() {
        return this.detectSearchDomains;
    }

    /* JADX INFO: renamed from: l */
    public final List<String> m11149l() {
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

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.DnsModuleEnabled.getIdentifier(), this.dnsModuleEnabled);
        view.mo14007o(DataKey.DnsFilteringEnabled.getIdentifier(), this.dnsFilteringEnabled);
        view.mo14002j(DataKey.SelectedServerId.getIdentifier(), this.selectedServerId);
        Map<Integer, DnsServerType> map = this.preferredServersByUser;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(String.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m28274d(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), ((DnsServerType) entry2.getValue()).name());
            }
            view.mo13995c(DataKey.PreferredServersByUser.getIdentifier(), new PrimitiveValueMapSerializer(linkedHashMap2));
        }
        view.mo14007o(DataKey.DetectSearchDomains.getIdentifier(), this.detectSearchDomains);
        view.mo13998f(DataKey.RequestTimeout.getIdentifier(), this.requestTimeout);
        view.mo13998f(DataKey.BlockedResponseTtlSecs.getIdentifier(), this.blockedResponseTtlSecs);
        view.mo13997e(DataKey.CustomBlockingIpv4.getIdentifier(), this.customBlockingIpv4);
        view.mo13997e(DataKey.CustomBlockingIpv6.getIdentifier(), this.customBlockingIpv6);
        view.mo13998f(DataKey.DnsCacheSize.getIdentifier(), this.dnsCacheSize);
        view.mo14007o(DataKey.DnsUserFiltersEnabled.getIdentifier(), this.userFiltersEnabled);
        view.mo14007o(DataKey.DnsBlockEch.getIdentifier(), this.blockEch);
        view.mo14007o(DataKey.DnsTryHttp3ForDoH.getIdentifier(), this.tryHttp3ForDoH);
        view.mo14007o(DataKey.DnsEnableServfailOnUpstreamsFailure.getIdentifier(), this.enableServfailOnUpstreamsFailure);
        view.mo14007o(DataKey.DnsEnableFallbackForNonFallbackDomains.getIdentifier(), this.enableFallbackForNonFallbackDomains);
        view.mo14007o(DataKey.DnsEnableUpstreamsValidation.getIdentifier(), this.enableUpstreamsValidation);
        view.mo14007o(DataKey.FilterSecureDnsEnabled.getIdentifier(), this.filterSecureDnsEnabled);
        view.mo14007o(DataKey.PostQuantumCryptographyEnabled.getIdentifier(), this.postQuantumCryptographyEnabled);
        view.mo14007o(DataKey.UseSystemDnsResolverForAutomaticDns.getIdentifier(), this.useSystemDnsResolverForAutomaticDns);
        List<DnsServer> list = this.customServers;
        if (list != null) {
            view.mo14008p(DataKey.CustomServers.getIdentifier(), list);
        }
        DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.fallbackUpstreamsType;
        if (dnsFallbackUpstreamsType != null) {
            view.mo13997e(DataKey.FallbackUpstreamsType.getIdentifier(), dnsFallbackUpstreamsType.name());
        }
        DnsProxySettings.BlockingMode blockingMode = this.adBlockRulesBlockingMode;
        if (blockingMode != null) {
            view.mo13997e(DataKey.AdBlockRulesBlockingMode.getIdentifier(), blockingMode.name());
        }
        DnsProxySettings.BlockingMode blockingMode2 = this.hostsRulesBlockingMode;
        if (blockingMode2 != null) {
            view.mo13997e(DataKey.HostsRulesBlockingMode.getIdentifier(), blockingMode2.name());
        }
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.dnsBootstrapUpstreamsType;
        if (dnsBootstrapUpstreamsType != null) {
            view.mo13997e(DataKey.DnsBootstrapUpstreamsType.getIdentifier(), dnsBootstrapUpstreamsType.name());
        }
        FilterSecureDnsType filterSecureDnsType = this.filterSecureDnsType;
        if (filterSecureDnsType != null) {
            view.mo13997e(DataKey.FilterSecureDnsType.getIdentifier(), filterSecureDnsType.name());
        }
        List<String> list2 = this.fallbackUpstreams;
        if (list2 != null) {
            view.mo14000h(DataKey.FallbackUpstreams.getIdentifier(), list2, f.f9678e);
        }
        List<String> list3 = this.bootstrapUpstreams;
        if (list3 != null) {
            view.mo14000h(DataKey.BootstrapUpstreams.getIdentifier(), list3, g.f9679e);
        }
        List<String> list4 = this.fallbackDomains;
        if (list4 != null) {
            view.mo14000h(DataKey.FallbackDomains.getIdentifier(), list4, b.f9674e);
        }
        List<String> list5 = this.allUserRules;
        if (list5 != null) {
            view.mo14000h(DataKey.DnsAllUserRules.getIdentifier(), list5, c.f9675e);
        }
        List<String> list6 = this.disabledUserRules;
        if (list6 != null) {
            view.mo14000h(DataKey.DnsDisabledUserRules.getIdentifier(), list6, d.f9676e);
        }
        List<String> list7 = this.outboundProxyUpstreams;
        if (list7 != null) {
            view.mo14000h(DataKey.OutboundProxyDnsUpstreams.getIdentifier(), list7, e.f9677e);
        }
    }

    /* JADX INFO: renamed from: t */
    public final List<String> m11157t() {
        return this.fallbackDomains;
    }

    public String toString() {
        return "DnsSettingsImpExData(dnsModuleEnabled=" + this.dnsModuleEnabled + ", dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", selectedServerId=" + this.selectedServerId + ", selectedServer=" + this.selectedServer + ", customServers=" + this.customServers + ", preferredServersByUser=" + this.preferredServersByUser + ", fallbackUpstreamsType=" + this.fallbackUpstreamsType + ", fallbackUpstreams=" + this.fallbackUpstreams + ", bootstrapUpstreams=" + this.bootstrapUpstreams + ", fallbackDomains=" + this.fallbackDomains + ", detectSearchDomains=" + this.detectSearchDomains + ", adBlockRulesBlockingMode=" + this.adBlockRulesBlockingMode + ", hostsRulesBlockingMode=" + this.hostsRulesBlockingMode + ", requestTimeout=" + this.requestTimeout + ", blockedResponseTtlSecs=" + this.blockedResponseTtlSecs + ", customBlockingIpv4=" + this.customBlockingIpv4 + ", customBlockingIpv6=" + this.customBlockingIpv6 + ", dnsCacheSize=" + this.dnsCacheSize + ", userFiltersEnabled=" + this.userFiltersEnabled + ", allUserRules=" + this.allUserRules + ", disabledUserRules=" + this.disabledUserRules + ", dnsBootstrapUpstreamsType=" + this.dnsBootstrapUpstreamsType + ", filtersWithPaths=" + this.filtersWithPaths + ", blockEch=" + this.blockEch + ", tryHttp3ForDoH=" + this.tryHttp3ForDoH + ", enableServfailOnUpstreamsFailure=" + this.enableServfailOnUpstreamsFailure + ", enableFallbackForNonFallbackDomains=" + this.enableFallbackForNonFallbackDomains + ", enableUpstreamsValidation=" + this.enableUpstreamsValidation + ", outboundProxyUpstreams=" + this.outboundProxyUpstreams + ", filterSecureDnsEnabled=" + this.filterSecureDnsEnabled + ", filterSecureDnsType=" + this.filterSecureDnsType + ", postQuantumCryptographyEnabled=" + this.postQuantumCryptographyEnabled + ", useSystemDnsResolverForAutomaticDns=" + this.useSystemDnsResolverForAutomaticDns + ")";
    }

    /* JADX INFO: renamed from: u */
    public final List<String> m11158u() {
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
    public final List<Tuples<DnsFilterWithMeta, String>> m11162y() {
        return this.filtersWithPaths;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final DnsProxySettings.BlockingMode getHostsRulesBlockingMode() {
        return this.hostsRulesBlockingMode;
    }
}
