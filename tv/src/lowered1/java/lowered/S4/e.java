package lowered.S4;

/** S4.e */
public final class e {
    /** LT4/c$a; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ef";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.T4.c$a.a(o0);
        api.S4.e.a = o0;
        o0 = "ty";
        o1 = "v";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.e.b = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.c) arg1).l();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = i1;
                case 2:
                    i3 = ((api.T4.c) arg1).o();
                    if (i3 == 0) { block = 11; continue; }
                case 3:
                    o3 = api.S4.e.b;
                    i3 = ((api.T4.c) arg1).S(o3);
                    i4 = 1;
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 2; continue;
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.P4.a.$allocate();
                    o3 = api.S4.d.e(arg1, arg2);
                    ((api.P4.a) o0).$init(o3);
                    block = 2; continue;
                case 8:
                    ((api.T4.c) arg1).w();
                    block = 2; continue;
                case 9:
                    i2 = ((api.T4.c) arg1).e0();
                    if (i2 != 0) { block = 1; continue; }
                case 10:
                    i2 = i4;
                    block = 2; continue;
                case 11:
                    ((api.T4.c) arg1).j();
                    return o0;
            }
        }
    }

    /** b(LT4/c;Lcom/airbnb/lottie/h;)LP4/a; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.T4.c) arg1).o();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = api.S4.e.a;
                    i1 = ((api.T4.c) arg1).S(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 4:
                    ((api.T4.c) arg1).i();
                case 5:
                    i1 = ((api.T4.c) arg1).o();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = api.S4.e.a(arg1, arg2);
                    if (o1 == null) { block = 5; continue; }
                case 7:
                    o0 = o1;
                    block = 5; continue;
                case 8:
                    ((api.T4.c) arg1).m();
                    block = 1; continue;
                case 9:
                    return o0;
            }
        }
    }
}
