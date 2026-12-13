package p283d3;

import java.util.List;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d3.a, reason: use source file name */
/* JADX INFO: compiled from: ListDeserializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Ld3/a;", "T", "La3/a;", "", "itemDeserializer", "<init>", "(La3/a;)V", "Lf3/a;", "view", "c", "(Lf3/a;)Ljava/util/List;", "e", "La3/a;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ListDeserializer<T> implements JsonDeserializable<List<? extends T>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonDeserializable<T> itemDeserializer;

    /* JADX INFO: renamed from: d3.a$a */
    /* JADX INFO: compiled from: ListDeserializer.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "Lf3/a;", "itemView", "a", "(Lf3/a;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ListDeserializer<T> f12116e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ListDeserializer<T> listDeserializer) {
            super(1);
            this.f12116e = listDeserializer;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(DeserializedJsonView itemView) {
            Intrinsics.m19859f(itemView, "itemView");
            return (T) itemView.mo10218l(this.f12116e.itemDeserializer);
        }
    }

    public ListDeserializer(JsonDeserializable<T> itemDeserializer) {
        Intrinsics.m19859f(itemDeserializer, "itemDeserializer");
        this.itemDeserializer = itemDeserializer;
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<T> mo7a(DeserializedJsonView view) {
        List<T> listM21920j0;
        Intrinsics.m19859f(view, "view");
        List<T> listMo10214h = view.mo10214h(new a(this));
        return (listMo10214h == null || (listM21920j0 = _Collections.m21920j0(listMo10214h)) == null) ? Collections5.m22325m() : listM21920j0;
    }
}
