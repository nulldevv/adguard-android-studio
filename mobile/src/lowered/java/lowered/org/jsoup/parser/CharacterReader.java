package lowered.org.jsoup.parser;

/** CharacterReader.java (org.jsoup.parser.a) */
public final class CharacterReader {
    /** [C */
    public char[] a;
    /** Ljava/io/Reader; */
    public Object b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    /** [Ljava/lang/String; */
    public String[] h;
    public boolean i;

    /** <init>(Ljava/io/Reader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 32768;
        ((api.org.jsoup.parser.CharacterReader) self).$init(arg1, i0);
        return;
    }

    /** <init>(Ljava/io/Reader;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.org.jsoup.parser.CharacterReader) self).g = i0;
                    i0 = 512;
                    o0 = new api.java.lang.String[i0];
                    ((api.org.jsoup.parser.CharacterReader) self).h = o0;
                    api.j9.Validate.j(arg1);
                    i0 = ((api.java.io.Reader) arg1).markSupported();
                    api.j9.Validate.d(i0);
                    ((api.org.jsoup.parser.CharacterReader) self).b = arg1;
                    iA1 = 32768;
                    if (arg2 <= iA1) { block = 2; continue; }
                case 1:
                    arg2 = iA1;
                case 2:
                    arg1 = new char[arg2];
                    ((api.org.jsoup.parser.CharacterReader) self).a = arg1;
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.io.StringReader.$allocate();
        ((api.java.io.StringReader) o0).$init(arg1);
        iA1 = ((api.java.lang.String) arg1).length();
        ((api.org.jsoup.parser.CharacterReader) self).$init(o0, iA1);
        return;
    }

    /** I([CIILjava/lang/String;)Z */
    public static int I(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg4).length();
                    i1 = 0;
                    o1 = null;
                    if (arg3 != i0) { block = 7; continue; }
                case 1:
                    i0 = i1;
                case 2:
                    i2 = arg3 + -1;
                    if (arg3 == 0) { block = 6; continue; }
                case 3:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i3 = i0 + 1;
                    i0 = ((api.java.lang.String) arg4).charAt(i0);
                    if (arg2 == i0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    arg2 = arg3;
                    arg3 = i2;
                    i0 = i3;
                    block = 2; continue;
                case 6:
                    iA0 = 1;
                    return iA0;
                case 7:
                    return i1;
            }
        }
    }

    /** c([C[Ljava/lang/String;II)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    if (arg4 <= i0) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) arg2).$init(arg1, arg3, arg4);
                    return arg2;
                case 2:
                    i0 = 1;
                    if (arg4 >= i0) { block = 4; continue; }
                case 3:
                    arg1 = "";
                    return arg1;
                case 4:
                    i0 = arg4 * 31;
                    i1 = 0;
                    o1 = null;
                    i2 = arg3;
                case 5:
                    if (i1 >= arg4) { block = 7; continue; }
                case 6:
                    i0 = i0 * 31;
                    i3 = i2 + 1;
                    i2 = ((char[]) arg1)[i2];
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    i2 = i3;
                    block = 5; continue;
                case 7:
                    i0 = i0 & 511;
                    o1 = ((Object[]) arg2)[i0];
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o1).$init(arg1, arg3, arg4);
                    ((Object[]) arg2)[i0] = o1;
                    block = 12; continue;
                case 9:
                    i2 = api.org.jsoup.parser.CharacterReader.I(arg1, arg3, arg4, o1);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o1).$init(arg1, arg3, arg4);
                    ((Object[]) arg2)[i0] = o1;
                case 12:
                    return o1;
            }
        }
    }

    /** A([C)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).t();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i2];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                case 3:
                    if (i3 >= i2) { block = 7; continue; }
                case 4:
                    i4 = ((char[]) arg1)[i3];
                    if (i4 != i0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** B([C)Z */
    public static int B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).t();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i1];
                    iA1 = api.java.util.Arrays.binarySearch$2(arg1, i0);
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).t();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i2];
                    i2 = 48;
                    if (i0 < i2) { block = 5; continue; }
                case 3:
                    i2 = 57;
                    if (i0 > i2) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** D(Ljava/lang/String;)Z */
    public static int D(Object self, Object arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 - i2;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = i2;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = api.java.lang.Character.toUpperCase(i3);
                    o4 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i5 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i5 = i5 + i1;
                    i4 = ((char[]) o4)[i5];
                    i4 = api.java.lang.Character.toUpperCase(i4);
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).t();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i2];
                    i2 = 65;
                    if (i0 < i2) { block = 4; continue; }
                case 3:
                    i2 = 90;
                    if (i0 <= i2) { block = 7; continue; }
                case 4:
                    i2 = 97;
                    if (i0 < i2) { block = 6; continue; }
                case 5:
                    i2 = 122;
                    if (i0 <= i2) { block = 7; continue; }
                case 6:
                    i0 = api.java.lang.Character.isLetter(i0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** F(C)I */
    public static int F(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((char[]) o1)[i0];
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = i0 - arg1;
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** G(Ljava/lang/CharSequence;)I */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 15; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((char[]) o2)[i1];
                    i3 = 1;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i1 = i1 + i3;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 6; continue; }
                case 4:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((char[]) o2)[i1];
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    i2 = i1 + 1;
                    i4 = ((api.java.lang.CharSequence) arg1).length();
                    i4 = i4 + i2;
                    i4 = i4 - i3;
                    i5 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i5) { block = 14; continue; }
                case 7:
                    if (i4 > i5) { block = 14; continue; }
                case 8:
                    i5 = i2;
                case 9:
                    if (i5 >= i4) { block = 12; continue; }
                case 10:
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i3);
                    o7 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i7 = ((char[]) o7)[i5];
                    if (i6 != i7) { block = 12; continue; }
                case 11:
                    i5 = i5 + 1;
                    i3 = i3 + 1;
                    block = 9; continue;
                case 12:
                    if (i5 != i4) { block = 14; continue; }
                case 13:
                    iA1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 - iA1;
                    return i1;
                case 14:
                    i1 = i2;
                    block = 1; continue;
                case 15:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** H()I */
    public static int H(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.org.jsoup.parser.CharacterReader) self).f;
        i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
        i0 = i0 + i1;
        return i0;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).g;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i0;
                    ((api.org.jsoup.parser.CharacterReader) self).L();
                    return;
                case 2:
                    o0 = api.i9.UncheckedIOException.$allocate();
                    o1 = api.java.io.IOException.$allocate();
                    o2 = "Mark invalid";
                    ((api.java.io.IOException) o1).$init(o2);
                    ((api.i9.UncheckedIOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = 1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = i0 - i1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i0;
                    return;
                case 2:
                    o0 = api.i9.UncheckedIOException.$allocate();
                    o1 = api.java.io.IOException.$allocate();
                    o2 = "No buffer left to unconsume";
                    ((api.java.io.IOException) o1).$init(o2);
                    ((api.i9.UncheckedIOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.org.jsoup.parser.CharacterReader) self).g = i0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
        i0 = i0 + 1;
        ((api.org.jsoup.parser.CharacterReader) self).e = i0;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0;
        long l5 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).i;
                    if (i0 != 0) { block = 25; continue; }
                case 1:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).d;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 25; continue;
                case 3:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).g;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    i0 = i0 - i1;
                    i13 = i1;
                    i1 = i0;
                    i0 = i13;
                    block = 6; continue;
                case 5:
                    i1 = i3;
                case 6:
                    try {
                        o4 = ((api.org.jsoup.parser.CharacterReader) self).b;
                        l5 = (long) i0;
                        l7 = ((api.java.io.Reader) o4).skip(l5);
                        o4 = ((api.org.jsoup.parser.CharacterReader) self).b;
                        i9 = 32768;
                        ((api.java.io.Reader) o4).mark(i9);
                        i4 = i3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i9 = 1024;
                        i10 = 1;
                        if (i4 > i9) { block = 14; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o9 = ((api.org.jsoup.parser.CharacterReader) self).b;
                        o11 = ((api.org.jsoup.parser.CharacterReader) self).a;
                        i12 = java.lang.reflect.Array.getLength(o11);
                        i12 = i12 - i4;
                        i9 = ((api.java.io.Reader) o9).read(o11, i4, i12);
                        if (i9 != i2) { block = 11; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        ((api.org.jsoup.parser.CharacterReader) self).i = i10;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        if (i9 > 0) { block = 13; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        i4 = i4 + i9;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o9 = ((api.org.jsoup.parser.CharacterReader) self).b;
                        ((api.java.io.Reader) o9).reset();
                        if (i4 <= 0) { block = 23; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        i5 = Long.compare(l7, l5);
                        if (i5 != 0) { block = 17; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i10 = i3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        api.j9.Validate.d(i10);
                        ((api.org.jsoup.parser.CharacterReader) self).c = i4;
                        i5 = ((api.org.jsoup.parser.CharacterReader) self).f;
                        i5 = i5 + i0;
                        ((api.org.jsoup.parser.CharacterReader) self).f = i5;
                        ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                        i0 = ((api.org.jsoup.parser.CharacterReader) self).g;
                        if (i0 == i2) { block = 20; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        ((api.org.jsoup.parser.CharacterReader) self).g = i3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        i0 = 24576;
                        if (i4 <= i0) { block = 22; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        i4 = i0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        ((api.org.jsoup.parser.CharacterReader) self).d = i4;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    return;
                case 24:
                    o1 = api.i9.UncheckedIOException.$allocate();
                    ((api.i9.UncheckedIOException) o1).$init(o0);
                    throw (Throwable) o1;
                case 25:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.org.jsoup.parser.CharacterReader) self).b = o1;
                    ((api.org.jsoup.parser.CharacterReader) self).a = o1;
                    ((api.org.jsoup.parser.CharacterReader) self).h = o1;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    ((api.org.jsoup.parser.CharacterReader) self).b = o1;
                    ((api.org.jsoup.parser.CharacterReader) self).a = o1;
                    ((api.org.jsoup.parser.CharacterReader) self).h = o1;
                    throw (Throwable) o0;
                case 6:
                    return;
            }
        }
    }

    /** e()C */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).u();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 65535;
                    block = 3; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i1];
                case 3:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i3 = i0;
                case 1:
                    if (i3 >= i1) { block = 6; continue; }
                case 2:
                    i4 = ((char[]) o2)[i3];
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    i5 = 38;
                    if (i4 == i5) { block = 6; continue; }
                case 4:
                    i5 = 60;
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i3;
                    if (i3 <= i0) { block = 8; continue; }
                case 7:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = i3 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o1, o2, i0, i3);
                    block = 9; continue;
                case 8:
                    o0 = "";
                case 9:
                    return o0;
            }
        }
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((char[]) o2)[i1];
                    i3 = 48;
                    if (i2 < i3) { block = 5; continue; }
                case 3:
                    i3 = 57;
                    if (i2 > i3) { block = 5; continue; }
                case 4:
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    block = 1; continue;
                case 5:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o3 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i1 = i1 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o2, o3, i0, i1);
                    return o0;
            }
        }
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 9; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((char[]) o2)[i1];
                    i3 = 48;
                    if (i2 < i3) { block = 4; continue; }
                case 3:
                    i3 = 57;
                    if (i2 <= i3) { block = 8; continue; }
                case 4:
                    i3 = 65;
                    if (i2 < i3) { block = 6; continue; }
                case 5:
                    i3 = 70;
                    if (i2 <= i3) { block = 8; continue; }
                case 6:
                    i3 = 97;
                    if (i2 < i3) { block = 9; continue; }
                case 7:
                    i3 = 102;
                    if (i2 > i3) { block = 9; continue; }
                case 8:
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    block = 1; continue;
                case 9:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o3 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i1 = i1 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o2, o3, i0, i1);
                    return o0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 8; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((char[]) o2)[i1];
                    i2 = 65;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i2 = 90;
                    if (i1 <= i2) { block = 7; continue; }
                case 4:
                    i2 = 97;
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    i2 = 122;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    i1 = api.java.lang.Character.isLetter(i1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    block = 1; continue;
                case 8:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i3 = i3 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o1, o2, i0, i3);
                    return o0;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                case 1:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i1 >= i2) { block = 8; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((char[]) o2)[i1];
                    i2 = 65;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i2 = 90;
                    if (i1 <= i2) { block = 7; continue; }
                case 4:
                    i2 = 97;
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    i2 = 122;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    i1 = api.java.lang.Character.isLetter(i1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    block = 1; continue;
                case 8:
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).u();
                    if (i1 != 0) { block = 12; continue; }
                case 9:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((char[]) o1)[i2];
                    i3 = 48;
                    if (i1 < i3) { block = 12; continue; }
                case 10:
                    i3 = 57;
                    if (i1 > i3) { block = 12; continue; }
                case 11:
                    i2 = i2 + 1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i2;
                    block = 8; continue;
                case 12:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i3 = i3 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o1, o2, i0, i3);
                    return o0;
            }
        }
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i3 = i0;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((char[]) o2)[i3];
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i5 = 60;
                    if (i4 == i5) { block = 5; continue; }
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i3;
                    if (i3 <= i0) { block = 7; continue; }
                case 6:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = i3 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o1, o2, i0, i3);
                    block = 8; continue;
                case 7:
                    o0 = "";
                case 8:
                    return o0;
            }
        }
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i3 = i0;
                case 1:
                    if (i3 >= i1) { block = 12; continue; }
                case 2:
                    i4 = ((char[]) o2)[i3];
                    if (i4 == 0) { block = 12; continue; }
                case 3:
                    i5 = 32;
                    if (i4 == i5) { block = 12; continue; }
                case 4:
                    i5 = 47;
                    if (i4 == i5) { block = 12; continue; }
                case 5:
                    i5 = 60;
                    if (i4 == i5) { block = 12; continue; }
                case 6:
                    i5 = 62;
                    if (i4 == i5) { block = 12; continue; }
                case 7:
                    i5 = 9;
                    if (i4 == i5) { block = 12; continue; }
                case 8:
                    i5 = 10;
                    if (i4 == i5) { block = 12; continue; }
                case 9:
                    i5 = 12;
                    if (i4 == i5) { block = 12; continue; }
                case 10:
                    i5 = 13;
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i3;
                    if (i3 <= i0) { block = 14; continue; }
                case 13:
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = i3 - i0;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o1, o2, i0, i3);
                    block = 15; continue;
                case 14:
                    o0 = "";
                case 15:
                    return o0;
            }
        }
    }

    /** m(C)Ljava/lang/String; */
    public static Object m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).F(arg1);
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    o0 = api.org.jsoup.parser.CharacterReader.c(o0, o1, i2, arg1);
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 + arg1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    return o0;
                case 2:
                    oA1 = ((api.org.jsoup.parser.CharacterReader) self).q();
                    return oA1;
            }
        }
    }

    /** n(Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).G(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    arg1 = api.org.jsoup.parser.CharacterReader.c(arg1, o1, i2, i0);
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 + i0;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i1;
                    return arg1;
                case 2:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = i0 - i1;
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).q();
                    return arg1;
                case 4:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 - iA1;
                    i0 = i0 + 1;
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i3 = i0 - i2;
                    arg1 = api.org.jsoup.parser.CharacterReader.c(arg1, o1, i2, i3);
                    ((api.org.jsoup.parser.CharacterReader) self).e = i0;
                    return arg1;
            }
        }
    }

    /** o([C)Ljava/lang/String; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i0;
                case 1:
                    if (i4 >= i1) { block = 8; continue; }
                case 2:
                    i5 = 0;
                    o5 = null;
                case 3:
                    if (i5 >= i3) { block = 7; continue; }
                case 4:
                    i6 = ((char[]) o2)[i4];
                    i7 = ((char[]) arg1)[i5];
                    if (i6 != i7) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 7:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 8:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i4;
                    if (i4 <= i0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i4 = i4 - i0;
                    arg1 = api.org.jsoup.parser.CharacterReader.c(arg1, o1, i0, i4);
                    block = 11; continue;
                case 10:
                    arg1 = "";
                case 11:
                    return arg1;
            }
        }
    }

    /** p([C)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    o2 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i3 = i0;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((char[]) o2)[i3];
                    i4 = api.java.util.Arrays.binarySearch$2(arg1, i4);
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    ((api.org.jsoup.parser.CharacterReader) self).e = i3;
                    if (i3 <= i0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
                    i3 = i3 - i0;
                    arg1 = api.org.jsoup.parser.CharacterReader.c(arg1, o1, i0, i3);
                    block = 8; continue;
                case 7:
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        ((api.org.jsoup.parser.CharacterReader) self).b();
        o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
        o1 = ((api.org.jsoup.parser.CharacterReader) self).h;
        i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
        i3 = ((api.org.jsoup.parser.CharacterReader) self).c;
        i3 = i3 - i2;
        o0 = api.org.jsoup.parser.CharacterReader.c(o0, o1, i2, i3);
        i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
        ((api.org.jsoup.parser.CharacterReader) self).e = i1;
        return o0;
    }

    /** r(Ljava/lang/String;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Locale.ENGLISH;
                    o1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    arg1 = ((api.java.lang.String) arg1).toUpperCase(o0);
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).G(o1);
                    i1 = -1;
                    if (i0 > i1) { block = 4; continue; }
                case 1:
                    iA1 = ((api.org.jsoup.parser.CharacterReader) self).G(arg1);
                    if (iA1 <= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** s()C */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).u();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 65535;
                    block = 3; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i1];
                case 3:
                    return i0;
            }
        }
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i2 = i0 - i1;
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    o0 = "";
                    return o0;
                case 2:
                    o2 = api.java.lang.String.$allocate();
                    o3 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i0 = i0 - i1;
                    ((api.java.lang.String) o2).$init(o3, i1, i0);
                    return o2;
            }
        }
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = i0 - i1;
                    i1 = 1024;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.CharacterReader) self).d = i0;
                case 2:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    ((api.org.jsoup.parser.CharacterReader) self).g = i0;
                    return;
            }
        }
    }

    /** w(Ljava/lang/String;)Z */
    public static int w(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).z(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + iA1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i0;
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** x(Ljava/lang/String;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).D(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + iA1;
                    ((api.org.jsoup.parser.CharacterReader) self).e = i0;
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** y(C)Z */
    public static int y(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) self).t();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i0 = ((char[]) o0)[i1];
                    if (i0 != arg1) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** z(Ljava/lang/String;)Z */
    public static int z(Object self, Object arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.CharacterReader) self).b();
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.org.jsoup.parser.CharacterReader) self).c;
                    i2 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i1 = i1 - i2;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = i2;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    o4 = ((api.org.jsoup.parser.CharacterReader) self).a;
                    i5 = ((api.org.jsoup.parser.CharacterReader) self).e;
                    i5 = i5 + i1;
                    i4 = ((char[]) o4)[i5];
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
