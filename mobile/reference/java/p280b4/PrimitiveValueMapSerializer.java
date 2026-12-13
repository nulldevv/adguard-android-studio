package p280b4;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b4.e, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveValueMapSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0010B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"Lb4/e;", "K", "V", "LX3/b;", "", "map", "<init>", "(Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "a", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrimitiveValueMapSerializer<K, V> implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<K, V> map;

    /* JADX INFO: renamed from: b4.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrimitiveValueMapSerializer.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\u0004\b\u0002\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lb4/e$a;", "", "<init>", "()V", "K", "", "", "map", "LX3/b;", "a", "(Ljava/util/Map;)LX3/b;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final <K> JsonSerializable2 m15546a(Map<K, Integer> map) {
            Intrinsics3.m34267g(map, "map");
            return new PrimitiveValueMapSerializer(map);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrimitiveValueMapSerializer(Map<K, ? extends V> map) {
        Intrinsics3.m34267g(map, "map");
        this.map = map;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        for (Map.Entry<K, V> entry : this.map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value != null) {
                if (value instanceof String) {
                    view.mo13997e(strValueOf, (String) value);
                } else if (value instanceof Boolean) {
                    view.mo14007o(strValueOf, (Boolean) value);
                } else if (value instanceof Integer) {
                    view.mo14002j(strValueOf, (Integer) value);
                } else if (value instanceof Long) {
                    view.mo13998f(strValueOf, (Long) value);
                } else if (value instanceof Double) {
                    view.mo14004l(strValueOf, (Double) value);
                } else if (value instanceof Float) {
                    view.mo14004l(strValueOf, Double.valueOf(((Number) value).floatValue()));
                } else {
                    view.mo13997e(strValueOf, value.toString());
                }
            }
        }
    }
}
