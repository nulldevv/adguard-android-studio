package androidx.work.impl.model;

/** WorkProgress.kt */
public final class WorkProgress {
    private final androidx.work.Data progress;
    private final String workSpecId;

    public WorkProgress(String workSpecId, androidx.work.Data progress) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        kotlin.jvm.internal.p.f((Object) progress, "progress");
        this.workSpecId = workSpecId;
        this.progress = progress;
    }

    public final androidx.work.Data getProgress() {
        return this.progress;
    }

    public final String getWorkSpecId() {
        return this.workSpecId;
    }
}
