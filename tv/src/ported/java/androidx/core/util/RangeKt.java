package androidx.core.util;

/** Range.kt */
public final class RangeKt {
    private RangeKt() {}

    public static final android.util.Range and(android.util.Range range, android.util.Range range2) {
        return range.intersect(range2);
    }

    public static final android.util.Range plus(android.util.Range range, android.util.Range range2) {
        return range.extend(range2);
    }

    public static final android.util.Range plus(android.util.Range range, Comparable comparable) {
        return range.extend(comparable);
    }

    public static final android.util.Range rangeTo(Comparable comparable, Comparable comparable2) {
        return new android.util.Range(comparable, comparable2);
    }

    public static final H6.e toClosedRange(android.util.Range range) {
        androidx.core.util.RangeKt$toClosedRange$1 item = new androidx.core.util.RangeKt$toClosedRange$1(range);
        return item;
    }

    public static final android.util.Range toRange(H6.e item) {
        Comparable comparable = item.getStart();
        Comparable comparable2 = item.getEndInclusive();
        return new android.util.Range(comparable, comparable2);
    }
}
