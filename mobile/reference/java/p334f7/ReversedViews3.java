package p334f7;

import java.util.List;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.y, reason: use source file name */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0000\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\nH\u0007¢\u0006\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m34209d2 = {"", "", "index", "U", "(Ljava/util/List;I)I", "W", "V", "T", "S", "(Ljava/util/List;)Ljava/util/List;", "", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/CollectionsKt")
public class ReversedViews3 extends MutableCollections {
    /* JADX INFO: renamed from: S */
    public static <T> List<T> m28656S(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        return new ReversedViews2(list);
    }

    /* JADX INFO: renamed from: T */
    public static <T> List<T> m28657T(List<T> list) {
        Intrinsics3.m34267g(list, "<this>");
        return new ReversedViews(list);
    }

    /* JADX INFO: renamed from: U */
    public static final int m28658U(List<?> list, int i10) {
        if (new PrimitiveRanges2(0, Collections4.m28626o(list)).m40787h(i10)) {
            return Collections4.m28626o(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new PrimitiveRanges2(0, Collections4.m28626o(list)) + "].");
    }

    /* JADX INFO: renamed from: V */
    public static final int m28659V(List<?> list, int i10) {
        return Collections4.m28626o(list) - i10;
    }

    /* JADX INFO: renamed from: W */
    public static final int m28660W(List<?> list, int i10) {
        if (new PrimitiveRanges2(0, list.size()).m40787h(i10)) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new PrimitiveRanges2(0, list.size()) + "].");
    }
}
