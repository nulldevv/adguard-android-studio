package androidx.room;

/** AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$Match {
    private final java.util.List resultIndices;
    private final z7.h resultRange;

    public AmbiguousColumnResolver$Match(z7.h resultRange, java.util.List resultIndices) {
        kotlin.jvm.internal.p.g((Object) resultRange, "resultRange");
        kotlin.jvm.internal.p.g((Object) resultIndices, "resultIndices");
        this.resultRange = resultRange;
        this.resultIndices = resultIndices;
    }

    public final java.util.List getResultIndices() {
        return this.resultIndices;
    }

    public final z7.h getResultRange() {
        return this.resultRange;
    }
}
