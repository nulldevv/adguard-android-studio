package p074H3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p084I3.FeaturedDnsServer;
import p139N8.StringsJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p407m3.Threading;
import p495u3.BaseDataModel;
import p495u3.DataHashable;
import p495u3.DataModel;
import p528x3.DataModelExtensions;
import p530x5.IdGenerator3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H3.d, reason: use source file name */
/* JADX INFO: compiled from: DnsServersManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\b\u0016\u0018\u0000 O2\u00020\u0001:\u0003@BEB'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010!J9\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\b\u0002\u0010$\u001a\u00020#2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b'\u0010\u001fJ-\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010-J%\u00101\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020#¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\u0004\b5\u00106J\u001f\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0007¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020\u00142\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001c0K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006P"}, m34209d2 = {"LH3/d;", "", "LH3/f;", "storage", "LH3/g;", "validator", "Lu3/a;", "LH3/d$c;", "baseDataModel", "<init>", "(LH3/f;LH3/g;Lu3/a;)V", "Lm3/N;", "threading", "(LH3/f;LH3/g;Lm3/N;)V", "existingData", "h", "(LH3/d$c;)LH3/d$c;", "Lkotlin/Function1;", "", "LI3/b;", "Le7/E;", "block", "t", "(Lkotlin/jvm/functions/Function1;)V", "", Action.NAME_ATTRIBUTE, "", "upstreams", "LI3/c;", "type", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;", "k", "()LH3/d$c;", "j", "", "selectServer", "f", "(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b;", "e", "", "serverId", "s", "(ILjava/lang/String;Ljava/util/List;)V", "p", "(I)V", "server", "idx", "selected", "g", "(LI3/b;IZ)V", "r", "(LI3/b;)V", "m", "(Ljava/util/List;)LI3/c;", "LI3/a;", "provider", "data", "LI3/e;", "l", "(LI3/a;LH3/d$c;)LI3/e;", "newServers", "q", "(Ljava/util/List;)V", "a", "LH3/f;", "b", "LH3/g;", "Lu3/d;", "c", "Lu3/d;", "dataModel", "n", "()Ljava/util/List;", "storageCustomServersOrDefault", "", "o", "()Ljava/util/Map;", "storagePreferredServersByUserOrDefault", DateTokenConverter.CONVERTER_KEY, "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DnsServersManager {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f3186e = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsServersManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsServersStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsValidator validator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DataModel<DnsData> dataModel;

    /* JADX INFO: renamed from: H3.d$b */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LH3/d$b;", "", "<init>", "()V", "", "LI3/b;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "CUSTOM_SERVERS", "", "", "LI3/c;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "PREFERRED_SERVERS_BY_USER", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f3190a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<DnsServer> CUSTOM_SERVERS = Collections4.m28624m();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Map<Integer, DnsServerType> PREFERRED_SERVERS_BY_USER = Maps2.m28278h();

        /* JADX INFO: renamed from: a */
        public final List<DnsServer> m4383a() {
            return CUSTOM_SERVERS;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, DnsServerType> m4384b() {
            return PREFERRED_SERVERS_BY_USER;
        }
    }

    /* JADX INFO: renamed from: H3.d$c, reason: from toString */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(\"\u0004\b)\u0010*R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, m34209d2 = {"LH3/d$c;", "Lu3/c;", "", "LI3/a;", "providers", "systemProvider", "", "LI3/b;", "customServers", "selectedServer", "", "", "LI3/c;", "preferredServersByUser", "", "availableServerTypes", "<init>", "(Ljava/util/List;LI3/a;Ljava/util/List;LI3/b;Ljava/util/Map;Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "LI3/a;", "f", "()LI3/a;", "j", "b", "k", "LI3/b;", "()LI3/b;", "g", "(LI3/b;)V", "l", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "setPreferredServersByUser", "(Ljava/util/Map;)V", "m", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "setAvailableServerTypes", "(Ljava/util/Set;)V", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Intrinsics3.m34267g(providers, "providers");
            Intrinsics3.m34267g(customServers, "customServers");
            Intrinsics3.m34267g(preferredServersByUser, "preferredServersByUser");
            Intrinsics3.m34267g(availableServerTypes, "availableServerTypes");
            this.providers = providers;
            this.systemProvider = dnsProvider;
            this.customServers = customServers;
            this.selectedServer = dnsServer;
            this.preferredServersByUser = preferredServersByUser;
            this.availableServerTypes = availableServerTypes;
        }

        /* JADX INFO: renamed from: a */
        public final Set<DnsServerType> m4385a() {
            return this.availableServerTypes;
        }

        /* JADX INFO: renamed from: b */
        public final List<DnsServer> m4386b() {
            return this.customServers;
        }

        /* JADX INFO: renamed from: c */
        public final Map<Integer, DnsServerType> m4387c() {
            return this.preferredServersByUser;
        }

        /* JADX INFO: renamed from: d */
        public final List<DnsProvider> m4388d() {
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
            return Intrinsics3.m34262b(this.providers, dnsData.providers) && Intrinsics3.m34262b(this.systemProvider, dnsData.systemProvider) && Intrinsics3.m34262b(this.customServers, dnsData.customServers) && Intrinsics3.m34262b(this.selectedServer, dnsData.selectedServer) && Intrinsics3.m34262b(this.preferredServersByUser, dnsData.preferredServersByUser) && Intrinsics3.m34262b(this.availableServerTypes, dnsData.availableServerTypes);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final DnsProvider getSystemProvider() {
            return this.systemProvider;
        }

        /* JADX INFO: renamed from: g */
        public final void m4391g(DnsServer dnsServer) {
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

    /* JADX INFO: renamed from: H3.d$d */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsServer f3199e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersManager f3200i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f3201j;

        /* JADX INFO: renamed from: H3.d$d$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f3202e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsServer dnsServer) {
                super(1);
                this.f3202e = dnsServer;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> it) {
                Intrinsics3.m34267g(it, "it");
                it.add(this.f3202e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DnsServer dnsServer, DnsServersManager dnsServersManager, boolean z9) {
            super(1);
            this.f3199e = dnsServer;
            this.f3200i = dnsServersManager;
            this.f3201j = z9;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics3.m34267g(data, "data");
            data.m4386b().add(this.f3199e);
            this.f3200i.m4382t(new a(this.f3199e));
            if (this.f3201j) {
                data.m4391g(this.f3199e);
                this.f3200i.storage.mo2575v3(Integer.valueOf(this.f3199e.getId()));
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: H3.d$e */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f3203e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f3204i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DnsServersManager f3205j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f3206k;

        /* JADX INFO: renamed from: H3.d$e$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f3207e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsServer f3208i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, DnsServer dnsServer) {
                super(1);
                this.f3207e = i10;
                this.f3208i = dnsServer;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> it) {
                Intrinsics3.m34267g(it, "it");
                int i10 = this.f3207e;
                if (i10 < 0 || i10 >= it.size()) {
                    it.add(this.f3208i);
                } else {
                    it.add(this.f3207e, this.f3208i);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, DnsServer dnsServer, DnsServersManager dnsServersManager, boolean z9) {
            super(1);
            this.f3203e = i10;
            this.f3204i = dnsServer;
            this.f3205j = dnsServersManager;
            this.f3206k = z9;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics3.m34267g(data, "data");
            int i10 = this.f3203e;
            if (i10 < 0 || i10 >= data.m4386b().size()) {
                data.m4386b().add(this.f3204i);
            } else {
                data.m4386b().add(this.f3203e, this.f3204i);
            }
            this.f3205j.m4382t(new a(this.f3203e, this.f3204i));
            if (this.f3206k) {
                this.f3205j.storage.mo2575v3(Integer.valueOf(this.f3204i.getId()));
                data.m4391g(this.f3204i);
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: H3.d$f */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<DnsData, DnsData> {
        public f(Object obj) {
            super(1, obj, DnsServersManager.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData dnsData) {
            return ((DnsServersManager) this.receiver).m4370h(dnsData);
        }
    }

    /* JADX INFO: renamed from: H3.d$g */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "it", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DnsData, DnsData> {
        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData dnsData) {
            return DnsServersManager.this.m4370h(null);
        }
    }

    /* JADX INFO: renamed from: H3.d$h */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<DnsData, DnsData> {
        public h(Object obj) {
            super(1, obj, DnsServersManager.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData dnsData) {
            return ((DnsServersManager) this.receiver).m4370h(dnsData);
        }
    }

    /* JADX INFO: renamed from: H3.d$i */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3211i;

        /* JADX INFO: renamed from: H3.d$i$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI3/b;", "it", "", "a", "(LI3/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DnsServer, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f3212e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(1);
                this.f3212e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DnsServer it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getId() == this.f3212e);
            }
        }

        /* JADX INFO: renamed from: H3.d$i$b */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServersManager f3213e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f3214i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsServersManager dnsServersManager, int i10) {
                super(1);
                this.f3213e = dnsServersManager;
                this.f3214i = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> list) {
                Intrinsics3.m34267g(list, "list");
                List listM4376n = this.f3213e.m4376n();
                int i10 = this.f3214i;
                Iterator it = listM4376n.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    } else if (((DnsServer) it.next()).getId() == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 != -1) {
                    list.remove(i11);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i10) {
            super(1);
            this.f3211i = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics3.m34267g(data, "data");
            MutableCollections.m28646I(data.m4386b(), new a(this.f3211i));
            DnsServersManager dnsServersManager = DnsServersManager.this;
            dnsServersManager.m4382t(new b(dnsServersManager, this.f3211i));
            Integer numMo2578y3 = DnsServersManager.this.storage.mo2578y3();
            int i10 = this.f3211i;
            if (numMo2578y3 != null && numMo2578y3.intValue() == i10) {
                DnsServersManager.this.storage.mo2575v3(null);
                data.m4391g(null);
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: H3.d$j */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<DnsServer> f3215e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersManager f3216i;

        /* JADX INFO: renamed from: H3.d$j$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<DnsServer> f3217e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends DnsServer> list) {
                super(1);
                this.f3217e = list;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> it) {
                Intrinsics3.m34267g(it, "it");
                it.clear();
                it.addAll(this.f3217e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(List<? extends DnsServer> list, DnsServersManager dnsServersManager) {
            super(1);
            this.f3215e = list;
            this.f3216i = dnsServersManager;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics3.m34267g(data, "data");
            data.m4386b().clear();
            data.m4386b().addAll(this.f3215e);
            this.f3216i.m4382t(new a(this.f3215e));
            return data;
        }
    }

    /* JADX INFO: renamed from: H3.d$k */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f3219i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DnsServer dnsServer) {
            super(1);
            this.f3219i = dnsServer;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Intrinsics3.m34267g(data, "data");
            DnsServersStorage dnsServersStorage = DnsServersManager.this.storage;
            DnsServer dnsServer = this.f3219i;
            dnsServersStorage.mo2575v3(dnsServer != null ? Integer.valueOf(dnsServer.getId()) : null);
            data.m4391g(this.f3219i);
            return data;
        }
    }

    /* JADX INFO: renamed from: H3.d$l */
    /* JADX INFO: compiled from: DnsServersManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH3/d$c;", "data", "a", "(LH3/d$c;)LH3/d$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<DnsData, DnsData> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3221i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f3222j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<String> f3223k;

        /* JADX INFO: renamed from: H3.d$l$a */
        /* JADX INFO: compiled from: DnsServersManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<DnsServer>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f3224e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f3225i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f3226j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, String str, List<String> list) {
                super(1);
                this.f3224e = i10;
                this.f3225i = str;
                this.f3226j = list;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<DnsServer> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DnsServer> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                int i10 = this.f3224e;
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((DnsServer) next).getId() != i10);
                DnsServer dnsServer = (DnsServer) next;
                if (dnsServer != null) {
                    String str = this.f3225i;
                    List<String> list2 = this.f3226j;
                    dnsServer.m6264e(str);
                    dnsServer.m6265f(list2);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, String str, List<String> list) {
            super(1);
            this.f3221i = i10;
            this.f3222j = str;
            this.f3223k = list;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsData invoke(DnsData data) {
            Object next;
            Intrinsics3.m34267g(data, "data");
            List<DnsServer> listM4386b = data.m4386b();
            int i10 = this.f3221i;
            Iterator<T> it = listM4386b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DnsServer) next).getId() != i10);
            DnsServer dnsServer = (DnsServer) next;
            if (dnsServer != null) {
                String str = this.f3222j;
                List<String> list = this.f3223k;
                dnsServer.m6264e(str);
                dnsServer.m6265f(list);
            }
            DnsServersManager.this.m4382t(new a(this.f3221i, this.f3222j, this.f3223k));
            return data;
        }
    }

    public DnsServersManager(DnsServersStorage dnsServersStorage, DnsValidator dnsValidator, BaseDataModel<DnsData> baseDataModel) {
        this.storage = dnsServersStorage;
        this.validator = dnsValidator;
        this.dataModel = DataModelExtensions.m39819b(baseDataModel, new f(this));
    }

    /* JADX INFO: renamed from: e */
    public final DnsServer m4367e(String name, List<String> upstreams, DnsServerType type) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(upstreams, "upstreams");
        return m4368f(name, upstreams, true, type);
    }

    /* JADX INFO: renamed from: f */
    public final DnsServer m4368f(String name, List<String> upstreams, boolean selectServer, DnsServerType type) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(upstreams, "upstreams");
        DnsServer dnsServerM4371i = m4371i(name, upstreams, type);
        if (dnsServerM4371i == null) {
            return null;
        }
        this.dataModel.mo38312a(new d(dnsServerM4371i, this, selectServer));
        return dnsServerM4371i;
    }

    /* JADX INFO: renamed from: g */
    public final void m4369g(DnsServer server, int idx, boolean selected) {
        Intrinsics3.m34267g(server, "server");
        this.dataModel.mo38312a(new e(idx, server, this, selected));
    }

    /* JADX INFO: renamed from: h */
    public final DnsData m4370h(DnsData existingData) {
        Set<DnsServerType> setMo2579z3;
        List<DnsProvider> listMo2574u3;
        Object obj;
        Object next;
        List<DnsServer> listM28198b1;
        Map<Integer, DnsServerType> mapM4377o;
        DnsServer dnsServer;
        Object next2;
        DnsServer selectedServer;
        DnsServer selectedServer2;
        if (existingData == null || (setMo2579z3 = existingData.m4385a()) == null) {
            setMo2579z3 = this.storage.mo2579z3();
        }
        Set<DnsServerType> set = setMo2579z3;
        if (existingData == null || (listMo2574u3 = _Collections.m28174H0(Collections4.m28628q(existingData.getSystemProvider()), existingData.m4388d())) == null) {
            listMo2574u3 = this.storage.mo2574u3();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2574u3, 10));
        for (DnsProvider dnsProvider : listMo2574u3) {
            List<FeaturedDnsServer> listM6259g = dnsProvider.m6259g();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM6259g) {
                if (set.contains(((FeaturedDnsServer) obj2).getType())) {
                    arrayList2.add(obj2);
                }
            }
            arrayList.add(DnsProvider.m6253b(dnsProvider, null, null, arrayList2, 0, null, null, 59, null));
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
        if (existingData == null || (listM28198b1 = existingData.m4386b()) == null) {
            listM28198b1 = _Collections.m28198b1(m4376n());
        }
        List<DnsServer> list = listM28198b1;
        Integer numMo2578y3 = (existingData == null || (selectedServer2 = existingData.getSelectedServer()) == null) ? this.storage.mo2578y3() : Integer.valueOf(selectedServer2.getId());
        if (existingData == null || (mapM4377o = existingData.m4387c()) == null) {
            mapM4377o = m4377o();
        }
        Map<Integer, DnsServerType> map = mapM4377o;
        if (existingData != null && (selectedServer = existingData.getSelectedServer()) != null) {
            dnsServer = selectedServer;
        } else if (numMo2578y3 != null) {
            int iIntValue = numMo2578y3.intValue();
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
                    MutableCollections.m28640C(arrayList4, ((DnsProvider) it3.next()).m6259g());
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

    /* JADX INFO: renamed from: i */
    public final DnsServer m4371i(String name, List<String> upstreams, DnsServerType type) {
        if (StringsJVM.m8997y(name) || upstreams.isEmpty()) {
            f3186e.debug("Failed to create DNS server with name " + name + " and upstreams " + upstreams);
            return null;
        }
        if (type == null && (type = m4375m(upstreams)) == null) {
            f3186e.debug("Failed to find available proto type for upstreams " + upstreams + " - type not supported in current configuration");
            return null;
        }
        IdGenerator3 idGenerator3 = IdGenerator3.f41768a;
        List<DnsServer> listM4376n = m4376n();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4376n, 10));
        Iterator<T> it = listM4376n.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((DnsServer) it.next()).getId()));
        }
        return new DnsServer(upstreams, name, idGenerator3.m39893a(arrayList, 1000), type);
    }

    /* JADX INFO: renamed from: j */
    public final DnsData m4372j() {
        return this.dataModel.mo38315d(new g());
    }

    /* JADX INFO: renamed from: k */
    public final DnsData m4373k() {
        return this.dataModel.mo38314c(new h(this));
    }

    /* JADX INFO: renamed from: l */
    public final FeaturedDnsServer m4374l(DnsProvider provider, DnsData data) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        FeaturedDnsServer featuredDnsServer;
        Object next5;
        Intrinsics3.m34267g(provider, "provider");
        Intrinsics3.m34267g(data, "data");
        DnsServerType dnsServerType = data.m4387c().get(Integer.valueOf(provider.getId()));
        Set<DnsServerType> setM4385a = data.m4385a();
        List<FeaturedDnsServer> listM6259g = provider.m6259g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM6259g) {
            if (setM4385a.contains(((FeaturedDnsServer) obj).getType())) {
                arrayList.add(obj);
            }
        }
        Object obj2 = null;
        if (dnsServerType != null) {
            if (setM4385a.contains(dnsServerType)) {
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
        return featuredDnsServer6 == null ? (FeaturedDnsServer) _Collections.m28216n0(arrayList) : featuredDnsServer6;
    }

    /* JADX INFO: renamed from: m */
    public final DnsServerType m4375m(List<String> upstreams) {
        DnsServerType dnsServerType;
        Intrinsics3.m34267g(upstreams, "upstreams");
        DnsServerType dnsServerType2 = null;
        for (String str : upstreams) {
            if (StringsJVM.m8986I(str, "https://", true) || StringsJVM.m8986I(str, "h3://", true)) {
                dnsServerType = DnsServerType.DoH;
            } else if (StringsJVM.m8986I(str, "tls://", true)) {
                dnsServerType = DnsServerType.DoT;
            } else if (StringsJVM.m8986I(str, "sdns://", true)) {
                dnsServerType = DnsServerType.Encrypted;
            } else if (StringsJVM.m8986I(str, "quic://", true)) {
                dnsServerType = DnsServerType.DoQ;
            } else {
                dnsServerType = (StringsJVM.m8986I(str, "udp://", true) || NetworkerCommonPart.m3784d(C0661e.f2609n, str, false, 2, null)) ? DnsServerType.Regular : null;
            }
            if (dnsServerType2 != null && dnsServerType2 != dnsServerType) {
                return DnsServerType.Multitypes;
            }
            dnsServerType2 = dnsServerType;
        }
        return dnsServerType2;
    }

    /* JADX INFO: renamed from: n */
    public final List<DnsServer> m4376n() {
        List<DnsServer> listMo2573N1 = this.storage.mo2573N1();
        return listMo2573N1 == null ? b.f3190a.m4383a() : listMo2573N1;
    }

    /* JADX INFO: renamed from: o */
    public final Map<Integer, DnsServerType> m4377o() {
        Map<Integer, DnsServerType> mapMo2576w3 = this.storage.mo2576w3();
        return mapMo2576w3 == null ? b.f3190a.m4384b() : mapMo2576w3;
    }

    /* JADX INFO: renamed from: p */
    public final void m4378p(int serverId) {
        this.dataModel.mo38312a(new i(serverId));
    }

    /* JADX INFO: renamed from: q */
    public final void m4379q(List<? extends DnsServer> newServers) {
        Intrinsics3.m34267g(newServers, "newServers");
        this.dataModel.mo38312a(new j(newServers, this));
    }

    /* JADX INFO: renamed from: r */
    public final void m4380r(DnsServer server) {
        this.dataModel.mo38312a(new k(server));
    }

    /* JADX INFO: renamed from: s */
    public final void m4381s(int serverId, String name, List<String> upstreams) {
        Intrinsics3.m34267g(name, "name");
        this.dataModel.mo38312a(new l(serverId, name, upstreams));
    }

    /* JADX INFO: renamed from: t */
    public final void m4382t(Function1<? super List<DnsServer>, Unit> block) {
        DnsServersStorage dnsServersStorage = this.storage;
        List<? extends DnsServer> listM28198b1 = _Collections.m28198b1(m4376n());
        block.invoke(listM28198b1);
        dnsServersStorage.mo2577x3(listM28198b1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DnsServersManager(DnsServersStorage storage, DnsValidator validator, Threading threading) {
        this(storage, validator, (BaseDataModel<DnsData>) new BaseDataModel("dns-servers-manager", threading.mo34954b("data-model-calculate-dns-servers-manager")));
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(validator, "validator");
        Intrinsics3.m34267g(threading, "threading");
    }
}
