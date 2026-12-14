package lowered.J3;

/** J3.b */
public final class b {
    public String e;
    public String i;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J3.b) self).e = arg1;
        ((api.J3.b) self).i = arg2;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.b) self).e;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.b) self).i;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "name";
                    o1 = ((api.J3.b) self).e;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = ((api.J3.b) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "ref_name";
                    ((api.c4.b) arg1).e(o1, o0);
                case 2:
                    return;
            }
        }
    }
}
