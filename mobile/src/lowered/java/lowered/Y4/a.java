package lowered.Y4;

/** Y4.a */
public final class a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Lm3/b; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.Y4.a) self).a = arg1;
        arg1 = api.m3.b.$allocate();
        i0 = 0;
        o0 = null;
        ((api.m3.b) arg1).$init(o0);
        ((api.Y4.a) self).b = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.java.util.HashMap) arg1).$init(o0);
        ((api.Y4.a) self).c = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.Y4.a) self).d = arg1;
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "main";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.Y4.a$a.$allocate();
        ((api.Y4.a$a) o0).$init(arg1);
        ((api.Y4.a) self).$init$2(o0);
        return;
    }

    /** a(LB3/b;LB3/c;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.B3.d.class);
        ((api.Y4.a) self).d(arg1, arg2);
        return;
    }

    /** b()Lm3/b; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y4.a) self).b;
        return o0;
    }

    /** c(LB3/b;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.Y4.a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.B3.b) arg1).a(self);
                        o1 = ((api.Y4.a) self).c;
                        ((api.java.util.Map) o1).put(arg1, arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(LB3/b;LB3/d;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.B3.d.Destroyed;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    ((api.Y4.a) self).f(arg1);
                case 2:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Y4.a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.Y4.a) self).c;
                        o1 = api.f7.L.u(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.Y4.a) self).b;
                    ((api.m3.b) o0).b(arg1);
                    o0 = ((api.java.util.Map) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.B3.b.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                    o3 = ((api.Y4.a) self).a;
                    o4 = api.Y4.a$b.$allocate();
                    ((api.Y4.a$b) o4).$init(o2, o1, arg1);
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(LB3/b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Y4.a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.Y4.a) self).c;
                        ((api.java.util.HashMap) o1).remove(arg1);
                        ((api.B3.b) arg1).d(self);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
