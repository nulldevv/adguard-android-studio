package lowered.Q4;

/** Q4.i$b */
public final class i$b {
    /** LQ4/i; */
    public Object a;

    /** <init>(LQ4/i;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.Q4.i$b) self).a = arg1;
        ((api.android.graphics.Paint) self).$init(arg2);
        arg1 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) self).setStyle(arg1);
        return;
    }
}
