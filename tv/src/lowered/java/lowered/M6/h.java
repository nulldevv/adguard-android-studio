package lowered.M6;

/** M6.h */
public final class h {
    /** Ljava/lang/reflect/Method; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/lang/reflect/Type; */
    public Object c;

    /** <init>(Ljava/lang/reflect/Method;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M6.h) self).a = arg1;
        ((api.M6.h) self).b = arg2;
        arg1 = ((api.java.lang.reflect.Method) arg1).getReturnType();
        arg2 = "getReturnType(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        ((api.M6.h) self).c = arg1;
        return;
    }

    /** <init>(Ljava/lang/reflect/Method;Ljava/util/List;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.M6.h) self).$init(arg1, arg2);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.h) self).b;
        return o0;
    }

    /** b(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.M6.h) self).a;
        i1 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i1);
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
        return arg1;
    }

    /** c([Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        api.M6.e$a.a(self, arg1);
        return;
    }

    /** d()Ljava/lang/reflect/Method; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.h) self).d();
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.h) self).c;
        return o0;
    }
}
