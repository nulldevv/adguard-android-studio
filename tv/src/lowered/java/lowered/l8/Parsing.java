package lowered.l8;

/** Parsing.java (l8.d) */
public final class Parsing {
    public static int a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)I */
    public static int a(int arg1) throws Throwable {
        arg1 = arg1 % 4;
        arg1 = 4 - arg1;
        return arg1;
    }

    /** b(CLjava/lang/CharSequence;I)I */
    public static int b(int arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                case 1:
                    if (arg3 >= i0) { block = 5; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg2).charAt(arg3);
                    if (i1 != arg1) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/CharSequence;I)I */
    public static int c(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                case 1:
                    if (arg2 >= i0) { block = 6; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 10;
                    if (i1 == i2) { block = 5; continue; }
                case 3:
                    i2 = 13;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 5:
                    return arg2;
                case 6:
                    iA0 = -1;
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
                case 1:
                    if (arg2 >= i0) { block = 6; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 32;
                    if (i1 == i2) { block = 5; continue; }
                case 3:
                    switch (i1) {
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 5; continue;
                    }
                case 4:
                    return arg2;
                case 5:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 6:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** e(Ljava/lang/CharSequence;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 32;
                    i2 = 0;
                    o2 = null;
                    iA0 = api.l8.Parsing.k(i1, arg1, i2, i0);
                    if (iA0 == i0) { block = 2; continue; }
                case 1:
                    i2 = 1;
                case 2:
                    return i2;
            }
        }
    }

    /** f(Ljava/lang/CharSequence;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    iA0 = api.l8.Parsing.d(arg1, i0);
                    i1 = -1;
                    if (iA0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    return i0;
            }
        }
    }

    /** g(Ljava/lang/CharSequence;I)Z */
    public static int g(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 7; continue; }
                case 1:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    switch (iA0) {
                        case 33: block = 6; continue;
                        case 34: block = 6; continue;
                        case 35: block = 6; continue;
                        case 36: block = 6; continue;
                        case 37: block = 6; continue;
                        case 38: block = 6; continue;
                        case 39: block = 6; continue;
                        case 40: block = 6; continue;
                        case 41: block = 6; continue;
                        case 42: block = 6; continue;
                        case 43: block = 6; continue;
                        case 44: block = 6; continue;
                        case 45: block = 6; continue;
                        case 46: block = 6; continue;
                        case 47: block = 6; continue;
                    }
                case 2:
                    switch (iA0) {
                        case 58: block = 6; continue;
                        case 59: block = 6; continue;
                        case 60: block = 6; continue;
                        case 61: block = 6; continue;
                        case 62: block = 6; continue;
                        case 63: block = 6; continue;
                        case 64: block = 6; continue;
                    }
                case 3:
                    switch (iA0) {
                        case 91: block = 6; continue;
                        case 92: block = 6; continue;
                        case 93: block = 6; continue;
                        case 94: block = 6; continue;
                        case 95: block = 6; continue;
                        case 96: block = 6; continue;
                    }
                case 4:
                    switch (iA0) {
                        case 123: block = 6; continue;
                        case 124: block = 6; continue;
                        case 125: block = 6; continue;
                        case 126: block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                    return iA0;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;I)Z */
    public static int h(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.java.lang.Character.codePointAt(arg1, arg2);
        iA0 = api.java.lang.Character.isLetter$2(iA0);
        return iA0;
    }

    /** i(Ljava/lang/CharSequence;I)Z */
    public static int i(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 5; continue; }
                case 1:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    arg2 = 9;
                    if (iA0 == arg2) { block = 4; continue; }
                case 2:
                    arg2 = 32;
                    if (iA0 == arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                    return iA0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** j(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object j(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 9; continue; }
                case 2:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i3);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    block = 8; continue;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1, i2, i3);
                case 7:
                    i4 = 65533;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                case 8:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 11:
                    return arg1;
            }
        }
    }

    /** k(CLjava/lang/CharSequence;II)I */
    public static int k(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 >= arg4) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg2).charAt(arg3);
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    arg3 = arg3 + 1;
                    block = 0; continue;
                case 4:
                    return arg4;
            }
        }
    }

    /** l(CLjava/lang/CharSequence;II)I */
    public static int l(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 < arg4) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg2).charAt(arg3);
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    arg3 = arg3 + -1;
                    block = 0; continue;
                case 4:
                    arg4 = arg4 + -1;
                    return arg4;
            }
        }
    }

    /** m(Ljava/lang/CharSequence;II)I */
    public static int m(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= arg3) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 9;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 32;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** n(Ljava/lang/CharSequence;II)I */
    public static int n(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < arg3) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i1 = 9;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 32;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    arg2 = arg2 + -1;
                    block = 0; continue;
                case 5:
                    arg3 = arg3 + -1;
                    return arg3;
            }
        }
    }
}
