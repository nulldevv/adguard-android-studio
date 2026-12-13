package p042E1;

import java.util.List;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p546z1.PersistentFilteringPermissionsBundle;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.q, reason: use source file name */
/* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LE1/q;", "LE1/p;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "Lz1/m;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "filteringPermissionsList", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringPermissionsStorageImpl implements FilteringPermissionsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<? extends PersistentFilteringPermissionsBundle> filteringPermissionsList;

    /* JADX INFO: renamed from: E1.q$a */
    /* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/m;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentFilteringPermissionsBundle>> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentFilteringPermissionsBundle> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FilteringPermissionsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(PersistentFilteringPermissionsBundle.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: E1.q$b */
    /* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentFilteringPermissionsBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentFilteringPermissionsBundle> items) {
            Intrinsics3.m34267g(items, "items");
            return FilteringPermissionsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    public FilteringPermissionsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.FilteringPermissionsStorage
    /* JADX INFO: renamed from: a */
    public List<PersistentFilteringPermissionsBundle> mo2673a() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.FilteringPermissionsList, this.filteringPermissionsList, new a());
    }

    @Override // p042E1.FilteringPermissionsStorage
    /* JADX INFO: renamed from: b */
    public void mo2674b(List<? extends PersistentFilteringPermissionsBundle> list) {
        this.prefsAdapter.mo9387i(StorageKey2.FilteringPermissionsList, CollectionExtensions.m39815b(list), new b());
    }
}
