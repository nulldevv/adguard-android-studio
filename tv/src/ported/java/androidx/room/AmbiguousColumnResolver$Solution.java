package androidx.room;

/** AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$Solution implements Comparable {
    public static final androidx.room.AmbiguousColumnResolver$Solution$Companion Companion;
    private static final androidx.room.AmbiguousColumnResolver$Solution NO_SOLUTION;
    private final int coverageOffset;
    private final java.util.List matches;
    private final int overlaps;

    static {
        androidx.room.AmbiguousColumnResolver$Solution$Companion companion = new androidx.room.AmbiguousColumnResolver$Solution$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        java.util.List list = n6.q.m();
        androidx.room.AmbiguousColumnResolver$Solution solution = new androidx.room.AmbiguousColumnResolver$Solution(list, 0x7fffffff, 0x7fffffff);
        NO_SOLUTION = solution;
    }

    public AmbiguousColumnResolver$Solution(java.util.List matches, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) matches, "matches");
        this.matches = matches;
        this.coverageOffset = value;
        this.overlaps = value2;
    }

    public static final androidx.room.AmbiguousColumnResolver$Solution access$getNO_SOLUTION$cp() {
        return androidx.room.AmbiguousColumnResolver$Solution.NO_SOLUTION;
    }

    public int compareTo(androidx.room.AmbiguousColumnResolver$Solution other) {
        kotlin.jvm.internal.p.f((Object) other, "other");
        int value = this.overlaps;
        int value2 = other.overlaps;
        int value3 = kotlin.jvm.internal.p.h(value, value2);
        if (value3 == 0) {
            int value4 = this.coverageOffset;
            int value5 = other.coverageOffset;
            return kotlin.jvm.internal.p.h(value4, value5);
        }
        return value3;
    }

    public int compareTo(Object object) {
        androidx.room.AmbiguousColumnResolver$Solution solution = (androidx.room.AmbiguousColumnResolver$Solution) object;
        return this.compareTo(solution);
    }

    public final int getCoverageOffset() {
        return this.coverageOffset;
    }

    public final java.util.List getMatches() {
        return this.matches;
    }

    public final int getOverlaps() {
        return this.overlaps;
    }
}
