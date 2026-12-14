package lowered.o2;

/** o2.b0$e */
public final class b0$e {
    /** Lo2/b0; */
    public Object e;

    /** <init>(Lo2/b0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.b0$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o2.b0$e) self).e;
        o0 = api.o2.b0.e(o0);
        i0 = ((api.I0.d) o0).f0();
        o0 = api.java.lang.Boolean.valueOf(i0);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.b0$e) self).invoke();
        return o0;
    }
}
