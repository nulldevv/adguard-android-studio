package lowered.I7;

/** TypeAttributes.kt (I7.d0$a) */
public final class TypeAttributes$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P7.ArrayMapOwner$s) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I7.TypeAttributes$a) self).$init();
        return;
    }

    /** g(LI7/d0$a;)Ljava/util/Collection; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.P7.ArrayMapOwner$s) arg1).f();
        return arg1;
    }

    /** b(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)I */
    public static int b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "compute";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) arg1).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(arg1);
                case 2:
                    try {
                        o0 = ((api.java.util.concurrent.ConcurrentHashMap) arg1).get(arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o0 = api.java.lang.Integer.valueOf(i0);
                        ((api.java.util.concurrent.ConcurrentHashMap) arg1).putIfAbsent(arg2, o0);
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                        iA2 = ((api.java.lang.Number) o0).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(arg1);
                    block = 9; continue;
                case 7:
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) arg2;
                case 8:
                    iA2 = ((api.java.lang.Integer) o0).intValue();
                case 9:
                    return iA2;
            }
        }
    }

    /** h(Ljava/util/List;)LI7/d0; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.TypeAttributes$a) self).i();
                    block = 3; continue;
                case 2:
                    o0 = api.I7.TypeAttributes$d0.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.I7.TypeAttributes$d0) o0).$init(arg1, o1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** i()LI7/d0; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeAttributes$d0.e();
        return o0;
    }
}
