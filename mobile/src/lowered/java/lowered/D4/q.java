package lowered.D4;

/** D4.q */
public final class q {
    /** LD4/q$a; */
    public static Object e;
    /** LC3/a; */
    public static Object f;
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Lkotlin/jvm/functions/Function2; */
    public Object c;
    /** Lkotlin/jvm/functions/Function2; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.D4.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D4.q$a) o0).$init(o1);
        api.D4.q.e = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.D4.q.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.D4.q.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LD4/q;)Lkotlin/jvm/functions/Function2; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.D4.q) arg1).c;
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
                        o6 = api.D4.p.$allocate();
                        i1 = api.i3.g.p;
                        o2 = ((api.D4.q) self).a;
                        api.kotlin.jvm.internal.p.d(o2);
                        o3 = api.D4.q$b.$allocate();
                        ((api.D4.q$b) o3).$init(self);
                        o4 = ((api.D4.q) self).d;
                        api.kotlin.jvm.internal.p.d(o4);
                        o5 = ((api.D4.q) self).b;
                        o0 = o6;
                        ((api.D4.p) o0).$init(i1, o2, o3, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.D4.q.f;
                    o2 = "Failed to create RecyclerConfiguration";
                    ((api.C3.a) o1).warn(o2, o0);
                    i6 = 0;
                    o6 = null;
                case 3:
                    return o6;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function2;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "lambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D4.q) self).c = arg1;
        return;
    }

    /** d(Lkotlin/jvm/functions/Function2;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "lambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D4.q) self).d = arg1;
        return;
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.D4.q) self).b = arg1;
        return;
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.D4.q) self).a = arg1;
        return;
    }
}
