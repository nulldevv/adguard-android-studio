package lowered.X7;

/** X7.D */
public abstract class D {
    /** LX7/D$a; */
    public static Object Key;

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public abstract void dispatch(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X7.D$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X7.D$a) o0).$init(o1);
        api.X7.D.Key = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.r6.e.h;
        ((api.r6.a) self).$init(o0);
        return;
    }

    /** dispatchYield(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatchYield(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.X7.D) self).dispatch(arg1, arg2);
        return;
    }

    /** get(Lr6/g$c;)Lr6/g$b; */
    public static Object get(Object self, Object arg1) throws Throwable {
        arg1 = api.r6.e$a.a(self, arg1);
        return arg1;
    }

    /** interceptContinuation(Lr6/d;)Lr6/d; */
    public static Object interceptContinuation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c8.j.$allocate();
        ((api.c8.j) o0).$init(self, arg1);
        return o0;
    }

    /** isDispatchNeeded(Lr6/g;)Z */
    public static int isDispatchNeeded(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** limitedParallelism(I)LX7/D; */
    public static Object limitedParallelism(Object self, int arg1) throws Throwable {
        Object o0 = null;
        api.c8.n.a(arg1);
        o0 = api.c8.m.$allocate();
        ((api.c8.m) o0).$init(self, arg1);
        return o0;
    }

    /** minusKey(Lr6/g$c;)Lr6/g; */
    public static Object minusKey(Object self, Object arg1) throws Throwable {
        arg1 = api.r6.e$a.b(self, arg1);
        return arg1;
    }

    /** plus(LX7/D;)LX7/D; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        return arg1;
    }

    /** releaseInterceptedContinuation(Lr6/d;)V */
    public static void releaseInterceptedContinuation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>";
        api.kotlin.jvm.internal.p.d(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.c8.j.class);
        ((api.c8.j) arg1).s();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.X7.K.a(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = api.X7.K.b(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
