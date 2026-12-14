package lowered.o2;

/** o2.a0$l0 */
public final class a0$l0 {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.a0$l0) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o2.a0$l0) self).e;
        o0 = api.o2.a0.l(o0);
        i0 = ((api.I0.d) o0).k();
        o0 = api.java.lang.Boolean.valueOf(i0);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.a0$l0) self).invoke();
        return o0;
    }
}
