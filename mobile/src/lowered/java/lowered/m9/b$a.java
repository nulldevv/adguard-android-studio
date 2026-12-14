package lowered.m9;

/** m9.b$a */
public final class b$a {

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.m9.b) self).$init(arg1);
        return;
    }

    /** <init>([Lm9/d;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        arg1 = api.java.util.Arrays.asList(arg1);
        ((api.m9.b$a) self).$init(arg1);
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.m9.b) self).b;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.m9.b) self).a;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.m9.d.class);
                    i2 = ((api.m9.d) o2).a(arg1, arg2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.b) self).a;
        o1 = " ";
        o0 = api.k9.c.j(o0, o1);
        return o0;
    }
}
