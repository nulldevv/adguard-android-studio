package lowered.U5;

/** U5.i$b */
public final class i$b {
    /** LU5/i; */
    public Object a;

    /** <init>(LU5/i;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.U5.i$b) self).a = arg1;
        ((api.android.graphics.Paint) self).$init(arg2);
        arg1 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) self).setStyle(arg1);
        return;
    }
}
