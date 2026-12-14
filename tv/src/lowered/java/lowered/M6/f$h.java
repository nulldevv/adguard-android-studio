package lowered.M6;

/** M6.f$h */
public final class f$h {
    public boolean f;

    /** <init>(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.java.lang.reflect.Method) arg1).getGenericReturnType();
                    o0 = "getGenericReturnType(...)";
                    api.kotlin.jvm.internal.p.e(o2, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.java.lang.reflect.Method) arg1).getDeclaringClass();
                case 2:
                    o3 = oA2;
                    block = 4; continue;
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    block = 2; continue;
                case 4:
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    o4 = arg3;
                    ((api.M6.f) o0).$init(o1, o2, o3, o4, o5);
                    arg1 = ((api.M6.f) self).getReturnType();
                    oA2 = api.java.lang.Void.TYPE;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, oA2);
                    ((api.M6.f$h) self).f = iA1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA4 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    arg2 = api.java.lang.reflect.Modifier.isStatic(arg2);
                    arg2 = arg2 ^ 1;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.lang.reflect.Method) arg1).getGenericParameterTypes();
                    oA4 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.p.e(arg3, oA4);
                case 4:
                    arg4 = 0;
                    oA4 = null;
                    ((api.M6.f$h) self).$init(arg1, arg2, arg3, oA4);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.M6.f$h) self).$init(arg1, arg2, arg3);
        return;
    }

    /** e(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.M6.f) self).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, i1);
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                    iA2 = ((api.M6.f$h) self).f;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.E.a;
                case 2:
                    return arg1;
            }
        }
    }
}
