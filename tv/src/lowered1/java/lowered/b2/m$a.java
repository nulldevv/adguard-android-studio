package lowered.b2;

/** b2.m$a */
public final class m$a {
    /** Lb2/m; */
    public Object e;

    /** <init>(Lb2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.m$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.m$a) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.m$a) self).e;
        o0 = api.b2.m.a(o0);
        ((api.n.a) o0).h();
        o0 = ((api.b2.m$a) self).e;
        o0 = api.b2.m.c(o0);
        ((api.W0.d) o0).t();
        o0 = ((api.b2.m$a) self).e;
        o0 = api.b2.m.b(o0);
        ((api.E.l) o0).d2();
        return;
    }
}
