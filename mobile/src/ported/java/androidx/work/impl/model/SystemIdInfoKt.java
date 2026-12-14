package androidx.work.impl.model;

/** SystemIdInfo.kt */
public final class SystemIdInfoKt {
    private SystemIdInfoKt() {}

    public static final androidx.work.impl.model.SystemIdInfo systemIdInfo(androidx.work.impl.model.WorkGenerationalId generationalId, int value) {
        kotlin.jvm.internal.p.g((Object) generationalId, "generationalId");
        String text = generationalId.getWorkSpecId();
        int value2 = generationalId.getGeneration();
        return new androidx.work.impl.model.SystemIdInfo(text, value2, value);
    }
}
