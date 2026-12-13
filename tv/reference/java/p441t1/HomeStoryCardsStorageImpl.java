package p441t1;

import java.util.List;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.A, reason: use source file name */
/* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lt1/A;", "Lt1/z;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "setShownHomeStoryCards", "(Ljava/util/List;)V", "shownHomeStoryCards", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HomeStoryCardsStorageImpl implements HomeStoryCardsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<Integer> shownHomeStoryCards;

    /* JADX INFO: renamed from: t1.A$a */
    /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: t1.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7878a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final C7878a f20399e = new C7878a();

            /* JADX INFO: renamed from: t1.A$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "", "a", "(Lf3/a;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7879a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C7879a f20400e = new C7879a();

                public C7879a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics.m19859f(arr, "arr");
                    return arr.mo10210d();
                }
            }

            public C7878a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7879a.f20400e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HomeStoryCardsStorageImpl.this.jsonSerializer.mo8707b(it, C7878a.f20399e);
        }
    }

    public HomeStoryCardsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.HomeStoryCardsStorage
    /* JADX INFO: renamed from: a */
    public List<Integer> mo24268a() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.ShownHomeStoryCards, this.shownHomeStoryCards, new a());
    }
}
