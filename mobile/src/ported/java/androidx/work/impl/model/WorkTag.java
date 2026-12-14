package androidx.work.impl.model;

/** WorkTag.kt */
public final class WorkTag {
    private final String tag;
    private final String workSpecId;

    public WorkTag(String tag, String workSpecId) {
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        kotlin.jvm.internal.p.g((Object) workSpecId, "workSpecId");
        this.tag = tag;
        this.workSpecId = workSpecId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getWorkSpecId() {
        return this.workSpecId;
    }
}
