package androidx.work;

/** InputMergerFactory.kt */
public abstract class InputMergerFactory {
    public InputMergerFactory() {}

    public abstract androidx.work.InputMerger createInputMerger(String text);

    public final androidx.work.InputMerger createInputMergerWithDefaultFallback(String className) {
        kotlin.jvm.internal.p.f((Object) className, "className");
        androidx.work.InputMerger inputMerger = this.createInputMerger(className);
        if (inputMerger != null) {
            return inputMerger;
        }
        return androidx.work.InputMergerKt.fromClassName(className);
    }
}
