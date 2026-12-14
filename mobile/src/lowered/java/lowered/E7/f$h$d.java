package lowered.E7;

/** E7.f$h$d */
public final class f$h$d {
    /** [Ljava/lang/Object; */
    public Object[] g;

    /** <init>(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = "method";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "boundReceiverComponents";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.java.lang.reflect.Method) arg1).getGenericParameterTypes();
        o1 = "getGenericParameterTypes(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i1 = java.lang.reflect.Array.getLength(arg2);
        o0 = api.f7.i.F(o0, i1);
        i1 = 0;
        o1 = null;
        o2 = new api.java.lang.reflect.Type[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
        i2 = 0;
        o2 = null;
        ((api.E7.f$h) self).$init(arg1, i1, o0, o2);
        ((api.E7.f$h$d) self).g = arg2;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.E7.f) self).b(arg1);
        o0 = api.kotlin.jvm.internal.K.$allocate();
        i1 = 2;
        ((api.kotlin.jvm.internal.K) o0).$init(i1);
        o1 = ((api.E7.f$h$d) self).g;
        ((api.kotlin.jvm.internal.K) o0).b(o1);
        ((api.kotlin.jvm.internal.K) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.K) o0).c();
        arg1 = new api.java.lang.Object[iA1];
        arg1 = ((api.kotlin.jvm.internal.K) o0).d(arg1);
        i0 = 0;
        o0 = null;
        arg1 = ((api.E7.f$h) self).e(o0, arg1);
        return arg1;
    }

    /** f()[Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.f$h$d) self).g;
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E7.f$h$d) self).g;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }
}
