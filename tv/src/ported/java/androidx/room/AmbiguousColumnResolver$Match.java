package androidx.room;

/** AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$Match {
    private final java.util.List resultIndices;
    private final H6.h resultRange;

    public AmbiguousColumnResolver$Match(H6.h resultRange, java.util.List resultIndices) {
        kotlin.jvm.internal.p.f((Object) resultRange, "resultRange");
        kotlin.jvm.internal.p.f((Object) resultIndices, "resultIndices");
        this.resultRange = resultRange;
        this.resultIndices = resultIndices;
    }

    public final java.util.List getResultIndices() {
        return this.resultIndices;
    }

    public final H6.h getResultRange() {
        return this.resultRange;
    }
}
