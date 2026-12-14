package lowered.x1;

/** x1.b$a */
public final class b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.x1.b$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.x1.b$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lx1/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "id";
                    o0 = ((api.f3.a) arg1).b(o0);
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o0 = "providerId";
                    o0 = ((api.f3.a) arg1).b(o0);
                    if (o0 == null) { block = 15; continue; }
                case 2:
                    i3 = ((api.java.lang.Number) o0).intValue();
                    o0 = "name";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "";
                case 4:
                    o4 = o0;
                    o0 = "type";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "Regular";
                case 6:
                    o1 = api.x1.a.Companion;
                    o5 = ((api.x1.a$a) o1).a(o0);
                    o0 = "upstreams";
                    o1 = api.x1.b$a$a.e;
                    o0 = ((api.f3.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o6 = o0;
                    block = 10; continue;
                case 9:
                    o0 = api.n6.q.m();
                    block = 8; continue;
                case 10:
                    o0 = "parallelResolve";
                    arg1 = ((api.f3.a) arg1).g(o0);
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 12:
                    i7 = iA1;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 14:
                    arg1 = api.x1.b.$allocate();
                    o1 = arg1;
                    ((api.x1.b) o1).$init(i2, i3, o4, o5, o6, i7);
                    return arg1;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Missing required field: providerId";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Missing required field: id";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
