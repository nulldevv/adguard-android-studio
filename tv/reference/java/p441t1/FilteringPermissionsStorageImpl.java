package p441t1;

import java.util.List;
import p003A2.CollectionExtensions;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p283d3.ListSerializer;
import p391o1.PersistentFilteringPermissionsBundle;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.q, reason: use source file name */
/* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lt1/q;", "Lt1/p;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "Lo1/m;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "filteringPermissionsList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringPermissionsStorageImpl implements FilteringPermissionsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<? extends PersistentFilteringPermissionsBundle> filteringPermissionsList;

    /* JADX INFO: renamed from: t1.q$a */
    /* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/m;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentFilteringPermissionsBundle>> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentFilteringPermissionsBundle> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FilteringPermissionsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(PersistentFilteringPermissionsBundle.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: t1.q$b */
    /* JADX INFO: compiled from: FilteringPermissionsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/m;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentFilteringPermissionsBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentFilteringPermissionsBundle> items) {
            Intrinsics.m19859f(items, "items");
            return FilteringPermissionsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    public FilteringPermissionsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.FilteringPermissionsStorage
    /* JADX INFO: renamed from: a */
    public List<PersistentFilteringPermissionsBundle> mo24556a() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.FilteringPermissionsList, this.filteringPermissionsList, new a());
    }

    @Override // p441t1.FilteringPermissionsStorage
    /* JADX INFO: renamed from: b */
    public void mo24557b(List<? extends PersistentFilteringPermissionsBundle> list) {
        this.prefsAdapter.mo18798s(StorageKey2.FilteringPermissionsList, CollectionExtensions.m86b(list), new b());
    }
}
