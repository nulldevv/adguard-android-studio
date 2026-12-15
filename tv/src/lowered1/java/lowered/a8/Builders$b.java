package lowered.a8;

/** Builders.kt (a8.b) */
public final class Builders$b {
    /** Lkotlin/jvm/functions/Function2; */
    public Object l;

    /** <init>(Lkotlin/jvm/functions/Function2;Lr6/g;ILZ7/a;)V */
    public static void initialize(Object self, Object arg1, Object context, int capacity, Object onBufferOverflow) throws Throwable {
        ((api.a8.Builders$c) self).$init(arg1, context, capacity, onBufferOverflow);
        ((api.a8.Builders$b) self).l = arg1;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;Lr6/g;ILZ7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.r6.CoroutineContextImpl$h.e;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = -2;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.Z7.BufferOverflow.SUSPEND;
                case 6:
                    ((api.a8.Builders$b) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** e(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.a8.Builders$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.a8.Builders$a.class);
                    i1 = ((api.a8.Builders$a) o0).k;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.a8.Builders$a) o0).k = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.a8.Builders$a.$allocate();
                    ((api.a8.Builders$a) o0).$init(self, arg2);
                case 4:
                    arg2 = ((api.a8.Builders$a) o0).i;
                    o1 = api.s6.b.d();
                    i2 = ((api.a8.Builders$a) o0).k;
                    i3 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.a8.Builders$a) o0).e;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
                    api.m6.Result$p.b(arg2);
                    block = 10; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    api.m6.Result$p.b(arg2);
                    ((api.a8.Builders$a) o0).e = arg1;
                    ((api.a8.Builders$a) o0).k = i3;
                    arg2 = ((api.a8.Builders$c) self).$parent$e(arg1, o0);
                    if (arg2 != o1) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    iA1 = ((api.Z7.Channel$u) arg1).n();
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lr6/g;ILZ7/a;)Lb8/d; */
    public static Object f(Object self, Object context, int capacity, Object onBufferOverflow) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.a8.Builders$b.$allocate();
        o1 = ((api.a8.Builders$b) self).l;
        ((api.a8.Builders$b) o0).$init(o1, context, capacity, onBufferOverflow);
        return o0;
    }
}
