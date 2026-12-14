package lowered.b2;

/** b2.o$i */
public final class o$i {
    /** Lb2/o; */
    public Object e;
    /** LL2/b; */
    public Object i;

    /** <init>(Lb2/o;LL2/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.o$i) self).e = arg1;
        ((api.b2.o$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.o$i) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.o$i) self).e;
        o0 = api.b2.o.b(o0);
        o1 = ((api.b2.o$i) self).i;
        ((api.w.b) o0).G0(o1);
        o0 = ((api.b2.o$i) self).e;
        api.b2.o.e(o0);
        return;
    }
}
