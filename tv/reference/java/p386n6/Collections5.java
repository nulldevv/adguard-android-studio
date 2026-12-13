package p386n6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p070H6.PrimitiveRanges2;
import p416q6.Comparisons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.s, reason: use source file name */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\f\u0010\n\u001a7\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\n\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aG\u0010\u001c\u001a\u00020\u0019\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u001e¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020#H\u0001¢\u0006\u0004\b(\u0010'\"\u0019\u0010,\u001a\u00020)*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010+\"!\u0010/\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m19802d2 = {"T", "", "", IntegerTokenConverter.CONVERTER_KEY, "([Ljava/lang/Object;)Ljava/util/Collection;", "", "m", "()Ljava/util/List;", "elements", "p", "([Ljava/lang/Object;)Ljava/util/List;", "", "s", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", "element", "q", "(Ljava/lang/Object;)Ljava/util/List;", "r", "t", "(Ljava/util/List;)Ljava/util/List;", "", "", "fromIndex", "toIndex", "k", "(Ljava/util/List;Ljava/lang/Comparable;II)I", "Lkotlin/Function1;", "comparison", "j", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I", "size", "Lm6/E;", "u", "(III)V", "w", "()V", "v", "LH6/h;", "n", "(Ljava/util/Collection;)LH6/h;", "indices", "o", "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/CollectionsKt")
public class Collections5 extends CollectionsJVM {
    /* JADX INFO: renamed from: h */
    public static <T> ArrayList<T> m22320h(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(new Collections4(elements, true));
    }

    /* JADX INFO: renamed from: i */
    public static final <T> Collection<T> m22321i(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return new Collections4(tArr, false);
    }

    /* JADX INFO: renamed from: j */
    public static <T> int m22322j(List<? extends T> list, int i9, int i10, Function1<? super T, Integer> comparison) {
        Intrinsics.m19859f(list, "<this>");
        Intrinsics.m19859f(comparison, "comparison");
        m22333u(list.size(), i9, i10);
        int i11 = i10 - 1;
        while (i9 <= i11) {
            int i12 = (i9 + i11) >>> 1;
            int iIntValue = comparison.invoke(list.get(i12)).intValue();
            if (iIntValue < 0) {
                i9 = i12 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i12;
                }
                i11 = i12 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static final <T extends Comparable<? super T>> int m22323k(List<? extends T> list, T t9, int i9, int i10) {
        Intrinsics.m19859f(list, "<this>");
        m22333u(list.size(), i9, i10);
        int i11 = i10 - 1;
        while (i9 <= i11) {
            int i12 = (i9 + i11) >>> 1;
            int iM23542d = Comparisons3.m23542d(list.get(i12), t9);
            if (iM23542d < 0) {
                i9 = i12 + 1;
            } else {
                if (iM23542d <= 0) {
                    return i12;
                }
                i11 = i12 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m22324l(List list, Comparable comparable, int i9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = list.size();
        }
        return m22323k(list, comparable, i9, i10);
    }

    /* JADX INFO: renamed from: m */
    public static <T> List<T> m22325m() {
        return Collections3.f18777e;
    }

    /* JADX INFO: renamed from: n */
    public static PrimitiveRanges2 m22326n(Collection<?> collection) {
        Intrinsics.m19859f(collection, "<this>");
        return new PrimitiveRanges2(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: o */
    public static <T> int m22327o(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: p */
    public static <T> List<T> m22328p(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return elements.length > 0 ? _ArraysJvm.m22136f(elements) : m22325m();
    }

    /* JADX INFO: renamed from: q */
    public static <T> List<T> m22329q(T t9) {
        return t9 != null ? CollectionsJVM.m22317e(t9) : m22325m();
    }

    /* JADX INFO: renamed from: r */
    public static <T> List<T> m22330r(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return _Arrays.m22170G(elements);
    }

    /* JADX INFO: renamed from: s */
    public static <T> List<T> m22331s(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new Collections4(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static final <T> List<T> m22332t(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : CollectionsJVM.m22317e(list.get(0));
        }
        return m22325m();
    }

    /* JADX INFO: renamed from: u */
    public static final void m22333u(int i9, int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException("fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i10 + ") is less than zero.");
        }
        if (i11 <= i9) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i11 + ") is greater than size (" + i9 + ").");
    }

    /* JADX INFO: renamed from: v */
    public static void m22334v() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: w */
    public static void m22335w() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
