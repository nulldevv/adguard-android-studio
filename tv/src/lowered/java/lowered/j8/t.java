package lowered.j8;

/** j8.t */
public final class t {
    /** Lm8/x; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.o8.a) self).$init();
        o0 = api.m8.x.$allocate();
        ((api.m8.x) o0).$init();
        ((api.j8.t) self).a = o0;
        return;
    }

    /** i(Ljava/lang/CharSequence;I)Z */
    public static int i(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.j8.t.j(arg1, arg2);
        return iA0;
    }

    /** j(Ljava/lang/CharSequence;I)Z */
    public static int j(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (arg2 >= i0) { block = 12; continue; }
                case 2:
                    i5 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i6 = 9;
                    if (i5 == i6) { block = 11; continue; }
                case 3:
                    i6 = 32;
                    if (i5 == i6) { block = 11; continue; }
                case 4:
                    i6 = 42;
                    if (i5 == i6) { block = 10; continue; }
                case 5:
                    i6 = 45;
                    if (i5 == i6) { block = 9; continue; }
                case 6:
                    i6 = 95;
                    if (i5 == i6) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 9:
                    i2 = i2 + 1;
                    block = 11; continue;
                case 10:
                    i4 = i4 + 1;
                case 11:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 12:
                    iA0 = 3;
                    if (i2 < iA0) { block = 15; continue; }
                case 13:
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    if (i4 == 0) { block = 21; continue; }
                case 15:
                    if (i3 < iA0) { block = 18; continue; }
                case 16:
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    if (i4 == 0) { block = 21; continue; }
                case 18:
                    if (i4 < iA0) { block = 22; continue; }
                case 19:
                    if (i2 != 0) { block = 22; continue; }
                case 20:
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    i1 = 1;
                case 22:
                    return i1;
            }
        }
    }

    /** d(Lo8/h;)Lo8/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = api.o8.c.d();
        return arg1;
    }

    /** g()Lm8/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.t) self).a;
        return o0;
    }
}
