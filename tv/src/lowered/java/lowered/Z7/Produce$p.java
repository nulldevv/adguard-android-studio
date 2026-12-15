package lowered.Z7;

/** Produce.kt (Z7.p) */
public final class Produce$p {

    /** a(LZ7/r;LB6/a;Lr6/d;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.Z7.Produce$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.Z7.Produce$a.class);
                    i1 = ((api.Z7.Produce$a) o0).k;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.Z7.Produce$a) o0).k = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.Z7.Produce$a.$allocate();
                    ((api.Z7.Produce$a) o0).$init(arg3);
                case 4:
                    arg3 = ((api.Z7.Produce$a) o0).j;
                    o1 = api.s6.b.d();
                    i2 = ((api.Z7.Produce$a) o0).k;
                    i3 = 1;
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    arg1 = ((api.Z7.Produce$a) o0).i;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.B6.Functions$a.class);
                    arg1 = ((api.Z7.Produce$a) o0).e;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
                case 7:
                    try {
                        api.m6.Result$p.b(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 16; continue;
                case 9:
                    arg1 = caughtError;
                    block = 17; continue;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    api.m6.Result$p.b(arg3);
                    arg3 = ((api.r6.Continuation$d) o0).getContext();
                    o2 = api.X7.Job$n0.d;
                    arg3 = ((api.r6.CoroutineContext) arg3).get(o2);
                    if (arg3 != arg1) { block = 18; continue; }
                case 12:
                    try {
                        ((api.Z7.Produce$a) o0).e = arg1;
                        ((api.Z7.Produce$a) o0).i = arg2;
                        ((api.Z7.Produce$a) o0).k = i3;
                        arg3 = api.X7.CancellableContinuationImpl$m.$allocate();
                        o2 = api.s6.b.c(o0);
                        ((api.X7.CancellableContinuationImpl$m) arg3).$init(o2, i3);
                        ((api.X7.CancellableContinuationImpl$m) arg3).z();
                        o2 = api.Z7.Produce$b.$allocate();
                        ((api.Z7.Produce$b) o2).$init(arg3);
                        ((api.Z7.Channel$u) arg1).k(o2);
                        arg1 = ((api.X7.CancellableContinuationImpl$m) arg3).w();
                        arg3 = api.s6.b.d();
                        if (arg1 != arg3) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        api.t6.DebugProbes.c(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    if (arg1 != o1) { block = 16; continue; }
                case 15:
                    return o1;
                case 16:
                    ((api.B6.Functions$a) arg2).invoke();
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 17:
                    ((api.B6.Functions$a) arg2).invoke();
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "awaitClose() can only be invoked from the producer context";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LX7/G;Lr6/g;ILZ7/a;LX7/I;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LZ7/t; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 4;
                    oA2 = api.Z7.Channel$g.b(arg3, arg4, o0, i1, o0);
                    arg1 = api.X7.CoroutineContext$C.d(arg1, arg2);
                    arg2 = api.Z7.Produce$q.$allocate();
                    ((api.Z7.Produce$q) arg2).$init(arg1, oA2);
                    if (arg6 == null) { block = 2; continue; }
                case 1:
                    ((api.X7.JobSupport$u0) arg2).T(arg6);
                case 2:
                    ((api.X7.AbstractCoroutine) arg2).I0(arg5, arg2, arg7);
                    return arg2;
            }
        }
    }

    /** c(LX7/G;Lr6/g;ILZ7/a;LX7/I;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LZ7/t; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA2 = null;
        int i2 = 0, iA1 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.r6.CoroutineContextImpl$h.e;
                case 2:
                    o1 = arg2;
                    iA1 = arg8 & 2;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA2 = null;
                case 4:
                    i2 = arg3;
                    iA1 = arg8 & 4;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.Z7.BufferOverflow.SUSPEND;
                case 6:
                    o3 = arg4;
                    iA1 = arg8 & 8;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg5 = api.X7.CoroutineStart.DEFAULT;
                case 8:
                    o4 = arg5;
                    iA1 = arg8 & 16;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA5 = 0;
                    arg6 = null;
                case 10:
                    o5 = arg6;
                    o0 = arg1;
                    o6 = arg7;
                    arg1 = api.Z7.Produce$p.b(o0, o1, i2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }
}
