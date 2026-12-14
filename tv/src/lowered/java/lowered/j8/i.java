package lowered.j8;

/** j8.i */
public final class i {
    /** Lm8/g; */
    public Object a;
    public String b;
    /** Ljava/lang/StringBuilder; */
    public Object c;

    /** <init>(CII)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.o8.a) self).$init();
        o0 = api.m8.g.$allocate();
        ((api.m8.g) o0).$init();
        ((api.j8.i) self).a = o0;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.j8.i) self).c = o1;
        ((api.m8.g) o0).s(arg1);
        ((api.m8.g) o0).u(arg2);
        ((api.m8.g) o0).t(arg3);
        return;
    }

    /** i(Ljava/lang/CharSequence;II)Lj8/i; */
    public static Object i(Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.j8.i.k(arg1, arg2, arg3);
        return arg1;
    }

    /** j(Lj8/i;)Lm8/g; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.j8.i) arg1).a;
        return arg1;
    }

    /** k(Ljava/lang/CharSequence;II)Lj8/i; */
    public static Object k(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i3 = arg2;
                    i2 = i1;
                case 1:
                    i4 = 126;
                    i5 = 96;
                    if (i3 >= i0) { block = 8; continue; }
                case 2:
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i3);
                    if (i6 == i5) { block = 6; continue; }
                case 3:
                    if (i6 == i4) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 6:
                    i1 = i1 + 1;
                case 7:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    i3 = 3;
                    if (i1 < i3) { block = 13; continue; }
                case 9:
                    if (i2 != 0) { block = 13; continue; }
                case 10:
                    arg2 = arg2 + i1;
                    iA0 = api.l8.d.b(i5, arg1, arg2);
                    arg2 = -1;
                    if (iA0 == arg2) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    arg1 = api.j8.i.$allocate();
                    ((api.j8.i) arg1).$init(i5, i1, arg3);
                    return arg1;
                case 13:
                    if (i2 < i3) { block = 16; continue; }
                case 14:
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    arg1 = api.j8.i.$allocate();
                    ((api.j8.i) arg1).$init(i4, i2, arg3);
                    return arg1;
                case 16:
                    return o0;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.j8.i) self).a;
        o1 = ((api.j8.i) self).b;
        o1 = ((api.java.lang.String) o1).trim();
        o1 = api.l8.a.e(o1);
        ((api.m8.g) o0).v(o1);
        o0 = ((api.j8.i) self).a;
        o1 = ((api.j8.i) self).c;
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.m8.g) o0).w(o1);
        return;
    }

    /** d(Lo8/h;)Lo8/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o8.h) arg1).d();
                    i1 = ((api.o8.h) arg1).f();
                    o2 = ((api.o8.h) arg1).c();
                    iA1 = ((api.o8.h) arg1).b();
                    i3 = api.l8.d.a;
                    if (iA1 >= i3) { block = 3; continue; }
                case 1:
                    iA1 = ((api.j8.i) self).l(o2, i0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.o8.c.c();
                    return arg1;
                case 3:
                    arg1 = ((api.j8.i) self).a;
                    iA1 = ((api.m8.g) arg1).o();
                    i0 = ((api.java.lang.CharSequence) o2).length();
                case 4:
                    if (iA1 <= 0) { block = 8; continue; }
                case 5:
                    if (i1 >= i0) { block = 8; continue; }
                case 6:
                    i3 = ((api.java.lang.CharSequence) o2).charAt(i1);
                    i4 = 32;
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    iA1 = iA1 + -1;
                    block = 4; continue;
                case 8:
                    arg1 = api.o8.c.b(i1);
                    return arg1;
            }
        }
    }

    /** g()Lm8/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.i) self).a;
        return o0;
    }

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.i) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    ((api.j8.i) self).b = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.j8.i) self).c;
                    ((api.java.lang.StringBuilder) o0).append$3(arg1);
                    arg1 = ((api.j8.i) self).c;
                    i0 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                case 3:
                    return;
            }
        }
    }

    /** l(Ljava/lang/CharSequence;I)Z */
    public static int l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.i) self).a;
                    i0 = ((api.m8.g) o0).n();
                    o1 = ((api.j8.i) self).a;
                    i1 = ((api.m8.g) o1).p();
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i0 = api.l8.d.k(i0, arg1, arg2, i2);
                    i0 = i0 - arg2;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg2 = arg2 + i0;
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = api.l8.d.m(arg1, arg2, i0);
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 != iA1) { block = 4; continue; }
                case 3:
                    i2 = 1;
                case 4:
                    return i2;
            }
        }
    }
}
