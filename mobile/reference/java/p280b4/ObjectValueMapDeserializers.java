package p280b4;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p139N8.StringNumberConversions;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p334f7.Maps2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b4.a, reason: use source file name */
/* JADX INFO: compiled from: ObjectValueMapDeserializers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lb4/a;", "V", "LX3/a;", "", "", "Lkotlin/Function0;", "valueDeserializerFactory", "<init>", "(Lt7/a;)V", "Lc4/a;", "view", "b", "(Lc4/a;)Ljava/util/Map;", "e", "Lt7/a;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ObjectValueMapDeserializers<V> implements JsonDeserializable<Map<Integer, ? extends V>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<JsonDeserializable<V>> valueDeserializerFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectValueMapDeserializers(InterfaceC10177a<? extends JsonDeserializable<V>> valueDeserializerFactory) {
        Intrinsics3.m34267g(valueDeserializerFactory, "valueDeserializerFactory");
        this.valueDeserializerFactory = valueDeserializerFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<Integer, V> mo0a(DeserializedJsonView view) {
        Object objMo13979q;
        Intrinsics3.m34267g(view, "view");
        List<String> listMo13971i = view.mo13971i();
        if (listMo13971i == null) {
            return Maps2.m28278h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(listMo13971i.size());
        for (String str : listMo13971i) {
            Integer numM8974m = StringNumberConversions.m8974m(str);
            if (numM8974m != null && (objMo13979q = view.mo13979q(str, this.valueDeserializerFactory.invoke())) != null) {
                linkedHashMap.put(numM8974m, objMo13979q);
            }
        }
        return linkedHashMap;
    }
}
