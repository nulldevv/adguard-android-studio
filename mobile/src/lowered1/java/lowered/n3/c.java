package lowered.n3;

/** n3.c */
public final class c {
    /** Ljava/lang/Object; */
    public Object f;

    /** <init>(Lj3/a;Lm3/N;Ln3/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.n3.d) self).$init(arg1, arg3, arg2);
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.n3.c) self).f = arg1;
        return;
    }

    /** <init>(Lm3/N;Lj3/b;Ln3/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "cacheExpire";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.j3.a.$allocate();
        o5 = api.n3.c$a.e;
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = arg2;
        ((api.j3.a) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.n3.c) self).$init(o0, arg1, arg3);
        return;
    }

    /** j(Ln3/c;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)Ln3/d; */
    public static Object j(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.n3.c) arg1).i(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;Z)Ln3/d; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lambda";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.n3.c) self).f;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.n3.d) self).e();
                        i1 = ((api.j3.a) o1).d();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.n3.d) self).d();
                        o1 = ((api.n3.b) o1).d();
                        o2 = api.n3.e.Finished;
                        if (o1 != o2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.n3.d) self).e();
                        ((api.j3.a) o1).g();
                        o1 = ((api.n3.d) self).d();
                        ((api.n3.b) o1).e();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    o0 = api.s3.a.$allocate();
                    ((api.s3.a) o0).$init(arg1);
                case 7:
                    try {
                        o1 = ((api.n3.d) self).d();
                        o1 = ((api.n3.b) o1).b();
                        if (arg2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA2 = api.O6.b.e();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        oA2 = api.m3.j.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        oA2 = ((api.P6.d) o1).f(oA2);
                        o1 = api.n3.c$b.$allocate();
                        ((api.n3.c$b) o1).$init(arg1);
                        arg1 = ((api.P6.d) oA2).h(o0, o1);
                        ((api.s3.b) o0).a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    oA2 = api.n3.d.f();
                    o0 = "Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly";
                    ((api.C3.n) oA2).error(o0, arg1);
                case 14:
                    arg1 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>";
                    api.kotlin.jvm.internal.p.e(self, arg1);
                    return self;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
