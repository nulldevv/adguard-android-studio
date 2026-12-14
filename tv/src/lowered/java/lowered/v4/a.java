package lowered.v4;

/** v4.a */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 7;
        o0 = new api.v4.b[i0];
        o1 = api.v4.b$g.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$c.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$d.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$b.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$f.b;
        i2 = 4;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$e.b;
        i2 = 5;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.b$a.b;
        i2 = 6;
        ((Object[]) o0)[i2] = o1;
        o0 = api.n6.q.p(o0);
        o1 = api.v4.c.Bytes;
        ((api.v4.a) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;Lv4/c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.u4.b) self).$init(arg1, arg2);
        return;
    }
}
