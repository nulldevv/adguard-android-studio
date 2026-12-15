package lowered.l9;

/** Entities.java (l9.i) */
public final class Entities {
    /** [C */
    public static char[] a;
    /** Ljava/util/HashMap; */
    public static Object b;
    /** Ll9/f$a; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 44;
        ((char[]) o0)[1] = (char) 59;
        api.l9.Entities.a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.l9.Entities.b = o0;
        o0 = api.l9.Document$a.$allocate();
        ((api.l9.Document$a) o0).$init();
        api.l9.Entities.c = o0;
        return;
    }

    /** a(Ll9/i$c;Ljava/lang/String;I)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        api.l9.Entities.h(arg1, arg2, arg3);
        return;
    }

    /** b(Ljava/lang/Appendable;Ll9/i$c;I)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.l9.Entities$c) arg2).nameForCodepoint(arg3);
                    o0 = "";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    i1 = 59;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg3 = 38;
                    arg1 = ((api.java.lang.Appendable) arg1).append(arg3);
                    arg1 = ((api.java.lang.Appendable) arg1).append(arg2);
                    ((api.java.lang.Appendable) arg1).append(i1);
                    block = 3; continue;
                case 2:
                    arg2 = "&#x";
                    arg1 = ((api.java.lang.Appendable) arg1).append(arg2);
                    arg2 = api.java.lang.Integer.toHexString(arg3);
                    arg1 = ((api.java.lang.Appendable) arg1).append(arg2);
                    ((api.java.lang.Appendable) arg1).append(i1);
                case 3:
                    return;
            }
        }
    }

    /** c(Ll9/i$b;CLjava/nio/charset/CharsetEncoder;)Z */
    public static int c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Entities$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (iA0 == i1) { block = 3; continue; }
                case 2:
                    iA0 = ((api.java.nio.charset.CharsetEncoder) arg3).canEncode(arg2);
                    return iA0;
                case 3:
                    return i0;
                case 4:
                    iA0 = 128;
                    if (arg2 >= iA0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** d(Ljava/lang/String;[I)I */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Entities.b;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) o0).codePointAt(i2);
                    ((int[]) arg2)[i2] = iA0;
                    iA0 = ((api.java.lang.String) o0).codePointAt(i1);
                    ((int[]) arg2)[i1] = iA0;
                    iA0 = 2;
                    return iA0;
                case 2:
                    o0 = api.l9.Entities$c.extended;
                    iA0 = ((api.l9.Entities$c) o0).codepointForName(arg1);
                    i0 = -1;
                    if (iA0 == i0) { block = 4; continue; }
                case 3:
                    ((int[]) arg2)[i2] = iA0;
                    return i1;
                case 4:
                    return i2;
            }
        }
    }

    /** e(Ljava/lang/Appendable;Ljava/lang/String;Ll9/f$a;ZZZ)V */
    public static void e(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Document$a) arg3).f();
                    o1 = ((api.l9.Document$a) arg3).e();
                    arg3 = ((api.l9.Document$a) arg3).k;
                    i2 = ((api.java.lang.String) arg2).length();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                    i6 = i5;
                case 1:
                    if (i4 >= i2) { block = 38; continue; }
                case 2:
                    i7 = ((api.java.lang.String) arg2).codePointAt(i4);
                    if (arg5 == 0) { block = 10; continue; }
                case 3:
                    i8 = api.k9.StringUtil.i(i7);
                    i9 = 1;
                    if (i8 == 0) { block = 9; continue; }
                case 4:
                    if (arg6 == 0) { block = 6; continue; }
                case 5:
                    if (i5 == 0) { block = 37; continue; }
                case 6:
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 37; continue;
                case 8:
                    i6 = 32;
                    ((api.java.lang.Appendable) arg1).append(i6);
                    i6 = i9;
                    block = 37; continue;
                case 9:
                    i6 = i3;
                    i5 = i9;
                case 10:
                    i8 = 0x10000;
                    if (i7 >= i8) { block = 34; continue; }
                case 11:
                    i8 = (char) i7;
                    i9 = 34;
                    if (i8 == i9) { block = 31; continue; }
                case 12:
                    i9 = 38;
                    if (i8 == i9) { block = 30; continue; }
                case 13:
                    i9 = 60;
                    if (i8 == i9) { block = 25; continue; }
                case 14:
                    i9 = 62;
                    if (i8 == i9) { block = 22; continue; }
                case 15:
                    i9 = 160;
                    if (i8 == i9) { block = 19; continue; }
                case 16:
                    i9 = api.l9.Entities.c(arg3, i8, o1);
                    if (i9 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.lang.Appendable) arg1).append(i8);
                    block = 37; continue;
                case 18:
                    api.l9.Entities.b(arg1, o0, i7);
                    block = 37; continue;
                case 19:
                    o8 = api.l9.Entities$c.xhtml;
                    if (o0 == o8) { block = 21; continue; }
                case 20:
                    o8 = "&nbsp;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 21:
                    o8 = "&#xa0;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 22:
                    if (arg4 != 0) { block = 24; continue; }
                case 23:
                    o8 = "&gt;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 24:
                    ((api.java.lang.Appendable) arg1).append(i8);
                    block = 37; continue;
                case 25:
                    if (arg4 == 0) { block = 29; continue; }
                case 26:
                    o9 = api.l9.Entities$c.xhtml;
                    if (o0 != o9) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    ((api.java.lang.Appendable) arg1).append(i8);
                    block = 37; continue;
                case 29:
                    o8 = "&lt;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 30:
                    o8 = "&amp;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 31:
                    if (arg4 == 0) { block = 33; continue; }
                case 32:
                    o8 = "&quot;";
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 33:
                    ((api.java.lang.Appendable) arg1).append(i8);
                    block = 37; continue;
                case 34:
                    o8 = api.java.lang.String.$allocate();
                    o9 = api.java.lang.Character.toChars(i7);
                    ((api.java.lang.String) o8).$init(o9);
                    i9 = ((api.java.nio.charset.CharsetEncoder) o1).canEncode(o8);
                    if (i9 == 0) { block = 36; continue; }
                case 35:
                    ((api.java.lang.Appendable) arg1).append(o8);
                    block = 37; continue;
                case 36:
                    api.l9.Entities.b(arg1, o0, i7);
                case 37:
                    i7 = api.java.lang.Character.charCount(i7);
                    i4 = i4 + i7;
                    block = 1; continue;
                case 38:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Entities$c.base;
                    iA0 = ((api.l9.Entities$c) o0).codepointForName(arg1);
                    i0 = -1;
                    if (iA0 == i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Entities$c.extended;
                    iA0 = ((api.l9.Entities$c) o0).codepointForName(arg1);
                    i0 = -1;
                    if (iA0 == i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** h(Ll9/i$c;Ljava/lang/String;I)V */
    public static void h(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new api.java.lang.String[arg3];
                    api.l9.Entities$c.access$102(arg1, o0);
                    o0 = new int[arg3];
                    api.l9.Entities$c.access$202(arg1, o0);
                    o0 = new int[arg3];
                    api.l9.Entities$c.access$302(arg1, o0);
                    o0 = new api.java.lang.String[arg3];
                    api.l9.Entities$c.access$402(arg1, o0);
                    o0 = api.org.jsoup.parser.CharacterReader.$allocate();
                    ((api.org.jsoup.parser.CharacterReader) o0).$init(arg2);
                    iA1 = 0;
                    arg2 = null;
                    i1 = iA1;
                case 1:
                    i2 = ((api.org.jsoup.parser.CharacterReader) o0).t();
                    if (i2 != 0) { block = 8; continue; }
                case 2:
                    i2 = 61;
                    o2 = ((api.org.jsoup.parser.CharacterReader) o0).m(i2);
                    ((api.org.jsoup.parser.CharacterReader) o0).a();
                    o3 = api.l9.Entities.a;
                    o3 = ((api.org.jsoup.parser.CharacterReader) o0).o(o3);
                    i4 = 36;
                    i3 = api.java.lang.Integer.parseInt(o3, i4);
                    i5 = ((api.org.jsoup.parser.CharacterReader) o0).s();
                    ((api.org.jsoup.parser.CharacterReader) o0).a();
                    i6 = 44;
                    i7 = -1;
                    if (i5 != i6) { block = 4; continue; }
                case 3:
                    i5 = 59;
                    o5 = ((api.org.jsoup.parser.CharacterReader) o0).m(i5);
                    i5 = api.java.lang.Integer.parseInt(o5, i4);
                    ((api.org.jsoup.parser.CharacterReader) o0).a();
                    block = 5; continue;
                case 4:
                    i5 = i7;
                case 5:
                    i6 = 38;
                    o6 = ((api.org.jsoup.parser.CharacterReader) o0).m(i6);
                    i4 = api.java.lang.Integer.parseInt(o6, i4);
                    ((api.org.jsoup.parser.CharacterReader) o0).a();
                    o6 = api.l9.Entities$c.access$100(arg1);
                    ((Object[]) o6)[i1] = o2;
                    o6 = api.l9.Entities$c.access$200(arg1);
                    ((int[]) o6)[i1] = i3;
                    o6 = api.l9.Entities$c.access$300(arg1);
                    ((int[]) o6)[i4] = i3;
                    o6 = api.l9.Entities$c.access$400(arg1);
                    ((Object[]) o6)[i4] = o2;
                    if (i5 == i7) { block = 7; continue; }
                case 6:
                    o4 = api.l9.Entities.b;
                    o6 = api.java.lang.String.$allocate();
                    o3 = new int[] {i3, i5};
                    i5 = 2;
                    ((api.java.lang.String) o6).$init$2(o3, iA1, i5);
                    ((api.java.util.HashMap) o4).put(o2, o6);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    if (i1 != arg3) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                case 10:
                    arg1 = "Unexpected count of entities loaded";
                    api.j9.Validate.e(iA1, arg1);
                    return;
            }
        }
    }
}
