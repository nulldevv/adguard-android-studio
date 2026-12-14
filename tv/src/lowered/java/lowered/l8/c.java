package lowered.l8;

/** l8.c */
public final class c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/CharSequence;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = -1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 60;
                    if (i0 != i2) { block = 13; continue; }
                case 3:
                    arg2 = arg2 + 1;
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 12; continue; }
                case 4:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i3 = 10;
                    if (i0 == i3) { block = 12; continue; }
                case 5:
                    if (i0 == i2) { block = 12; continue; }
                case 6:
                    i3 = 62;
                    if (i0 == i3) { block = 11; continue; }
                case 7:
                    i3 = 92;
                    if (i0 == i3) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    i0 = arg2 + 1;
                    i3 = api.l8.d.g(arg1, i0);
                    if (i3 == 0) { block = 3; continue; }
                case 10:
                    arg2 = i0;
                    block = 3; continue;
                case 11:
                    arg2 = arg2 + 1;
                    return arg2;
                case 12:
                    return i1;
                case 13:
                    iA0 = api.l8.c.b(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;I)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = arg2;
                case 1:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 >= i2) { block = 24; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = -1;
                    if (i2 == 0) { block = 20; continue; }
                case 3:
                    i4 = 32;
                    if (i2 == i4) { block = 20; continue; }
                case 4:
                    i5 = 92;
                    if (i2 == i5) { block = 17; continue; }
                case 5:
                    i5 = 40;
                    if (i2 == i5) { block = 15; continue; }
                case 6:
                    i4 = 41;
                    if (i2 == i4) { block = 12; continue; }
                case 7:
                    i2 = api.java.lang.Character.isISOControl(i2);
                    if (i2 == 0) { block = 19; continue; }
                case 8:
                    if (i1 == arg2) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i3;
                case 11:
                    return i1;
                case 12:
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    i0 = i0 + -1;
                    block = 19; continue;
                case 15:
                    i0 = i0 + 1;
                    if (i0 <= i4) { block = 19; continue; }
                case 16:
                    return i3;
                case 17:
                    i2 = i1 + 1;
                    i3 = api.l8.d.g(arg1, i2);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    i1 = i2;
                case 19:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 20:
                    if (i1 == arg2) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i3;
                case 23:
                    return i1;
                case 24:
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    return iA0;
            }
        }
    }

    /** c(Ljava/lang/CharSequence;I)I */
    public static int c(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    switch (i0) {
                        case 91: block = 7; continue;
                        case 92: block = 4; continue;
                        case 93: block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    return arg2;
                case 4:
                    i0 = arg2 + 1;
                    i1 = api.l8.d.g(arg1, i0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = i0;
                case 6:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 7:
                    iA0 = -1;
                    return iA0;
                case 8:
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    return iA0;
            }
        }
    }

    /** d(Ljava/lang/CharSequence;I)I */
    public static int d(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = -1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 34;
                    if (i0 == i2) { block = 7; continue; }
                case 3:
                    i2 = 39;
                    if (i0 == i2) { block = 7; continue; }
                case 4:
                    i2 = 40;
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = 41;
                case 7:
                    arg2 = arg2 + 1;
                    arg2 = api.l8.c.e(arg1, arg2, i2);
                    if (arg2 != i1) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 13; continue; }
                case 10:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    if (iA0 == i2) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg2 = arg2 + 1;
                    return arg2;
                case 13:
                    return i1;
            }
        }
    }

    /** e(Ljava/lang/CharSequence;IC)I */
    public static int e(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 10; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 92;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i1 = arg2 + 1;
                    i2 = api.l8.d.g(arg1, i1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i1;
                    block = 9; continue;
                case 4:
                    if (i0 != arg3) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    i1 = 41;
                    if (arg3 != i1) { block = 9; continue; }
                case 7:
                    i1 = 40;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    iA0 = -1;
                    return iA0;
                case 9:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 10:
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    return iA0;
            }
        }
    }
}
