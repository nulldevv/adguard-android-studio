package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p032D1.DnsProvidersSource;
import p074H3.DnsServersDataResolver;
import p074H3.DnsServersStorage;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p280b4.PrimitiveValueMapDeserializer;
import p280b4.PrimitiveValueMapSerializer;
import p334f7.MapsJVM;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.k, reason: use source file name */
/* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$RF\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020'\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\"R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020'028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m34209d2 = {"LE1/k;", "LH3/f;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "LD1/e;", "presetDnsProvidersSource", "LH3/b;", "dnsServersDataResolver", "<init>", "(Lo4/b;LX3/c;LD1/e;LH3/b;)V", "a", "Lo4/b;", "b", "LX3/c;", "c", "LD1/e;", DateTokenConverter.CONVERTER_KEY, "LH3/b;", "", "value", "e", "Ljava/lang/Integer;", "y3", "()Ljava/lang/Integer;", "v3", "(Ljava/lang/Integer;)V", "selectedServerId", "", "LI3/b;", "f", "Ljava/util/List;", "N1", "()Ljava/util/List;", "x3", "(Ljava/util/List;)V", "customServers", "", "LI3/c;", "g", "Ljava/util/Map;", "w3", "()Ljava/util/Map;", "A3", "(Ljava/util/Map;)V", "preferredServersByUser", "LI3/a;", "u3", "providers", "", "z3", "()Ljava/util/Set;", "availableServerTypes", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: E1.k$a */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<DnsServerType> f1629a = EnumEntries2.m35125a(DnsServerType.values());
    }

    /* JADX INFO: renamed from: E1.k$b */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LI3/b;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends DnsServer>> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DnsServer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsServersSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(new DnsServer.a(DnsServersSettingsStorageImpl.this.dnsServersDataResolver)));
        }
    }

    /* JADX INFO: renamed from: E1.k$c */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI3/b;", "it", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends DnsServer>, String> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends DnsServer> it) {
            Intrinsics3.m34267g(it, "it");
            return DnsServersSettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(it));
        }
    }

    /* JADX INFO: renamed from: E1.k$d */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "json", "", "", "LI3/c;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Map<Integer, ? extends DnsServerType>> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, DnsServerType> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            Map map = (Map) DnsServersSettingsStorageImpl.this.jsonSerializer.mo13517b(json, PrimitiveValueMapDeserializer.INSTANCE.m15537c());
            if (map == null) {
                return null;
            }
            DnsServersSettingsStorageImpl dnsServersSettingsStorageImpl = DnsServersSettingsStorageImpl.this;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), dnsServersSettingsStorageImpl.dnsServersDataResolver.mo4360a((String) entry.getValue()));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: E1.k$e */
    /* JADX INFO: compiled from: DnsServersSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "", "LI3/c;", "baseMap", "", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Map<Integer, ? extends DnsServerType>, String> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Map<Integer, ? extends DnsServerType> baseMap) {
            Intrinsics3.m34267g(baseMap, "baseMap");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(baseMap.size()));
            Iterator<T> it = baseMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((DnsServerType) entry.getValue()).name());
            }
            return DnsServersSettingsStorageImpl.this.jsonSerializer.mo13518c(new PrimitiveValueMapSerializer(linkedHashMap));
        }
    }

    public DnsServersSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, DnsProvidersSource presetDnsProvidersSource, DnsServersDataResolver dnsServersDataResolver) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(presetDnsProvidersSource, "presetDnsProvidersSource");
        Intrinsics3.m34267g(dnsServersDataResolver, "dnsServersDataResolver");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.presetDnsProvidersSource = presetDnsProvidersSource;
        this.dnsServersDataResolver = dnsServersDataResolver;
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: A3 */
    public void mo2572A3(Map<Integer, ? extends DnsServerType> map) {
        this.prefsAdapter.mo9387i(StorageKey2.PreferredServersByUser, map, new e());
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: N1 */
    public List<DnsServer> mo2573N1() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.CustomDnsServers, this.customServers, new b());
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: u3 */
    public List<DnsProvider> mo2574u3() {
        return this.presetDnsProvidersSource.mo1671a();
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: v3 */
    public void mo2575v3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.SelectedDnsServerId, num);
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: w3 */
    public Map<Integer, DnsServerType> mo2576w3() {
        return (Map) this.prefsAdapter.mo9381c(StorageKey2.PreferredServersByUser, this.preferredServersByUser, new d());
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: x3 */
    public void mo2577x3(List<? extends DnsServer> list) {
        this.prefsAdapter.mo9387i(StorageKey2.CustomDnsServers, list, new c());
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: y3 */
    public Integer mo2578y3() {
        return this.prefsAdapter.mo9386h(StorageKey2.SelectedDnsServerId, this.selectedServerId);
    }

    @Override // p074H3.DnsServersStorage
    /* JADX INFO: renamed from: z3 */
    public Set<DnsServerType> mo2579z3() {
        return _Collections.m28202d1(a.f1629a);
    }
}
