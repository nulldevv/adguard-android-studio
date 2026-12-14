package androidx.lifecycle.viewmodel;

/** InitializerViewModelFactory.kt */
public final class ViewModelInitializer {
    private final Class clazz;
    private final kotlin.jvm.functions.Function1 initializer;

    public ViewModelInitializer(Class clazz, kotlin.jvm.functions.Function1 initializer) {
        kotlin.jvm.internal.p.g((Object) clazz, "clazz");
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        this.clazz = clazz;
        this.initializer = initializer;
    }

    public final Class getClazz$lifecycle_viewmodel_release() {
        return this.clazz;
    }

    public final kotlin.jvm.functions.Function1 getInitializer$lifecycle_viewmodel_release() {
        return this.initializer;
    }
}
