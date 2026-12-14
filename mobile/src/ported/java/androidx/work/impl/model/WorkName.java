package androidx.work.impl.model;

/** WorkName.kt */
public final class WorkName {
    private final String name;
    private final String workSpecId;

    public WorkName(String name, String workSpecId) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) workSpecId, "workSpecId");
        this.name = name;
        this.workSpecId = workSpecId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getWorkSpecId() {
        return this.workSpecId;
    }
}
