package p265a4;

import java.util.List;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a4.a, reason: use source file name */
/* JADX INFO: compiled from: ListDeserializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"La4/a;", "T", "LX3/a;", "", "itemDeserializer", "<init>", "(LX3/a;)V", "Lc4/a;", "view", "c", "(Lc4/a;)Ljava/util/List;", "e", "LX3/a;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ListDeserializer<T> implements JsonDeserializable<List<? extends T>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonDeserializable<T> itemDeserializer;

    /* JADX INFO: renamed from: a4.a$a */
    /* JADX INFO: compiled from: ListDeserializer.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "Lc4/a;", "itemView", "a", "(Lc4/a;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ListDeserializer<T> f12869e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ListDeserializer<T> listDeserializer) {
            super(1);
            this.f12869e = listDeserializer;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(DeserializedJsonView itemView) {
            Intrinsics3.m34267g(itemView, "itemView");
            return (T) itemView.mo13977o(this.f12869e.itemDeserializer);
        }
    }

    public ListDeserializer(JsonDeserializable<T> itemDeserializer) {
        Intrinsics3.m34267g(itemDeserializer, "itemDeserializer");
        this.itemDeserializer = itemDeserializer;
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<T> mo0a(DeserializedJsonView view) {
        List<T> listM28211i0;
        Intrinsics3.m34267g(view, "view");
        List<T> listMo13970h = view.mo13970h(new a(this));
        return (listMo13970h == null || (listM28211i0 = _Collections.m28211i0(listMo13970h)) == null) ? Collections4.m28624m() : listM28211i0;
    }
}
