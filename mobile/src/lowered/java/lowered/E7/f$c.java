package lowered.E7;

/** E7.f$c */
public final class f$c {
    /** Ljava/lang/Object; */
    public Object f;

    /** <init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i6 = 0;
        o0 = "constructor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o3 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
        o0 = "getDeclaringClass(...)";
        api.kotlin.jvm.internal.p.f(o3, o0);
        o5 = ((api.java.lang.reflect.Constructor) arg1).getGenericParameterTypes();
        o0 = "getGenericParameterTypes(...)";
        api.kotlin.jvm.internal.p.f(o5, o0);
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        ((api.E7.f) o1).$init(o2, o3, o4, o5, o6);
        ((api.E7.f$c) self).f = arg2;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.E7.f) self).b(arg1);
        o0 = ((api.E7.f) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
        o1 = api.kotlin.jvm.internal.K.$allocate();
        i2 = 2;
        ((api.kotlin.jvm.internal.K) o1).$init(i2);
        o2 = ((api.E7.f$c) self).f;
        ((api.kotlin.jvm.internal.K) o1).a(o2);
        ((api.kotlin.jvm.internal.K) o1).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.K) o1).c();
        arg1 = new api.java.lang.Object[iA1];
        arg1 = ((api.kotlin.jvm.internal.K) o1).d(arg1);
        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
        return arg1;
    }
}
