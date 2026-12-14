package lowered.W5;

/** W5.I */
public final class I {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "r";
        o5 = "hd";
        o0 = "nm";
        o1 = "c";
        o2 = "o";
        o3 = "fillEnabled";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        o0 = api.X5.c$a.a(o0);
        api.W5.I.a = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LT5/o; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o4 = o0;
                    o7 = o4;
                    i5 = i1;
                    i9 = i5;
                    i1 = i2;
                case 1:
                    i3 = ((api.X5.c) arg1).p();
                    if (i3 == 0) { block = 15; continue; }
                case 2:
                    o3 = api.W5.I.a;
                    i3 = ((api.X5.c) arg1).R(o3);
                    if (i3 == 0) { block = 14; continue; }
                case 3:
                    if (i3 == i2) { block = 13; continue; }
                case 4:
                    i6 = 2;
                    if (i3 == i6) { block = 12; continue; }
                case 5:
                    i6 = 3;
                    if (i3 == i6) { block = 11; continue; }
                case 6:
                    i6 = 4;
                    if (i3 == i6) { block = 10; continue; }
                case 7:
                    i6 = 5;
                    if (i3 == i6) { block = 9; continue; }
                case 8:
                    ((api.X5.c) arg1).X();
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 9:
                    i9 = ((api.X5.c) arg1).v();
                    block = 1; continue;
                case 10:
                    i1 = ((api.X5.c) arg1).e0();
                    block = 1; continue;
                case 11:
                    i5 = ((api.X5.c) arg1).v();
                    block = 1; continue;
                case 12:
                    o0 = api.W5.d.h(arg1, arg2);
                    block = 1; continue;
                case 13:
                    o7 = api.W5.d.c(arg1, arg2);
                    block = 1; continue;
                case 14:
                    o4 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 15:
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    o0 = api.S5.d.$allocate();
                    arg1 = api.Z5.a.$allocate();
                    iA1 = 100;
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                    ((api.Z5.a) arg1).$init(arg2);
                    arg1 = api.java.util.Collections.singletonList(arg1);
                    ((api.S5.d) o0).$init(arg1);
                case 17:
                    o8 = o0;
                    if (i1 != i2) { block = 20; continue; }
                case 18:
                    arg1 = api.android.graphics.Path$FillType.WINDING;
                case 19:
                    o6 = arg1;
                    block = 21; continue;
                case 20:
                    arg1 = api.android.graphics.Path$FillType.EVEN_ODD;
                    block = 19; continue;
                case 21:
                    arg1 = api.T5.o.$allocate();
                    o3 = arg1;
                    ((api.T5.o) o3).$init(o4, i5, o6, o7, o8, i9);
                    return arg1;
            }
        }
    }
}
