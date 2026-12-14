package lowered.u5;

/** u5.c */
public final class c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** e(Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        i1 = ((api.java.lang.CharSequence) arg1).charAt(i0);
        i1 = i1 * 1600;
        i2 = 1;
        i3 = ((api.java.lang.CharSequence) arg1).charAt(i2);
        i3 = i3 * 40;
        i1 = i1 + i3;
        i3 = 2;
        iA0 = ((api.java.lang.CharSequence) arg1).charAt(i3);
        i1 = i1 + iA0;
        i1 = i1 + i2;
        iA0 = i1 / 256;
        iA0 = (char) iA0;
        i1 = i1 % 256;
        i1 = (char) i1;
        o4 = api.java.lang.String.$allocate();
        o3 = new char[i3];
        ((char[]) o3)[i0] = (char) iA0;
        ((char[]) o3)[i2] = (char) i1;
        ((api.java.lang.String) o4).$init(o3);
        return o4;
    }

    /** h(Lu5/h;Ljava/lang/StringBuilder;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        o0 = api.u5.c.e(arg2);
        ((api.u5.h) arg1).s(o0);
        iA0 = 0;
        arg1 = null;
        i0 = 3;
        ((api.java.lang.StringBuilder) arg2).delete(iA0, i0);
        return;
    }

    /** a(Lu5/h;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                case 1:
                    i1 = ((api.u5.h) arg1).i();
                    if (i1 == 0) { block = 13; continue; }
                case 2:
                    i1 = ((api.u5.h) arg1).c();
                    i2 = ((api.u5.h) arg1).f;
                    i3 = 1;
                    i2 = i2 + i3;
                    ((api.u5.h) arg1).f = i2;
                    i1 = ((api.u5.c) self).c(i1, o0);
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    i4 = 3;
                    i2 = i2 / i4;
                    i5 = 2;
                    i2 = i2 * i5;
                    i6 = ((api.u5.h) arg1).a();
                    i6 = i6 + i2;
                    ((api.u5.h) arg1).q(i6);
                    o2 = ((api.u5.h) arg1).g();
                    i2 = ((api.u5.l) o2).a();
                    i2 = i2 - i6;
                    i6 = ((api.u5.h) arg1).i();
                    if (i6 != 0) { block = 10; continue; }
                case 3:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    i7 = ((api.java.lang.StringBuilder) o0).length();
                    i7 = i7 % i4;
                    if (i7 != i5) { block = 6; continue; }
                case 4:
                    if (i2 == i5) { block = 6; continue; }
                case 5:
                    i1 = ((api.u5.c) self).b(arg1, o0, o6, i1);
                case 6:
                    i5 = ((api.java.lang.StringBuilder) o0).length();
                    i5 = i5 % i4;
                    if (i5 != i3) { block = 13; continue; }
                case 7:
                    if (i1 > i4) { block = 9; continue; }
                case 8:
                    if (i2 == i3) { block = 13; continue; }
                case 9:
                    i1 = ((api.u5.c) self).b(arg1, o0, o6, i1);
                    block = 6; continue;
                case 10:
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    i1 = i1 % i4;
                    if (i1 != 0) { block = 1; continue; }
                case 11:
                    o1 = ((api.u5.h) arg1).d();
                    i2 = ((api.u5.h) arg1).f;
                    i3 = ((api.u5.c) self).f();
                    i1 = api.u5.j.n(o1, i2, i3);
                    i2 = ((api.u5.c) self).f();
                    if (i1 == i2) { block = 1; continue; }
                case 12:
                    i1 = 0;
                    o1 = null;
                    ((api.u5.h) arg1).o(i1);
                case 13:
                    ((api.u5.c) self).g(arg1, o0);
                    return;
            }
        }
    }

    /** b(Lu5/h;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;I)I */
    public static int b(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0, iA2 = 0;
        i0 = ((api.java.lang.StringBuilder) arg2).length();
        arg4 = i0 - arg4;
        ((api.java.lang.StringBuilder) arg2).delete(arg4, i0);
        iA2 = ((api.u5.h) arg1).f;
        iA2 = iA2 + -1;
        ((api.u5.h) arg1).f = iA2;
        iA2 = ((api.u5.h) arg1).c();
        iA2 = ((api.u5.c) self).c(iA2, arg3);
        ((api.u5.h) arg1).k();
        return iA2;
    }

    /** c(CLjava/lang/StringBuilder;)I */
    public static int c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 32;
                    if (arg1 != i1) { block = 2; continue; }
                case 1:
                    arg1 = 3;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i0;
                case 2:
                    i2 = 48;
                    if (arg1 < i2) { block = 5; continue; }
                case 3:
                    i2 = 57;
                    if (arg1 > i2) { block = 5; continue; }
                case 4:
                    arg1 = arg1 + -44;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i0;
                case 5:
                    i2 = 65;
                    if (arg1 < i2) { block = 8; continue; }
                case 6:
                    i2 = 90;
                    if (arg1 > i2) { block = 8; continue; }
                case 7:
                    arg1 = arg1 + -51;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i0;
                case 8:
                    i2 = 2;
                    if (arg1 >= i1) { block = 10; continue; }
                case 9:
                    i0 = 0;
                    o0 = null;
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i2;
                case 10:
                    i1 = 47;
                    if (arg1 > i1) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    arg1 = arg1 + -33;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i2;
                case 12:
                    i1 = 64;
                    if (arg1 > i1) { block = 14; continue; }
                case 13:
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    arg1 = arg1 + -43;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i2;
                case 14:
                    i1 = 95;
                    if (arg1 > i1) { block = 16; continue; }
                case 15:
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    arg1 = arg1 + -69;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i2;
                case 16:
                    i0 = 127;
                    if (arg1 > i0) { block = 18; continue; }
                case 17:
                    ((api.java.lang.StringBuilder) arg2).append$2(i2);
                    arg1 = arg1 + -96;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    return i2;
                case 18:
                    o0 = "\u0001\u001e";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = arg1 + -128;
                    arg1 = (char) arg1;
                    arg1 = ((api.u5.c) self).c(arg1, arg2);
                    arg1 = arg1 + i2;
                    return arg1;
            }
        }
    }

    /** d(Lu5/h;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.u5.h) arg1).f;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.u5.h) arg1).i();
                    i5 = 3;
                    i6 = 1;
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    i3 = ((api.u5.h) arg1).c();
                    i4 = ((api.u5.h) arg1).f;
                    i4 = i4 + i6;
                    ((api.u5.h) arg1).f = i4;
                    i3 = ((api.u5.c) self).c(i3, o0);
                    i4 = ((api.java.lang.StringBuilder) o0).length();
                    i4 = i4 % i5;
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    i1 = ((api.u5.h) arg1).f;
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    block = 1; continue;
                case 4:
                    i4 = ((api.java.lang.StringBuilder) o0).length();
                    if (i2 == i4) { block = 11; continue; }
                case 5:
                    i4 = ((api.java.lang.StringBuilder) o0).length();
                    i4 = i4 / i5;
                    i7 = 2;
                    i4 = i4 * i7;
                    i8 = ((api.u5.h) arg1).a();
                    i8 = i8 + i4;
                    i8 = i8 + i6;
                    ((api.u5.h) arg1).q(i8);
                    o4 = ((api.u5.h) arg1).g();
                    i4 = ((api.u5.l) o4).a();
                    i4 = i4 - i8;
                    i8 = ((api.java.lang.StringBuilder) o0).length();
                    i8 = i8 % i5;
                    if (i8 != i7) { block = 7; continue; }
                case 6:
                    if (i4 != i7) { block = 10; continue; }
                case 7:
                    if (i8 != i6) { block = 11; continue; }
                case 8:
                    if (i3 > i5) { block = 10; continue; }
                case 9:
                    if (i4 == i6) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o0).setLength(i2);
                    ((api.u5.h) arg1).f = i1;
                case 11:
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    if (i1 <= 0) { block = 13; continue; }
                case 12:
                    i1 = 230;
                    ((api.u5.h) arg1).r(i1);
                case 13:
                    ((api.u5.c) self).g(arg1, o0);
                    return;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** g(Lu5/h;Ljava/lang/StringBuilder;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuilder) arg2).length();
                    i1 = 3;
                    i0 = i0 / i1;
                    i2 = 2;
                    i0 = i0 * i2;
                    i3 = ((api.java.lang.StringBuilder) arg2).length();
                    i3 = i3 % i1;
                    i4 = ((api.u5.h) arg1).a();
                    i4 = i4 + i0;
                    ((api.u5.h) arg1).q(i4);
                    o0 = ((api.u5.h) arg1).g();
                    i0 = ((api.u5.l) o0).a();
                    i0 = i0 - i4;
                    i4 = 0;
                    o4 = null;
                    i5 = 254;
                    if (i3 != i2) { block = 6; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) arg2).append$2(i4);
                case 2:
                    i0 = ((api.java.lang.StringBuilder) arg2).length();
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    api.u5.c.h(arg1, arg2);
                    block = 2; continue;
                case 4:
                    iA2 = ((api.u5.h) arg1).i();
                    if (iA2 == 0) { block = 19; continue; }
                case 5:
                    ((api.u5.h) arg1).r(i5);
                    block = 19; continue;
                case 6:
                    i2 = 1;
                    if (i0 != i2) { block = 13; continue; }
                case 7:
                    if (i3 != i2) { block = 13; continue; }
                case 8:
                    i0 = ((api.java.lang.StringBuilder) arg2).length();
                    if (i0 < i1) { block = 10; continue; }
                case 9:
                    api.u5.c.h(arg1, arg2);
                    block = 8; continue;
                case 10:
                    iA2 = ((api.u5.h) arg1).i();
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    ((api.u5.h) arg1).r(i5);
                case 12:
                    iA2 = ((api.u5.h) arg1).f;
                    iA2 = iA2 - i2;
                    ((api.u5.h) arg1).f = iA2;
                    block = 19; continue;
                case 13:
                    if (i3 != 0) { block = 20; continue; }
                case 14:
                    i2 = ((api.java.lang.StringBuilder) arg2).length();
                    if (i2 < i1) { block = 16; continue; }
                case 15:
                    api.u5.c.h(arg1, arg2);
                    block = 14; continue;
                case 16:
                    if (i0 > 0) { block = 18; continue; }
                case 17:
                    iA2 = ((api.u5.h) arg1).i();
                    if (iA2 == 0) { block = 19; continue; }
                case 18:
                    ((api.u5.h) arg1).r(i5);
                case 19:
                    ((api.u5.h) arg1).o(i4);
                    return;
                case 20:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Unexpected case. Please report!";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
