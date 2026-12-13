package p265a4;

import java.util.List;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a4.b, reason: use source file name */
/* JADX INFO: compiled from: ListSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"La4/b;", "LX3/b;", "T", "", "items", "<init>", "(Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/util/List;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ListSerializer<T extends JsonSerializable2> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<? extends T> items;

    /* JADX WARN: Multi-variable type inference failed */
    public ListSerializer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14005m(this.items);
    }

    public ListSerializer(List<? extends T> items) {
        Intrinsics3.m34267g(items, "items");
        this.items = items;
    }

    public /* synthetic */ ListSerializer(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list);
    }
}
