package lowered.org.jsoup.parser;

/** Tokeniser.java (org.jsoup.parser.k) */
public final class Tokeniser {
    /** [C */
    public static char[] r;
    /** [I */
    public static int[] s;
    /** Lorg/jsoup/parser/a; */
    public Object a;
    /** Lorg/jsoup/parser/e; */
    public Object b;
    /** Lorg/jsoup/parser/l; */
    public Object c;
    /** Lorg/jsoup/parser/i; */
    public Object d;
    public boolean e;
    public String f;
    /** Ljava/lang/StringBuilder; */
    public Object g;
    /** Ljava/lang/StringBuilder; */
    public Object h;
    /** Lorg/jsoup/parser/i$i; */
    public Object i;
    /** Lorg/jsoup/parser/i$h; */
    public Object j;
    /** Lorg/jsoup/parser/i$g; */
    public Object k;
    /** Lorg/jsoup/parser/i$c; */
    public Object l;
    /** Lorg/jsoup/parser/i$e; */
    public Object m;
    /** Lorg/jsoup/parser/i$d; */
    public Object n;
    public String o;
    /** [I */
    public int[] p;
    /** [I */
    public int[] q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 32;
        i1 = 7;
        o1 = new char[i1];
        ((char[]) o1)[0] = (char) 9;
        ((char[]) o1)[1] = (char) 10;
        ((char[]) o1)[2] = (char) 13;
        ((char[]) o1)[3] = (char) 12;
        ((char[]) o1)[4] = (char) 32;
        ((char[]) o1)[5] = (char) 60;
        ((char[]) o1)[6] = (char) 38;
        api.org.jsoup.parser.Tokeniser.r = o1;
        o0 = new int[i0];
        ((int[]) o0)[0] = 8364;
        ((int[]) o0)[1] = 129;
        ((int[]) o0)[2] = 8218;
        ((int[]) o0)[3] = 402;
        ((int[]) o0)[4] = 8222;
        ((int[]) o0)[5] = 8230;
        ((int[]) o0)[6] = 8224;
        ((int[]) o0)[7] = 8225;
        ((int[]) o0)[8] = 710;
        ((int[]) o0)[9] = 8240;
        ((int[]) o0)[10] = 352;
        ((int[]) o0)[11] = 8249;
        ((int[]) o0)[12] = 338;
        ((int[]) o0)[13] = 141;
        ((int[]) o0)[14] = 381;
        ((int[]) o0)[15] = 143;
        ((int[]) o0)[16] = 144;
        ((int[]) o0)[17] = 8216;
        ((int[]) o0)[18] = 8217;
        ((int[]) o0)[19] = 8220;
        ((int[]) o0)[20] = 8221;
        ((int[]) o0)[21] = 8226;
        ((int[]) o0)[22] = 8211;
        ((int[]) o0)[23] = 8212;
        ((int[]) o0)[24] = 732;
        ((int[]) o0)[25] = 8482;
        ((int[]) o0)[26] = 353;
        ((int[]) o0)[27] = 8250;
        ((int[]) o0)[28] = 339;
        ((int[]) o0)[29] = 157;
        ((int[]) o0)[30] = 382;
        ((int[]) o0)[31] = 376;
        api.org.jsoup.parser.Tokeniser.s = o0;
        api.java.util.Arrays.sort$3(o1);
        return;
    }

    /** <init>(Lorg/jsoup/parser/a;Lorg/jsoup/parser/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.org.jsoup.parser.TokeniserState.Data;
        ((api.org.jsoup.parser.Tokeniser) self).c = o0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.Tokeniser) self).e = i0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.Tokeniser) self).f = o0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 1024;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.org.jsoup.parser.Tokeniser) self).g = o0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.org.jsoup.parser.Tokeniser) self).h = o0;
        o0 = api.org.jsoup.parser.Token$h.$allocate();
        ((api.org.jsoup.parser.Token$h) o0).$init();
        ((api.org.jsoup.parser.Tokeniser) self).j = o0;
        o0 = api.org.jsoup.parser.Token$g.$allocate();
        ((api.org.jsoup.parser.Token$g) o0).$init();
        ((api.org.jsoup.parser.Tokeniser) self).k = o0;
        o0 = api.org.jsoup.parser.Token$c.$allocate();
        ((api.org.jsoup.parser.Token$c) o0).$init();
        ((api.org.jsoup.parser.Tokeniser) self).l = o0;
        o0 = api.org.jsoup.parser.Token$e.$allocate();
        ((api.org.jsoup.parser.Token$e) o0).$init();
        ((api.org.jsoup.parser.Tokeniser) self).m = o0;
        o0 = api.org.jsoup.parser.Token$d.$allocate();
        ((api.org.jsoup.parser.Token$d) o0).$init();
        ((api.org.jsoup.parser.Tokeniser) self).n = o0;
        i0 = 1;
        o0 = new int[i0];
        ((api.org.jsoup.parser.Tokeniser) self).p = o0;
        i0 = 2;
        o0 = new int[i0];
        ((api.org.jsoup.parser.Tokeniser) self).q = o0;
        ((api.org.jsoup.parser.Tokeniser) self).a = arg1;
        ((api.org.jsoup.parser.Tokeniser) self).b = arg2;
        return;
    }

    /** a(Lorg/jsoup/parser/l;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).a;
        ((api.org.jsoup.parser.CharacterReader) o0).a();
        ((api.org.jsoup.parser.Tokeniser) self).c = arg1;
        return;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).o;
        return o0;
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    i0 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    o3 = "Invalid character reference: %s";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, o3, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/lang/Character;Z)[I */
    public static Object d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 128;
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) o1).t();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.Character) arg1).charValue();
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i1 = ((api.org.jsoup.parser.CharacterReader) o1).s();
                    if (iA1 != i1) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    o1 = api.org.jsoup.parser.Tokeniser.r;
                    iA1 = ((api.org.jsoup.parser.CharacterReader) arg1).B(o1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).p;
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) o1).v();
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    o3 = "#";
                    i1 = ((api.org.jsoup.parser.CharacterReader) o1).w(o3);
                    o3 = "missing semicolon";
                    o4 = ";";
                    i5 = 0;
                    o5 = null;
                    if (i1 == 0) { block = 32; continue; }
                case 8:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    o1 = "X";
                    arg2 = ((api.org.jsoup.parser.CharacterReader) oA2).x(o1);
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.org.jsoup.parser.CharacterReader) o1).h();
                    block = 11; continue;
                case 10:
                    o1 = ((api.org.jsoup.parser.CharacterReader) o1).g();
                case 11:
                    i6 = ((api.java.lang.String) o1).length();
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    arg1 = "numeric reference with no numerals";
                    ((api.org.jsoup.parser.Tokeniser) self).c(arg1);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) arg1).J();
                    return o2;
                case 13:
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) o2).L();
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).w(o4);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    ((api.org.jsoup.parser.Tokeniser) self).c(o3);
                case 15:
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg2 = 16;
                    block = 18; continue;
                case 17:
                    arg2 = 10;
                case 18:
                    i2 = -1;
                case 19:
                    try {
                        oA2 = api.java.lang.Integer.valueOf(o1, arg2);
                        arg2 = ((api.java.lang.Integer) oA2).intValue();
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    arg2 = i2;
                case 22:
                    if (arg2 == i2) { block = 31; continue; }
                case 23:
                    i1 = 55296;
                    if (arg2 < i1) { block = 25; continue; }
                case 24:
                    i1 = 57343;
                    if (arg2 <= i1) { block = 31; continue; }
                case 25:
                    i1 = 0x10ffff;
                    if (arg2 <= i1) { block = 27; continue; }
                case 26:
                    block = 31; continue;
                case 27:
                    if (arg2 < i0) { block = 30; continue; }
                case 28:
                    o1 = api.org.jsoup.parser.Tokeniser.s;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 + i0;
                    if (arg2 >= i2) { block = 30; continue; }
                case 29:
                    o2 = "character is not a valid unicode code point";
                    ((api.org.jsoup.parser.Tokeniser) self).c(o2);
                    arg2 = arg2 - i0;
                    arg2 = ((int[]) o1)[arg2];
                case 30:
                    ((int[]) arg1)[i5] = arg2;
                    return arg1;
                case 31:
                    oA2 = "character outside of valid range";
                    ((api.org.jsoup.parser.Tokeniser) self).c(oA2);
                    arg2 = 65533;
                    ((int[]) arg1)[i5] = arg2;
                    return arg1;
                case 32:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    o0 = ((api.org.jsoup.parser.CharacterReader) o0).j();
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i6 = 59;
                    i1 = ((api.org.jsoup.parser.CharacterReader) o1).y(i6);
                    i6 = api.l9.Entities.f(o0);
                    if (i6 != 0) { block = 39; continue; }
                case 33:
                    i6 = api.l9.Entities.g(o0);
                    if (i6 == 0) { block = 36; continue; }
                case 34:
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    block = 39; continue;
                case 36:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) arg1).J();
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    arg1 = "invalid named reference";
                    ((api.org.jsoup.parser.Tokeniser) self).c(arg1);
                case 38:
                    return o2;
                case 39:
                    if (arg2 == 0) { block = 44; continue; }
                case 40:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    arg2 = ((api.org.jsoup.parser.CharacterReader) oA2).E();
                    if (arg2 != 0) { block = 43; continue; }
                case 41:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    arg2 = ((api.org.jsoup.parser.CharacterReader) oA2).C();
                    if (arg2 != 0) { block = 43; continue; }
                case 42:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i1 = 3;
                    o1 = new char[i1];
                    ((char[]) o1)[0] = (char) 61;
                    ((char[]) o1)[1] = (char) 45;
                    ((char[]) o1)[2] = (char) 95;
                    arg2 = ((api.org.jsoup.parser.CharacterReader) oA2).A(o1);
                    if (arg2 == 0) { block = 44; continue; }
                case 43:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) arg1).J();
                    return o2;
                case 44:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.CharacterReader) oA2).L();
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    arg2 = ((api.org.jsoup.parser.CharacterReader) oA2).w(o4);
                    if (arg2 != 0) { block = 46; continue; }
                case 45:
                    ((api.org.jsoup.parser.Tokeniser) self).c(o3);
                case 46:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).q;
                    arg2 = api.l9.Entities.d(o0, oA2);
                    i1 = 1;
                    if (arg2 != i1) { block = 48; continue; }
                case 47:
                    oA2 = ((api.org.jsoup.parser.Tokeniser) self).q;
                    arg2 = ((int[]) oA2)[i5];
                    ((int[]) arg1)[i5] = arg2;
                    return arg1;
                case 48:
                    iA1 = 2;
                    if (arg2 != iA1) { block = 50; continue; }
                case 49:
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).q;
                    return arg1;
                case 50:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "Unexpected characters returned for ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.j9.Validate.a(arg1);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) self).q;
                    return arg1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).n;
        ((api.org.jsoup.parser.Token$d) o0).m();
        o0 = ((api.org.jsoup.parser.Tokeniser) self).n;
        i1 = 1;
        ((api.org.jsoup.parser.Token$d) o0).d = i1;
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).n;
        ((api.org.jsoup.parser.Token$d) o0).m();
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).m;
        ((api.org.jsoup.parser.Token$e) o0).m();
        return;
    }

    /** h(Z)Lorg/jsoup/parser/i$i; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.org.jsoup.parser.Tokeniser) self).j;
                    oA1 = ((api.org.jsoup.parser.Token$h) oA1).E();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.org.jsoup.parser.Tokeniser) self).k;
                    oA1 = ((api.org.jsoup.parser.Token$i) oA1).E();
                case 3:
                    ((api.org.jsoup.parser.Tokeniser) self).i = oA1;
                    return oA1;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).h;
        api.org.jsoup.parser.Token.n(o0);
        return;
    }

    /** j(C)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.String.valueOf$2(arg1);
        ((api.org.jsoup.parser.Tokeniser) self).k(oA1);
        return;
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.Tokeniser) self).f = arg1;
                    block = 5; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).g;
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).g;
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).f;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).g;
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 5:
                    return;
            }
        }
    }

    /** l(Lorg/jsoup/parser/i;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Tokeniser) self).e;
                    api.j9.Validate.b(i0);
                    ((api.org.jsoup.parser.Tokeniser) self).d = arg1;
                    i0 = 1;
                    ((api.org.jsoup.parser.Tokeniser) self).e = i0;
                    o0 = ((api.org.jsoup.parser.Token) arg1).a;
                    o1 = api.org.jsoup.parser.Token$j.StartTag;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.Token$h.class);
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).b;
                    ((api.org.jsoup.parser.Tokeniser) self).o = arg1;
                    block = 5; continue;
                case 2:
                    o1 = api.org.jsoup.parser.Token$j.EndTag;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.Token$g.class);
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = "Attributes incorrectly present on end tag";
                    ((api.org.jsoup.parser.Tokeniser) self).r(arg1);
                case 5:
                    return;
            }
        }
    }

    /** m([I)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.String.$allocate();
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        ((api.java.lang.String) o0).$init$2(arg1, i2, i1);
        ((api.org.jsoup.parser.Tokeniser) self).k(o0);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).n;
        ((api.org.jsoup.parser.Tokeniser) self).l(o0);
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).m;
        ((api.org.jsoup.parser.Tokeniser) self).l(o0);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tokeniser) self).i;
        ((api.org.jsoup.parser.Token$i) o0).x();
        o0 = ((api.org.jsoup.parser.Tokeniser) self).i;
        ((api.org.jsoup.parser.Tokeniser) self).l(o0);
        return;
    }

    /** q(Lorg/jsoup/parser/l;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    i0 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    o3 = "Unexpectedly reached end of file (EOF) in input state [%s]";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, o3, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    i0 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** s(Lorg/jsoup/parser/l;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    i0 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).b;
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    o3 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    i3 = ((api.org.jsoup.parser.CharacterReader) o3).s();
                    o3 = api.java.lang.Character.valueOf(i3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) arg1};
                    o3 = "Unexpected character \'%s\' in input state [%s]";
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, o3, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).o;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).i;
                    o0 = ((api.org.jsoup.parser.Token$i) o0).A();
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).o;
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** u()Lorg/jsoup/parser/i; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Tokeniser) self).e;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).c;
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).a;
                    ((api.org.jsoup.parser.TokeniserState) o0).read(self, o1);
                    block = 0; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).g;
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                    i4 = ((api.java.lang.StringBuilder) o0).length();
                    ((api.java.lang.StringBuilder) o0).delete(i3, i4);
                    ((api.org.jsoup.parser.Tokeniser) self).f = o2;
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).l;
                    o0 = ((api.org.jsoup.parser.Token$c) o0).p(o1);
                    return o0;
                case 4:
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).f;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.org.jsoup.parser.Tokeniser) self).l;
                    o0 = ((api.org.jsoup.parser.Token$c) o1).p(o0);
                    ((api.org.jsoup.parser.Tokeniser) self).f = o2;
                    return o0;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) self).e = i3;
                    o0 = ((api.org.jsoup.parser.Tokeniser) self).d;
                    return o0;
            }
        }
    }

    /** v(Lorg/jsoup/parser/l;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.org.jsoup.parser.Tokeniser) self).c = arg1;
        return;
    }
}
