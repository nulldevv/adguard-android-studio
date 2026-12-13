package p386n6;

import java.util.List;
import p070H6.PrimitiveRanges2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.y, reason: use source file name */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0000\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\nH\u0007¢\u0006\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m19802d2 = {"", "", "index", "U", "(Ljava/util/List;I)I", "W", "V", "T", "S", "(Ljava/util/List;)Ljava/util/List;", "", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/CollectionsKt")
public class ReversedViews3 extends MutableCollections {
    /* JADX INFO: renamed from: S */
    public static <T> List<T> m22357S(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        return new ReversedViews2(list);
    }

    /* JADX INFO: renamed from: T */
    public static <T> List<T> m22358T(List<T> list) {
        Intrinsics.m19859f(list, "<this>");
        return new ReversedViews(list);
    }

    /* JADX INFO: renamed from: U */
    public static final int m22359U(List<?> list, int i9) {
        if (new PrimitiveRanges2(0, Collections5.m22327o(list)).m2249h(i9)) {
            return Collections5.m22327o(list) - i9;
        }
        throw new IndexOutOfBoundsException("Element index " + i9 + " must be in range [" + new PrimitiveRanges2(0, Collections5.m22327o(list)) + "].");
    }

    /* JADX INFO: renamed from: V */
    public static final int m22360V(List<?> list, int i9) {
        return Collections5.m22327o(list) - i9;
    }

    /* JADX INFO: renamed from: W */
    public static final int m22361W(List<?> list, int i9) {
        if (new PrimitiveRanges2(0, list.size()).m2249h(i9)) {
            return list.size() - i9;
        }
        throw new IndexOutOfBoundsException("Position index " + i9 + " must be in range [" + new PrimitiveRanges2(0, list.size()) + "].");
    }
}
