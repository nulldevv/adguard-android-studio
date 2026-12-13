package p093K2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003A2.DataModelExtensions;
import p023C4.C0173e;
import p023C4.NetworkerCommonPart;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p102L2.FeaturedDnsServer;
import p197V7.StringsJVM;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p402p2.Threading;
import p444t4.IdGenerator3;
import p482x2.BaseDataModel;
import p482x2.DataHashable;
import p482x2.DataModel;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K2.d, reason: use source file name */
/* JADX INFO: compiled from: DnsServersManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\b\u0016\u0018\u0000 G2\u00020\u0001:\u00038:=B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010!J9\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\b\u0002\u0010#\u001a\u00020\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b&\u0010\u001fJ-\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\u0004\b0\u00101J\u001f\u00106\u001a\u0004\u0018\u0001052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0007¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001c0C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, m19802d2 = {"LK2/d;", "", "LK2/f;", "storage", "LK2/g;", "validator", "Lx2/a;", "LK2/d$c;", "baseDataModel", "<init>", "(LK2/f;LK2/g;Lx2/a;)V", "Lp2/M;", "threading", "(LK2/f;LK2/g;Lp2/M;)V", "existingData", "g", "(LK2/d$c;)LK2/d$c;", "Lkotlin/Function1;", "", "LL2/b;", "Lm6/E;", "block", "q", "(Lkotlin/jvm/functions/Function1;)V", "", Action.NAME_ATTRIBUTE, "", "upstreams", "LL2/c;", "type", "h", "(Ljava/lang/String;Ljava/util/List;LL2/c;)LL2/b;", IntegerTokenConverter.CONVERTER_KEY, "()LK2/d$c;", "", "selectServer", "f", "(Ljava/lang/String;Ljava/util/List;ZLL2/c;)LL2/b;", "e", "", "serverId", "p", "(ILjava/lang/String;Ljava/util/List;)V", "n", "(I)V", "server", "o", "(LL2/b;)V", "k", "(Ljava/util/List;)LL2/c;", "LL2/a;", "provider", "data", "LL2/e;", "j", "(LL2/a;LK2/d$c;)LL2/e;", "a", "LK2/f;", "b", "LK2/g;", "Lx2/d;", "c", "Lx2/d;", "dataModel", "l", "()Ljava/util/List;", "storageCustomServersOrDefault", "", "m", "()Ljava/util/Map;", "storagePreferredServersByUserOrDefault", DateTokenConverter.CONVERTER_KEY, "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DnsServersManager {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f2578e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DnsServersManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsServersStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsValidator validator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DataModel<DnsData> dataModel;

    /* JADX INFO: renamed from: K2.d$b */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LK2/d$b;", "", "<init>", "()V", "", "LL2/b;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "CUSTOM_SERVERS", "", "", "LL2/c;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "PREFERRED_SERVERS_BY_USER", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f2582a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<DnsServer> CUSTOM_SERVERS = Collections5.m22325m();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Map<Integer, DnsServerType> PREFERRED_SERVERS_BY_USER = Maps2.m21986h();

        /* JADX INFO: renamed from: a */
        public final List<DnsServer> m3285a() {
            return CUSTOM_SERVERS;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, DnsServerType> m3286b() {
            return PREFERRED_SERVERS_BY_USER;
        }
    }

    /* JADX INFO: renamed from: K2.d$c, reason: from toString */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(\"\u0004\b)\u0010*R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, m19802d2 = {"LK2/d$c;", "Lx2/c;", "", "LL2/a;", "providers", "systemProvider", "", "LL2/b;", "customServers", "selectedServer", "", "", "LL2/c;", "preferredServersByUser", "", "availableServerTypes", "<init>", "(Ljava/util/List;LL2/a;Ljava/util/List;LL2/b;Ljava/util/Map;Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "LL2/a;", "f", "()LL2/a;", "j", "b", "k", "LL2/b;", "()LL2/b;", "g", "(LL2/b;)V", "l", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "setPreferredServersByUser", "(Ljava/util/Map;)V", "m", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "setAvailableServerTypes", "(Ljava/util/Set;)V", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class DnsData implements DataHashable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<DnsProvider> providers;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsProvider systemProvider;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final List<DnsServer> customServers;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public DnsServer selectedServer;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public Map<Integer, ? extends DnsServerType> preferredServersByUser;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public Set<? extends DnsServerType> availableServerTypes;

        public DnsData(List<DnsProvider> providers, DnsProvider dnsProvider, List<DnsServer> customServers, DnsServer dnsServer, Map<Integer, ? extends DnsServerType> preferredServersByUser, Set<? extends DnsServerType> availableServerTypes) {
            Intrinsics.m19859f(providers, "providers");
            Intrinsics.m19859f(customServers, "customServers");
            Intrinsics.m19859f(preferredServersByUser, "preferredServersByUser");
            Intrinsics.m19859f(availableServerTypes, "availableServerTypes");
            this.providers = providers;
            this.systemProvider = dnsProvider;
            this.customServers = customServers;
            this.selectedServer = dnsServer;
            this.preferredServersByUser = preferredServersByUser;
            this.availableServerTypes = availableServerTypes;
        }

        /* JADX INFO: renamed from: a */
        public final Set<DnsServerType> m3287a() {
            return this.availableServerTypes;
        }

        /* JADX INFO: renamed from: b */
        public final List<DnsServer> m3288b() {
            return this.customServers;
        }

        /* JADX INFO: renamed from: c */
        public final Map<Integer, DnsServerType> m3289c() {
            return this.preferredServersByUser;
        }

        /* JADX INFO: renamed from: d */
        public final List<DnsProvider> m3290d() {
            return this.providers;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final DnsServer getSelectedServer() {
            return this.selectedServer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DnsData)) {
                return false;
            }
            DnsData dnsData = (DnsData) other;
            return Intrinsics.m19854a(this.providers, dnsData.providers) && Intrinsics.m19854a(this.systemProvider, dnsData.systemProvider) && Intrinsics.m19854a(this.customServers, dnsData.customServers) && Intrinsics.m19854a(this.selectedServer, dnsData.selectedServer) && Intrinsics.m19854a(this.preferredServersByUser, dnsData.preferredServersByUser) && Intrinsics.m19854a(this.availableServerTypes, dnsData.availableServerTypes);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final DnsProvider getSystemProvider() {
            return this.systemProvider;
        }

        /* JADX INFO: renamed from: g */
        public final void m3293g(DnsServer dnsServer) {
            this.selectedServer = dnsServer;
        }

        public int hashCode() {
            int iHashCode = this.providers.hashCode() * 31;
            DnsProvider dnsProvider = this.systemProvider;
            int iHashCode2 = (((iHashCode + (dnsProvider == null ? 0 : dnsProvider.hashCode())) * 31) + this.customServers.hashCode()) * 31;
            DnsServer dnsServer = this.selectedServer;
            return ((((iHashCode2 + (dnsServer != null ? dnsServer.hashCode() : 0)) * 31) + this.preferredServersByUser.hashCode()) * 31) + this.availableServerTypes.hashCode();
        }

        public String toString() {
            return "DnsData(providers=" + this.providers + ", systemProvider=" + this.systemProvider + ", customServers=" + this.customServers + ", selectedServer=" + this.selectedServer + ", preferredServersByUser=" + this.preferredServersByUser + ", availableServerTypes=" + this.availableServerTypes + ")";
        }
    }

    /* JADX INFO: renamed from: K2.d$d */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LK2/d$c;", "data", "a", "(LK2/d$c;)LK2/d$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsServer f2591e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersManager f2592i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f2593j;

        /* JADX INFO: renamed from: K2.d$d$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "LL2/b;", "it", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f2594e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsServer dnsServer) {
                super(1);
                this.f2594e = dnsServer;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> it) {
                Intrinsics.m19859f(it, "it");
                it.add(this.f2594e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DnsServer dnsServer, DnsServersManager dnsServersManager, boolean z9) {
            super(1);
            this.f2591e = dnsServer;
            this.f2592i = dnsServersManager;
            this.f2593j = z9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics.m19859f(data, "data");
            data.m3288b().add(this.f2591e);
            this.f2592i.m3284q(new a(this.f2591e));
            if (this.f2593j) {
                data.m3293g(this.f2591e);
                this.f2592i.storage.mo3305q0(Integer.valueOf(this.f2591e.getId()));
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: K2.d$e */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<DnsData, DnsData> {
        public e(Object obj) {
            super(1, obj, DnsServersManager.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData dnsData) {
            return ((DnsServersManager) this.receiver).m3274g(dnsData);
        }
    }

    /* JADX INFO: renamed from: K2.d$f */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<DnsData, DnsData> {
        public f(Object obj) {
            super(1, obj, DnsServersManager.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData dnsData) {
            return ((DnsServersManager) this.receiver).m3274g(dnsData);
        }
    }

    /* JADX INFO: renamed from: K2.d$g */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LK2/d$c;", "data", "a", "(LK2/d$c;)LK2/d$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2596i;

        /* JADX INFO: renamed from: K2.d$g$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LL2/b;", "it", "", "a", "(LL2/b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DnsServer, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f2597e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9) {
                super(1);
                this.f2597e = i9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DnsServer it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(it.getId() == this.f2597e);
            }
        }

        /* JADX INFO: renamed from: K2.d$g$b */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "LL2/b;", "list", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServersManager f2598e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f2599i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsServersManager dnsServersManager, int i9) {
                super(1);
                this.f2598e = dnsServersManager;
                this.f2599i = i9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> list) {
                Intrinsics.m19859f(list, "list");
                List listM3279l = this.f2598e.m3279l();
                int i9 = this.f2599i;
                Iterator it = listM3279l.iterator();
                int i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (((DnsServer) it.next()).getId() == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 != -1) {
                    list.remove(i10);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i9) {
            super(1);
            this.f2596i = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics.m19859f(data, "data");
            MutableCollections.m22347I(data.m3288b(), new a(this.f2596i));
            DnsServersManager dnsServersManager = DnsServersManager.this;
            dnsServersManager.m3284q(new b(dnsServersManager, this.f2596i));
            Integer numMo3308t0 = DnsServersManager.this.storage.mo3308t0();
            int i9 = this.f2596i;
            if (numMo3308t0 != null && numMo3308t0.intValue() == i9) {
                DnsServersManager.this.storage.mo3305q0(null);
                data.m3293g(null);
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: K2.d$h */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LK2/d$c;", "data", "a", "(LK2/d$c;)LK2/d$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f2601i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DnsServer dnsServer) {
            super(1);
            this.f2601i = dnsServer;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics.m19859f(data, "data");
            DnsServersStorage dnsServersStorage = DnsServersManager.this.storage;
            DnsServer dnsServer = this.f2601i;
            dnsServersStorage.mo3305q0(dnsServer != null ? Integer.valueOf(dnsServer.getId()) : null);
            data.m3293g(this.f2601i);
            return data;
        }
    }

    /* JADX INFO: renamed from: K2.d$i */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LK2/d$c;", "data", "a", "(LK2/d$c;)LK2/d$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2603i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f2604j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<String> f2605k;

        /* JADX INFO: renamed from: K2.d$i$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "LL2/b;", "list", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f2606e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f2607i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f2608j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9, String str, List<String> list) {
                super(1);
                this.f2606e = i9;
                this.f2607i = str;
                this.f2608j = list;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> list) {
                Object next;
                Intrinsics.m19859f(list, "list");
                int i9 = this.f2606e;
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((DnsServer) next).getId() != i9);
                DnsServer dnsServer = (DnsServer) next;
                if (dnsServer != null) {
                    String str = this.f2607i;
                    List<String> list2 = this.f2608j;
                    dnsServer.m3493e(str);
                    dnsServer.m3494f(list2);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i9, String str, List<String> list) {
            super(1);
            this.f2603i = i9;
            this.f2604j = str;
            this.f2605k = list;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Object next;
            Intrinsics.m19859f(data, "data");
            List<DnsServer> listM3288b = data.m3288b();
            int i9 = this.f2603i;
            Iterator<T> it = listM3288b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DnsServer) next).getId() != i9);
            DnsServer dnsServer = (DnsServer) next;
            if (dnsServer != null) {
                String str = this.f2604j;
                List<String> list = this.f2605k;
                dnsServer.m3493e(str);
                dnsServer.m3494f(list);
            }
            DnsServersManager.this.m3284q(new a(this.f2603i, this.f2604j, this.f2605k));
            return data;
        }
    }

    public DnsServersManager(DnsServersStorage dnsServersStorage, DnsValidator dnsValidator, BaseDataModel<DnsData> baseDataModel) {
        this.storage = dnsServersStorage;
        this.validator = dnsValidator;
        this.dataModel = DataModelExtensions.m89a(baseDataModel, new e(this));
    }

    /* JADX INFO: renamed from: e */
    public final DnsServer m3272e(String name, List<String> upstreams, DnsServerType type) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(upstreams, "upstreams");
        return m3273f(name, upstreams, true, type);
    }

    /* JADX INFO: renamed from: f */
    public final DnsServer m3273f(String name, List<String> upstreams, boolean selectServer, DnsServerType type) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(upstreams, "upstreams");
        DnsServer dnsServerM3275h = m3275h(name, upstreams, type);
        if (dnsServerM3275h == null) {
            return null;
        }
        this.dataModel.mo25729a(new d(dnsServerM3275h, this, selectServer));
        return dnsServerM3275h;
    }

    /* JADX INFO: renamed from: g */
    public final DnsData m3274g(DnsData existingData) {
        Set<DnsServerType> setMo3309u0;
        List<DnsProvider> listMo3304p0;
        Object obj;
        Object next;
        List<DnsServer> listM21906b1;
        Map<Integer, DnsServerType> mapM3280m;
        DnsServer dnsServer;
        Object next2;
        DnsServer selectedServer;
        DnsServer selectedServer2;
        if (existingData == null || (setMo3309u0 = existingData.m3287a()) == null) {
            setMo3309u0 = this.storage.mo3309u0();
        }
        Set<DnsServerType> set = setMo3309u0;
        if (existingData == null || (listMo3304p0 = _Collections.m21882H0(Collections5.m22329q(existingData.getSystemProvider()), existingData.m3290d())) == null) {
            listMo3304p0 = this.storage.mo3304p0();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3304p0, 10));
        for (DnsProvider dnsProvider : listMo3304p0) {
            List<FeaturedDnsServer> listM3488f = dnsProvider.m3488f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM3488f) {
                if (set.contains(((FeaturedDnsServer) obj2).getType())) {
                    arrayList2.add(obj2);
                }
            }
            arrayList.add(DnsProvider.m3483b(dnsProvider, null, null, arrayList2, 0, null, null, 59, null));
        }
        Iterator it = arrayList.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DnsProvider) next).getId() != 10000);
        DnsProvider dnsProvider2 = (DnsProvider) next;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((DnsProvider) obj3).getId() != 10000) {
                arrayList3.add(obj3);
            }
        }
        if (existingData == null || (listM21906b1 = existingData.m3288b()) == null) {
            listM21906b1 = _Collections.m21906b1(m3279l());
        }
        List<DnsServer> list = listM21906b1;
        Integer numMo3308t0 = (existingData == null || (selectedServer2 = existingData.getSelectedServer()) == null) ? this.storage.mo3308t0() : Integer.valueOf(selectedServer2.getId());
        if (existingData == null || (mapM3280m = existingData.m3289c()) == null) {
            mapM3280m = m3280m();
        }
        Map<Integer, DnsServerType> map = mapM3280m;
        if (existingData != null && (selectedServer = existingData.getSelectedServer()) != null) {
            dnsServer = selectedServer;
        } else if (numMo3308t0 != null) {
            int iIntValue = numMo3308t0.intValue();
            Iterator<T> it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((DnsServer) next2).getId() != iIntValue);
            dnsServer = (DnsServer) next2;
            if (dnsServer == null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    MutableCollections.m22341C(arrayList4, ((DnsProvider) it3.next()).m3488f());
                }
                for (Object obj4 : arrayList4) {
                    if (((FeaturedDnsServer) obj4).getId() == iIntValue) {
                        obj = obj4;
                        break;
                    }
                }
                dnsServer = (DnsServer) obj;
            }
        } else {
            dnsServer = null;
        }
        return new DnsData(arrayList3, dnsProvider2, list, dnsServer, map, set);
    }

    /* JADX INFO: renamed from: h */
    public final DnsServer m3275h(String name, List<String> upstreams, DnsServerType type) {
        if (StringsJVM.m7143y(name) || upstreams.isEmpty()) {
            f2578e.debug("Failed to create DNS server with name " + name + " and upstreams " + upstreams);
            return null;
        }
        if (type == null && (type = m3278k(upstreams)) == null) {
            f2578e.debug("Failed to find available proto type for upstreams " + upstreams + " - type not supported in current configuration");
            return null;
        }
        IdGenerator3 idGenerator3 = IdGenerator3.f20774a;
        List<DnsServer> listM3279l = m3279l();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM3279l, 10));
        Iterator<T> it = listM3279l.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((DnsServer) it.next()).getId()));
        }
        return new DnsServer(upstreams, name, idGenerator3.m24717a(arrayList, 1000), type);
    }

    /* JADX INFO: renamed from: i */
    public final DnsData m3276i() {
        return this.dataModel.mo25730b(new f(this));
    }

    /* JADX INFO: renamed from: j */
    public final FeaturedDnsServer m3277j(DnsProvider provider, DnsData data) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        FeaturedDnsServer featuredDnsServer;
        Object next5;
        Intrinsics.m19859f(provider, "provider");
        Intrinsics.m19859f(data, "data");
        DnsServerType dnsServerType = data.m3289c().get(Integer.valueOf(provider.getId()));
        Set<DnsServerType> setM3287a = data.m3287a();
        List<FeaturedDnsServer> listM3488f = provider.m3488f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM3488f) {
            if (setM3287a.contains(((FeaturedDnsServer) obj).getType())) {
                arrayList.add(obj);
            }
        }
        Object obj2 = null;
        if (dnsServerType != null) {
            if (setM3287a.contains(dnsServerType)) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it.next();
                } while (((FeaturedDnsServer) next5).getType() != dnsServerType);
                featuredDnsServer = (FeaturedDnsServer) next5;
            } else {
                featuredDnsServer = null;
            }
            if (featuredDnsServer != null) {
                return featuredDnsServer;
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((FeaturedDnsServer) next).getType() != DnsServerType.DoH);
        FeaturedDnsServer featuredDnsServer2 = (FeaturedDnsServer) next;
        if (featuredDnsServer2 != null) {
            return featuredDnsServer2;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((FeaturedDnsServer) next2).getType() != DnsServerType.DoT);
        FeaturedDnsServer featuredDnsServer3 = (FeaturedDnsServer) next2;
        if (featuredDnsServer3 != null) {
            return featuredDnsServer3;
        }
        Iterator it4 = arrayList.iterator();
        do {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
        } while (((FeaturedDnsServer) next3).getType() != DnsServerType.DoQ);
        FeaturedDnsServer featuredDnsServer4 = (FeaturedDnsServer) next3;
        if (featuredDnsServer4 != null) {
            return featuredDnsServer4;
        }
        Iterator it5 = arrayList.iterator();
        do {
            if (!it5.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it5.next();
        } while (((FeaturedDnsServer) next4).getType() != DnsServerType.Encrypted);
        FeaturedDnsServer featuredDnsServer5 = (FeaturedDnsServer) next4;
        if (featuredDnsServer5 != null) {
            return featuredDnsServer5;
        }
        for (Object obj3 : arrayList) {
            if (((FeaturedDnsServer) obj3).getType() == DnsServerType.Regular) {
                obj2 = obj3;
                break;
            }
        }
        FeaturedDnsServer featuredDnsServer6 = (FeaturedDnsServer) obj2;
        return featuredDnsServer6 == null ? (FeaturedDnsServer) _Collections.m21925o0(arrayList) : featuredDnsServer6;
    }

    /* JADX INFO: renamed from: k */
    public final DnsServerType m3278k(List<String> upstreams) {
        DnsServerType dnsServerType;
        Intrinsics.m19859f(upstreams, "upstreams");
        DnsServerType dnsServerType2 = null;
        for (String str : upstreams) {
            if (StringsJVM.m7132I(str, "https://", true) || StringsJVM.m7132I(str, "h3://", true)) {
                dnsServerType = DnsServerType.DoH;
            } else if (StringsJVM.m7132I(str, "tls://", true)) {
                dnsServerType = DnsServerType.DoT;
            } else if (StringsJVM.m7132I(str, "sdns://", true)) {
                dnsServerType = DnsServerType.Encrypted;
            } else if (StringsJVM.m7132I(str, "quic://", true)) {
                dnsServerType = DnsServerType.DoQ;
            } else {
                dnsServerType = (StringsJVM.m7132I(str, "udp://", true) || NetworkerCommonPart.m658d(C0173e.f493n, str, false, 2, null)) ? DnsServerType.Regular : null;
            }
            if (dnsServerType2 != null && dnsServerType2 != dnsServerType) {
                return DnsServerType.Multitypes;
            }
            dnsServerType2 = dnsServerType;
        }
        return dnsServerType2;
    }

    /* JADX INFO: renamed from: l */
    public final List<DnsServer> m3279l() {
        List<DnsServer> listMo3303L = this.storage.mo3303L();
        return listMo3303L == null ? b.f2582a.m3285a() : listMo3303L;
    }

    /* JADX INFO: renamed from: m */
    public final Map<Integer, DnsServerType> m3280m() {
        Map<Integer, DnsServerType> mapMo3306r0 = this.storage.mo3306r0();
        return mapMo3306r0 == null ? b.f2582a.m3286b() : mapMo3306r0;
    }

    /* JADX INFO: renamed from: n */
    public final void m3281n(int serverId) {
        this.dataModel.mo25729a(new g(serverId));
    }

    /* JADX INFO: renamed from: o */
    public final void m3282o(DnsServer server) {
        this.dataModel.mo25729a(new h(server));
    }

    /* JADX INFO: renamed from: p */
    public final void m3283p(int serverId, String name, List<String> upstreams) {
        Intrinsics.m19859f(name, "name");
        this.dataModel.mo25729a(new i(serverId, name, upstreams));
    }

    /* JADX INFO: renamed from: q */
    public final void m3284q(Function1<? super List<DnsServer>, Unit> block) {
        DnsServersStorage dnsServersStorage = this.storage;
        List<? extends DnsServer> listM21906b1 = _Collections.m21906b1(m3279l());
        block.invoke(listM21906b1);
        dnsServersStorage.mo3307s0(listM21906b1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DnsServersManager(DnsServersStorage storage, DnsValidator validator, Threading threading) {
        this(storage, validator, (BaseDataModel<DnsData>) new BaseDataModel("dns-servers-manager", threading.mo22973b("data-model-calculate-dns-servers-manager")));
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(validator, "validator");
        Intrinsics.m19859f(threading, "threading");
    }
}
