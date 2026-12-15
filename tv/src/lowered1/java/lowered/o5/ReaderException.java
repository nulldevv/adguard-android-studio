package lowered.o5;

/** ReaderException.java (o5.f) */
public final class ReaderException {
    public static boolean e;
    /** [Ljava/lang/StackTraceElement; */
    public static Object[] i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "surefire.test.class.path";
                    o0 = api.java.lang.System.getProperty(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    api.o5.ReaderException.e = i0;
                    o0 = new api.java.lang.StackTraceElement[i1];
                    api.o5.ReaderException.i = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Exception) self).$init();
        return;
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        i0 = 0;
        o0 = null;
        return o0;
    }
}
