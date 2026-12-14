package lowered.m9;

/** m9.d$d */
public final class d$d {
    public String a;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.m9.d) self).$init();
        api.j9.d.h(arg1);
        arg1 = api.k9.b.a(arg1);
        ((api.m9.d$d) self).a = arg1;
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.h) arg2).e();
                    arg1 = ((api.l9.b) arg1).g();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.l9.a.class);
                    arg2 = ((api.l9.a) arg2).b();
                    arg2 = api.k9.b.a(arg2);
                    o0 = ((api.m9.d$d) self).a;
                    iA2 = ((api.java.lang.String) arg2).startsWith(o0);
                    if (iA2 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.d$d) self).a;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = "[^%s]";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }
}
