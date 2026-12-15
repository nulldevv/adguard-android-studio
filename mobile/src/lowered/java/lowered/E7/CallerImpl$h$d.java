package lowered.E7;

/** CallerImpl.kt (E7.f$h$d) */
public final class CallerImpl$h$d {
    /** [Ljava/lang/Object; */
    public Object[] boundReceiverComponents;

    /** <init>(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V */
    public static void initialize(Object self, Object method, Object boundReceiverComponents) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = "method";
        api.kotlin.jvm.internal.Intrinsics.g(method, o0);
        o0 = "boundReceiverComponents";
        api.kotlin.jvm.internal.Intrinsics.g(boundReceiverComponents, o0);
        o0 = ((api.java.lang.reflect.Method) method).getGenericParameterTypes();
        o1 = "getGenericParameterTypes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i1 = java.lang.reflect.Array.getLength(boundReceiverComponents);
        o0 = api.f7.i.F(o0, i1);
        i1 = 0;
        o1 = null;
        o2 = new api.java.lang.reflect.Type[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
        i2 = 0;
        o2 = null;
        ((api.E7.CallerImpl$h) self).$init(method, i1, o0, o2);
        ((api.E7.CallerImpl$h$d) self).boundReceiverComponents = boundReceiverComponents;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        ((api.E7.CallerImpl) self).b(args);
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 2;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.E7.CallerImpl$h$d) self).boundReceiverComponents;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(o1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(args);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        args = new api.java.lang.Object[iA1];
        args = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(args);
        i0 = 0;
        o0 = null;
        args = ((api.E7.CallerImpl$h) self).e(o0, args);
        return args;
    }

    /** f()[Ljava/lang/Object; */
    public static Object getBoundReceiverComponents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.CallerImpl$h$d) self).boundReceiverComponents;
        return o0;
    }

    /** g()I */
    public static int getReceiverComponentsCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E7.CallerImpl$h$d) self).boundReceiverComponents;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }
}
