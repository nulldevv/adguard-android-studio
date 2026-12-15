package lowered.M6;

/** CallerImpl.kt (M6.f$e) */
public final class CallerImpl$e {

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize(Object self, Object constructor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(constructor, o0);
                    o3 = ((api.java.lang.reflect.Constructor) constructor).getDeclaringClass();
                    o0 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                    o0 = ((api.java.lang.reflect.Constructor) constructor).getDeclaringClass();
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
                    o5 = ((api.java.lang.reflect.Constructor) constructor).getGenericParameterTypes();
                    o0 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o0);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = constructor;
                    ((api.M6.CallerImpl) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.f(args, o0);
        ((api.M6.CallerImpl) self).b(args);
        o0 = ((api.M6.CallerImpl) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
        i1 = java.lang.reflect.Array.getLength(args);
        args = api.java.util.Arrays.copyOf$2(args, i1);
        args = ((api.java.lang.reflect.Constructor) o0).newInstance(args);
        return args;
    }
}
