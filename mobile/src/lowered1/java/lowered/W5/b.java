package lowered.W5;

/** W5.b */
public final class b {
    /** LX5/c$a; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "a";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.c$a.a(o0);
        api.W5.b.a = o0;
        o0 = "sw";
        o1 = "t";
        o2 = "fc";
        o3 = "sc";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.c$a.a(o0);
        api.W5.b.b = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LS5/k; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.c) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.X5.c) arg1).p();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = api.W5.b.a;
                    i2 = ((api.X5.c) arg1).R(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.X5.c) arg1).X();
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 4:
                    o1 = api.W5.b.b(arg1, arg2);
                    block = 1; continue;
                case 5:
                    ((api.X5.c) arg1).k();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.S5.k.$allocate();
                    ((api.S5.k) arg1).$init(o0, o0, o0, o0);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** b(LX5/c;Lcom/airbnb/lottie/h;)LS5/k; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.c) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    i4 = ((api.X5.c) arg1).p();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = api.W5.b.b;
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
                    o3 = api.W5.d.e(arg1, arg2);
                    block = 1; continue;
                case 8:
                    o2 = api.W5.d.e(arg1, arg2);
                    block = 1; continue;
                case 9:
                    o1 = api.W5.d.c(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o0 = api.W5.d.c(arg1, arg2);
                    block = 1; continue;
                case 11:
                    ((api.X5.c) arg1).k();
                    arg1 = api.S5.k.$allocate();
                    ((api.S5.k) arg1).$init(o0, o1, o2, o3);
                    return arg1;
            }
        }
    }
}
