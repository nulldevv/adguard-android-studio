package p334f7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: f7.x, reason: use source file name */
/* JADX INFO: compiled from: MutableCollections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\n\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\r\u0010\u0006\u001a1\u0010\u0011\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0013\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0013\u0010\u0012\u001a;\u0010\u0015\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u0019\u001a!\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u0019\u001a1\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010\u001f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"T", "", "", "elements", "", "C", "(Ljava/util/Collection;Ljava/lang/Iterable;)Z", "", "D", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "", "E", "(Ljava/lang/Iterable;)Ljava/util/Collection;", "O", "", "Lkotlin/Function1;", "predicate", "H", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "N", "predicateResultToRemove", "F", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;Z)Z", "", "J", "(Ljava/util/List;)Ljava/lang/Object;", "K", "L", "M", "I", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z", "G", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Z)Z", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/CollectionsKt")
public class MutableCollections extends MutableCollectionsJVM {
    /* JADX INFO: renamed from: C */
    public static <T> boolean m28640C(Collection<? super T> collection, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator<? extends T> it = elements.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: D */
    public static <T> boolean m28641D(Collection<? super T> collection, T[] elements) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        return collection.addAll(_ArraysJvm.m28430f(elements));
    }

    /* JADX INFO: renamed from: E */
    public static final <T> Collection<T> m28642E(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : _Collections.m28194Z0(iterable);
    }

    /* JADX INFO: renamed from: F */
    public static final <T> boolean m28643F(Iterable<? extends T> iterable, Function1<? super T, Boolean> function1, boolean z9) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (function1.invoke(it.next()).booleanValue() == z9) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: G */
    public static final <T> boolean m28644G(List<T> list, Function1<? super T, Boolean> function1, boolean z9) {
        if (!(list instanceof RandomAccess)) {
            Intrinsics3.m34265e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return m28643F(TypeIntrinsics.m34230b(list), function1, z9);
        }
        PrimitiveIterators it = new PrimitiveRanges2(0, Collections4.m28626o(list)).iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            T t10 = list.get(iNextInt);
            if (function1.invoke(t10).booleanValue() != z9) {
                if (i10 != iNextInt) {
                    list.set(i10, t10);
                }
                i10++;
            }
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iM28626o = Collections4.m28626o(list);
        if (i10 > iM28626o) {
            return true;
        }
        while (true) {
            list.remove(iM28626o);
            if (iM28626o == i10) {
                return true;
            }
            iM28626o--;
        }
    }

    /* JADX INFO: renamed from: H */
    public static <T> boolean m28645H(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return m28643F(iterable, predicate, true);
    }

    /* JADX INFO: renamed from: I */
    public static <T> boolean m28646I(List<T> list, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(list, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return m28644G(list, predicate, true);
    }

    /* JADX INFO: renamed from: J */
    public static <T> T m28647J(List<T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: K */
    public static <T> T m28648K(List<T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: L */
    public static <T> T m28649L(List<T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(Collections4.m28626o(list));
    }

    /* JADX INFO: renamed from: M */
    public static <T> T m28650M(List<T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(Collections4.m28626o(list));
    }

    /* JADX INFO: renamed from: N */
    public static <T> boolean m28651N(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return m28643F(iterable, predicate, false);
    }

    /* JADX INFO: renamed from: O */
    public static final <T> boolean m28652O(Collection<? super T> collection, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        return collection.retainAll(m28642E(elements));
    }
}
