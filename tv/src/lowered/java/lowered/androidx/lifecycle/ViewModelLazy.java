package lowered.androidx.lifecycle;

/** ViewModelLazy.kt (androidx.lifecycle.ViewModelLazy) */
public final class ViewModelLazy {
    /** Landroidx/lifecycle/ViewModel; */
    public Object cached;
    /** LB6/a; */
    public Object extrasProducer;
    /** LB6/a; */
    public Object factoryProducer;
    /** LB6/a; */
    public Object storeProducer;
    /** Lkotlin/reflect/KClass; */
    public Object viewModelClass;

    /** <init>(Lkotlin/reflect/KClass;LB6/a;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "viewModelClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "storeProducer";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "factoryProducer";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        ((api.androidx.lifecycle.ViewModelLazy) o1).$init(o2, o3, o4, o5, i6, o7);
        return;
    }

    /** <init>(Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)V */
    public static void initialize$2(Object self, Object viewModelClass, Object storeProducer, Object factoryProducer, Object extrasProducer) throws Throwable {
        Object o0 = null;
        o0 = "viewModelClass";
        api.kotlin.jvm.internal.Intrinsics.f(viewModelClass, o0);
        o0 = "storeProducer";
        api.kotlin.jvm.internal.Intrinsics.f(storeProducer, o0);
        o0 = "factoryProducer";
        api.kotlin.jvm.internal.Intrinsics.f(factoryProducer, o0);
        o0 = "extrasProducer";
        api.kotlin.jvm.internal.Intrinsics.f(extrasProducer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.ViewModelLazy) self).viewModelClass = viewModelClass;
        ((api.androidx.lifecycle.ViewModelLazy) self).storeProducer = storeProducer;
        ((api.androidx.lifecycle.ViewModelLazy) self).factoryProducer = factoryProducer;
        ((api.androidx.lifecycle.ViewModelLazy) self).extrasProducer = extrasProducer;
        return;
    }

    /** <init>(Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.lifecycle.ViewModelLazy$1.INSTANCE;
                case 2:
                    ((api.androidx.lifecycle.ViewModelLazy) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getValue()Landroidx/lifecycle/ViewModel; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModelLazy) self).cached;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.ViewModelLazy) self).factoryProducer;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ViewModelProvider$Factory.class);
                    o1 = ((api.androidx.lifecycle.ViewModelLazy) self).storeProducer;
                    o1 = ((api.B6.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.ViewModelStore.class);
                    o2 = api.androidx.lifecycle.ViewModelProvider.$allocate();
                    o3 = ((api.androidx.lifecycle.ViewModelLazy) self).extrasProducer;
                    o3 = ((api.B6.Functions$a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.androidx.lifecycle.viewmodel.CreationExtras.class);
                    ((api.androidx.lifecycle.ViewModelProvider) o2).$init(o1, o0, o3);
                    o0 = ((api.androidx.lifecycle.ViewModelLazy) self).viewModelClass;
                    o0 = api.A6.JvmClassMapping.b(o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider) o2).get(o0);
                    ((api.androidx.lifecycle.ViewModelLazy) self).cached = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ViewModelLazy) self).getValue();
        return o0;
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModelLazy) self).cached;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
