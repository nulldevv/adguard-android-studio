package lowered.b2;

/** b2.a$d */
public final class a$d {
    /** Lb2/a$a; */
    public Object e;
    /** Lt7/a; */
    public Object i;
    /** Lt7/a; */
    public Object j;

    /** <init>(Lb2/a$a;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.b2.a$d) self).e = arg1;
        ((api.b2.a$d) self).i = arg2;
        ((api.b2.a$d) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lt7/a;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.b2.a$d.c(arg1, arg2);
        return;
    }

    /** c(Lt7/a;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.a) arg1).invoke();
                case 2:
                    return;
            }
        }
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = api.e.g.W4;
        o1 = api.b2.a$d$a.$allocate();
        o2 = ((api.b2.a$d) self).e;
        ((api.b2.a$d$a) o1).$init(o2);
        ((api.C4.b) arg1).C(i0, o1);
        o0 = api.b2.a$d$b.$allocate();
        o1 = ((api.b2.a$d) self).i;
        ((api.b2.a$d$b) o0).$init(o1);
        ((api.C4.b) arg1).A(o0);
        o0 = ((api.b2.a$d) self).j;
        o1 = api.b2.g.$allocate();
        ((api.b2.g) o1).$init(o0);
        ((api.C4.a) arg1).w(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.b.class);
        ((api.b2.a$d) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
