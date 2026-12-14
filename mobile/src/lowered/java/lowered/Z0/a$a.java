package lowered.Z0;

/** Z0.a$a */
public final class a$a {
    /** LZ0/a$a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.Z0.a$a.$allocate();
        ((api.Z0.a$a) o0).$init();
        api.Z0.a$a.a = o0;
        o0 = api.s.f$h.b;
        o0 = ((api.s.f) o0).a();
        o1 = api.s.f$j.b;
        o1 = ((api.s.f) o1).a();
        o2 = api.s.f$i.b;
        o2 = ((api.s.f) o2).a();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o0 = api.f7.V.i(o0);
        api.Z0.a$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z0.a$a.b;
        return o0;
    }
}
