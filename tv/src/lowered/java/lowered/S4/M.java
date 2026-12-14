package lowered.S4;

/** S4.M */
public final class M {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "m";
        o5 = "hd";
        o0 = "s";
        o1 = "e";
        o2 = "o";
        o3 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        o0 = api.T4.c$a.a(o0);
        api.S4.M.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/s; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o3 = o0;
                    o4 = o3;
                    o5 = o4;
                    o6 = o5;
                    o7 = o6;
                    i8 = i1;
                case 1:
                    i0 = ((api.T4.c) arg1).o();
                    if (i0 == 0) { block = 15; continue; }
                case 2:
                    o0 = api.S4.M.a;
                    i0 = ((api.T4.c) arg1).S(o0);
                    if (i0 == 0) { block = 14; continue; }
                case 3:
                    i2 = 1;
                    if (i0 == i2) { block = 13; continue; }
                case 4:
                    i2 = 2;
                    if (i0 == i2) { block = 12; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 11; continue; }
                case 6:
                    i2 = 4;
                    if (i0 == i2) { block = 10; continue; }
                case 7:
                    i2 = 5;
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 9:
                    i8 = ((api.T4.c) arg1).u();
                    block = 1; continue;
                case 10:
                    i0 = ((api.T4.c) arg1).e0();
                    o4 = api.P4.s$a.forId(i0);
                    block = 1; continue;
                case 11:
                    o3 = ((api.T4.c) arg1).q();
                    block = 1; continue;
                case 12:
                    o7 = api.S4.d.f(arg1, arg2, i1);
                    block = 1; continue;
                case 13:
                    o6 = api.S4.d.f(arg1, arg2, i1);
                    block = 1; continue;
                case 14:
                    o5 = api.S4.d.f(arg1, arg2, i1);
                    block = 1; continue;
                case 15:
                    arg1 = api.P4.s.$allocate();
                    o2 = arg1;
                    ((api.P4.s) o2).$init(o3, o4, o5, o6, o7, i8);
                    return arg1;
            }
        }
    }
}
