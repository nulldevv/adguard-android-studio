package lowered.W5;

/** W5.y */
public final class y {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "mm";
        o1 = "hd";
        o2 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.c$a.a(o0);
        api.W5.y.a = o0;
        return;
    }

    /** a(LX5/c;)LT5/i; */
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
                    i3 = ((api.X5.c) arg1).p();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = api.W5.y.a;
                    i3 = ((api.X5.c) arg1).R(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    i4 = 1;
                    if (i3 == i4) { block = 7; continue; }
                case 4:
                    i4 = 2;
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    ((api.X5.c) arg1).X();
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 6:
                    i2 = ((api.X5.c) arg1).v();
                    block = 1; continue;
                case 7:
                    i1 = ((api.X5.c) arg1).e0();
                    o1 = api.T5.i$a.forId(i1);
                    block = 1; continue;
                case 8:
                    o0 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 9:
                    arg1 = api.T5.i.$allocate();
                    ((api.T5.i) arg1).$init(o0, o1, i2);
                    return arg1;
            }
        }
    }
}
