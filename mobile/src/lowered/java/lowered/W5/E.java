package lowered.W5;

/** W5.E */
public final class E {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "tr";
        o1 = "hd";
        o2 = "nm";
        o3 = "c";
        o4 = "o";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.c$a.a(o0);
        api.W5.E.a = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LT5/l; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0;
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
                    i7 = i1;
                case 1:
                    i0 = ((api.X5.c) arg1).p();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = api.W5.E.a;
                    i0 = ((api.X5.c) arg1).R(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 3:
                    i2 = 1;
                    if (i0 == i2) { block = 11; continue; }
                case 4:
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 9; continue; }
                case 6:
                    i2 = 4;
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 8:
                    i7 = ((api.X5.c) arg1).v();
                    block = 1; continue;
                case 9:
                    o6 = api.W5.c.g(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o5 = api.W5.d.f(arg1, arg2, i1);
                    block = 1; continue;
                case 11:
                    o4 = api.W5.d.f(arg1, arg2, i1);
                    block = 1; continue;
                case 12:
                    o3 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 13:
                    arg1 = api.T5.l.$allocate();
                    o2 = arg1;
                    ((api.T5.l) o2).$init(o3, o4, o5, o6, i7);
                    return arg1;
            }
        }
    }
}
