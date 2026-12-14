package androidx.core.util;

/** Range.kt */
public final class RangeKt$toClosedRange$1 implements H6.e {
    final android.util.Range $this_toClosedRange;

    public RangeKt$toClosedRange$1(android.util.Range range) {
        this.$this_toClosedRange = range;
    }

    public boolean contains(Comparable comparable) {
        return H6.e$a.a((H6.e) this, comparable);
    }

    public Comparable getEndInclusive() {
        android.util.Range range = this.$this_toClosedRange;
        return range.getUpper();
    }

    public Comparable getStart() {
        android.util.Range range = this.$this_toClosedRange;
        return range.getLower();
    }

    public boolean isEmpty() {
        return H6.e$a.b((H6.e) this);
    }
}
