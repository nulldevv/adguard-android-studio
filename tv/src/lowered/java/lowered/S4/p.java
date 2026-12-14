package lowered.S4;

/** S4.p */
public final class p {
    /** LT4/c$a; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o6 = "r";
        o7 = "hd";
        o0 = "nm";
        o1 = "g";
        o2 = "o";
        o3 = "t";
        o4 = "s";
        o5 = "e";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.T4.c$a.a(o0);
        api.S4.p.a = o0;
        o0 = "p";
        o1 = "k";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.c$a.a(o0);
        api.S4.p.b = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Path$FillType.WINDING;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o6 = o0;
                    o4 = o1;
                    o5 = o4;
                    o7 = o5;
                    o9 = o7;
                    o10 = o9;
                    i13 = i2;
                case 1:
                    i0 = ((api.T4.c) arg1).o();
                    if (i0 == 0) { block = 25; continue; }
                case 2:
                    o0 = api.S4.p.a;
                    i0 = ((api.T4.c) arg1).S(o0);
                    i2 = 1;
                    switch (i0) {
                        case 0: block = 24; continue;
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 11; continue;
                        case 4: block = 10; continue;
                        case 5: block = 9; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 1; continue;
                case 4:
                    i13 = ((api.T4.c) arg1).u();
                    block = 1; continue;
                case 5:
                    i0 = ((api.T4.c) arg1).e0();
                    if (i0 != i2) { block = 8; continue; }
                case 6:
                    o0 = api.android.graphics.Path$FillType.WINDING;
                case 7:
                    o6 = o0;
                    block = 1; continue;
                case 8:
                    o0 = api.android.graphics.Path$FillType.EVEN_ODD;
                    block = 7; continue;
                case 9:
                    o10 = api.S4.d.i(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o9 = api.S4.d.i(arg1, arg2);
                    block = 1; continue;
                case 11:
                    i0 = ((api.T4.c) arg1).e0();
                    if (i0 != i2) { block = 14; continue; }
                case 12:
                    o0 = api.P4.g.LINEAR;
                case 13:
                    o5 = o0;
                    block = 1; continue;
                case 14:
                    o0 = api.P4.g.RADIAL;
                    block = 13; continue;
                case 15:
                    o1 = api.S4.d.h(arg1, arg2);
                    block = 1; continue;
                case 16:
                    ((api.T4.c) arg1).l();
                    i0 = -1;
                case 17:
                    i3 = ((api.T4.c) arg1).o();
                    if (i3 == 0) { block = 23; continue; }
                case 18:
                    o3 = api.S4.p.b;
                    i3 = ((api.T4.c) arg1).S(o3);
                    if (i3 == 0) { block = 22; continue; }
                case 19:
                    if (i3 == i2) { block = 21; continue; }
                case 20:
                    ((api.T4.c) arg1).T();
                    ((api.T4.c) arg1).w();
                    block = 17; continue;
                case 21:
                    o7 = api.S4.d.g(arg1, arg2, i0);
                    block = 17; continue;
                case 22:
                    i0 = ((api.T4.c) arg1).e0();
                    block = 17; continue;
                case 23:
                    ((api.T4.c) arg1).j();
                    block = 1; continue;
                case 24:
                    o4 = ((api.T4.c) arg1).q();
                    block = 1; continue;
                case 25:
                    if (o1 != null) { block = 27; continue; }
                case 26:
                    arg1 = api.O4.d.$allocate();
                    arg2 = api.V4.a.$allocate();
                    i0 = 100;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.V4.a) arg2).$init(o0);
                    arg2 = api.java.util.Collections.singletonList(arg2);
                    ((api.O4.d) arg1).$init(arg2);
                    o8 = arg1;
                    block = 28; continue;
                case 27:
                    o8 = o1;
                case 28:
                    arg1 = api.P4.e.$allocate();
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o3 = arg1;
                    ((api.P4.e) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, i13);
                    return arg1;
            }
        }
    }
}
