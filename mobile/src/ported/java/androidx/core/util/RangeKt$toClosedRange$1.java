package androidx.core.util;

/** Range.kt */
public final class RangeKt$toClosedRange$1 implements z7.e {
    final android.util.Range $this_toClosedRange;

    public RangeKt$toClosedRange$1(android.util.Range range) {
        this.$this_toClosedRange = range;
    }

    public boolean contains(Comparable comparable) {
        return z7.e$a.a((z7.e) this, comparable);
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
        return z7.e$a.b((z7.e) this);
    }
}
