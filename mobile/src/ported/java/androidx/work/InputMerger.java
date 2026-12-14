package androidx.work;

/** InputMerger.kt */
public abstract class InputMerger {
    public InputMerger() {}

    public abstract androidx.work.Data merge(java.util.List list);
}
