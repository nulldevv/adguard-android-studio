package lowered.K8;

/** K8.d */
public final class d {

    /** a(Ljava/lang/Throwable;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                case 1:
                    o0 = ((api.java.lang.Class) arg1).getCanonicalName();
                    o1 = "com.intellij.openapi.progress.ProcessCanceledException";
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    return iA0;
                case 3:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (arg1 != null) { block = 1; continue; }
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** b(Ljava/lang/Throwable;)Ljava/lang/RuntimeException; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "e";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        throw (Throwable) arg1;
    }
}
