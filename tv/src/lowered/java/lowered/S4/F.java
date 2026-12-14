package lowered.S4;

/** S4.F */
public final class F {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "r";
        o1 = "hd";
        o2 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.F.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/m; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    o3 = o2;
                case 1:
                    i4 = ((api.T4.c) arg1).o();
                    if (i4 == 0) { block = 9; continue; }
                case 2:
                    o4 = api.S4.F.a;
                    i4 = ((api.T4.c) arg1).S(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    i5 = 1;
                    if (i4 == i5) { block = 7; continue; }
                case 4:
                    i5 = 2;
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 6:
                    i1 = ((api.T4.c) arg1).u();
                    block = 1; continue;
                case 7:
                    o3 = api.S4.d.f(arg1, arg2, i5);
                    block = 1; continue;
                case 8:
                    o2 = ((api.T4.c) arg1).q();
                    block = 1; continue;
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = api.P4.m.$allocate();
                    ((api.P4.m) o0).$init(o2, o3);
                case 12:
                    return o0;
            }
        }
    }
}
