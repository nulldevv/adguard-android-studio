package lowered.x8;

/** RelativeNameException.java (x8.w0) */
public final class RelativeNameException {

    /** <init>(Lx8/j0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = "\'";
        ((api.java.lang.StringBuffer) o0).append(o1);
        ((api.java.lang.StringBuffer) o0).append$2(arg1);
        arg1 = "\' is not an absolute name";
        ((api.java.lang.StringBuffer) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuffer) o0).$toString();
        ((api.java.lang.IllegalArgumentException) self).$init(arg1);
        return;
    }
}
