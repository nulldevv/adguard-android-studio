package lowered.k8;

/** k8.w */
public final class w {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Lk8/q;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing).";
        ((api.java.lang.RuntimeException) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.k8.w) self).e = arg1;
        return;
    }

    /** a()Lk8/k; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k8.k.$allocate();
        o1 = ((api.java.lang.Throwable) self).getMessage();
        ((api.k8.k) o0).$init(o1);
        return o0;
    }
}
