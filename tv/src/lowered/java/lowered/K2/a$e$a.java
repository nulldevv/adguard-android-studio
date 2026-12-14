package lowered.K2;

/** K2.a$e$a */
public final class a$e$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.K2.a$e$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K2.a$e$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LK2/a$e; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.K2.a$e.$allocate();
                    o1 = "providerId";
                    o1 = ((api.f3.a) arg1).b(o1);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                case 2:
                    i2 = i1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 2; continue;
                case 4:
                    o1 = "name";
                    o1 = ((api.f3.a) arg1).o(o1);
                    o3 = "";
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o4 = o3;
                    block = 7; continue;
                case 6:
                    o4 = o1;
                case 7:
                    o1 = "description";
                    o1 = ((api.f3.a) arg1).o(o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o5 = o3;
                    block = 10; continue;
                case 9:
                    o5 = o1;
                case 10:
                    o1 = "logo";
                    o6 = ((api.f3.a) arg1).o(o1);
                    o1 = "homepage";
                    o7 = ((api.f3.a) arg1).o(o1);
                    o1 = "servers";
                    o3 = api.K2.a$g.g;
                    arg1 = ((api.f3.a) arg1).f(o1, o3);
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.n6.q.m();
                case 12:
                    o1 = o0;
                    o3 = o4;
                    o4 = o5;
                    o5 = o6;
                    o6 = o7;
                    o7 = arg1;
                    ((api.K2.a$e) o1).$init(i2, o3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }
}
