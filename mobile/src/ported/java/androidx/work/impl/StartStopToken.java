package androidx.work.impl;

/** StartStopToken.kt */
public final class StartStopToken {
    private final androidx.work.impl.model.WorkGenerationalId id;

    public StartStopToken(androidx.work.impl.model.WorkGenerationalId id) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        this.id = id;
    }

    public final androidx.work.impl.model.WorkGenerationalId getId() {
        return this.id;
    }
}
