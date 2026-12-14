package lowered.M2;

/** M2.b */
public final class b {
    public String e;
    public String i;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M2.b) self).e = arg1;
        ((api.M2.b) self).i = arg2;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.b) self).e;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.b) self).i;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "name";
                    o1 = ((api.M2.b) self).e;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = ((api.M2.b) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "ref_name";
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    return;
            }
        }
    }
}
