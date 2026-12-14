package lowered.m9;

/** m9.i$a */
public final class i$a {

    /** <init>(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.String.format(arg1, arg2);
        ((api.java.lang.IllegalStateException) self).$init(arg1);
        return;
    }
}
