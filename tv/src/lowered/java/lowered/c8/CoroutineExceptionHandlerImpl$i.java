package lowered.c8;

/** CoroutineExceptionHandlerImpl.kt (c8.i) */
public final class CoroutineExceptionHandlerImpl$i {
    /** Lr6/g; */
    public transient Object e;

    /** <init>(Lr6/g;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        ((api.java.lang.RuntimeException) self).$init();
        ((api.c8.CoroutineExceptionHandlerImpl$i) self).context = context;
        return;
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.StackTraceElement[i0];
        ((api.java.lang.Throwable) self).setStackTrace(o0);
        return self;
    }

    /** getLocalizedMessage()Ljava/lang/String; */
    public static Object getLocalizedMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c8.CoroutineExceptionHandlerImpl$i) self).context;
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
