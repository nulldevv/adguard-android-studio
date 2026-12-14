package androidx.lifecycle.viewmodel;

/** InitializerViewModelFactory.kt */
public final class InitializerViewModelFactoryKt {
    private InitializerViewModelFactoryKt() {}

    public static final void initializer(androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder, kotlin.jvm.functions.Function1 initializer) {
        kotlin.jvm.internal.p.g((Object) initializerViewModelFactoryBuilder, "<this>");
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        kotlin.jvm.internal.p.m(4, "VM");
        Class type = androidx.lifecycle.ViewModel.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        initializerViewModelFactoryBuilder.addInitializer(kClass, initializer);
    }

    public static final androidx.lifecycle.ViewModelProvider$Factory viewModelFactory(kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder();
        builder.invoke((Object) initializerViewModelFactoryBuilder);
        return initializerViewModelFactoryBuilder.build();
    }
}
