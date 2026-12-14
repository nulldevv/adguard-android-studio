package lowered.C3;

/** C3.a$i */
public final class a$i {
    /** LC3/a; */
    public Object e;
    public String i;

    /** <init>(LC3/a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.C3.a$i) self).e = arg1;
        ((api.C3.a$i) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "threadName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C3.a$i) self).e;
                    o0 = api.C3.a.s(o0);
                    i1 = (o0 instanceof api.C3.u ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.C3.u.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.C3.a$i) self).i;
                    ((api.C3.u) o0).l(o1, arg1);
                    o2 = api.e7.E.a;
                case 5:
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.C3.a$i) self).e;
                    arg1 = api.C3.a.s(arg1);
                    o0 = ((api.C3.a$i) self).i;
                    ((api.C3.n) arg1).trace(o0);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.C3.a$i) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
