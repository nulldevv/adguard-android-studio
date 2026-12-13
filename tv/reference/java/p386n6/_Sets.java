package p386n6;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.Y, reason: use source file name */
/* JADX INFO: compiled from: _Sets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a4\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, m19802d2 = {"T", "", "element", "k", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", "j", "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "m", "", "n", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "l", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/SetsKt")
public class _Sets extends Sets2 {
    /* JADX INFO: renamed from: j */
    public static <T> Set<T> m22035j(Set<? extends T> set, Iterable<? extends T> elements) {
        Intrinsics.m19859f(set, "<this>");
        Intrinsics.m19859f(elements, "elements");
        Collection<?> collectionM22343E = MutableCollections.m22343E(elements);
        if (collectionM22343E.isEmpty()) {
            return _Collections.m21910d1(set);
        }
        if (!(collectionM22343E instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM22343E);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t9 : set) {
            if (!collectionM22343E.contains(t9)) {
                linkedHashSet2.add(t9);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: k */
    public static <T> Set<T> m22036k(Set<? extends T> set, T t9) {
        Intrinsics.m19859f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m21982d(set.size()));
        boolean z9 = false;
        for (T t10 : set) {
            boolean z10 = true;
            if (!z9 && Intrinsics.m19854a(t10, t9)) {
                z9 = true;
                z10 = false;
            }
            if (z10) {
                linkedHashSet.add(t10);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: l */
    public static <T> Set<T> m22037l(Set<? extends T> set, Iterable<? extends T> elements) {
        int size;
        Intrinsics.m19859f(set, "<this>");
        Intrinsics.m19859f(elements, "elements");
        Integer numM22337y = Iterables2.m22337y(elements);
        if (numM22337y != null) {
            size = set.size() + numM22337y.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m21982d(size));
        linkedHashSet.addAll(set);
        MutableCollections.m22341C(linkedHashSet, elements);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: m */
    public static <T> Set<T> m22038m(Set<? extends T> set, T t9) {
        Intrinsics.m19859f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m21982d(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t9);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: n */
    public static <T> Set<T> m22039n(Set<? extends T> set, T[] elements) {
        Intrinsics.m19859f(set, "<this>");
        Intrinsics.m19859f(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m21982d(set.size() + elements.length));
        linkedHashSet.addAll(set);
        MutableCollections.m22342D(linkedHashSet, elements);
        return linkedHashSet;
    }
}
