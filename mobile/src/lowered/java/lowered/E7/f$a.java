package lowered.E7;

/** E7.f$a */
public final class f$a {
    /** Ljava/lang/Object; */
    public Object f;

    /** <init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o3 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
                    o0 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = ((api.java.lang.reflect.Constructor) arg1).getGenericParameterTypes();
                    o1 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 2;
                    if (i1 > i2) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.reflect.Type[i0];
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = api.f7.i.l(o0, i2, i1);
                case 3:
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Type[].class);
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg1;
                    ((api.E7.f) o1).$init(o2, o3, o4, o5, o6);
                    ((api.E7.f$a) self).f = arg2;
                    return;
            }
        }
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
        i2 = 3;
        ((api.kotlin.jvm.internal.K) o1).$init(i2);
        o2 = ((api.E7.f$a) self).f;
        ((api.kotlin.jvm.internal.K) o1).a(o2);
        ((api.kotlin.jvm.internal.K) o1).b(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.K) o1).a(arg1);
        iA1 = ((api.kotlin.jvm.internal.K) o1).c();
        arg1 = new api.java.lang.Object[iA1];
        arg1 = ((api.kotlin.jvm.internal.K) o1).d(arg1);
        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
        return arg1;
    }
}
