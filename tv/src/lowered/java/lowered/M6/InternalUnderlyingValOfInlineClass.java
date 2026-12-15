package lowered.M6;

/** InternalUnderlyingValOfInlineClass.kt (M6.h) */
public final class InternalUnderlyingValOfInlineClass {
    /** Ljava/lang/reflect/Method; */
    public Object unboxMethod;
    /** Ljava/util/List; */
    public Object parameterTypes;
    /** Ljava/lang/reflect/Type; */
    public Object returnType;

    /** <init>(Ljava/lang/reflect/Method;Ljava/util/List;)V */
    public static void initialize(Object self, Object unboxMethod, Object parameterTypes) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M6.InternalUnderlyingValOfInlineClass) self).unboxMethod = unboxMethod;
        ((api.M6.InternalUnderlyingValOfInlineClass) self).parameterTypes = parameterTypes;
        unboxMethod = ((api.java.lang.reflect.Method) unboxMethod).getReturnType();
        parameterTypes = "getReturnType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(unboxMethod, parameterTypes);
        ((api.M6.InternalUnderlyingValOfInlineClass) self).returnType = unboxMethod;
        return;
    }

    /** <init>(Ljava/lang/reflect/Method;Ljava/util/List;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.M6.InternalUnderlyingValOfInlineClass) self).$init(arg1, arg2);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object getParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.InternalUnderlyingValOfInlineClass) self).parameterTypes;
        return o0;
    }

    /** b(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object self, Object instance, Object args) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.f(args, o0);
        o0 = ((api.M6.InternalUnderlyingValOfInlineClass) self).unboxMethod;
        i1 = java.lang.reflect.Array.getLength(args);
        args = api.java.util.Arrays.copyOf$2(args, i1);
        instance = ((api.java.lang.reflect.Method) o0).invoke(instance, args);
        return instance;
    }

    /** c([Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        api.M6.Caller$a.a(self, arg1);
        return;
    }

    /** d()Ljava/lang/reflect/Method; */
    public static Object getMember2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.InternalUnderlyingValOfInlineClass) self).getMember();
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.InternalUnderlyingValOfInlineClass) self).returnType;
        return o0;
    }
}
