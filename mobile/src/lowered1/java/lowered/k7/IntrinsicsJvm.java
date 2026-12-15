package lowered.k7;

/** IntrinsicsJvm.kt (k7.c) */
public final class IntrinsicsJvm {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;Lj7/d;)Lj7/d; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "completion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = api.l7.DebugProbes.a(arg2);
                    i0 = (arg1 instanceof api.l7.ContinuationImpl$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.l7.ContinuationImpl$a.class);
                    arg1 = ((api.l7.ContinuationImpl$a) arg1).create(arg2);
                    block = 5; continue;
                case 2:
                    o0 = ((api.j7.Continuation$d) arg2).getContext();
                    o1 = api.j7.CoroutineContextImpl$h.e;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.k7.IntrinsicsJvm$a.$allocate();
                    ((api.k7.IntrinsicsJvm$a) o0).$init(arg2, arg1);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    o1 = api.k7.IntrinsicsJvm$b.$allocate();
                    ((api.k7.IntrinsicsJvm$b) o1).$init(arg2, o0, arg1);
                    arg1 = o1;
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "completion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    arg3 = api.l7.DebugProbes.a(arg3);
                    i0 = (arg1 instanceof api.l7.ContinuationImpl$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.l7.ContinuationImpl$a.class);
                    arg1 = ((api.l7.ContinuationImpl$a) arg1).create(arg2, arg3);
                    block = 5; continue;
                case 2:
                    o0 = ((api.j7.Continuation$d) arg3).getContext();
                    o1 = api.j7.CoroutineContextImpl$h.e;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.k7.IntrinsicsJvm$c.$allocate();
                    ((api.k7.IntrinsicsJvm$c) o0).$init(arg3, arg1, arg2);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    o1 = api.k7.IntrinsicsJvm$d.$allocate();
                    ((api.k7.IntrinsicsJvm$d) o1).$init(arg3, o0, arg1, arg2);
                    arg1 = o1;
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Lj7/d;)Lj7/d; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.l7.ContinuationImpl$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.l7.ContinuationImpl$d.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.l7.ContinuationImpl$d) o0).intercepted();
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
