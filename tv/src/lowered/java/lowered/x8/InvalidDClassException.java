package lowered.x8;

/** InvalidDClassException.java (x8.H) */
public final class InvalidDClassException {

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = "Invalid DNS class: ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        ((api.java.lang.StringBuffer) o0).append$2(arg1);
        oA1 = ((api.java.lang.StringBuffer) o0).$toString();
        ((api.java.lang.IllegalArgumentException) self).$init(oA1);
        return;
    }
}
