package lowered.n3;

/** SimpleButler.kt (n3.d) */
public final class SimpleButler {
    /** Ln3/d$b; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Lj3/a; */
    public Object data;
    /** Ln3/b; */
    public Object busWrapper;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runSafely;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n3.SimpleButler$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n3.SimpleButler$b) o0).$init(o1);
        api.n3.SimpleButler.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.n3.SimpleButler.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.n3.SimpleButler.e = o0;
        return;
    }

    /** <init>(Lj3/a;Ln3/a;Lm3/N;)V */
    public static void initialize(Object self, Object data, Object busType, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(data, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.g(busType, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.n3.BusWrapper.$allocate();
        ((api.n3.BusWrapper) o0).$init(busType);
        ((api.n3.SimpleButler) self).$init$2(data, o0, threading);
        return;
    }

    /** <init>(Lj3/a;Ln3/b;Lm3/N;)V */
    public static void initialize$2(Object self, Object data, Object busWrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(data, o0);
        o0 = "busWrapper";
        api.kotlin.jvm.internal.Intrinsics.g(busWrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n3.SimpleButler) self).data = data;
        ((api.n3.SimpleButler) self).busWrapper = busWrapper;
        data = api.n3.SimpleButler$a.$allocate();
        ((api.n3.SimpleButler$a) data).$init(threading);
        ((api.n3.SimpleButler) self).runSafely = data;
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.n3.SimpleButler.e;
        return o0;
    }

    /** f()LC3/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.n3.SimpleButler.d;
        o0 = ((api.n3.SimpleButler$b) o0).a();
        return o0;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n3.SimpleButler) self).busWrapper;
        o0 = ((api.n3.BusWrapper) o0).getBus();
        o1 = api.m3.Commons$j.b();
        ((api.P6.Observer) o0).c(o1);
        o0 = ((api.n3.SimpleButler) self).busWrapper;
        o1 = api.n3.State.Finished;
        ((api.n3.BusWrapper) o0).setState(o1);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.SimpleButler) self).data;
        ((api.j3.CacheBox) o0).b();
        ((api.n3.SimpleButler) self).b();
        return;
    }

    /** d()Ln3/b; */
    public static Object getBusWrapper(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.SimpleButler) self).busWrapper;
        return o0;
    }

    /** e()Lj3/a; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.SimpleButler) self).data;
        return o0;
    }

    /** g(Ljava/lang/Object;)V */
    public static void g(Object self, Object data) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(data, o0);
        o0 = ((api.n3.SimpleButler) self).busWrapper;
        o0 = ((api.n3.BusWrapper) o0).getBus();
        ((api.P6.Observer) o0).c(data);
        return;
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object processLambda) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "processLambda";
        api.kotlin.jvm.internal.Intrinsics.g(processLambda, o0);
        o0 = ((api.n3.SimpleButler) self).runSafely;
        o1 = api.n3.SimpleButler$c.$allocate();
        ((api.n3.SimpleButler$c) o1).$init(self, processLambda);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }
}
