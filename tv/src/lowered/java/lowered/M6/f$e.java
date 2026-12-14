package lowered.M6;

/** M6.f$e */
public final class f$e {

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o3 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
                    o0 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.p.e(o3, o0);
                    o0 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
                    o1 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) o0).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o4 = o1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o4 = o0;
                case 4:
                    o5 = ((api.java.lang.reflect.Constructor) arg1).getGenericParameterTypes();
                    o0 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.p.e(o5, o0);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    ((api.M6.f) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.M6.f) self).b(arg1);
        o0 = ((api.M6.f) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
        i1 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
        return arg1;
    }
}
