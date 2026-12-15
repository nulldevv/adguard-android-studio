package lowered.B1;

/** DatabaseAdapterInitDecorator.kt (B1.f$d) */
public final class DatabaseAdapterInitDecorator$d {
    /** LB1/f; */
    public Object e;

    /** <init>(LB1/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.B1.DatabaseAdapterInitDecorator$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.B1.DatabaseAdapterInitDecorator$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B1.DatabaseAdapterInitDecorator$d) self).e;
        o0 = api.B1.DatabaseAdapterInitDecorator.N(o0);
        ((api.java.lang.AutoCloseable) o0).close();
        return;
    }
}
