package lowered.M6;

/** M6.f$h$c */
public final class f$h$c {
    /** Ljava/lang/Object; */
    public Object g;

    /** <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.java.lang.reflect.Method) arg1).getGenericParameterTypes();
                    o1 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 > i3) { block = 2; continue; }
                case 1:
                    o0 = new api.java.lang.reflect.Type[i2];
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.n6.i.l(o0, i3, i1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
                    i1 = 0;
                    o1 = null;
                    ((api.M6.f$h) self).$init(arg1, i2, o0, o1);
                    ((api.M6.f$h$c) self).g = arg2;
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.M6.f) self).b(arg1);
        o0 = api.kotlin.jvm.internal.J.$allocate();
        i1 = 2;
        ((api.kotlin.jvm.internal.J) o0).$init(i1);
        o1 = ((api.M6.f$h$c) self).g;
        ((api.kotlin.jvm.internal.J) o0).a(o1);
        ((api.kotlin.jvm.internal.J) o0).b(arg1);
        iA1 = ((api.kotlin.jvm.internal.J) o0).c();
        arg1 = new api.java.lang.Object[iA1];
        arg1 = ((api.kotlin.jvm.internal.J) o0).d(arg1);
        i0 = 0;
        o0 = null;
        arg1 = ((api.M6.f$h) self).e(o0, arg1);
        return arg1;
    }

    /** f()Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.f$h$c) self).g;
        return o0;
    }
}
