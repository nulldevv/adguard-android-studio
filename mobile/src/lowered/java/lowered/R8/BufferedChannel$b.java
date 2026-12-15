package lowered.R8;

/** BufferedChannel.kt (R8.b$b) */
public final class BufferedChannel$b {
    /** LP8/l; */
    public Object cont;
    /** LP8/m; */
    public Object i;

    /** a()LP8/l; */
    public static Object getCont(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$b) self).cont;
        return o0;
    }

    /** b(LU8/C;I)V */
    public static void b(Object self, Object segment, int index) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$b) self).i;
        ((api.P8.CancellableContinuationImpl$m) o0).b(segment, index);
        return;
    }
}
