package lowered.S4;

/** S4.y */
public final class y {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "mm";
        o1 = "hd";
        o2 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.y.a = o0;
        return;
    }

    /** a(LT4/c;)LP4/i; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    o1 = o0;
                case 1:
                    i3 = ((api.T4.c) arg1).o();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = api.S4.y.a;
                    i3 = ((api.T4.c) arg1).S(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    i4 = 1;
                    if (i3 == i4) { block = 7; continue; }
                case 4:
                    i4 = 2;
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 6:
                    i2 = ((api.T4.c) arg1).u();
                    block = 1; continue;
                case 7:
                    i1 = ((api.T4.c) arg1).e0();
                    o1 = api.P4.i$a.forId(i1);
                    block = 1; continue;
                case 8:
                    o0 = ((api.T4.c) arg1).q();
                    block = 1; continue;
                case 9:
                    arg1 = api.P4.i.$allocate();
                    ((api.P4.i) arg1).$init(o0, o1, i2);
                    return arg1;
            }
        }
    }
}
