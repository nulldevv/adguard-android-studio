package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$Factory$Companion) */
public final class ViewModelProvider$Factory$Companion {
    /** Landroidx/lifecycle/ViewModelProvider$Factory$Companion; */
    public static Object $$INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$Factory$Companion.$allocate();
        ((api.androidx.lifecycle.ViewModelProvider$Factory$Companion) o0).$init();
        api.androidx.lifecycle.ViewModelProvider$Factory$Companion.$$INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** from([Landroidx/lifecycle/viewmodel/ViewModelInitializer;)Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object from(Object self, Object initializers) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "initializers";
        api.kotlin.jvm.internal.Intrinsics.f(initializers, o0);
        o0 = api.androidx.lifecycle.viewmodel.InitializerViewModelFactory.$allocate();
        i1 = java.lang.reflect.Array.getLength(initializers);
        initializers = api.java.util.Arrays.copyOf$2(initializers, i1);
        initializers = bridge.Runtime.cast(initializers, api.androidx.lifecycle.viewmodel.ViewModelInitializer[].class);
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactory) o0).$init(initializers);
        return o0;
    }
}
