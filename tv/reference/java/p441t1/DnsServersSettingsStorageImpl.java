package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p093K2.DnsServersDataResolver;
import p093K2.DnsServersStorage;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p283d3.ListSerializer;
import p293e3.PrimitiveValueMapDeserializer;
import p386n6.MapsJVM;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p431s1.DnsProvidersSource;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.k, reason: use source file name */
/* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$RF\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020'\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\"R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020'028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m19802d2 = {"Lt1/k;", "LK2/f;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "Ls1/e;", "presetDnsProvidersSource", "LK2/b;", "dnsServersDataResolver", "<init>", "(Lr3/b;La3/c;Ls1/e;LK2/b;)V", "a", "Lr3/b;", "b", "La3/c;", "c", "Ls1/e;", DateTokenConverter.CONVERTER_KEY, "LK2/b;", "", "value", "e", "Ljava/lang/Integer;", "t0", "()Ljava/lang/Integer;", "q0", "(Ljava/lang/Integer;)V", "selectedServerId", "", "LL2/b;", "f", "Ljava/util/List;", "L", "()Ljava/util/List;", "s0", "(Ljava/util/List;)V", "customServers", "", "LL2/c;", "g", "Ljava/util/Map;", "r0", "()Ljava/util/Map;", "setPreferredServersByUser", "(Ljava/util/Map;)V", "preferredServersByUser", "LL2/a;", "p0", "providers", "", "u0", "()Ljava/util/Set;", "availableServerTypes", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsServersSettingsStorageImpl implements DnsServersStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsProvidersSource presetDnsProvidersSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DnsServersDataResolver dnsServersDataResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer selectedServerId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<? extends DnsServer> customServers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Map<Integer, ? extends DnsServerType> preferredServersByUser;

    /* JADX INFO: renamed from: t1.k$a */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<DnsServerType> f20600a = EnumEntries2.m25252a(DnsServerType.values());
    }

    /* JADX INFO: renamed from: t1.k$b */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "LL2/b;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends DnsServer>> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DnsServer> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsServersSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(new DnsServer.a(DnsServersSettingsStorageImpl.this.dnsServersDataResolver)));
        }
    }

    /* JADX INFO: renamed from: t1.k$c */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "LL2/b;", "it", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends DnsServer>, String> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends DnsServer> it) {
            Intrinsics.m19859f(it, "it");
            return DnsServersSettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(it));
        }
    }

    /* JADX INFO: renamed from: t1.k$d */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "json", "", "", "LL2/c;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Map<Integer, ? extends DnsServerType>> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, DnsServerType> invoke(String json) {
            Intrinsics.m19859f(json, "json");
            Map map = (Map) DnsServersSettingsStorageImpl.this.jsonSerializer.mo8706a(json, PrimitiveValueMapDeserializer.INSTANCE.m14491c());
            if (map == null) {
                return null;
            }
            DnsServersSettingsStorageImpl dnsServersSettingsStorageImpl = DnsServersSettingsStorageImpl.this;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), dnsServersSettingsStorageImpl.dnsServersDataResolver.mo3265a((String) entry.getValue()));
            }
            return linkedHashMap;
        }
    }

    public DnsServersSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, DnsProvidersSource presetDnsProvidersSource, DnsServersDataResolver dnsServersDataResolver) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(presetDnsProvidersSource, "presetDnsProvidersSource");
        Intrinsics.m19859f(dnsServersDataResolver, "dnsServersDataResolver");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.presetDnsProvidersSource = presetDnsProvidersSource;
        this.dnsServersDataResolver = dnsServersDataResolver;
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: L */
    public List<DnsServer> mo3303L() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.CustomDnsServers, this.customServers, new b());
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: p0 */
    public List<DnsProvider> mo3304p0() {
        return this.presetDnsProvidersSource.mo23862a();
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: q0 */
    public void mo3305q0(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.SelectedDnsServerId, num);
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: r0 */
    public Map<Integer, DnsServerType> mo3306r0() {
        return (Map) this.prefsAdapter.mo18794o(StorageKey2.PreferredServersByUser, this.preferredServersByUser, new d());
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: s0 */
    public void mo3307s0(List<? extends DnsServer> list) {
        this.prefsAdapter.mo18798s(StorageKey2.CustomDnsServers, list, new c());
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: t0 */
    public Integer mo3308t0() {
        return this.prefsAdapter.mo18795p(StorageKey2.SelectedDnsServerId, this.selectedServerId);
    }

    @Override // p093K2.DnsServersStorage
    /* JADX INFO: renamed from: u0 */
    public Set<DnsServerType> mo3309u0() {
        return _Collections.m21910d1(a.f20600a);
    }
}
