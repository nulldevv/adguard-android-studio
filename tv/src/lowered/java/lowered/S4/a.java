package lowered.S4;

/** S4.a */
public final class a {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "x";
        o1 = "y";
        o2 = "k";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.a.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LO4/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.T4.c) arg1).J();
                    o2 = api.T4.c$b.BEGIN_ARRAY;
                    if (o1 != o2) { block = 5; continue; }
                case 1:
                    ((api.T4.c) arg1).i();
                case 2:
                    i1 = ((api.T4.c) arg1).o();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.S4.z.a(arg1, arg2);
                    ((api.java.util.List) o0).add(o1);
                    block = 2; continue;
                case 4:
                    ((api.T4.c) arg1).m();
                    api.S4.u.b(o0);
                    block = 6; continue;
                case 5:
                    arg2 = api.V4.a.$allocate();
                    i1 = Float.floatToRawIntBits(api.U4.h.e());
                    arg1 = api.S4.s.e(arg1, Float.intBitsToFloat(i1));
                    ((api.V4.a) arg2).$init(arg1);
                    ((api.java.util.List) o0).add(arg2);
                case 6:
                    arg1 = api.O4.e.$allocate();
                    ((api.O4.e) arg1).$init(o0);
                    return arg1;
            }
        }
    }

    /** b(LT4/c;Lcom/airbnb/lottie/h;)LO4/m; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.c) arg1).l();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    i3 = i1;
                    o1 = o2;
                case 1:
                    o4 = ((api.T4.c) arg1).J();
                    o5 = api.T4.c$b.END_OBJECT;
                    if (o4 == o5) { block = 14; continue; }
                case 2:
                    o4 = api.S4.a.a;
                    i4 = ((api.T4.c) arg1).S(o4);
                    if (i4 == 0) { block = 13; continue; }
                case 3:
                    i5 = 1;
                    if (i4 == i5) { block = 10; continue; }
                case 4:
                    i6 = 2;
                    if (i4 == i6) { block = 6; continue; }
                case 5:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 6:
                    o4 = ((api.T4.c) arg1).J();
                    o6 = api.T4.c$b.STRING;
                    if (o4 != o6) { block = 9; continue; }
                case 7:
                    ((api.T4.c) arg1).w();
                case 8:
                    i3 = i5;
                    block = 1; continue;
                case 9:
                    o2 = api.S4.d.e(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o4 = ((api.T4.c) arg1).J();
                    o6 = api.T4.c$b.STRING;
                    if (o4 != o6) { block = 12; continue; }
                case 11:
                    ((api.T4.c) arg1).w();
                    block = 8; continue;
                case 12:
                    o1 = api.S4.d.e(arg1, arg2);
                    block = 1; continue;
                case 13:
                    o0 = api.S4.a.a(arg1, arg2);
                    block = 1; continue;
                case 14:
                    ((api.T4.c) arg1).j();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    arg1 = "Lottie doesn\'t support expressions.";
                    ((api.com.airbnb.lottie.h) arg2).a(arg1);
                case 16:
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return o0;
                case 18:
                    arg1 = api.O4.i.$allocate();
                    ((api.O4.i) arg1).$init(o1, o2);
                    return arg1;
            }
        }
    }
}
