package lowered.x8;

/** InvalidTTLException.java (x8.I) */
public final class InvalidTTLException {

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = "Invalid DNS TTL: ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        ((api.java.lang.StringBuffer) o0).append(arg1);
        oA1 = ((api.java.lang.StringBuffer) o0).$toString();
        ((api.java.lang.IllegalArgumentException) self).$init(oA1);
        return;
    }
}
