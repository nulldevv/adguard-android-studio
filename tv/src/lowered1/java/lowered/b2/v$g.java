package lowered.b2;

/** b2.v$g */
public final class v$g {
    /** Lb2/v; */
    public Object e;
    public boolean i;

    /** <init>(Lb2/v;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.v$g) self).e = arg1;
        ((api.b2.v$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.v$g) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.b2.v$g) self).e;
        o0 = api.b2.v.b(o0);
        i1 = ((api.b2.v$g) self).i;
        ((api.w.b) o0).W0(i1);
        return;
    }
}
