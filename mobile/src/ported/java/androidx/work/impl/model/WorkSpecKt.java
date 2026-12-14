package androidx.work.impl.model;

/** WorkSpec.kt */
public final class WorkSpecKt {
    private static final long NOT_ENQUEUED = -1L;

    private WorkSpecKt() {}

    public static final androidx.work.impl.model.WorkGenerationalId generationalId(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.g((Object) workSpec, "<this>");
        String text = workSpec.id;
        int value = workSpec.getGeneration();
        return new androidx.work.impl.model.WorkGenerationalId(text, value);
    }
}
