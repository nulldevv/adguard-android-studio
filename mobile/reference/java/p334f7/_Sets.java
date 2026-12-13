package p334f7;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.Y, reason: use source file name */
/* JADX INFO: compiled from: _Sets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a4\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, m34209d2 = {"T", "", "element", "k", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", "j", "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "m", "", "n", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "l", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/SetsKt")
public class _Sets extends Sets2 {
    /* JADX INFO: renamed from: j */
    public static <T> Set<T> m28327j(Set<? extends T> set, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(set, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        Collection<?> collectionM28642E = MutableCollections.m28642E(elements);
        if (collectionM28642E.isEmpty()) {
            return _Collections.m28202d1(set);
        }
        if (!(collectionM28642E instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM28642E);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t10 : set) {
            if (!collectionM28642E.contains(t10)) {
                linkedHashSet2.add(t10);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: k */
    public static <T> Set<T> m28328k(Set<? extends T> set, T t10) {
        Intrinsics3.m34267g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m28274d(set.size()));
        boolean z9 = false;
        for (T t11 : set) {
            boolean z10 = true;
            if (!z9 && Intrinsics3.m34262b(t11, t10)) {
                z9 = true;
                z10 = false;
            }
            if (z10) {
                linkedHashSet.add(t11);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: l */
    public static <T> Set<T> m28329l(Set<? extends T> set, Iterable<? extends T> elements) {
        int size;
        Intrinsics3.m34267g(set, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        Integer numM28636y = Iterables2.m28636y(elements);
        if (numM28636y != null) {
            size = set.size() + numM28636y.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m28274d(size));
        linkedHashSet.addAll(set);
        MutableCollections.m28640C(linkedHashSet, elements);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: m */
    public static <T> Set<T> m28330m(Set<? extends T> set, T t10) {
        Intrinsics3.m34267g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m28274d(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t10);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: n */
    public static <T> Set<T> m28331n(Set<? extends T> set, T[] elements) {
        Intrinsics3.m34267g(set, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsJVM.m28274d(set.size() + elements.length));
        linkedHashSet.addAll(set);
        MutableCollections.m28641D(linkedHashSet, elements);
        return linkedHashSet;
    }
}
