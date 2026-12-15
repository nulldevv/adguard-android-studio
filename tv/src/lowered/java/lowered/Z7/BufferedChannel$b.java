package lowered.Z7;

/** BufferedChannel.kt (Z7.b$b) */
public final class BufferedChannel$b {
    /** LX7/l; */
    public Object cont;
    /** LX7/m; */
    public Object i;

    /** a()LX7/l; */
    public static Object getCont(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z7.BufferedChannel$b) self).cont;
        return o0;
    }

    /** d(Lc8/C;I)V */
    public static void d(Object self, Object segment, int index) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z7.BufferedChannel$b) self).i;
        ((api.X7.CancellableContinuationImpl$m) o0).d(segment, index);
        return;
    }
}
