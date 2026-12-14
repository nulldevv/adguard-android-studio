package lowered.u5;

/** u5.b */
public final class b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(CI)C */
    public static int c(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 * 149;
                    i0 = 255;
                    arg2 = arg2 % i0;
                    arg2 = arg2 + 1;
                    arg1 = arg1 + arg2;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    arg1 = (char) arg1;
                    return arg1;
                case 2:
                    arg1 = arg1 + -256;
                    arg1 = (char) arg1;
                    return arg1;
            }
        }
    }

    /** a(Lu5/h;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                case 1:
                    i2 = ((api.u5.h) arg1).i();
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i2 = ((api.u5.h) arg1).c();
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i2 = ((api.u5.h) arg1).f;
                    i2 = i2 + i3;
                    ((api.u5.h) arg1).f = i2;
                    o2 = ((api.u5.h) arg1).d();
                    i4 = ((api.u5.h) arg1).f;
                    i5 = ((api.u5.b) self).b();
                    i2 = api.u5.j.n(o2, i4, i5);
                    i4 = ((api.u5.b) self).b();
                    if (i2 == i4) { block = 1; continue; }
                case 3:
                    ((api.u5.h) arg1).o(i1);
                case 4:
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    i2 = i2 - i3;
                    i4 = ((api.u5.h) arg1).a();
                    i4 = i4 + i2;
                    i4 = i4 + i3;
                    ((api.u5.h) arg1).q(i4);
                    o5 = ((api.u5.h) arg1).g();
                    i5 = ((api.u5.l) o5).a();
                    i5 = i5 - i4;
                    if (i5 <= 0) { block = 6; continue; }
                case 5:
                    i4 = i3;
                    block = 7; continue;
                case 6:
                    i4 = i1;
                case 7:
                    i5 = ((api.u5.h) arg1).i();
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    if (i4 == 0) { block = 13; continue; }
                case 9:
                    i4 = 249;
                    if (i2 > i4) { block = 11; continue; }
                case 10:
                    i2 = (char) i2;
                    ((api.java.lang.StringBuilder) o0).setCharAt(i1, i2);
                    block = 13; continue;
                case 11:
                    i5 = 1555;
                    if (i2 > i5) { block = 17; continue; }
                case 12:
                    i5 = i2 / 250;
                    i5 = i5 + i4;
                    i4 = (char) i5;
                    ((api.java.lang.StringBuilder) o0).setCharAt(i1, i4);
                    i2 = i2 % 250;
                    i2 = (char) i2;
                    ((api.java.lang.StringBuilder) o0).insert(i3, i2);
                case 13:
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                case 14:
                    if (i1 >= i2) { block = 16; continue; }
                case 15:
                    i4 = ((api.java.lang.StringBuilder) o0).charAt(i1);
                    i5 = ((api.u5.h) arg1).a();
                    i5 = i5 + i3;
                    i4 = api.u5.b.c(i4, i5);
                    ((api.u5.h) arg1).r(i4);
                    i1 = i1 + 1;
                    block = 14; continue;
                case 16:
                    return;
                case 17:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Message length not in valid ranges: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = 5;
        return i0;
    }
}
