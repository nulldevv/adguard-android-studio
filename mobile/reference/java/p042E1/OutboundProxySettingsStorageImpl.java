package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p081I0.OutboundProxy;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p430o4.PreferencesAdapter;
import p546z1.PersistentOutboundProxyPermissionBundle;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.K, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010%\u001a\u0004\u0018\u00010\u001e2\b\u0010\r\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010)\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000f\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R:\u0010.\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001c¨\u0006/"}, m34209d2 = {"LE1/K;", "LE1/J;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "value", "c", "Ljava/lang/Boolean;", "f0", "()Ljava/lang/Boolean;", "u2", "(Ljava/lang/Boolean;)V", "outboundProxyEnabled", "", "LI0/c;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "p2", "()Ljava/util/List;", "r2", "(Ljava/util/List;)V", "proxies", "", "e", "Ljava/lang/Integer;", "v2", "()Ljava/lang/Integer;", "w1", "(Ljava/lang/Integer;)V", "selectedProxyId", "f", "k", "t2", "allowToFilterDnsRequests", "Lz1/n;", "g", "q2", "s2", "outboundProxyPermissionsList", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutboundProxySettingsStorageImpl implements OutboundProxySettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean outboundProxyEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<OutboundProxy> proxies;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer selectedProxyId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean allowToFilterDnsRequests;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<? extends PersistentOutboundProxyPermissionBundle> outboundProxyPermissionsList;

    /* JADX INFO: renamed from: E1.K$a */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/n;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentOutboundProxyPermissionBundle>> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentOutboundProxyPermissionBundle> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) OutboundProxySettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(new PersistentOutboundProxyPermissionBundle(null, null, 3, null)));
        }
    }

    /* JADX INFO: renamed from: E1.K$b */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/n;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentOutboundProxyPermissionBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentOutboundProxyPermissionBundle> items) {
            Intrinsics3.m34267g(items, "items");
            return OutboundProxySettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: E1.K$c */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LI0/c;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends OutboundProxy>> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OutboundProxy> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) OutboundProxySettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(new OutboundProxy(null, null, null, false, 15, null)));
        }
    }

    /* JADX INFO: renamed from: E1.K$d */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LI0/c;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends OutboundProxy>, String> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<OutboundProxy> items) {
            Intrinsics3.m34267g(items, "items");
            return OutboundProxySettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    public OutboundProxySettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: f0 */
    public Boolean mo2323f0() {
        return this.prefsAdapter.mo9397s(StorageKey2.OutboundProxyEnabled, this.outboundProxyEnabled);
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: k */
    public Boolean mo2324k() {
        return this.prefsAdapter.mo9397s(StorageKey2.OutboundProxyAllowToFilterDnsRequests, this.allowToFilterDnsRequests);
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: p2 */
    public List<OutboundProxy> mo2325p2() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.Proxies, this.proxies, new c());
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: q2 */
    public List<PersistentOutboundProxyPermissionBundle> mo2326q2() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.OutboundProxyPermissionsList, this.outboundProxyPermissionsList, new a());
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: r2 */
    public void mo2327r2(List<OutboundProxy> list) {
        this.prefsAdapter.mo9387i(StorageKey2.Proxies, list, new d());
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: s2 */
    public void mo2328s2(List<? extends PersistentOutboundProxyPermissionBundle> list) {
        this.prefsAdapter.mo9387i(StorageKey2.OutboundProxyPermissionsList, list, new b());
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: t2 */
    public void mo2329t2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.OutboundProxyAllowToFilterDnsRequests, bool);
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: u2 */
    public void mo2330u2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.OutboundProxyEnabled, bool);
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: v2 */
    public Integer mo2331v2() {
        return this.prefsAdapter.mo9386h(StorageKey2.SelectedProxyId, this.selectedProxyId);
    }

    @Override // p042E1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: w1 */
    public void mo2332w1(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.SelectedProxyId, num);
    }
}
