package lowered.d8;

/** Undispatched.kt (d8.b) */
public final class Undispatched {

    /** a(Lkotlin/jvm/functions/Function1;Lr6/d;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t6.DebugProbes.a(arg2);
                case 1:
                    try {
                        arg2 = ((api.r6.Continuation$d) arg2).getContext();
                        i1 = 0;
                        o1 = null;
                        o1 = api.c8.ThreadContext$J.c(arg2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    i2 = 1;
                case 3:
                    try {
                        arg1 = api.kotlin.jvm.internal.TypeIntrinsics.f(arg1, i2);
                        arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.functions.Function1.class);
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        api.c8.ThreadContext$J.a(arg2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    arg2 = api.s6.b.d();
                    if (arg1 == arg2) { block = 11; continue; }
                case 6:
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                    block = 11; continue;
                case 7:
                    arg1 = caughtError;
                    block = 10; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        api.c8.ThreadContext$J.a(arg2, o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    arg2 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(arg1);
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                case 11:
                    return;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t6.DebugProbes.a(arg3);
                case 1:
                    try {
                        arg3 = ((api.r6.Continuation$d) arg3).getContext();
                        i1 = 0;
                        o1 = null;
                        o1 = api.c8.ThreadContext$J.c(arg3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        arg1 = api.kotlin.jvm.internal.TypeIntrinsics.f(arg1, i2);
                        arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.functions.Function2.class);
                        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        api.c8.ThreadContext$J.a(arg3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    arg2 = api.s6.b.d();
                    if (arg1 == arg2) { block = 11; continue; }
                case 6:
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                    block = 11; continue;
                case 7:
                    arg1 = caughtError;
                    block = 10; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        api.c8.ThreadContext$J.a(arg3, o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    arg2 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(arg1);
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                case 11:
                    return;
            }
        }
    }

    /** c(Lc8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                case 1:
                    try {
                        arg3 = api.kotlin.jvm.internal.TypeIntrinsics.f(arg3, i0);
                        arg3 = bridge.Runtime.cast(arg3, api.kotlin.jvm.functions.Function2.class);
                        arg2 = ((api.kotlin.jvm.functions.Function2) arg3).invoke(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    arg3 = api.X7.CompletionState$w.$allocate();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.X7.CompletionState$w) arg3).$init(arg2, i1, i0, o2);
                    arg2 = arg3;
                case 4:
                    arg3 = api.s6.b.d();
                    if (arg2 != arg3) { block = 6; continue; }
                case 5:
                    arg1 = api.s6.b.d();
                    block = 10; continue;
                case 6:
                    arg1 = ((api.X7.JobSupport$u0) arg1).e0(arg2);
                    arg2 = api.X7.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    if (arg1 != arg2) { block = 8; continue; }
                case 7:
                    arg1 = api.s6.b.d();
                    block = 10; continue;
                case 8:
                    iA1 = (arg1 instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (iA1 != 0) { block = 11; continue; }
                case 9:
                    arg1 = api.X7.JobSupport$v0.h(arg1);
                case 10:
                    return arg1;
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CompletionState$w.class);
                    arg1 = ((api.X7.CompletionState$w) arg1).a;
                    throw (Throwable) arg1;
            }
        }
    }
}
