package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider) */
public final class ViewModelProvider {
    /** Landroidx/lifecycle/viewmodel/CreationExtras; */
    public Object defaultCreationExtras;
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public Object factory;
    /** Landroidx/lifecycle/ViewModelStore; */
    public Object store;

    /** <init>(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.androidx.lifecycle.ViewModelProvider) o1).$init(o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;)V */
    public static void initialize$2(Object self, Object store, Object factory, Object defaultCreationExtras) throws Throwable {
        Object o0 = null;
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(store, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.Intrinsics.g(factory, o0);
        o0 = "defaultCreationExtras";
        api.kotlin.jvm.internal.Intrinsics.g(defaultCreationExtras, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.ViewModelProvider) self).store = store;
        ((api.androidx.lifecycle.ViewModelProvider) self).factory = factory;
        ((api.androidx.lifecycle.ViewModelProvider) self).defaultCreationExtras = defaultCreationExtras;
        return;
    }

    /** <init>(Landroidx/lifecycle/ViewModelStore;Landroidx/lifecycle/ViewModelProvider$Factory;Landroidx/lifecycle/viewmodel/CreationExtras;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
                case 2:
                    ((api.androidx.lifecycle.ViewModelProvider) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Landroidx/lifecycle/ViewModelStoreOwner;)V */
    public static void initialize$4(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) owner).getViewModelStore();
        o1 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.Companion;
        o1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) o1).defaultFactory(owner);
        owner = api.androidx.lifecycle.ViewModelProviderGetKt.defaultCreationExtras(owner);
        ((api.androidx.lifecycle.ViewModelProvider) self).$init(o0, o1, owner);
        return;
    }

    /** <init>(Landroidx/lifecycle/ViewModelStoreOwner;Landroidx/lifecycle/ViewModelProvider$Factory;)V */
    public static void initialize$5(Object self, Object owner, Object factory) throws Throwable {
        Object o0 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.Intrinsics.g(factory, o0);
        o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) owner).getViewModelStore();
        owner = api.androidx.lifecycle.ViewModelProviderGetKt.defaultCreationExtras(owner);
        ((api.androidx.lifecycle.ViewModelProvider) self).$init(o0, factory, owner);
        return;
    }

    /** get(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object get(Object self, Object modelClass) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.Intrinsics.g(modelClass, o0);
                    o0 = ((api.java.lang.Class) modelClass).getCanonicalName();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    modelClass = ((api.androidx.lifecycle.ViewModelProvider) self).get(o0, modelClass);
                    return modelClass;
                case 2:
                    modelClass = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Local and anonymous classes can not be ViewModels";
                    ((api.java.lang.IllegalArgumentException) modelClass).$init(o0);
                    throw (Throwable) modelClass;
            }
        }
    }

    /** get(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object get2(Object self, Object key, Object modelClass) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.Intrinsics.g(modelClass, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).store;
                    o0 = ((api.androidx.lifecycle.ViewModelStore) o0).get(key);
                    i1 = ((api.java.lang.Class) modelClass).isInstance(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    key = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                    iA2 = (key instanceof api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory ? 1 : 0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    key = bridge.Runtime.cast(key, api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    key = null;
                case 4:
                    if (key == null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory) key).onRequery(o0);
                case 6:
                    key = "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, key);
                    return o0;
                case 7:
                    o0 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    o1 = ((api.androidx.lifecycle.ViewModelProvider) self).defaultCreationExtras;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).$init(o1);
                    o1 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, key);
                case 8:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                        modelClass = ((api.androidx.lifecycle.ViewModelProvider$Factory) o1).create(modelClass, o0);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                    modelClass = ((api.androidx.lifecycle.ViewModelProvider$Factory) o0).create(modelClass);
                case 11:
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).store;
                    ((api.androidx.lifecycle.ViewModelStore) o0).put(key, modelClass);
                    return modelClass;
            }
        }
    }
}
