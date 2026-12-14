package lowered.A4;

/** A4.m */
public final class m {

    /** <init>([LA4/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = api.i3.f.x;
        i1 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf(arg1, i1);
        arg1 = bridge.Runtime.cast(arg1, api.A4.i[].class);
        ((api.A4.h) self).$init(i0, arg1);
        return;
    }
}
