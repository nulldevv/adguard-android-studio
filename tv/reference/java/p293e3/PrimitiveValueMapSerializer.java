package p293e3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.e, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveValueMapSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0010B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m19802d2 = {"Le3/e;", "K", "V", "La3/b;", "", "map", "<init>", "(Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "a", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrimitiveValueMapSerializer<K, V> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<K, V> map;

    /* JADX WARN: Multi-variable type inference failed */
    public PrimitiveValueMapSerializer(Map<K, ? extends V> map) {
        Intrinsics.m19859f(map, "map");
        this.map = map;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        for (Map.Entry<K, V> entry : this.map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value != null) {
                if (value instanceof String) {
                    view.mo10236b(strValueOf, (String) value);
                } else if (value instanceof Boolean) {
                    view.mo10246l(strValueOf, (Boolean) value);
                } else if (value instanceof Integer) {
                    view.mo10241g(strValueOf, (Integer) value);
                } else if (value instanceof Long) {
                    view.mo10237c(strValueOf, (Long) value);
                } else if (value instanceof Double) {
                    view.mo10243i(strValueOf, (Double) value);
                } else if (value instanceof Float) {
                    view.mo10243i(strValueOf, Double.valueOf(((Number) value).floatValue()));
                } else {
                    view.mo10236b(strValueOf, value.toString());
                }
            }
        }
    }
}
