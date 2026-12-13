package p386n6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p188U7.Sequence2;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.Q, reason: use source file name */
/* JADX INFO: compiled from: _Maps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\u001a=\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"K", "V", "", "", "Lm6/n;", "y", "(Ljava/util/Map;)Ljava/util/List;", "LU7/h;", "", "x", "(Ljava/util/Map;)LU7/h;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/MapsKt")
public class _Maps extends _MapsJvm {
    /* JADX INFO: renamed from: x */
    public static <K, V> Sequence2<Map.Entry<K, V>> m22002x(Map<? extends K, ? extends V> map) {
        Intrinsics.m19859f(map, "<this>");
        return _Collections.m21901Z(map.entrySet());
    }

    /* JADX INFO: renamed from: y */
    public static <K, V> List<Tuples<K, V>> m22003y(Map<? extends K, ? extends V> map) {
        Intrinsics.m19859f(map, "<this>");
        if (map.size() == 0) {
            return Collections5.m22325m();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return Collections5.m22325m();
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return CollectionsJVM.m22317e(new Tuples(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Tuples(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            arrayList.add(new Tuples(next2.getKey(), next2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
