package lowered.Q4;

/** Q4.a */
public final class a {
    /** Ljava/util/List; */
    public Object a;
    /** Lm3/e; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Ljava/util/ArrayList; */
    public Object d;

    /** <init>(Ljava/util/List;Lm3/e;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "classes";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "processEventReceived";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q4.a) self).a = arg1;
        ((api.Q4.a) self).b = arg2;
        ((api.Q4.a) self).c = arg3;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.Q4.a) self).d = arg1;
        return;
    }

    /** a(LQ4/a;)Lt7/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.Q4.a) arg1).c;
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q4.a) self).a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o2 = api.Q4.a$a.$allocate();
                    ((api.Q4.a$a) o2).$init(self);
                    ((api.Q4.a) self).c(o1, o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o0 = ((api.Q4.a) self).d;
        o1 = ((api.Q4.a) self).b;
        i7 = 14;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = arg1;
        o6 = arg2;
        arg1 = api.m3.e$a.a(o1, o2, i3, i4, i5, o6, i7, o8);
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.Q4.a) self).b;
        o1 = ((api.Q4.a) self).d;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
