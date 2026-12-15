package lowered.D4;

/** Recycler.kt (D4.q) */
public final class Recycler$q {
    /** LD4/q$a; */
    public static Object e;
    /** LC3/a; */
    public static Object f;
    /** Ljava/util/List; */
    public Object values;
    /** Ljava/lang/Object; */
    public Object selected;
    /** Lkotlin/jvm/functions/Function2; */
    public Object binder;
    /** Lkotlin/jvm/functions/Function2; */
    public Object selector;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.D4.Recycler$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D4.Recycler$a) o0).$init(o1);
        api.D4.Recycler$q.e = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.D4.Recycler$q.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.D4.Recycler$q.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LD4/q;)Lkotlin/jvm/functions/Function2; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.D4.Recycler$q) arg1).binder;
        return arg1;
    }

    /** b()LD4/p; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o6 = api.D4.Recycler$p.$allocate();
                        i1 = api.i3.g.p;
                        o2 = ((api.D4.Recycler$q) self).values;
                        api.kotlin.jvm.internal.Intrinsics.d(o2);
                        o3 = api.D4.Recycler$b.$allocate();
                        ((api.D4.Recycler$b) o3).$init(self);
                        o4 = ((api.D4.Recycler$q) self).selector;
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
                        o5 = ((api.D4.Recycler$q) self).selected;
                        o0 = o6;
                        ((api.D4.Recycler$p) o0).$init(i1, o2, o3, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.D4.Recycler$q.f;
                    o2 = "Failed to create RecyclerConfiguration";
                    ((api.C3.AsyncLoggerDecorator) o1).warn(o2, o0);
                    i6 = 0;
                    o6 = null;
                case 3:
                    return o6;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function2;)V */
    public static void c(Object self, Object lambda) throws Throwable {
        Object o0 = null;
        o0 = "lambda";
        api.kotlin.jvm.internal.Intrinsics.g(lambda, o0);
        ((api.D4.Recycler$q) self).binder = lambda;
        return;
    }

    /** d(Lkotlin/jvm/functions/Function2;)V */
    public static void d(Object self, Object lambda) throws Throwable {
        Object o0 = null;
        o0 = "lambda";
        api.kotlin.jvm.internal.Intrinsics.g(lambda, o0);
        ((api.D4.Recycler$q) self).selector = lambda;
        return;
    }

    /** e(Ljava/lang/Object;)V */
    public static void setSelected(Object self, Object arg1) throws Throwable {
        ((api.D4.Recycler$q) self).selected = arg1;
        return;
    }

    /** f(Ljava/util/List;)V */
    public static void setValues(Object self, Object arg1) throws Throwable {
        ((api.D4.Recycler$q) self).values = arg1;
        return;
    }
}
