package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$Factory) */
public final class ViewModelProvider$Factory {
    /** Landroidx/lifecycle/ViewModelProvider$Factory$Companion; */
    public static Object Companion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$Factory$Companion.$$INSTANCE;
        api.androidx.lifecycle.ViewModelProvider$Factory.Companion = o0;
        return;
    }

    /** from([Landroidx/lifecycle/viewmodel/ViewModelInitializer;)Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$Factory.Companion;
        arg1 = ((api.androidx.lifecycle.ViewModelProvider$Factory$Companion) o0).from(arg1);
        return arg1;
    }

    /** create(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object create(Object self, Object modelClass) throws Throwable {
        Object o0 = null;
        o0 = "modelClass";
        api.kotlin.jvm.internal.Intrinsics.f(modelClass, o0);
        modelClass = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.";
        ((api.java.lang.UnsupportedOperationException) modelClass).$init(o0);
        throw (Throwable) modelClass;
    }

    /** create(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel; */
    public static Object create2(Object self, Object modelClass, Object extras) throws Throwable {
        Object o0 = null;
        o0 = "modelClass";
        api.kotlin.jvm.internal.Intrinsics.f(modelClass, o0);
        o0 = "extras";
        api.kotlin.jvm.internal.Intrinsics.f(extras, o0);
        modelClass = ((api.androidx.lifecycle.ViewModelProvider$Factory) self).create(modelClass);
        return modelClass;
    }
}
