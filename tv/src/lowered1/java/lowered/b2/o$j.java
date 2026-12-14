package lowered.b2;

/** b2.o$j */
public final class o$j {
    /** Lb2/o; */
    public Object e;

    /** <init>(Lb2/o;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.o$j) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.o$j) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.b2.o$j) self).e;
        o0 = api.b2.o.b(o0);
        i1 = 0;
        o1 = null;
        ((api.w.b) o0).G0(o1);
        o0 = ((api.b2.o$j) self).e;
        api.b2.o.e(o0);
        return;
    }
}
