package lowered.androidx.lifecycle.viewmodel;

/** InitializerViewModelFactory.kt (androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) */
public final class InitializerViewModelFactoryBuilder {
    /** Ljava/util/List; */
    public Object initializers;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) self).initializers = o0;
        return;
    }

    /** addInitializer(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V */
    public static void addInitializer(Object self, Object clazz, Object initializer) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "clazz";
        api.kotlin.jvm.internal.Intrinsics.f(clazz, o0);
        o0 = "initializer";
        api.kotlin.jvm.internal.Intrinsics.f(initializer, o0);
        o0 = ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) self).initializers;
        o1 = api.androidx.lifecycle.viewmodel.ViewModelInitializer.$allocate();
        clazz = api.A6.JvmClassMapping.b(clazz);
        ((api.androidx.lifecycle.viewmodel.ViewModelInitializer) o1).$init(clazz, initializer);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** build()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.lifecycle.viewmodel.InitializerViewModelFactory.$allocate();
        o1 = ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) self).initializers;
        i2 = 0;
        o2 = null;
        o2 = new api.androidx.lifecycle.viewmodel.ViewModelInitializer[i2];
        o1 = ((api.java.util.Collection) o1).toArray(o2);
        o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.viewmodel.ViewModelInitializer[].class);
        i2 = java.lang.reflect.Array.getLength(o1);
        o1 = api.java.util.Arrays.copyOf$2(o1, i2);
        o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.viewmodel.ViewModelInitializer[].class);
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactory) o0).$init(o1);
        return o0;
    }
}
