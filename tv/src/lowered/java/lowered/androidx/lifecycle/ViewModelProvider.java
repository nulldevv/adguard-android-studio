package lowered.androidx.lifecycle;

/** androidx.lifecycle.ViewModelProvider */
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
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.p.f(arg2, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "store";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "defaultCreationExtras";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.ViewModelProvider) self).store = arg1;
        ((api.androidx.lifecycle.ViewModelProvider) self).factory = arg2;
        ((api.androidx.lifecycle.ViewModelProvider) self).defaultCreationExtras = arg3;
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
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) arg1).getViewModelStore();
        o1 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.Companion;
        o1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) o1).defaultFactory$lifecycle_viewmodel_release(arg1);
        arg1 = api.androidx.lifecycle.ViewModelProviderGetKt.defaultCreationExtras(arg1);
        ((api.androidx.lifecycle.ViewModelProvider) self).$init(o0, o1, arg1);
        return;
    }

    /** <init>(Landroidx/lifecycle/ViewModelStoreOwner;Landroidx/lifecycle/ViewModelProvider$Factory;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "factory";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) arg1).getViewModelStore();
        arg1 = api.androidx.lifecycle.ViewModelProviderGetKt.defaultCreationExtras(arg1);
        ((api.androidx.lifecycle.ViewModelProvider) self).$init(o0, arg2, arg1);
        return;
    }

    /** get(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.java.lang.Class) arg1).getCanonicalName();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider) self).get(o0, arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Local and anonymous classes can not be ViewModels";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** get(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object get$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).store;
                    o0 = ((api.androidx.lifecycle.ViewModelStore) o0).get(arg1);
                    i1 = ((api.java.lang.Class) arg2).isInstance(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                    iA2 = (arg1 instanceof api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory ? 1 : 0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.c(o0);
                    ((api.androidx.lifecycle.ViewModelProvider$OnRequeryFactory) arg1).onRequery(o0);
                case 6:
                    arg1 = "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get";
                    api.kotlin.jvm.internal.p.d(o0, arg1);
                    return o0;
                case 7:
                    o0 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    o1 = ((api.androidx.lifecycle.ViewModelProvider) self).defaultCreationExtras;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).$init(o1);
                    o1 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, arg1);
                case 8:
                    try {
                        o1 = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                        arg2 = ((api.androidx.lifecycle.ViewModelProvider$Factory) o1).create(arg2, o0);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).factory;
                    arg2 = ((api.androidx.lifecycle.ViewModelProvider$Factory) o0).create(arg2);
                case 11:
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) self).store;
                    ((api.androidx.lifecycle.ViewModelStore) o0).put(arg1, arg2);
                    return arg2;
            }
        }
    }
}
