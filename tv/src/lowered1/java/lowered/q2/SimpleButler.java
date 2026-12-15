package lowered.q2;

/** SimpleButler.kt (q2.d) */
public final class SimpleButler {
    /** Lq2/d$b; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lm2/a; */
    public Object data;
    /** Lq2/b; */
    public Object busWrapper;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runSafely;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q2.SimpleButler$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.SimpleButler$b) o0).$init(o1);
        api.q2.SimpleButler.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.q2.SimpleButler.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.q2.SimpleButler.e = o0;
        return;
    }

    /** <init>(Lm2/a;Lq2/a;Lp2/M;)V */
    public static void initialize(Object self, Object data, Object busType, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.f(busType, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.q2.BusWrapper.$allocate();
        ((api.q2.BusWrapper) o0).$init(busType);
        ((api.q2.SimpleButler) self).$init$2(data, o0, threading);
        return;
    }

    /** <init>(Lm2/a;Lq2/b;Lp2/M;)V */
    public static void initialize$2(Object self, Object data, Object busWrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        o0 = "busWrapper";
        api.kotlin.jvm.internal.Intrinsics.f(busWrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.SimpleButler) self).data = data;
        ((api.q2.SimpleButler) self).busWrapper = busWrapper;
        data = api.q2.SimpleButler$a.$allocate();
        ((api.q2.SimpleButler$a) data).$init(threading);
        ((api.q2.SimpleButler) self).runSafely = data;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.q2.SimpleButler.e;
        return o0;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.q2.SimpleButler.d;
        o0 = ((api.q2.SimpleButler$b) o0).a();
        return o0;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q2.SimpleButler) self).busWrapper;
        o0 = ((api.q2.BusWrapper) o0).getBus();
        o1 = api.p2.Commons$i.b();
        ((api.X5.Observer) o0).c(o1);
        o0 = ((api.q2.SimpleButler) self).busWrapper;
        o1 = api.q2.State.Finished;
        ((api.q2.BusWrapper) o0).setState(o1);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SimpleButler) self).data;
        ((api.m2.CacheBox) o0).b();
        ((api.q2.SimpleButler) self).b();
        return;
    }

    /** d()Lq2/b; */
    public static Object getBusWrapper(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SimpleButler) self).busWrapper;
        return o0;
    }

    /** e()Lm2/a; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SimpleButler) self).data;
        return o0;
    }

    /** g(Ljava/lang/Object;)V */
    public static void g(Object self, Object data) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        o0 = ((api.q2.SimpleButler) self).busWrapper;
        o0 = ((api.q2.BusWrapper) o0).getBus();
        ((api.X5.Observer) o0).c(data);
        return;
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object processLambda) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "processLambda";
        api.kotlin.jvm.internal.Intrinsics.f(processLambda, o0);
        o0 = ((api.q2.SimpleButler) self).runSafely;
        o1 = api.q2.SimpleButler$c.$allocate();
        ((api.q2.SimpleButler$c) o1).$init(self, processLambda);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }
}
