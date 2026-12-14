package lowered.m9;

/** m9.d$u */
public final class d$u {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.m9.d) self).$init();
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.m) arg2).j();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 6; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.l9.m.class);
                    i0 = (arg2 instanceof api.l9.d ? 1 : 0);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    i0 = (arg2 instanceof api.l9.q ? 1 : 0);
                    if (i0 != 0) { block = 1; continue; }
                case 4:
                    iA2 = (arg2 instanceof api.l9.g ? 1 : 0);
                    if (iA2 != 0) { block = 1; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ":empty";
        return o0;
    }
}
