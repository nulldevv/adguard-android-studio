package lowered.S4;

/** S4.b */
public final class b {
    /** LT4/c$a; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "a";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.T4.c$a.a(o0);
        api.S4.b.a = o0;
        o0 = "sw";
        o1 = "t";
        o2 = "fc";
        o3 = "sc";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.b.b = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LO4/k; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.c) arg1).l();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.T4.c) arg1).o();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = api.S4.b.a;
                    i2 = ((api.T4.c) arg1).S(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 4:
                    o1 = api.S4.b.b(arg1, arg2);
                    block = 1; continue;
                case 5:
                    ((api.T4.c) arg1).j();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.O4.k.$allocate();
                    ((api.O4.k) arg1).$init(o0, o0, o0, o0);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** b(LT4/c;Lcom/airbnb/lottie/h;)LO4/k; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.c) arg1).l();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    i4 = ((api.T4.c) arg1).o();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = api.S4.b.b;
                    i4 = ((api.T4.c) arg1).S(o4);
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
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 7:
                    o3 = api.S4.d.e(arg1, arg2);
                    block = 1; continue;
                case 8:
                    o2 = api.S4.d.e(arg1, arg2);
                    block = 1; continue;
                case 9:
                    o1 = api.S4.d.c(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o0 = api.S4.d.c(arg1, arg2);
                    block = 1; continue;
                case 11:
                    ((api.T4.c) arg1).j();
                    arg1 = api.O4.k.$allocate();
                    ((api.O4.k) arg1).$init(o0, o1, o2, o3);
                    return arg1;
            }
        }
    }
}
