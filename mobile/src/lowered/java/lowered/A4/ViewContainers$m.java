package lowered.A4;

/** ViewContainers.kt (A4.m) */
public final class ViewContainers$m {

    /** <init>([LA4/i;)V */
    public static void initialize(Object self, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        i0 = api.i3.f.x;
        i1 = java.lang.reflect.Array.getLength(args);
        args = api.java.util.Arrays.copyOf(args, i1);
        args = bridge.Runtime.cast(args, api.A4.ViewInfos$i[].class);
        ((api.A4.ViewContainers$h) self).$init(i0, args);
        return;
    }
}
