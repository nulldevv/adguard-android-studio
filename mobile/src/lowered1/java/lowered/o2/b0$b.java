package lowered.o2;

/** o2.b0$b */
public final class b0$b {
    /** Lo2/b0; */
    public Object e;

    /** <init>(Lo2/b0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.b0$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o2.b0$b) self).e;
        o0 = api.o2.b0.c(o0);
        o0 = ((api.J.i) o0).B4();
        i0 = ((api.J.l) o0).e();
        o0 = api.java.lang.Boolean.valueOf(i0);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.b0$b) self).invoke();
        return o0;
    }
}
