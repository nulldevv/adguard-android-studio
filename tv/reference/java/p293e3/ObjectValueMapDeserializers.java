package p293e3;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p197V7.StringNumberConversions;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.a, reason: use source file name */
/* JADX INFO: compiled from: ObjectValueMapDeserializers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Le3/a;", "V", "La3/a;", "", "", "Lkotlin/Function0;", "valueDeserializerFactory", "<init>", "(LB6/a;)V", "Lf3/a;", "view", "b", "(Lf3/a;)Ljava/util/Map;", "e", "LB6/a;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ObjectValueMapDeserializers<V> implements JsonDeserializable<Map<Integer, ? extends V>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC0107a<JsonDeserializable<V>> valueDeserializerFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectValueMapDeserializers(InterfaceC0107a<? extends JsonDeserializable<V>> valueDeserializerFactory) {
        Intrinsics.m19859f(valueDeserializerFactory, "valueDeserializerFactory");
        this.valueDeserializerFactory = valueDeserializerFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<Integer, V> mo7a(DeserializedJsonView view) {
        Object objMo10222p;
        Intrinsics.m19859f(view, "view");
        List<String> listMo10215i = view.mo10215i();
        if (listMo10215i == null) {
            return Maps2.m21986h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(listMo10215i.size());
        for (String str : listMo10215i) {
            Integer numM7120m = StringNumberConversions.m7120m(str);
            if (numM7120m != null && (objMo10222p = view.mo10222p(str, this.valueDeserializerFactory.invoke())) != null) {
                linkedHashMap.put(numM7120m, objMo10222p);
            }
        }
        return linkedHashMap;
    }
}
