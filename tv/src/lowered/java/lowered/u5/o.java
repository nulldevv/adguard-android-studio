package lowered.u5;

/** u5.o */
public final class o {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u5.c) self).$init();
        return;
    }

    /** a(Lu5/h;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                case 1:
                    i1 = ((api.u5.h) arg1).i();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.u5.h) arg1).c();
                    i2 = ((api.u5.h) arg1).f;
                    i2 = i2 + 1;
                    ((api.u5.h) arg1).f = i2;
                    ((api.u5.o) self).c(i1, o0);
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    i1 = i1 % 3;
                    if (i1 != 0) { block = 1; continue; }
                case 3:
                    api.u5.c.h(arg1, o0);
                    o1 = ((api.u5.h) arg1).d();
                    i2 = ((api.u5.h) arg1).f;
                    i3 = ((api.u5.o) self).f();
                    i1 = api.u5.j.n(o1, i2, i3);
                    i2 = ((api.u5.o) self).f();
                    if (i1 == i2) { block = 1; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.u5.h) arg1).o(i1);
                case 5:
                    ((api.u5.o) self).g(arg1, o0);
                    return;
            }
        }
    }

    /** c(CLjava/lang/StringBuilder;)I */
    public static int c(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 13;
                    i1 = 1;
                    if (arg1 == i0) { block = 14; continue; }
                case 1:
                    i0 = 32;
                    if (arg1 == i0) { block = 13; continue; }
                case 2:
                    i0 = 42;
                    if (arg1 == i0) { block = 12; continue; }
                case 3:
                    i0 = 62;
                    if (arg1 == i0) { block = 11; continue; }
                case 4:
                    i0 = 48;
                    if (arg1 < i0) { block = 7; continue; }
                case 5:
                    i0 = 57;
                    if (arg1 > i0) { block = 7; continue; }
                case 6:
                    arg1 = arg1 + -44;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 15; continue;
                case 7:
                    i0 = 65;
                    if (arg1 < i0) { block = 10; continue; }
                case 8:
                    i0 = 90;
                    if (arg1 > i0) { block = 10; continue; }
                case 9:
                    arg1 = arg1 + -51;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 15; continue;
                case 10:
                    api.u5.j.e(arg1);
                    block = 15; continue;
                case 11:
                    arg1 = 2;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 15; continue;
                case 12:
                    ((api.java.lang.StringBuilder) arg2).append$2(i1);
                    block = 15; continue;
                case 13:
                    arg1 = 3;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 15; continue;
                case 14:
                    arg1 = 0;
                    oA1 = null;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                case 15:
                    return i1;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = 3;
        return i0;
    }

    /** g(Lu5/h;Ljava/lang/StringBuilder;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.u5.h) arg1).p();
                    o0 = ((api.u5.h) arg1).g();
                    i0 = ((api.u5.l) o0).a();
                    i1 = ((api.u5.h) arg1).a();
                    i0 = i0 - i1;
                    iA2 = ((api.java.lang.StringBuilder) arg2).length();
                    i1 = ((api.u5.h) arg1).f;
                    i1 = i1 - iA2;
                    ((api.u5.h) arg1).f = i1;
                    iA2 = ((api.u5.h) arg1).f();
                    i1 = 1;
                    if (iA2 > i1) { block = 3; continue; }
                case 1:
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    iA2 = ((api.u5.h) arg1).f();
                    if (iA2 == i0) { block = 4; continue; }
                case 3:
                    iA2 = 254;
                    ((api.u5.h) arg1).r(iA2);
                case 4:
                    iA2 = ((api.u5.h) arg1).e();
                    if (iA2 >= 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    ((api.u5.h) arg1).o(iA2);
                case 6:
                    return;
            }
        }
    }
}
