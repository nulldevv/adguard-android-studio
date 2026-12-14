package lowered.u3;

/** u3.a */
public final class a {
    /** Lm3/L; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Lm3/s; */
    public Object c;

    /** <init>(Ljava/lang/String;Lm3/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "customName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "executor";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        ((api.u3.a) self).$init(arg2);
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.u3.a) self).a = arg1;
        return;
    }

    /** g(Lu3/a;)Lm3/s; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.u3.a) arg1).c;
        return arg1;
    }

    /** h(Lu3/a;)Ljava/lang/Object; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.u3.a) arg1).b;
        return arg1;
    }

    /** i(Lu3/a;Lm3/s;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.u3.a) arg1).c = arg2;
        return;
    }

    /** j(Lu3/a;Ljava/lang/Object;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.u3.a) arg1).b = arg2;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.u3.a) self).n(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.m3.s) arg1).c();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u3.a) self).b;
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = (o0 instanceof api.u3.b ? 1 : 0);
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = o0;
                        o2 = bridge.Runtime.cast(o2, api.u3.b.class);
                        i2 = ((api.u3.b) o2).a();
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
                        o1 = api.u3.f$b.$allocate();
                        ((api.u3.f$b) o1).$init(o0);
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
                        o0 = ((api.u3.a) self).c;
                        if (o0 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.u3.a) self).m(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.u3.f$a.$allocate();
                        ((api.u3.f$a) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    arg1 = ((api.u3.a) self).p(o1, arg2);
                    return arg1;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.u3.a) self).l(arg1);
        arg1 = ((api.u3.f) arg1).a();
        return arg1;
    }

    /** d(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.u3.a) self).k(arg1);
        arg1 = ((api.u3.f) arg1).a();
        return arg1;
    }

    /** e(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u3.a) self).b;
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
                        o2 = api.u3.a$e.$allocate();
                        ((api.u3.a$e) o2).$init(arg1, o0);
                        arg1 = ((api.u3.a) self).m(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.u3.a) self).o(arg1, arg2);
                case 6:
                    return o1;
                case 7:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.u3.a) self).m(arg1);
                        o0 = api.u3.f$a.$allocate();
                        ((api.u3.f$a) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    arg1 = ((api.u3.a) self).p(o0, arg2);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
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
                        o0 = ((api.u3.a) self).b;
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

    /** k(Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.u3.a$a.e;
        arg1 = ((api.u3.a) self).f(arg1, o0);
        return arg1;
    }

    /** l(Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.u3.a$b.e;
        arg1 = ((api.u3.a) self).b(arg1, o0);
        return arg1;
    }

    /** m(Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlin.jvm.internal.G.$allocate();
        ((api.kotlin.jvm.internal.G) o0).$init();
        o1 = ((api.u3.a) self).a;
        o2 = api.u3.a$c.$allocate();
        ((api.u3.a$c) o2).$init(self, arg1, o0);
        arg1 = api.m3.F.b(o1, o2);
        ((api.kotlin.jvm.internal.G) o0).e = arg1;
        ((api.u3.a) self).c = arg1;
        return arg1;
    }

    /** n(Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "update";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.u3.a$d.e;
        arg1 = ((api.u3.a) self).e(arg1, o0);
        return arg1;
    }

    /** o(Lm3/s;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m3.s.$allocate();
        o1 = api.u3.a$f.$allocate();
        ((api.u3.a$f) o1).$init(arg1, arg2);
        ((api.m3.s) o0).$init(o1);
        return o0;
    }

    /** p(Lu3/f;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u3.f$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.u3.f$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.f$b.class);
                    arg1 = ((api.u3.f$b) arg1).b();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.u3.f$b) o0).$init(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.u3.f$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.u3.f$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.f$a.class);
                    arg1 = ((api.u3.f$a) arg1).b();
                    arg1 = ((api.u3.a) self).o(arg1, arg2);
                    ((api.u3.f$a) o0).$init(arg1);
                case 4:
                    return o0;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
