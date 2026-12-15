package lowered.X7;

/** Yield.kt (X7.O0) */
public final class Yield {

    /** a(Lr6/d;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r6.Continuation$d) arg1).getContext();
                    api.X7.r0.f(o0);
                    o1 = api.s6.b.c(arg1);
                    i2 = (o1 instanceof api.c8.DispatchedContinuation$j ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.c8.DispatchedContinuation$j.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o0 = api.m6.Unit.a;
                    block = 12; continue;
                case 5:
                    o2 = ((api.c8.DispatchedContinuation$j) o1).dispatcher;
                    i2 = ((api.X7.CoroutineDispatcher) o2).isDispatchNeeded(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.m6.Unit.a;
                    ((api.c8.DispatchedContinuation$j) o1).n(o0, o2);
                    block = 11; continue;
                case 7:
                    o2 = api.X7.Unconfined$N0.$allocate();
                    ((api.X7.Unconfined$N0) o2).$init();
                    o0 = ((api.r6.CoroutineContext) o0).plus(o2);
                    o3 = api.m6.Unit.a;
                    ((api.c8.DispatchedContinuation$j) o1).n(o0, o3);
                    i0 = ((api.X7.Unconfined$N0) o2).dispatcherWasUnconfined;
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    i0 = api.c8.DispatchedContinuation$k.d(o1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.s6.b.d();
                    block = 12; continue;
                case 10:
                    o0 = o3;
                    block = 12; continue;
                case 11:
                    o0 = api.s6.b.d();
                case 12:
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 14; continue; }
                case 13:
                    api.t6.DebugProbes.c(arg1);
                case 14:
                    arg1 = api.s6.b.d();
                    if (o0 != arg1) { block = 16; continue; }
                case 15:
                    return o0;
                case 16:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
