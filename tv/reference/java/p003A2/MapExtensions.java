package p003A2;

import java.util.Map;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.o, reason: use source file name */
/* JADX INFO: compiled from: MapExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0014\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002*\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aQ\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"K", "V", "", "M", "b", "(Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function2;", "", "predicate", "", "a", "(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class MapExtensions {
    /* JADX INFO: renamed from: a */
    public static final <K, V> Map.Entry<K, V> m97a(Map<K, ? extends V> map, Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (predicate.mo26418invoke(entry.getKey(), entry.getValue()).booleanValue()) {
                return entry;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final <K, V, M extends Map<K, ? extends V>> M m98b(M m9) {
        Intrinsics.m19859f(m9, "<this>");
        if (!m9.isEmpty()) {
            return m9;
        }
        return null;
    }
}
