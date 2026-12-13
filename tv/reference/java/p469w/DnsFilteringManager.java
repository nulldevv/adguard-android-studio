package p469w;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import java.util.List;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p135P.DnsSettingsImpexParamsProvider;
import p311g1.DnsFilterWithMeta;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w.b, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003NJEJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d2\u0006\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\rH&¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH&¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0003H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100R\u001c\u00105\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00108\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001e\u0010=\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010?R\u001c\u0010G\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u00102\"\u0004\bF\u00104R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010?R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010?R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020(0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010?¨\u0006O"}, m19802d2 = {"Lw/b;", "LP/d;", "", "", "rule", "Lm6/E;", "t", "(Ljava/lang/String;)V", "j0", "D", "H", "Lg1/b;", "filterWithMeta", "", "enabled", "F1", "(Lg1/b;Z)V", "LL2/b;", "server", "k1", "(LL2/b;)LL2/b;", "", "id", "r1", "(I)V", "R0", "(LL2/b;)Z", "skipVpnInterfaces", "useFallbackDns", "", "E1", "(ZZ)Ljava/util/List;", "ipv6FilteringEnabled", "httpsFilteringEnabled", "http3FilteringEnabled", "Lw/b$d;", "O1", "(ZZZ)Lw/b$d;", "u0", "(I)Lg1/b;", "LL2/a;", "i1", "(LL2/b;)LL2/a;", Action.NAME_ATTRIBUTE, "H0", "(Ljava/lang/String;)LL2/b;", "Lw/b$c;", "I", "()Lw/b$c;", "R", "()Z", "W0", "(Z)V", "dnsModuleEnabled", "l0", "setDnsFilteringEnabled", "dnsFilteringEnabled", "g1", "()LL2/b;", "G0", "(LL2/b;)V", "selectedServer", "L", "()Ljava/util/List;", "setCustomServers", "(Ljava/util/List;)V", "customServers", "M0", "filtersWithMeta", DateTokenConverter.CONVERTER_KEY, "U", "userFiltersEnabled", "a", "allUserRules", "c", "disabledUserRules", "p0", "providers", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DnsFilteringManager extends DnsSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: w.b$a */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ List m25508a(DnsFilteringManager dnsFilteringManager, boolean z9, boolean z10, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSystemUpstreams");
            }
            if ((i9 & 2) != 0) {
                z10 = true;
            }
            return dnsFilteringManager.mo25483E1(z9, z10);
        }
    }

    /* JADX INFO: renamed from: w.b$b */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m19802d2 = {"Lw/b$b;", "", "a", "Lw/b$b$a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: w.b$b$a, reason: from toString */
        /* JADX INFO: compiled from: DnsFilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lw/b$b$a;", "Lw/b$b;", "", Action.NAME_ATTRIBUTE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class FromResource implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String name;

            public FromResource(String name) {
                Intrinsics.m19859f(name, "name");
                this.name = name;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FromResource) && Intrinsics.m19854a(this.name, ((FromResource) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "FromResource(name=" + this.name + ")";
            }
        }
    }

    /* JADX INFO: renamed from: w.b$c, reason: from toString */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lw/b$c;", "", "", "", "systemUpstreams", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreams;

        public ParamsForNetworkEnvironment(List<String> systemUpstreams) {
            Intrinsics.m19859f(systemUpstreams, "systemUpstreams");
            this.systemUpstreams = systemUpstreams;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m25510a() {
            return this.systemUpstreams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics.m19854a(this.systemUpstreams, ((ParamsForNetworkEnvironment) other).systemUpstreams);
        }

        public int hashCode() {
            return this.systemUpstreams.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(systemUpstreams=" + this.systemUpstreams + ")";
        }
    }

    /* JADX INFO: renamed from: w.b$d, reason: from toString */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b8\u00109R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u00104\u001a\u0004\bA\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\bD\u0010=R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bF\u00109R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u00109R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u0010=R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b3\u0010MR\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bN\u0010L\u001a\u0004\bO\u0010MR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u00104\u001a\u0004\bK\u00106R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u00104\u001a\u0004\b@\u00106R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u00106R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bB\u00109R\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bA\u0010U\u001a\u0004\bE\u0010,R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u0010U\u001a\u0004\bG\u0010,R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bN\u00109R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\b:\u00106R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u00104\u001a\u0004\bW\u00106R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u00104\u001a\u0004\bT\u00106R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u00104\u001a\u0004\bP\u00106R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bQ\u00106R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bY\u0010;\u001a\u0004\bY\u0010=R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b8\u0010;\u001a\u0004\bI\u0010=R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bZ\u0010;\u001a\u0004\b[\u0010=R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b[\u0010;\u001a\u0004\bZ\u0010=R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u00104\u001a\u0004\bV\u00106R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b<\u0010\\\u001a\u0004\bX\u0010]R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bR\u00106R\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00104\u001a\u0004\b>\u00106¨\u0006^"}, m19802d2 = {"Lw/b$d;", "", "", "automaticDns", "", "requestTimeout", "", "", "upstreams", "bootstrapUpstreams", "fallbackDisabled", "fallbackUpstreams", "fallbackDomains", "waitTimeForDNS64", "maxTriesForDNS64", "Lcom/adguard/dnslibs/proxy/FilterParams;", "filterParams", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "adblockRulesBlockingMode", "hostsRulesBlockingMode", "detectSearchDomains", "blockIPv6", "isIPv6Available", "blockedResponseTtlSecs", "customBlockingIpv4", "customBlockingIpv6", "dnsCacheSize", "blockEch", "tryHttp3ForDoH", "enableServfailOnUpstreamsFailure", "enableFallbackForNonFallbackDomains", "enableParallelUpstreamQueries", "outboundProxyUpstreams", "defaultUpstreams", "systemUpstreamsWithoutVpnInterfaces", "systemUpstreamsWithVpnInterfaces", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "filterSecureDnsType", "enablePostQuantumCryptography", "blockH3Alpn", "<init>", "(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "J", "z", "()J", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "g", "e", "q", "f", "s", "r", "h", "E", IntegerTokenConverter.CONVERTER_KEY, "x", "j", "t", "k", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "l", "w", "m", "n", "o", "F", "p", "Ljava/lang/String;", "u", "C", "v", "y", "A", "B", "Lcom/adguard/android/storage/FilterSecureDnsType;", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreamsWithoutVpnInterfaces;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreamsWithVpnInterfaces;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final boolean filterSecureDnsEnabled;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        public final FilterSecureDnsType filterSecureDnsType;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
        public final boolean enablePostQuantumCryptography;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
        public final boolean blockH3Alpn;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean automaticDns;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long requestTimeout;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> upstreams;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> bootstrapUpstreams;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean fallbackDisabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<String> fallbackUpstreams;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final List<String> fallbackDomains;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final long waitTimeForDNS64;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long maxTriesForDNS64;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final List<FilterParams> filterParams;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final DnsProxySettings.BlockingMode adblockRulesBlockingMode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final DnsProxySettings.BlockingMode hostsRulesBlockingMode;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean detectSearchDomains;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean blockIPv6;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean isIPv6Available;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final long blockedResponseTtlSecs;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv4;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv6;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final long dnsCacheSize;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean blockEch;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        public final boolean tryHttp3ForDoH;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
        public final boolean enableServfailOnUpstreamsFailure;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
        public final boolean enableFallbackForNonFallbackDomains;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
        public final boolean enableParallelUpstreamQueries;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
        public final List<String> outboundProxyUpstreams;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
        public final List<String> defaultUpstreams;

        /* JADX WARN: Multi-variable type inference failed */
        public ParamsForProtection(boolean z9, long j9, List<String> list, List<String> list2, boolean z10, List<String> list3, List<String> fallbackDomains, long j10, long j11, List<? extends FilterParams> filterParams, DnsProxySettings.BlockingMode adblockRulesBlockingMode, DnsProxySettings.BlockingMode hostsRulesBlockingMode, boolean z11, boolean z12, boolean z13, long j12, String customBlockingIpv4, String customBlockingIpv6, long j13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, List<String> outboundProxyUpstreams, List<String> defaultUpstreams, List<String> systemUpstreamsWithoutVpnInterfaces, List<String> systemUpstreamsWithVpnInterfaces, boolean z19, FilterSecureDnsType filterSecureDnsType, boolean z20, boolean z21) {
            Intrinsics.m19859f(fallbackDomains, "fallbackDomains");
            Intrinsics.m19859f(filterParams, "filterParams");
            Intrinsics.m19859f(adblockRulesBlockingMode, "adblockRulesBlockingMode");
            Intrinsics.m19859f(hostsRulesBlockingMode, "hostsRulesBlockingMode");
            Intrinsics.m19859f(customBlockingIpv4, "customBlockingIpv4");
            Intrinsics.m19859f(customBlockingIpv6, "customBlockingIpv6");
            Intrinsics.m19859f(outboundProxyUpstreams, "outboundProxyUpstreams");
            Intrinsics.m19859f(defaultUpstreams, "defaultUpstreams");
            Intrinsics.m19859f(systemUpstreamsWithoutVpnInterfaces, "systemUpstreamsWithoutVpnInterfaces");
            Intrinsics.m19859f(systemUpstreamsWithVpnInterfaces, "systemUpstreamsWithVpnInterfaces");
            Intrinsics.m19859f(filterSecureDnsType, "filterSecureDnsType");
            this.automaticDns = z9;
            this.requestTimeout = j9;
            this.upstreams = list;
            this.bootstrapUpstreams = list2;
            this.fallbackDisabled = z10;
            this.fallbackUpstreams = list3;
            this.fallbackDomains = fallbackDomains;
            this.waitTimeForDNS64 = j10;
            this.maxTriesForDNS64 = j11;
            this.filterParams = filterParams;
            this.adblockRulesBlockingMode = adblockRulesBlockingMode;
            this.hostsRulesBlockingMode = hostsRulesBlockingMode;
            this.detectSearchDomains = z11;
            this.blockIPv6 = z12;
            this.isIPv6Available = z13;
            this.blockedResponseTtlSecs = j12;
            this.customBlockingIpv4 = customBlockingIpv4;
            this.customBlockingIpv6 = customBlockingIpv6;
            this.dnsCacheSize = j13;
            this.blockEch = z14;
            this.tryHttp3ForDoH = z15;
            this.enableServfailOnUpstreamsFailure = z16;
            this.enableFallbackForNonFallbackDomains = z17;
            this.enableParallelUpstreamQueries = z18;
            this.outboundProxyUpstreams = outboundProxyUpstreams;
            this.defaultUpstreams = defaultUpstreams;
            this.systemUpstreamsWithoutVpnInterfaces = systemUpstreamsWithoutVpnInterfaces;
            this.systemUpstreamsWithVpnInterfaces = systemUpstreamsWithVpnInterfaces;
            this.filterSecureDnsEnabled = z19;
            this.filterSecureDnsType = filterSecureDnsType;
            this.enablePostQuantumCryptography = z20;
            this.blockH3Alpn = z21;
        }

        /* JADX INFO: renamed from: A */
        public final List<String> m25511A() {
            return this.systemUpstreamsWithVpnInterfaces;
        }

        /* JADX INFO: renamed from: B */
        public final List<String> m25512B() {
            return this.systemUpstreamsWithoutVpnInterfaces;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final boolean getTryHttp3ForDoH() {
            return this.tryHttp3ForDoH;
        }

        /* JADX INFO: renamed from: D */
        public final List<String> m25514D() {
            return this.upstreams;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final long getWaitTimeForDNS64() {
            return this.waitTimeForDNS64;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final boolean getIsIPv6Available() {
            return this.isIPv6Available;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsProxySettings.BlockingMode getAdblockRulesBlockingMode() {
            return this.adblockRulesBlockingMode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAutomaticDns() {
            return this.automaticDns;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBlockEch() {
            return this.blockEch;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBlockH3Alpn() {
            return this.blockH3Alpn;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getBlockIPv6() {
            return this.blockIPv6;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.automaticDns == paramsForProtection.automaticDns && this.requestTimeout == paramsForProtection.requestTimeout && Intrinsics.m19854a(this.upstreams, paramsForProtection.upstreams) && Intrinsics.m19854a(this.bootstrapUpstreams, paramsForProtection.bootstrapUpstreams) && this.fallbackDisabled == paramsForProtection.fallbackDisabled && Intrinsics.m19854a(this.fallbackUpstreams, paramsForProtection.fallbackUpstreams) && Intrinsics.m19854a(this.fallbackDomains, paramsForProtection.fallbackDomains) && this.waitTimeForDNS64 == paramsForProtection.waitTimeForDNS64 && this.maxTriesForDNS64 == paramsForProtection.maxTriesForDNS64 && Intrinsics.m19854a(this.filterParams, paramsForProtection.filterParams) && this.adblockRulesBlockingMode == paramsForProtection.adblockRulesBlockingMode && this.hostsRulesBlockingMode == paramsForProtection.hostsRulesBlockingMode && this.detectSearchDomains == paramsForProtection.detectSearchDomains && this.blockIPv6 == paramsForProtection.blockIPv6 && this.isIPv6Available == paramsForProtection.isIPv6Available && this.blockedResponseTtlSecs == paramsForProtection.blockedResponseTtlSecs && Intrinsics.m19854a(this.customBlockingIpv4, paramsForProtection.customBlockingIpv4) && Intrinsics.m19854a(this.customBlockingIpv6, paramsForProtection.customBlockingIpv6) && this.dnsCacheSize == paramsForProtection.dnsCacheSize && this.blockEch == paramsForProtection.blockEch && this.tryHttp3ForDoH == paramsForProtection.tryHttp3ForDoH && this.enableServfailOnUpstreamsFailure == paramsForProtection.enableServfailOnUpstreamsFailure && this.enableFallbackForNonFallbackDomains == paramsForProtection.enableFallbackForNonFallbackDomains && this.enableParallelUpstreamQueries == paramsForProtection.enableParallelUpstreamQueries && Intrinsics.m19854a(this.outboundProxyUpstreams, paramsForProtection.outboundProxyUpstreams) && Intrinsics.m19854a(this.defaultUpstreams, paramsForProtection.defaultUpstreams) && Intrinsics.m19854a(this.systemUpstreamsWithoutVpnInterfaces, paramsForProtection.systemUpstreamsWithoutVpnInterfaces) && Intrinsics.m19854a(this.systemUpstreamsWithVpnInterfaces, paramsForProtection.systemUpstreamsWithVpnInterfaces) && this.filterSecureDnsEnabled == paramsForProtection.filterSecureDnsEnabled && this.filterSecureDnsType == paramsForProtection.filterSecureDnsType && this.enablePostQuantumCryptography == paramsForProtection.enablePostQuantumCryptography && this.blockH3Alpn == paramsForProtection.blockH3Alpn;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getBlockedResponseTtlSecs() {
            return this.blockedResponseTtlSecs;
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m25523g() {
            return this.bootstrapUpstreams;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getCustomBlockingIpv4() {
            return this.customBlockingIpv4;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.automaticDns) * 31) + Long.hashCode(this.requestTimeout)) * 31;
            List<String> list = this.upstreams;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.bootstrapUpstreams;
            int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.fallbackDisabled)) * 31;
            List<String> list3 = this.fallbackUpstreams;
            return ((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.fallbackDomains.hashCode()) * 31) + Long.hashCode(this.waitTimeForDNS64)) * 31) + Long.hashCode(this.maxTriesForDNS64)) * 31) + this.filterParams.hashCode()) * 31) + this.adblockRulesBlockingMode.hashCode()) * 31) + this.hostsRulesBlockingMode.hashCode()) * 31) + Boolean.hashCode(this.detectSearchDomains)) * 31) + Boolean.hashCode(this.blockIPv6)) * 31) + Boolean.hashCode(this.isIPv6Available)) * 31) + Long.hashCode(this.blockedResponseTtlSecs)) * 31) + this.customBlockingIpv4.hashCode()) * 31) + this.customBlockingIpv6.hashCode()) * 31) + Long.hashCode(this.dnsCacheSize)) * 31) + Boolean.hashCode(this.blockEch)) * 31) + Boolean.hashCode(this.tryHttp3ForDoH)) * 31) + Boolean.hashCode(this.enableServfailOnUpstreamsFailure)) * 31) + Boolean.hashCode(this.enableFallbackForNonFallbackDomains)) * 31) + Boolean.hashCode(this.enableParallelUpstreamQueries)) * 31) + this.outboundProxyUpstreams.hashCode()) * 31) + this.defaultUpstreams.hashCode()) * 31) + this.systemUpstreamsWithoutVpnInterfaces.hashCode()) * 31) + this.systemUpstreamsWithVpnInterfaces.hashCode()) * 31) + Boolean.hashCode(this.filterSecureDnsEnabled)) * 31) + this.filterSecureDnsType.hashCode()) * 31) + Boolean.hashCode(this.enablePostQuantumCryptography)) * 31) + Boolean.hashCode(this.blockH3Alpn);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getCustomBlockingIpv6() {
            return this.customBlockingIpv6;
        }

        /* JADX INFO: renamed from: j */
        public final List<String> m25526j() {
            return this.defaultUpstreams;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getDetectSearchDomains() {
            return this.detectSearchDomains;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final long getDnsCacheSize() {
            return this.dnsCacheSize;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getEnableFallbackForNonFallbackDomains() {
            return this.enableFallbackForNonFallbackDomains;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getEnableParallelUpstreamQueries() {
            return this.enableParallelUpstreamQueries;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getEnablePostQuantumCryptography() {
            return this.enablePostQuantumCryptography;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getEnableServfailOnUpstreamsFailure() {
            return this.enableServfailOnUpstreamsFailure;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getFallbackDisabled() {
            return this.fallbackDisabled;
        }

        /* JADX INFO: renamed from: r */
        public final List<String> m25534r() {
            return this.fallbackDomains;
        }

        /* JADX INFO: renamed from: s */
        public final List<String> m25535s() {
            return this.fallbackUpstreams;
        }

        /* JADX INFO: renamed from: t */
        public final List<FilterParams> m25536t() {
            return this.filterParams;
        }

        public String toString() {
            return "ParamsForProtection(automaticDns=" + this.automaticDns + ", requestTimeout=" + this.requestTimeout + ", upstreams=" + this.upstreams + ", bootstrapUpstreams=" + this.bootstrapUpstreams + ", fallbackDisabled=" + this.fallbackDisabled + ", fallbackUpstreams=" + this.fallbackUpstreams + ", fallbackDomains=" + this.fallbackDomains + ", waitTimeForDNS64=" + this.waitTimeForDNS64 + ", maxTriesForDNS64=" + this.maxTriesForDNS64 + ", filterParams=" + this.filterParams + ", adblockRulesBlockingMode=" + this.adblockRulesBlockingMode + ", hostsRulesBlockingMode=" + this.hostsRulesBlockingMode + ", detectSearchDomains=" + this.detectSearchDomains + ", blockIPv6=" + this.blockIPv6 + ", isIPv6Available=" + this.isIPv6Available + ", blockedResponseTtlSecs=" + this.blockedResponseTtlSecs + ", customBlockingIpv4=" + this.customBlockingIpv4 + ", customBlockingIpv6=" + this.customBlockingIpv6 + ", dnsCacheSize=" + this.dnsCacheSize + ", blockEch=" + this.blockEch + ", tryHttp3ForDoH=" + this.tryHttp3ForDoH + ", enableServfailOnUpstreamsFailure=" + this.enableServfailOnUpstreamsFailure + ", enableFallbackForNonFallbackDomains=" + this.enableFallbackForNonFallbackDomains + ", enableParallelUpstreamQueries=" + this.enableParallelUpstreamQueries + ", outboundProxyUpstreams=" + this.outboundProxyUpstreams + ", defaultUpstreams=" + this.defaultUpstreams + ", systemUpstreamsWithoutVpnInterfaces=" + this.systemUpstreamsWithoutVpnInterfaces + ", systemUpstreamsWithVpnInterfaces=" + this.systemUpstreamsWithVpnInterfaces + ", filterSecureDnsEnabled=" + this.filterSecureDnsEnabled + ", filterSecureDnsType=" + this.filterSecureDnsType + ", enablePostQuantumCryptography=" + this.enablePostQuantumCryptography + ", blockH3Alpn=" + this.blockH3Alpn + ")";
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final boolean getFilterSecureDnsEnabled() {
            return this.filterSecureDnsEnabled;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final FilterSecureDnsType getFilterSecureDnsType() {
            return this.filterSecureDnsType;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final DnsProxySettings.BlockingMode getHostsRulesBlockingMode() {
            return this.hostsRulesBlockingMode;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final long getMaxTriesForDNS64() {
            return this.maxTriesForDNS64;
        }

        /* JADX INFO: renamed from: y */
        public final List<String> m25541y() {
            return this.outboundProxyUpstreams;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final long getRequestTimeout() {
            return this.requestTimeout;
        }
    }

    /* JADX INFO: renamed from: D */
    void mo25482D(String rule);

    /* JADX INFO: renamed from: E1 */
    List<String> mo25483E1(boolean skipVpnInterfaces, boolean useFallbackDns);

    /* JADX INFO: renamed from: F1 */
    void mo25484F1(DnsFilterWithMeta filterWithMeta, boolean enabled);

    /* JADX INFO: renamed from: G0 */
    void mo25485G0(DnsServer dnsServer);

    /* JADX INFO: renamed from: H */
    void mo25486H(String rule);

    /* JADX INFO: renamed from: H0 */
    DnsServer mo25487H0(String name);

    /* JADX INFO: renamed from: I */
    ParamsForNetworkEnvironment mo25488I();

    /* JADX INFO: renamed from: L */
    List<DnsServer> mo25489L();

    /* JADX INFO: renamed from: M0 */
    List<DnsFilterWithMeta> mo25490M0();

    /* JADX INFO: renamed from: O1 */
    ParamsForProtection mo25491O1(boolean ipv6FilteringEnabled, boolean httpsFilteringEnabled, boolean http3FilteringEnabled);

    /* JADX INFO: renamed from: R */
    boolean mo25492R();

    /* JADX INFO: renamed from: R0 */
    boolean mo25493R0(DnsServer server);

    /* JADX INFO: renamed from: U */
    void mo25494U(boolean z9);

    /* JADX INFO: renamed from: W0 */
    void mo25495W0(boolean z9);

    /* JADX INFO: renamed from: a */
    List<String> mo25496a();

    /* JADX INFO: renamed from: c */
    List<String> mo25497c();

    /* JADX INFO: renamed from: d */
    boolean mo25498d();

    /* JADX INFO: renamed from: g1 */
    DnsServer mo25499g1();

    /* JADX INFO: renamed from: i1 */
    DnsProvider mo25500i1(DnsServer server);

    /* JADX INFO: renamed from: j0 */
    void mo25501j0(String rule);

    /* JADX INFO: renamed from: k1 */
    DnsServer mo25502k1(DnsServer server);

    /* JADX INFO: renamed from: l0 */
    boolean mo25503l0();

    /* JADX INFO: renamed from: p0 */
    List<DnsProvider> mo25504p0();

    /* JADX INFO: renamed from: r1 */
    void mo25505r1(int id);

    /* JADX INFO: renamed from: t */
    void mo25506t(String rule);

    /* JADX INFO: renamed from: u0 */
    DnsFilterWithMeta mo25507u0(int id);
}
