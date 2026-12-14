package lowered.A4;

/** A4.h */
public final class h {

    /** <init>(I[LA4/i;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.A4.F[].class);
        ((api.A4.E) self).$init(arg1, arg2);
        return;
    }
}
