package lowered.Q8;

/** HandlerDispatcher.kt (Q8.e) */
public final class HandlerDispatcher$e {
    /** LQ8/d; */
    public static Object Main;
    /** Landroid/view/Choreographer; */
    public static volatile Object choreographer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.e7.Result$o.e;
                        o1 = api.Q8.HandlerDispatcher$c.$allocate();
                        o2 = api.android.os.Looper.getMainLooper();
                        i3 = 1;
                        o2 = api.Q8.HandlerDispatcher$e.a(o2, i3);
                        i3 = 2;
                        ((api.Q8.HandlerDispatcher$c) o1).$init(o2, o0, i3, o0);
                        o1 = api.e7.Result$o.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.e7.Result$o.e;
                    o1 = api.e7.Result$p.a(o1);
                    o1 = api.e7.Result$o.a(o1);
                case 4:
                    i2 = api.e7.Result$o.c(o1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = o1;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.Q8.HandlerDispatcher$d.class);
                    api.Q8.HandlerDispatcher$e.Main = o0;
                    return;
            }
        }
    }

    /** a(Landroid/os/Looper;Z)Landroid/os/Handler; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.android.os.Looper.class;
                    oA1 = new api.java.lang.Class[] {(api.java.lang.Class) oA1};
                    o0 = api.android.os.Handler.class;
                    o1 = "createAsync";
                    oA1 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, oA1);
                    i0 = 0;
                    o0 = null;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = ((api.java.lang.reflect.Method) oA1).invoke(o0, arg1);
                    oA1 = "null cannot be cast to non-null type android.os.Handler";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Handler.class);
                    return arg1;
                case 2:
                    oA1 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) oA1).$init(arg1);
                    return oA1;
            }
        }
    }
}
