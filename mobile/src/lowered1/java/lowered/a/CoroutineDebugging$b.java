package lowered.a;

/** CoroutineDebugging.kt (a.b) */
public final class CoroutineDebugging$b {
    public static final String ARTIFICIAL_FRAME_PACKAGE_NAME = "_COROUTINE";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/StackTraceElement; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.a.CoroutineDebugging$b.b(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/StackTraceElement; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        arg1 = ((api.java.lang.Throwable) arg1).getStackTrace();
        i0 = 0;
        o0 = null;
        arg1 = ((Object[]) arg1)[i0];
        o0 = api.java.lang.StackTraceElement.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = api.a.CoroutineDebugging$b.ARTIFICIAL_FRAME_PACKAGE_NAME;
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = 46;
        ((api.java.lang.StringBuilder) o1).append$3(i2);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.java.lang.StackTraceElement) arg1).getFileName();
        iA0 = ((api.java.lang.StackTraceElement) arg1).getLineNumber();
        o2 = "_";
        ((api.java.lang.StackTraceElement) o0).$init(arg2, o2, o1, iA0);
        return o0;
    }
}
