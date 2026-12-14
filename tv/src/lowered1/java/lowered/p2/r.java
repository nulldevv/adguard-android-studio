package lowered.p2;

/** p2.r */
public final class r {
    /** LB6/a; */
    public Object a;
    /** Lp2/v; */
    public Object b;
    public boolean c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Ljava/lang/Throwable; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.m6.E.a;
        ((api.p2.r) self).$init(o0, o1);
        return;
    }

    /** <init>(LB6/a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.m6.E.a;
        ((api.p2.r) self).$init(arg1, o0);
        return;
    }

    /** <init>(LB6/a;Lm6/E;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.p2.r) self).a = arg1;
        arg1 = api.p2.v.$allocate();
        ((api.p2.v) arg1).$init();
        ((api.p2.r) self).b = arg1;
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.B6.a) arg1).invoke();
                        ((api.p2.r) self).b(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    ((api.p2.r) self).b(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.r) self).b;
                    ((api.p2.v) o0).b();
                case 1:
                    try {
                        i0 = ((api.p2.r) self).c;
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.r) self).d = arg1;
                        ((api.p2.r) self).e = arg2;
                        iA1 = 1;
                        ((api.p2.r) self).c = iA1;
                        arg1 = ((api.p2.r) self).b;
                        ((api.p2.v) arg1).c();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    arg1 = ((api.p2.r) self).b;
                    ((api.p2.v) arg1).d();
                    return;
                case 6:
                    arg2 = ((api.p2.r) self).b;
                    ((api.p2.v) arg2).d();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Ljava/lang/Object; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.r) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.B6.a) o0).invoke();
                    return o0;
                case 2:
                    o0 = ((api.p2.r) self).b;
                    ((api.p2.v) o0).b();
                case 3:
                    try {
                        i0 = ((api.p2.r) self).c;
                        if (i0 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.p2.r) self).b;
                        ((api.p2.v) o0).a();
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.p2.r) self).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    o1 = ((api.p2.r) self).b;
                    ((api.p2.v) o1).d();
                    return o0;
                case 8:
                    o1 = ((api.p2.r) self).b;
                    ((api.p2.v) o1).d();
                    throw (Throwable) o0;
            }
        }
    }

    /** d()Ljava/lang/Object; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.r) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p2.r) self).d;
                    o1 = "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.concurrent.Future";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    return o0;
                case 2:
                    throw (Throwable) o0;
            }
        }
    }
}
