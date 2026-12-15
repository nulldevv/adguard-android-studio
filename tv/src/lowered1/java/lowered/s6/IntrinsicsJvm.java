package lowered.s6;

/** IntrinsicsJvm.kt (s6.c) */
public final class IntrinsicsJvm {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;Lr6/d;)Lr6/d; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "completion";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = api.t6.DebugProbes.a(arg2);
                    i0 = (arg1 instanceof api.t6.ContinuationImpl$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.t6.ContinuationImpl$a.class);
                    arg1 = ((api.t6.ContinuationImpl$a) arg1).create(arg2);
                    block = 5; continue;
                case 2:
                    o0 = ((api.r6.Continuation$d) arg2).getContext();
                    o1 = api.r6.CoroutineContextImpl$h.e;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.s6.IntrinsicsJvm$a.$allocate();
                    ((api.s6.IntrinsicsJvm$a) o0).$init(arg2, arg1);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    o1 = api.s6.IntrinsicsJvm$b.$allocate();
                    ((api.s6.IntrinsicsJvm$b) o1).$init(arg2, o0, arg1);
                    arg1 = o1;
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "completion";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    arg3 = api.t6.DebugProbes.a(arg3);
                    i0 = (arg1 instanceof api.t6.ContinuationImpl$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.t6.ContinuationImpl$a.class);
                    arg1 = ((api.t6.ContinuationImpl$a) arg1).create(arg2, arg3);
                    block = 5; continue;
                case 2:
                    o0 = ((api.r6.Continuation$d) arg3).getContext();
                    o1 = api.r6.CoroutineContextImpl$h.e;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.s6.IntrinsicsJvm$c.$allocate();
                    ((api.s6.IntrinsicsJvm$c) o0).$init(arg3, arg1, arg2);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    o1 = api.s6.IntrinsicsJvm$d.$allocate();
                    ((api.s6.IntrinsicsJvm$d) o1).$init(arg3, o0, arg1, arg2);
                    arg1 = o1;
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Lr6/d;)Lr6/d; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.t6.ContinuationImpl$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.t6.ContinuationImpl$d.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.t6.ContinuationImpl$d) o0).intercepted();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    return arg1;
            }
        }
    }
}
