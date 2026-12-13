package p334f7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p367i7.Comparisons;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.s, reason: use source file name */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\f\u0010\n\u001a7\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\n\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aG\u0010\u001c\u001a\u00020\u0019\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u001e¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020#H\u0001¢\u0006\u0004\b(\u0010'\"\u0019\u0010,\u001a\u00020)*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010+\"!\u0010/\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m34209d2 = {"T", "", "", IntegerTokenConverter.CONVERTER_KEY, "([Ljava/lang/Object;)Ljava/util/Collection;", "", "m", "()Ljava/util/List;", "elements", "p", "([Ljava/lang/Object;)Ljava/util/List;", "", "s", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", "element", "q", "(Ljava/lang/Object;)Ljava/util/List;", "r", "t", "(Ljava/util/List;)Ljava/util/List;", "", "", "fromIndex", "toIndex", "k", "(Ljava/util/List;Ljava/lang/Comparable;II)I", "Lkotlin/Function1;", "comparison", "j", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I", "size", "Le7/E;", "u", "(III)V", "w", "()V", "v", "Lz7/h;", "n", "(Ljava/util/Collection;)Lz7/h;", "indices", "o", "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/CollectionsKt")
public class Collections4 extends CollectionsJVM {
    /* JADX INFO: renamed from: h */
    public static <T> ArrayList<T> m28619h(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(new Collections3(elements, true));
    }

    /* JADX INFO: renamed from: i */
    public static final <T> Collection<T> m28620i(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return new Collections3(tArr, false);
    }

    /* JADX INFO: renamed from: j */
    public static <T> int m28621j(List<? extends T> list, int i10, int i11, Function1<? super T, Integer> comparison) {
        Intrinsics3.m34267g(list, "<this>");
        Intrinsics3.m34267g(comparison, "comparison");
        m28632u(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iIntValue = comparison.invoke(list.get(i13)).intValue();
            if (iIntValue < 0) {
                i10 = i13 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static final <T extends Comparable<? super T>> int m28622k(List<? extends T> list, T t10, int i10, int i11) {
        Intrinsics3.m34267g(list, "<this>");
        m28632u(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iM29845d = Comparisons.m29845d(list.get(i13), t10);
            if (iM29845d < 0) {
                i10 = i13 + 1;
            } else {
                if (iM29845d <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m28623l(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return m28622k(list, comparable, i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public static <T> List<T> m28624m() {
        return Collections2.f31887e;
    }

    /* JADX INFO: renamed from: n */
    public static PrimitiveRanges2 m28625n(Collection<?> collection) {
        Intrinsics3.m34267g(collection, "<this>");
        return new PrimitiveRanges2(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: o */
    public static <T> int m28626o(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: p */
    public static <T> List<T> m28627p(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return elements.length > 0 ? _ArraysJvm.m28430f(elements) : m28624m();
    }

    /* JADX INFO: renamed from: q */
    public static <T> List<T> m28628q(T t10) {
        return t10 != null ? CollectionsJVM.m28616e(t10) : m28624m();
    }

    /* JADX INFO: renamed from: r */
    public static <T> List<T> m28629r(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return _Arrays.m28464G(elements);
    }

    /* JADX INFO: renamed from: s */
    public static <T> List<T> m28630s(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new Collections3(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static final <T> List<T> m28631t(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : CollectionsJVM.m28616e(list.get(0));
        }
        return m28624m();
    }

    /* JADX INFO: renamed from: u */
    public static final void m28632u(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException("fromIndex (" + i11 + ") is greater than toIndex (" + i12 + ").");
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
        if (i12 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is greater than size (" + i10 + ").");
    }

    /* JADX INFO: renamed from: v */
    public static void m28633v() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: w */
    public static void m28634w() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
