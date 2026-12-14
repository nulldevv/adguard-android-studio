package lowered.m6;

/** m6.E */
public final class E {
    /** Lm6/E; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.m6.E.$allocate();
        ((api.m6.E) o0).$init();
        api.m6.E.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "kotlin.Unit";
        return o0;
    }
}
