package lowered.m9;

/** m9.j$f */
public final class j$f {

    /** <init>(Lm9/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.m9.j) self).$init();
        ((api.m9.j) self).a = arg1;
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = ((api.l9.h) arg2).B0();
                case 3:
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.m9.j) self).a;
                    i1 = ((api.m9.d) o1).a(arg1, arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    arg2 = ((api.l9.h) arg2).B0();
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.j) self).a;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = ":prev*%s";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }
}
