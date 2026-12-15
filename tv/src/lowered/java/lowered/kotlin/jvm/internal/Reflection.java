package lowered.kotlin.jvm.internal;

/** Reflection.java (kotlin.jvm.internal.G) */
public final class Reflection {
    /** Lkotlin/jvm/internal/H; */
    public static Object a;
    /** [Lkotlin/reflect/KClass; */
    public static Object[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.L6.ReflectionFactoryImpl.class;
                        o1 = ((api.java.lang.Class) o1).newInstance();
                        o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.internal.ReflectionFactory.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.kotlin.jvm.internal.ReflectionFactory.$allocate();
                    ((api.kotlin.jvm.internal.ReflectionFactory) o0).$init();
                case 6:
                    api.kotlin.jvm.internal.Reflection.a = o0;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.kotlin.reflect.KClass[i0];
                    api.kotlin.jvm.internal.Reflection.b = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/internal/m;)LI6/f; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).a(arg1);
        return arg1;
    }

    /** b(Ljava/lang/Class;)Lkotlin/reflect/KClass; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).b(arg1);
        return arg1;
    }

    /** c(Ljava/lang/Class;)LI6/e; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        o1 = "";
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).c(arg1, o1);
        return arg1;
    }

    /** d(Ljava/lang/Class;Ljava/lang/String;)LI6/e; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).c(arg1, arg2);
        return arg1;
    }

    /** e(Lkotlin/jvm/internal/s;)LI6/h; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).d(arg1);
        return arg1;
    }

    /** f(Lkotlin/jvm/internal/u;)LI6/i; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).e(arg1);
        return arg1;
    }

    /** g(Lkotlin/jvm/internal/y;)LI6/l; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).f(arg1);
        return arg1;
    }

    /** h(Lkotlin/jvm/internal/A;)LI6/m; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).g(arg1);
        return arg1;
    }

    /** i(Lkotlin/jvm/internal/l;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).h(arg1);
        return arg1;
    }

    /** j(Lkotlin/jvm/internal/r;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a;
        arg1 = ((api.kotlin.jvm.internal.ReflectionFactory) o0).i(arg1);
        return arg1;
    }
}
