package lowered.x3;

/** ThreadExtensions.kt (x3.x) */
public final class ThreadExtensions {

    /** a(Ljava/lang/Thread;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        ((api.java.lang.Thread) arg1).interrupt();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.x3.Commons.a();
                    o1 = "An error occurred while thread interrupting";
                    ((api.C3.Logger) o0).warn(o1, arg1);
                case 4:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Thread;J)V */
    public static void b(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        ((api.java.lang.Thread) arg1).join(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.x3.Commons.a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "An error occurred while thread joining with ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = " ms";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(oA1, arg1);
                case 4:
                    return;
            }
        }
    }
}
