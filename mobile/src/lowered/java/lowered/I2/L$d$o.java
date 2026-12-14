package lowered.I2;

/** I2.L$d$o */
public final class L$d$o {
    /** Ljava/util/List; */
    public Object b;

    /** <init>(ZLjava/util/List;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        i0 = 0;
        o0 = null;
        ((api.I2.L$d) self).$init(oA1, o0);
        ((api.I2.L$d$o) self).b = arg2;
        return;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.L$d$o) self).b;
        return o0;
    }
}
