package p528x3;

import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.o, reason: use source file name */
/* JADX INFO: compiled from: MapExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0014\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002*\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aQ\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"K", "V", "", "M", "b", "(Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function2;", "", "predicate", "", "a", "(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MapExtensions {
    /* JADX INFO: renamed from: a */
    public static final <K, V> Map.Entry<K, V> m39827a(Map<K, ? extends V> map, Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics3.m34267g(map, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (predicate.mo40893invoke(entry.getKey(), entry.getValue()).booleanValue()) {
                return entry;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final <K, V, M extends Map<K, ? extends V>> M m39828b(M m10) {
        Intrinsics3.m34267g(m10, "<this>");
        if (!m10.isEmpty()) {
            return m10;
        }
        return null;
    }
}
