package p386n6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.O, reason: use source file name */
/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0017\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000b\u0010\t\u001aa\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0011\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0010\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u0014\u0010\u0015\u001aG\u0010\u0017\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001aQ\u0010\u001d\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u001b*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00162\u0006\u0010\u001c\u001a\u00028\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aS\u0010\u001f\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u001b*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0006\u0010\u001c\u001a\u00028\u0002¢\u0006\u0004\b\u001f\u0010 \u001a9\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b!\u0010\"\u001a9\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b#\u0010\"\u001aN\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b%\u0010&\u001aT\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0016H\u0086\u0002¢\u0006\u0004\b'\u0010(\u001aP\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0014\u0010)\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0002¢\u0006\u0004\b*\u0010+\u001a7\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0004\b,\u0010\"¨\u0006-"}, m19802d2 = {"K", "V", "", "h", "()Ljava/util/Map;", "", "Lm6/n;", "pairs", "k", "([Lm6/n;)Ljava/util/Map;", "", "l", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "j", "([Lm6/n;)Ljava/util/HashMap;", Action.KEY_ATTRIBUTE, IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "Lm6/E;", "r", "(Ljava/util/Map;[Lm6/n;)V", "", "q", "(Ljava/util/Map;Ljava/lang/Iterable;)V", "s", "(Ljava/lang/Iterable;)Ljava/util/Map;", "M", "destination", "t", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "v", "([Lm6/n;Ljava/util/Map;)Ljava/util/Map;", "u", "(Ljava/util/Map;)Ljava/util/Map;", "w", "pair", "p", "(Ljava/util/Map;Lm6/n;)Ljava/util/Map;", "n", "(Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map;", "map", "o", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "m", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/MapsKt")
public class Maps2 extends MapsJVM {
    /* JADX INFO: renamed from: h */
    public static <K, V> Map<K, V> m21986h() {
        Maps maps = Maps.f18778e;
        Intrinsics.m19857d(maps, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return maps;
    }

    /* JADX INFO: renamed from: i */
    public static <K, V> V m21987i(Map<K, ? extends V> map, K k9) {
        Intrinsics.m19859f(map, "<this>");
        return (V) MapWithDefault2.m21979a(map, k9);
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> HashMap<K, V> m21988j(Tuples<? extends K, ? extends V>... pairs) {
        Intrinsics.m19859f(pairs, "pairs");
        HashMap<K, V> map = new HashMap<>(MapsJVM.m21982d(pairs.length));
        m21996r(map, pairs);
        return map;
    }

    /* JADX INFO: renamed from: k */
    public static <K, V> Map<K, V> m21989k(Tuples<? extends K, ? extends V>... pairs) {
        Intrinsics.m19859f(pairs, "pairs");
        return pairs.length > 0 ? m22000v(pairs, new LinkedHashMap(MapsJVM.m21982d(pairs.length))) : m21986h();
    }

    /* JADX INFO: renamed from: l */
    public static <K, V> Map<K, V> m21990l(Tuples<? extends K, ? extends V>... pairs) {
        Intrinsics.m19859f(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(pairs.length));
        m21996r(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static final <K, V> Map<K, V> m21991m(Map<K, ? extends V> map) {
        Intrinsics.m19859f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : MapsJVM.m21984f(map);
        }
        return m21986h();
    }

    /* JADX INFO: renamed from: n */
    public static <K, V> Map<K, V> m21992n(Map<? extends K, ? extends V> map, Iterable<? extends Tuples<? extends K, ? extends V>> pairs) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(pairs, "pairs");
        if (map.isEmpty()) {
            return m21997s(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        m21995q(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: o */
    public static <K, V> Map<K, V> m21993o(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: p */
    public static <K, V> Map<K, V> m21994p(Map<? extends K, ? extends V> map, Tuples<? extends K, ? extends V> pair) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(pair, "pair");
        if (map.isEmpty()) {
            return MapsJVM.m21983e(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.m21610c(), pair.m21611d());
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: q */
    public static final <K, V> void m21995q(Map<? super K, ? super V> map, Iterable<? extends Tuples<? extends K, ? extends V>> pairs) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(pairs, "pairs");
        for (Tuples<? extends K, ? extends V> tuples : pairs) {
            map.put(tuples.m21608a(), tuples.m21609b());
        }
    }

    /* JADX INFO: renamed from: r */
    public static final <K, V> void m21996r(Map<? super K, ? super V> map, Tuples<? extends K, ? extends V>[] pairs) {
        Intrinsics.m19859f(map, "<this>");
        Intrinsics.m19859f(pairs, "pairs");
        for (Tuples<? extends K, ? extends V> tuples : pairs) {
            map.put(tuples.m21608a(), tuples.m21609b());
        }
    }

    /* JADX INFO: renamed from: s */
    public static <K, V> Map<K, V> m21997s(Iterable<? extends Tuples<? extends K, ? extends V>> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m21991m(m21998t(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m21986h();
        }
        if (size != 1) {
            return m21998t(iterable, new LinkedHashMap(MapsJVM.m21982d(collection.size())));
        }
        return MapsJVM.m21983e(iterable instanceof List ? (Tuples<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: t */
    public static final <K, V, M extends Map<? super K, ? super V>> M m21998t(Iterable<? extends Tuples<? extends K, ? extends V>> iterable, M destination) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(destination, "destination");
        m21995q(destination, iterable);
        return destination;
    }

    /* JADX INFO: renamed from: u */
    public static <K, V> Map<K, V> m21999u(Map<? extends K, ? extends V> map) {
        Intrinsics.m19859f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m22001w(map) : MapsJVM.m21984f(map);
        }
        return m21986h();
    }

    /* JADX INFO: renamed from: v */
    public static final <K, V, M extends Map<? super K, ? super V>> M m22000v(Tuples<? extends K, ? extends V>[] tuplesArr, M destination) {
        Intrinsics.m19859f(tuplesArr, "<this>");
        Intrinsics.m19859f(destination, "destination");
        m21996r(destination, tuplesArr);
        return destination;
    }

    /* JADX INFO: renamed from: w */
    public static <K, V> Map<K, V> m22001w(Map<? extends K, ? extends V> map) {
        Intrinsics.m19859f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
