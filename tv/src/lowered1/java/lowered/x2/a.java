package lowered.x2;

/** x2.a */
public final class a {
    /** Lp2/K; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Lp2/r; */
    public Object c;

    /** <init>(Ljava/lang/String;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "customName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "executor";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        ((api.x2.a) self).$init(arg2);
        return;
    }

    /** <init>(Lp2/K;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.x2.a) self).a = arg1;
        return;
    }

    /** c(Lx2/a;)Lp2/r; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.x2.a) arg1).c;
        return arg1;
    }

    /** d(Lx2/a;)Ljava/lang/Object; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.x2.a) arg1).b;
        return arg1;
    }

    /** e(Lx2/a;Lp2/r;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.x2.a) arg1).c = arg2;
        return;
    }

    /** f(Lx2/a;Ljava/lang/Object;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.x2.a) arg1).b = arg2;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.x2.a) self).l(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.p2.r) arg1).c();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.x2.a) self).i(arg1);
        arg1 = ((api.x2.f) arg1).a();
        return arg1;
    }

    /** g(Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.x2.a$a.e;
        arg1 = ((api.x2.a) self).h(arg1, o0);
        return arg1;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.a) self).b;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.x2.a) self).k(arg1);
                        o0 = api.x2.f$a.$allocate();
                        ((api.x2.f$a) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    arg1 = ((api.x2.a) self).o(o0, arg2);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.x2.a$b.e;
        arg1 = ((api.x2.a) self).j(arg1, o0);
        return arg1;
    }

    /** j(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.a) self).b;
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = (o0 instanceof api.x2.b ? 1 : 0);
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = o0;
                        o2 = bridge.Runtime.cast(o2, api.x2.b.class);
                        i2 = ((api.x2.b) o2).a();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = api.x2.f$b.$allocate();
                        ((api.x2.f$b) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.x2.a) self).c;
                        if (o0 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.x2.a) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.x2.f$a.$allocate();
                        ((api.x2.f$a) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    arg1 = ((api.x2.a) self).o(o1, arg2);
                    return arg1;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlin.jvm.internal.F.$allocate();
        ((api.kotlin.jvm.internal.F) o0).$init();
        o1 = ((api.x2.a) self).a;
        o2 = api.x2.a$c.$allocate();
        ((api.x2.a$c) o2).$init(self, arg1, o0);
        arg1 = api.p2.E.b(o1, o2);
        ((api.kotlin.jvm.internal.F) o0).e = arg1;
        ((api.x2.a) self).c = arg1;
        return arg1;
    }

    /** l(Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "update";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.x2.a$d.e;
        arg1 = ((api.x2.a) self).m(arg1, o0);
        return arg1;
    }

    /** m(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.a) self).b;
                        i1 = 0;
                        o1 = null;
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        arg1 = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o2 = api.x2.a$e.$allocate();
                        ((api.x2.a$e) o2).$init(arg1, o0);
                        arg1 = ((api.x2.a) self).k(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.x2.a) self).n(arg1, arg2);
                case 6:
                    return o1;
                case 7:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Lp2/r;Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p2.r.$allocate();
        o1 = api.x2.a$f.$allocate();
        ((api.x2.a$f) o1).$init(arg1, arg2);
        ((api.p2.r) o0).$init(o1);
        return o0;
    }

    /** o(Lx2/f;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.x2.f$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.x2.f$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.x2.f$b.class);
                    arg1 = ((api.x2.f$b) arg1).b();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.x2.f$b) o0).$init(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.x2.f$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.x2.f$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.x2.f$a.class);
                    arg1 = ((api.x2.f$a) arg1).b();
                    arg1 = ((api.x2.a) self).n(arg1, arg2);
                    ((api.x2.f$a) o0).$init(arg1);
                case 4:
                    return o0;
                case 5:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
