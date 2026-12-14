package lowered.W5;

/** W5.n */
public final class n {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "fStyle";
        o1 = "ascent";
        o2 = "fFamily";
        o3 = "fName";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.c$a.a(o0);
        api.W5.n.a = o0;
        return;
    }

    /** a(LX5/c;)LR5/c; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.c) arg1).m();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    i3 = i1;
                    o1 = o2;
                case 1:
                    i4 = ((api.X5.c) arg1).p();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = api.W5.n.a;
                    i4 = ((api.X5.c) arg1).R(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 3:
                    i5 = 1;
                    if (i4 == i5) { block = 9; continue; }
                case 4:
                    i5 = 2;
                    if (i4 == i5) { block = 8; continue; }
                case 5:
                    i5 = 3;
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    ((api.X5.c) arg1).X();
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 7:
                    l3 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 1; continue;
                case 8:
                    o2 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 9:
                    o1 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 10:
                    o0 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 11:
                    ((api.X5.c) arg1).k();
                    arg1 = api.R5.c.$allocate();
                    ((api.R5.c) arg1).$init(o0, o1, o2, Float.intBitsToFloat(i3));
                    return arg1;
            }
        }
    }
}
