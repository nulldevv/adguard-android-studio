package lowered.f2;

/** f2.l$b */
public final class l$b {
    public String g;
    /** Lf2/l; */
    public Object h;

    /** <init>(Lf2/l;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "text";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.f2.l$b) self).h = arg1;
        i2 = api.e.g.V3;
        o3 = api.f2.l$b$a.$allocate();
        ((api.f2.l$b$a) o3).$init(arg2, arg1);
        o5 = api.f2.l$b$b.e;
        o6 = api.f2.l$b$c.$allocate();
        ((api.f2.l$b$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.f2.l$b) self).g = arg2;
        return;
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.l$b) self).g;
        return o0;
    }
}
