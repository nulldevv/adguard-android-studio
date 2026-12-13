package p042E1;

import java.util.Iterator;
import java.util.List;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.A, reason: use source file name */
/* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LE1/A;", "LE1/z;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "shownHomeStoryCards", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeStoryCardsStorageImpl implements HomeStoryCardsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<Integer> shownHomeStoryCards;

    /* JADX INFO: renamed from: E1.A$a */
    /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends Integer>> {

        /* JADX INFO: renamed from: E1.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10854a extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final C10854a f1387e = new C10854a();

            /* JADX INFO: renamed from: E1.A$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10855a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C10855a f1388e = new C10855a();

                public C10855a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arr) {
                    Intrinsics3.m34267g(arr, "arr");
                    return arr.mo13966d();
                }
            }

            public C10854a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Integer> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10855a.f1388e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HomeStoryCardsStorageImpl.this.jsonSerializer.mo13516a(it, C10854a.f1387e);
        }
    }

    /* JADX INFO: renamed from: E1.A$b */
    /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "listValue", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends Integer>, String> {

        /* JADX INFO: renamed from: E1.A$b$a */
        /* JADX INFO: compiled from: HomeStoryCardsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f1390e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list) {
                super(1);
                this.f1390e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2194a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1390e.iterator();
                while (it.hasNext()) {
                    jsonView.mo14001i(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2194a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<Integer> listValue) {
            Intrinsics3.m34267g(listValue, "listValue");
            return HomeStoryCardsStorageImpl.this.jsonSerializer.mo13519d(new a(listValue));
        }
    }

    public HomeStoryCardsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.HomeStoryCardsStorage
    /* JADX INFO: renamed from: a */
    public List<Integer> mo2188a() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.ShownHomeStoryCards, this.shownHomeStoryCards, new a());
    }

    @Override // p042E1.HomeStoryCardsStorage
    /* JADX INFO: renamed from: b */
    public void mo2189b(List<Integer> list) {
        this.prefsAdapter.mo9387i(StorageKey2.ShownHomeStoryCards, CollectionExtensions.m39815b(list), new b());
    }
}
