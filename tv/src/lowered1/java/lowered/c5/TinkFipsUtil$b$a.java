package lowered.c5;

/** TinkFipsUtil.java (c5.b$b$a) */
public final class TinkFipsUtil$b$a {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.c5.TinkFipsUtil$b) self).$init(arg1, arg2, o0);
        return;
    }

    /** isCompatible()Z */
    public static int isCompatible(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.c5.TinkFipsUtil.c();
        i0 = i0 ^ 1;
        return i0;
    }
}
