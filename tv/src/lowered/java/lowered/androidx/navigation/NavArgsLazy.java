package lowered.androidx.navigation;

/** NavArgsLazy.kt (androidx.navigation.NavArgsLazy) */
public final class NavArgsLazy {
    /** LB6/a; */
    public Object argumentProducer;
    /** Landroidx/navigation/NavArgs; */
    public Object cached;
    /** Lkotlin/reflect/KClass; */
    public Object navArgsClass;

    /** <init>(Lkotlin/reflect/KClass;LB6/a;)V */
    public static void initialize(Object self, Object navArgsClass, Object argumentProducer) throws Throwable {
        Object o0 = null;
        o0 = "navArgsClass";
        api.kotlin.jvm.internal.Intrinsics.f(navArgsClass, o0);
        o0 = "argumentProducer";
        api.kotlin.jvm.internal.Intrinsics.f(argumentProducer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavArgsLazy) self).navArgsClass = navArgsClass;
        ((api.androidx.navigation.NavArgsLazy) self).argumentProducer = argumentProducer;
        return;
    }

    /** getValue()Landroidx/navigation/NavArgs; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavArgsLazy) self).cached;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavArgsLazy) self).argumentProducer;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                    o1 = api.androidx.navigation.NavArgsLazyKt.getMethodMap();
                    o2 = ((api.androidx.navigation.NavArgsLazy) self).navArgsClass;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Method.class);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.navigation.NavArgsLazy) self).navArgsClass;
                    o1 = api.A6.JvmClassMapping.b(o1);
                    o2 = api.androidx.navigation.NavArgsLazyKt.getMethodSignature();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.java.util.Arrays.copyOf$2(o2, i3);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class[].class);
                    o3 = "fromBundle";
                    o1 = ((api.java.lang.Class) o1).getMethod(o3, o2);
                    o2 = api.androidx.navigation.NavArgsLazyKt.getMethodMap();
                    o3 = ((api.androidx.navigation.NavArgsLazy) self).navArgsClass;
                    ((api.java.util.Map) o2).put(o3, o1);
                    o2 = "navArgsClass.java.getMet\u2026hod\n                    }";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                case 3:
                    i2 = 0;
                    o2 = null;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = ((api.java.lang.reflect.Method) o1).invoke(o2, o0);
                    o1 = "null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavArgs.class);
                    ((api.androidx.navigation.NavArgsLazy) self).cached = o0;
                case 4:
                    return o0;
            }
        }
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavArgsLazy) self).getValue();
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
                    o0 = ((api.androidx.navigation.NavArgsLazy) self).cached;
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
