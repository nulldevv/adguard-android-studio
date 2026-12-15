package lowered.B8;

/** KotlinTypeChecker.java (B8.e) */
public abstract class KotlinTypeChecker {
    /** LB8/e; */
    public static Object a;

    /** b(LA8/G;LA8/G;)Z */
    public abstract boolean b(Object arg1, Object arg2);

    /** c(LA8/G;LA8/G;)Z */
    public abstract boolean c(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.B8.NewKotlinTypeChecker$l.b;
        o0 = ((api.B8.NewKotlinTypeChecker$a) o0).a();
        api.B8.KotlinTypeChecker.a = o0;
        return;
    }
}
