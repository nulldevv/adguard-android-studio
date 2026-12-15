package lowered.A4;

/** ViewContainers.kt (A4.h) */
public final class ViewContainers$h {

    /** <init>(I[LA4/i;)V */
    public static void initialize(Object self, int containerId, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        i0 = java.lang.reflect.Array.getLength(args);
        args = api.java.util.Arrays.copyOf(args, i0);
        args = bridge.Runtime.cast(args, api.A4.ViewInfos$F[].class);
        ((api.A4.ViewContainers$E) self).$init(containerId, args);
        return;
    }
}
