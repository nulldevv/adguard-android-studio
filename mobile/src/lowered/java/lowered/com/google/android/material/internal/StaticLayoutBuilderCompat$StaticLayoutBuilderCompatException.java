package lowered.com.google.android.material.internal;

/** StaticLayoutBuilderCompat.java (com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException) */
public final class StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException {

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Error thrown initializing StaticLayout ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Throwable) arg1).getMessage();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.Exception) self).$init(o0, arg1);
        return;
    }
}
