package androidx.work;

/** WorkRequest.kt */
public abstract class WorkRequest {
    public static final androidx.work.WorkRequest$Companion Companion;
    public static final long DEFAULT_BACKOFF_DELAY_MILLIS = 30000L;
    public static final long MAX_BACKOFF_MILLIS = 18000000L;
    public static final long MIN_BACKOFF_MILLIS = 10000L;
    private final java.util.UUID id;
    private final java.util.Set tags;
    private final androidx.work.impl.model.WorkSpec workSpec;

    static {
        androidx.work.WorkRequest$Companion companion = new androidx.work.WorkRequest$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public WorkRequest(java.util.UUID id, androidx.work.impl.model.WorkSpec workSpec, java.util.Set tags) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        kotlin.jvm.internal.p.g((Object) workSpec, "workSpec");
        kotlin.jvm.internal.p.g((Object) tags, "tags");
        this.id = id;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    public java.util.UUID getId() {
        return this.id;
    }

    public final String getStringId() {
        java.util.UUID uUID = this.getId();
        String text = uUID.toString();
        kotlin.jvm.internal.p.f((Object) text, "id.toString()");
        return text;
    }

    public final java.util.Set getTags() {
        return this.tags;
    }

    public final androidx.work.impl.model.WorkSpec getWorkSpec() {
        return this.workSpec;
    }
}
