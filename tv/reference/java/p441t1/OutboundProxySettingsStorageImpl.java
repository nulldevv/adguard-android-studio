package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p019C0.OutboundProxy;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p283d3.ListSerializer;
import p391o1.PersistentOutboundProxyPermissionBundle;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.K, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u000e\u0010\u001bR.\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R.\u0010%\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u000f\u001a\u0004\b\b\u0010\u0011\"\u0004\b$\u0010\u0013R:\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\n\u0010\u001a\"\u0004\b\u0017\u0010\u001b¨\u0006("}, m19802d2 = {"Lt1/K;", "Lt1/J;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "value", "c", "Ljava/lang/Boolean;", "s", "()Ljava/lang/Boolean;", "e", "(Ljava/lang/Boolean;)V", "outboundProxyEnabled", "", "LC0/c;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "g", "()Ljava/util/List;", "(Ljava/util/List;)V", "proxies", "", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "f", "(Ljava/lang/Integer;)V", "selectedProxyId", "setAllowToFilterDnsRequests", "allowToFilterDnsRequests", "Lo1/n;", "outboundProxyPermissionsList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: t1.K$a */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/n;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentOutboundProxyPermissionBundle>> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentOutboundProxyPermissionBundle> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) OutboundProxySettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(new PersistentOutboundProxyPermissionBundle(null, null, 3, null)));
        }
    }

    /* JADX INFO: renamed from: t1.K$b */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/n;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentOutboundProxyPermissionBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentOutboundProxyPermissionBundle> items) {
            Intrinsics.m19859f(items, "items");
            return OutboundProxySettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: t1.K$c */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "LC0/c;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends OutboundProxy>> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OutboundProxy> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) OutboundProxySettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(new OutboundProxy(null, null, null, false, 15, null)));
        }
    }

    /* JADX INFO: renamed from: t1.K$d */
    /* JADX INFO: compiled from: OutboundProxySettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "LC0/c;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends OutboundProxy>, String> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<OutboundProxy> items) {
            Intrinsics.m19859f(items, "items");
            return OutboundProxySettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    public OutboundProxySettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24351a() {
        return this.prefsAdapter.mo18780a(StorageKey2.OutboundProxyAllowToFilterDnsRequests, this.allowToFilterDnsRequests);
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: b */
    public List<PersistentOutboundProxyPermissionBundle> mo24352b() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.OutboundProxyPermissionsList, this.outboundProxyPermissionsList, new a());
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: c */
    public void mo24353c(List<OutboundProxy> list) {
        this.prefsAdapter.mo18798s(StorageKey2.Proxies, list, new d());
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo24354d(List<? extends PersistentOutboundProxyPermissionBundle> list) {
        this.prefsAdapter.mo18798s(StorageKey2.OutboundProxyPermissionsList, list, new b());
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: e */
    public void mo24355e(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.OutboundProxyEnabled, bool);
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: f */
    public void mo24356f(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.SelectedProxyId, num);
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: g */
    public List<OutboundProxy> mo24357g() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.Proxies, this.proxies, new c());
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: h */
    public Integer mo24358h() {
        return this.prefsAdapter.mo18795p(StorageKey2.SelectedProxyId, this.selectedProxyId);
    }

    @Override // p441t1.OutboundProxySettingsStorage
    /* JADX INFO: renamed from: s */
    public Boolean mo24359s() {
        return this.prefsAdapter.mo18780a(StorageKey2.OutboundProxyEnabled, this.outboundProxyEnabled);
    }
}
