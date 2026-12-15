package lowered.b9;

/** InlineParserImpl.java (b9.n) */
public final class InlineParserImpl {
    /** Ljava/util/regex/Pattern; */
    public static Object i;
    /** Ljava/util/regex/Pattern; */
    public static Object j;
    /** Ljava/util/regex/Pattern; */
    public static Object k;
    /** Ljava/util/regex/Pattern; */
    public static Object l;
    /** Ljava/util/regex/Pattern; */
    public static Object m;
    /** Ljava/util/regex/Pattern; */
    public static Object n;
    /** Ljava/util/regex/Pattern; */
    public static Object o;
    /** Ljava/util/regex/Pattern; */
    public static Object p;
    /** Ljava/util/regex/Pattern; */
    public static Object q;
    /** Ljava/util/regex/Pattern; */
    public static Object r;
    /** Ljava/util/regex/Pattern; */
    public static Object s;
    /** Ljava/util/regex/Pattern; */
    public static Object t;
    /** Ljava/util/BitSet; */
    public Object a;
    /** Ljava/util/BitSet; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Lf9/b; */
    public Object d;
    public String e;
    public int f;
    /** Lb9/f; */
    public Object g;
    /** Lb9/e; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "^[!\"#\\$%&\'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.i = o0;
        o0 = "^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"\'=<>`\\x00-\\x20]+|\'[^\']*\'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)";
        i1 = 2;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.b9.InlineParserImpl.j = o0;
        o0 = "^[!\"#$%&\'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.k = o0;
        o0 = "^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.b9.InlineParserImpl.l = o0;
        o0 = "`+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.m = o0;
        o0 = "^`+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.n = o0;
        o0 = "^<([a-zA-Z0-9.!#$%&\'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.o = o0;
        o0 = "^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.p = o0;
        o0 = "^ *(?:\n *)?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.q = o0;
        o0 = "^[\\p{Zs}\t\r\n\u000c]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.r = o0;
        o0 = "\\s+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.s = o0;
        o0 = " *$";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.b9.InlineParserImpl.t = o0;
        return;
    }

    /** <init>(Lf9/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.f9.InlineParserContext) arg1).b();
        o0 = api.b9.InlineParserImpl.f(o0);
        ((api.b9.InlineParserImpl) self).c = o0;
        o0 = ((api.java.util.Map) o0).keySet();
        o0 = api.b9.InlineParserImpl.e(o0);
        ((api.b9.InlineParserImpl) self).b = o0;
        o0 = api.b9.InlineParserImpl.g(o0);
        ((api.b9.InlineParserImpl) self).a = o0;
        ((api.b9.InlineParserImpl) self).d = arg1;
        return;
    }

    /** c(CLh9/a;Ljava/util/Map;)V */
    public static void c(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Character.valueOf(arg1);
                    arg2 = ((api.java.util.Map) arg3).put(o0, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.h9.DelimiterProcessor.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Delimiter processor conflict with delimiter char \'";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$3(arg1);
                    oA0 = "\'";
                    ((api.java.lang.StringBuilder) arg3).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(oA0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** d(Ljava/lang/Iterable;Ljava/util/Map;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.h9.DelimiterProcessor.class);
                    i1 = ((api.h9.DelimiterProcessor) o0).e();
                    i2 = ((api.h9.DelimiterProcessor) o0).b();
                    if (i1 != i2) { block = 10; continue; }
                case 3:
                    o2 = api.java.lang.Character.valueOf(i1);
                    o2 = ((api.java.util.Map) arg2).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.h9.DelimiterProcessor.class);
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    i3 = ((api.h9.DelimiterProcessor) o2).e();
                    i4 = ((api.h9.DelimiterProcessor) o2).b();
                    if (i3 != i4) { block = 9; continue; }
                case 5:
                    i3 = (o2 instanceof api.b9.StaggeredDelimiterProcessor ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.b9.StaggeredDelimiterProcessor.class);
                    block = 8; continue;
                case 7:
                    o3 = api.b9.StaggeredDelimiterProcessor.$allocate();
                    ((api.b9.StaggeredDelimiterProcessor) o3).$init(i1);
                    ((api.b9.StaggeredDelimiterProcessor) o3).f(o2);
                    o2 = o3;
                case 8:
                    ((api.b9.StaggeredDelimiterProcessor) o2).f(o0);
                    o0 = api.java.lang.Character.valueOf(i1);
                    ((api.java.util.Map) arg2).put(o0, o2);
                    block = 1; continue;
                case 9:
                    api.b9.InlineParserImpl.c(i1, o0, arg2);
                    block = 1; continue;
                case 10:
                    api.b9.InlineParserImpl.c(i1, o0, arg2);
                    api.b9.InlineParserImpl.c(i2, o0, arg2);
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** e(Ljava/util/Set;)Ljava/util/BitSet; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) o0).$init();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Character.class);
                    i1 = ((api.java.lang.Character) o1).charValue();
                    ((api.java.util.BitSet) o0).set(i1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** f(Ljava/util/List;)Ljava/util/Map; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.c9.AsteriskDelimiterProcessor.$allocate();
        ((api.c9.AsteriskDelimiterProcessor) o1).$init();
        o2 = api.c9.UnderscoreDelimiterProcessor.$allocate();
        ((api.c9.UnderscoreDelimiterProcessor) o2).$init();
        i3 = 2;
        o3 = new api.h9.DelimiterProcessor[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o1;
        i1 = 1;
        ((Object[]) o3)[i1] = o2;
        o1 = api.java.util.Arrays.asList(o3);
        api.b9.InlineParserImpl.d(o1, o0);
        api.b9.InlineParserImpl.d(arg1, o0);
        return o0;
    }

    /** g(Ljava/util/BitSet;)Ljava/util/BitSet; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.util.BitSet.$allocate();
        ((api.java.util.BitSet) o0).$init();
        ((api.java.util.BitSet) o0).or(arg1);
        iA0 = 10;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 96;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 91;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 93;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 92;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 33;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 60;
        ((api.java.util.BitSet) o0).set(iA0);
        iA0 = 38;
        ((api.java.util.BitSet) o0).set(iA0);
        return o0;
    }

    /** A()Le9/r; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                case 1:
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    if (i2 == i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.b9.InlineParserImpl) self).a;
                    o4 = ((api.b9.InlineParserImpl) self).e;
                    i2 = ((api.java.lang.String) o4).charAt(i2);
                    i2 = ((api.java.util.BitSet) o3).get(i2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    i2 = i2 + 1;
                    ((api.b9.InlineParserImpl) self).f = i2;
                    block = 1; continue;
                case 5:
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o2 = ((api.b9.InlineParserImpl) self).e;
                    o0 = ((api.b9.InlineParserImpl) self).M(o2, i0, i1);
                    return o0;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** B()C */
    public static int B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i0 = ((api.java.lang.String) o0).charAt(i1);
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** C(Lb9/f;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.b9.InlineParserImpl) self).g;
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.b9.Delimiter) o1).e;
                    if (o2 == arg1) { block = 4; continue; }
                case 3:
                    o1 = o2;
                    block = 1; continue;
                case 4:
                    if (o1 == null) { block = 28; continue; }
                case 5:
                    i2 = ((api.b9.Delimiter) o1).b;
                    o3 = ((api.b9.InlineParserImpl) self).c;
                    o4 = api.java.lang.Character.valueOf(i2);
                    o3 = ((api.java.util.Map) o3).get(o4);
                    o3 = bridge.Runtime.cast(o3, api.h9.DelimiterProcessor.class);
                    i4 = ((api.b9.Delimiter) o1).d;
                    if (i4 == 0) { block = 27; continue; }
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    block = 27; continue;
                case 8:
                    i4 = ((api.h9.DelimiterProcessor) o3).e();
                    o5 = ((api.b9.Delimiter) o1).e;
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                    i8 = i7;
                case 9:
                    if (o5 == null) { block = 17; continue; }
                case 10:
                    if (o5 == arg1) { block = 17; continue; }
                case 11:
                    o9 = api.java.lang.Character.valueOf(i2);
                    o9 = ((api.java.util.Map) o0).get(o9);
                    if (o5 == o9) { block = 17; continue; }
                case 12:
                    i9 = ((api.b9.Delimiter) o5).c;
                    if (i9 == 0) { block = 16; continue; }
                case 13:
                    i9 = ((api.b9.Delimiter) o5).b;
                    if (i9 != i4) { block = 16; continue; }
                case 14:
                    i7 = ((api.h9.DelimiterProcessor) o3).d(o5, o1);
                    i8 = 1;
                    if (i7 <= 0) { block = 16; continue; }
                case 15:
                    i4 = i8;
                    block = 18; continue;
                case 16:
                    o5 = ((api.b9.Delimiter) o5).e;
                    block = 9; continue;
                case 17:
                    i4 = i8;
                    i8 = i6;
                case 18:
                    if (i8 != 0) { block = 23; continue; }
                case 19:
                    if (i4 != 0) { block = 22; continue; }
                case 20:
                    o2 = api.java.lang.Character.valueOf(i2);
                    o3 = ((api.b9.Delimiter) o1).e;
                    ((api.java.util.Map) o0).put(o2, o3);
                    i2 = ((api.b9.Delimiter) o1).c;
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    ((api.b9.InlineParserImpl) self).F(o1);
                case 22:
                    o1 = ((api.b9.Delimiter) o1).f;
                    block = 4; continue;
                case 23:
                    o2 = ((api.b9.Delimiter) o5).a;
                    o4 = ((api.b9.Delimiter) o1).a;
                    i8 = ((api.b9.Delimiter) o5).g;
                    i8 = i8 - i7;
                    ((api.b9.Delimiter) o5).g = i8;
                    i8 = ((api.b9.Delimiter) o1).g;
                    i8 = i8 - i7;
                    ((api.b9.Delimiter) o1).g = i8;
                    o8 = ((api.e9.Text) o2).m();
                    o9 = ((api.e9.Text) o2).m();
                    i9 = ((api.java.lang.String) o9).length();
                    i9 = i9 - i7;
                    o8 = ((api.java.lang.String) o8).substring(i6, i9);
                    ((api.e9.Text) o2).n(o8);
                    o8 = ((api.e9.Text) o4).m();
                    o9 = ((api.e9.Text) o4).m();
                    i9 = ((api.java.lang.String) o9).length();
                    i9 = i9 - i7;
                    o6 = ((api.java.lang.String) o8).substring(i6, i9);
                    ((api.e9.Text) o4).n(o6);
                    ((api.b9.InlineParserImpl) self).G(o5, o1);
                    ((api.b9.InlineParserImpl) self).k(o2, o4);
                    ((api.h9.DelimiterProcessor) o3).a(o2, o4, i7);
                    i2 = ((api.b9.Delimiter) o5).g;
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    ((api.b9.InlineParserImpl) self).E(o5);
                case 25:
                    i2 = ((api.b9.Delimiter) o1).g;
                    if (i2 != 0) { block = 4; continue; }
                case 26:
                    o2 = ((api.b9.Delimiter) o1).f;
                    ((api.b9.InlineParserImpl) self).E(o1);
                    o1 = o2;
                    block = 4; continue;
                case 27:
                    o1 = ((api.b9.Delimiter) o1).f;
                    block = 4; continue;
                case 28:
                    o0 = ((api.b9.InlineParserImpl) self).g;
                    if (o0 == null) { block = 31; continue; }
                case 29:
                    if (o0 == arg1) { block = 31; continue; }
                case 30:
                    ((api.b9.InlineParserImpl) self).F(o0);
                    block = 28; continue;
                case 31:
                    return;
            }
        }
    }

    /** D(Lb9/f;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b9.Delimiter) arg1).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.b9.Delimiter) arg1).f;
                    ((api.b9.Delimiter) o0).f = o1;
                case 2:
                    arg1 = ((api.b9.Delimiter) arg1).f;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    ((api.b9.InlineParserImpl) self).g = o0;
                    block = 5; continue;
                case 4:
                    ((api.b9.Delimiter) arg1).e = o0;
                case 5:
                    return;
            }
        }
    }

    /** E(Lb9/f;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.b9.Delimiter) arg1).a;
        ((api.e9.Node) o0).l();
        ((api.b9.InlineParserImpl) self).D(arg1);
        return;
    }

    /** F(Lb9/f;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        ((api.b9.InlineParserImpl) self).D(arg1);
        return;
    }

    /** G(Lb9/f;Lb9/f;)V */
    public static void G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.b9.Delimiter) arg2).e;
                case 1:
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    if (arg2 == arg1) { block = 4; continue; }
                case 3:
                    o0 = ((api.b9.Delimiter) arg2).e;
                    ((api.b9.InlineParserImpl) self).F(arg2);
                    arg2 = o0;
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b9.InlineParserImpl) self).h;
        o0 = ((api.b9.Bracket) o0).d;
        ((api.b9.InlineParserImpl) self).h = o0;
        return;
    }

    /** I(Ljava/lang/String;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b9.InlineParserImpl) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.b9.InlineParserImpl) self).f = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.b9.InlineParserImpl) self).g = arg1;
        ((api.b9.InlineParserImpl) self).h = arg1;
        return;
    }

    /** J(Lh9/a;C)Lb9/n$a; */
    public static Object J(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.b9.InlineParserImpl) self).B();
                    i4 = 1;
                    if (i3 != arg2) { block = 3; continue; }
                case 2:
                    i2 = i2 + 1;
                    i3 = ((api.b9.InlineParserImpl) self).f;
                    i3 = i3 + i4;
                    ((api.b9.InlineParserImpl) self).f = i3;
                    block = 1; continue;
                case 3:
                    i3 = ((api.h9.DelimiterProcessor) arg1).c();
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    ((api.b9.InlineParserImpl) self).f = i0;
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    o3 = "\n";
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o5 = o3;
                    block = 8; continue;
                case 7:
                    o5 = ((api.b9.InlineParserImpl) self).e;
                    i6 = i0 + -1;
                    o5 = ((api.java.lang.String) o5).substring(i6, i0);
                case 8:
                    i6 = ((api.b9.InlineParserImpl) self).B();
                    if (i6 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o3 = api.java.lang.String.valueOf$2(i6);
                case 11:
                    o6 = api.b9.InlineParserImpl.i;
                    o7 = ((api.java.util.regex.Pattern) o6).matcher(o5);
                    i7 = ((api.java.util.regex.Matcher) o7).matches();
                    o8 = api.b9.InlineParserImpl.r;
                    o5 = ((api.java.util.regex.Pattern) o8).matcher(o5);
                    i5 = ((api.java.util.regex.Matcher) o5).matches();
                    o6 = ((api.java.util.regex.Pattern) o6).matcher(o3);
                    i6 = ((api.java.util.regex.Matcher) o6).matches();
                    o3 = ((api.java.util.regex.Pattern) o8).matcher(o3);
                    i3 = ((api.java.util.regex.Matcher) o3).matches();
                    if (i3 != 0) { block = 16; continue; }
                case 12:
                    if (i6 == 0) { block = 15; continue; }
                case 13:
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    i8 = i4;
                    block = 17; continue;
                case 16:
                    i8 = i1;
                case 17:
                    if (i5 != 0) { block = 22; continue; }
                case 18:
                    if (i7 == 0) { block = 21; continue; }
                case 19:
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    if (i6 == 0) { block = 22; continue; }
                case 21:
                    i3 = i4;
                    block = 23; continue;
                case 22:
                    i3 = i1;
                case 23:
                    i5 = 95;
                    if (arg2 != i5) { block = 33; continue; }
                case 24:
                    if (i8 == 0) { block = 28; continue; }
                case 25:
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    iA1 = i4;
                    block = 29; continue;
                case 28:
                    iA1 = i1;
                case 29:
                    if (i3 == 0) { block = 41; continue; }
                case 30:
                    if (i8 == 0) { block = 32; continue; }
                case 31:
                    if (i6 == 0) { block = 41; continue; }
                case 32:
                    i1 = i4;
                    block = 41; continue;
                case 33:
                    if (i8 == 0) { block = 36; continue; }
                case 34:
                    i5 = ((api.h9.DelimiterProcessor) arg1).e();
                    if (arg2 != i5) { block = 36; continue; }
                case 35:
                    i5 = i4;
                    block = 37; continue;
                case 36:
                    i5 = i1;
                case 37:
                    if (i3 == 0) { block = 40; continue; }
                case 38:
                    iA1 = ((api.h9.DelimiterProcessor) arg1).b();
                    if (arg2 != iA1) { block = 40; continue; }
                case 39:
                    i1 = i4;
                case 40:
                    iA1 = i5;
                case 41:
                    ((api.b9.InlineParserImpl) self).f = i0;
                    oA2 = api.b9.InlineParserImpl$a.$allocate();
                    ((api.b9.InlineParserImpl$a) oA2).$init(i2, iA1, i1);
                    return oA2;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.b9.InlineParserImpl.q;
        ((api.b9.InlineParserImpl) self).h(o0);
        return;
    }

    /** L(Ljava/lang/String;)Le9/w; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.e9.Text.$allocate();
        ((api.e9.Text) o0).$init(arg1);
        return o0;
    }

    /** M(Ljava/lang/String;II)Le9/w; */
    public static Object M(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.e9.Text.$allocate();
        arg1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
        ((api.e9.Text) o0).$init(arg1);
        return o0;
    }

    /** a(Ljava/lang/String;Le9/r;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    ((api.b9.InlineParserImpl) self).I(arg1);
                    iA1 = 0;
                    arg1 = null;
                    o0 = arg1;
                case 1:
                    o0 = ((api.b9.InlineParserImpl) self).u(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.e9.Node) arg2).b(o0);
                    block = 1; continue;
                case 3:
                    ((api.b9.InlineParserImpl) self).C(arg1);
                    ((api.b9.InlineParserImpl) self).i(arg2);
                    return;
            }
        }
    }

    /** b(Lb9/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b9.InlineParserImpl) self).h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.b9.Bracket) o0).g = i1;
                case 2:
                    ((api.b9.InlineParserImpl) self).h = arg1;
                    return;
            }
        }
    }

    /** h(Ljava/util/regex/Pattern;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    arg1 = ((api.java.util.regex.Pattern) arg1).matcher(o0);
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                    ((api.java.util.regex.Matcher) arg1).region(i0, i1);
                    i0 = ((api.java.util.regex.Matcher) arg1).find();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.util.regex.Matcher) arg1).end();
                    ((api.b9.InlineParserImpl) self).f = i0;
                    arg1 = ((api.java.util.regex.Matcher) arg1).group();
                    return arg1;
                case 4:
                    return o2;
            }
        }
    }

    /** i(Le9/r;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e9.Node) arg1).c();
                    o1 = ((api.e9.Node) arg1).d();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.e9.Node) arg1).c();
                    arg1 = ((api.e9.Node) arg1).d();
                    ((api.b9.InlineParserImpl) self).l(o0, arg1);
                    return;
            }
        }
    }

    /** j(Le9/w;Le9/w;I)V */
    public static void j(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    if (arg1 == arg2) { block = 7; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init(arg3);
                    oA3 = ((api.e9.Text) arg1).m();
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    oA3 = ((api.e9.Node) arg1).e();
                    arg2 = ((api.e9.Node) arg2).e();
                case 4:
                    if (oA3 == arg2) { block = 6; continue; }
                case 5:
                    o1 = oA3;
                    o1 = bridge.Runtime.cast(o1, api.e9.Text.class);
                    o1 = ((api.e9.Text) o1).m();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.e9.Node) oA3).e();
                    ((api.e9.Node) oA3).l();
                    oA3 = o1;
                    block = 4; continue;
                case 6:
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.e9.Text) arg1).n(arg2);
                case 7:
                    return;
            }
        }
    }

    /** k(Le9/r;Le9/r;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == arg2) { block = 4; continue; }
                case 1:
                    o0 = ((api.e9.Node) arg1).e();
                    if (o0 != arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.e9.Node) arg1).e();
                    arg2 = ((api.e9.Node) arg2).g();
                    ((api.b9.InlineParserImpl) self).l(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** l(Le9/r;Le9/r;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    o3 = o2;
                    i4 = i1;
                case 1:
                    if (arg1 == null) { block = 10; continue; }
                case 2:
                    i5 = (arg1 instanceof api.e9.Text ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.e9.Text.class);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = o3;
                case 5:
                    o5 = ((api.e9.Text) o3).m();
                    i5 = ((api.java.lang.String) o5).length();
                    i4 = i4 + i5;
                    block = 7; continue;
                case 6:
                    ((api.b9.InlineParserImpl) self).j(o2, o3, i4);
                    o2 = o0;
                    o3 = o2;
                    i4 = i1;
                case 7:
                    if (arg1 != arg2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.e9.Node) arg1).e();
                    block = 1; continue;
                case 10:
                    ((api.b9.InlineParserImpl) self).j(o2, o3, i4);
                    return;
            }
        }
    }

    /** m()Le9/r; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b9.InlineParserImpl.o;
                    o0 = ((api.b9.InlineParserImpl) self).h(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i3 = ((api.java.lang.String) o0).length();
                    i3 = i3 - i2;
                    o0 = ((api.java.lang.String) o0).substring(i2, i3);
                    o2 = api.e9.Link.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "mailto:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.e9.Link) o2).$init(o3, o1);
                    o1 = api.e9.Text.$allocate();
                    ((api.e9.Text) o1).$init(o0);
                    ((api.e9.Node) o2).b(o1);
                    return o2;
                case 2:
                    o0 = api.b9.InlineParserImpl.p;
                    o0 = ((api.b9.InlineParserImpl) self).h(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.java.lang.String) o0).length();
                    i3 = i3 - i2;
                    o0 = ((api.java.lang.String) o0).substring(i2, i3);
                    o2 = api.e9.Link.$allocate();
                    ((api.e9.Link) o2).$init(o0, o1);
                    o1 = api.e9.Text.$allocate();
                    ((api.e9.Text) o1).$init(o0);
                    ((api.e9.Node) o2).b(o1);
                    return o2;
                case 4:
                    return o1;
            }
        }
    }

    /** n()Le9/r; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i0 = i0 + 1;
                    ((api.b9.InlineParserImpl) self).f = i0;
                    i0 = ((api.b9.InlineParserImpl) self).B();
                    i1 = 10;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.e9.HardLineBreak.$allocate();
                    ((api.e9.HardLineBreak) o0).$init();
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i1 = i1 + 1;
                    ((api.b9.InlineParserImpl) self).f = i1;
                    block = 6; continue;
                case 2:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                    if (i0 >= i1) { block = 5; continue; }
                case 3:
                    o0 = api.b9.InlineParserImpl.k;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    i3 = i2 + 1;
                    o1 = ((api.java.lang.String) o1).substring(i2, i3);
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(o1);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i2 = i1 + 1;
                    o0 = ((api.b9.InlineParserImpl) self).M(o0, i1, i2);
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i1 = i1 + 1;
                    ((api.b9.InlineParserImpl) self).f = i1;
                    block = 6; continue;
                case 5:
                    o0 = "\\";
                    o0 = ((api.b9.InlineParserImpl) self).L(o0);
                case 6:
                    return o0;
            }
        }
    }

    /** o()Le9/r; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b9.InlineParserImpl.n;
                    o0 = ((api.b9.InlineParserImpl) self).h(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i1 = ((api.b9.InlineParserImpl) self).f;
                case 3:
                    o2 = api.b9.InlineParserImpl.m;
                    o2 = ((api.b9.InlineParserImpl) self).h(o2);
                    if (o2 == null) { block = 11; continue; }
                case 4:
                    i2 = ((api.java.lang.String) o2).$equals(o0);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = api.e9.Code.$allocate();
                    ((api.e9.Code) o2).$init();
                    o3 = ((api.b9.InlineParserImpl) self).e;
                    i4 = ((api.b9.InlineParserImpl) self).f;
                    i0 = ((api.java.lang.String) o0).length();
                    i4 = i4 - i0;
                    o0 = ((api.java.lang.String) o3).substring(i1, i4);
                    i1 = 10;
                    i3 = 32;
                    o0 = ((api.java.lang.String) o0).replace(i1, i3);
                    i1 = ((api.java.lang.String) o0).length();
                    i4 = 3;
                    if (i1 < i4) { block = 10; continue; }
                case 6:
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.java.lang.String) o0).charAt(i1);
                    if (i1 != i3) { block = 10; continue; }
                case 7:
                    i1 = ((api.java.lang.String) o0).length();
                    i4 = 1;
                    i1 = i1 - i4;
                    i1 = ((api.java.lang.String) o0).charAt(i1);
                    if (i1 != i3) { block = 10; continue; }
                case 8:
                    i1 = api.d9.Parsing.e(o0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.java.lang.String) o0).length();
                    i1 = i1 - i4;
                    o0 = ((api.java.lang.String) o0).substring(i4, i1);
                case 10:
                    ((api.e9.Code) o2).n(o0);
                    return o2;
                case 11:
                    ((api.b9.InlineParserImpl) self).f = i1;
                    o0 = ((api.b9.InlineParserImpl) self).L(o0);
                    return o0;
            }
        }
    }

    /** p()Le9/r; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i1 = i0 + 1;
                    ((api.b9.InlineParserImpl) self).f = i1;
                    i1 = ((api.b9.InlineParserImpl) self).B();
                    i2 = 91;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i1 = i1 + 1;
                    ((api.b9.InlineParserImpl) self).f = i1;
                    o1 = "![";
                    o1 = ((api.b9.InlineParserImpl) self).L(o1);
                    i0 = i0 + 1;
                    o2 = ((api.b9.InlineParserImpl) self).h;
                    o3 = ((api.b9.InlineParserImpl) self).g;
                    o0 = api.b9.Bracket.a(o1, i0, o2, o3);
                    ((api.b9.InlineParserImpl) self).b(o0);
                    return o1;
                case 2:
                    o0 = "!";
                    o0 = ((api.b9.InlineParserImpl) self).L(o0);
                    return o0;
            }
        }
    }

    /** q()Le9/r; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.b9.InlineParserImpl) self).f = i0;
                    o2 = ((api.b9.InlineParserImpl) self).h;
                    o3 = "]";
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.b9.InlineParserImpl) self).L(o3);
                    return o0;
                case 2:
                    i4 = ((api.b9.Bracket) o2).f;
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    ((api.b9.InlineParserImpl) self).H();
                    o0 = ((api.b9.InlineParserImpl) self).L(o3);
                    return o0;
                case 4:
                    i4 = ((api.b9.InlineParserImpl) self).B();
                    i5 = 40;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    if (i4 != i5) { block = 13; continue; }
                case 5:
                    i4 = ((api.b9.InlineParserImpl) self).f;
                    i4 = i4 + i1;
                    ((api.b9.InlineParserImpl) self).f = i4;
                    ((api.b9.InlineParserImpl) self).K();
                    o4 = ((api.b9.InlineParserImpl) self).v();
                    if (o4 == null) { block = 12; continue; }
                case 6:
                    ((api.b9.InlineParserImpl) self).K();
                    o5 = api.b9.InlineParserImpl.s;
                    o8 = ((api.b9.InlineParserImpl) self).e;
                    i9 = ((api.b9.InlineParserImpl) self).f;
                    i10 = i9 + -1;
                    o8 = ((api.java.lang.String) o8).substring(i10, i9);
                    o5 = ((api.java.util.regex.Pattern) o5).matcher(o8);
                    i5 = ((api.java.util.regex.Matcher) o5).matches();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.b9.InlineParserImpl) self).x();
                    ((api.b9.InlineParserImpl) self).K();
                    block = 9; continue;
                case 8:
                    o5 = o7;
                case 9:
                    i8 = ((api.b9.InlineParserImpl) self).B();
                    i9 = 41;
                    if (i8 != i9) { block = 11; continue; }
                case 10:
                    i8 = ((api.b9.InlineParserImpl) self).f;
                    i8 = i8 + i1;
                    ((api.b9.InlineParserImpl) self).f = i8;
                    i8 = i1;
                    block = 14; continue;
                case 11:
                    ((api.b9.InlineParserImpl) self).f = i0;
                    i8 = i6;
                    block = 14; continue;
                case 12:
                    i8 = i6;
                    o5 = o7;
                    block = 14; continue;
                case 13:
                    i8 = i6;
                    o4 = o7;
                    o5 = o4;
                case 14:
                    if (i8 != 0) { block = 22; continue; }
                case 15:
                    i9 = ((api.b9.InlineParserImpl) self).f;
                    ((api.b9.InlineParserImpl) self).w();
                    i10 = ((api.b9.InlineParserImpl) self).f;
                    i10 = i10 - i9;
                    i11 = 2;
                    if (i10 <= i11) { block = 17; continue; }
                case 16:
                    o7 = ((api.b9.InlineParserImpl) self).e;
                    i10 = i10 + i9;
                    o7 = ((api.java.lang.String) o7).substring(i9, i10);
                    block = 19; continue;
                case 17:
                    i9 = ((api.b9.Bracket) o2).g;
                    if (i9 != 0) { block = 19; continue; }
                case 18:
                    o7 = ((api.b9.InlineParserImpl) self).e;
                    i9 = ((api.b9.Bracket) o2).b;
                    o7 = ((api.java.lang.String) o7).substring(i9, i0);
                case 19:
                    if (o7 == null) { block = 22; continue; }
                case 20:
                    o7 = api.d9.Escaping.c(o7);
                    o9 = ((api.b9.InlineParserImpl) self).d;
                    o7 = ((api.f9.InlineParserContext) o9).a(o7);
                    if (o7 == null) { block = 22; continue; }
                case 21:
                    o4 = ((api.e9.LinkReferenceDefinition) o7).m();
                    o5 = ((api.e9.LinkReferenceDefinition) o7).o();
                    block = 23; continue;
                case 22:
                    i1 = i8;
                case 23:
                    if (i1 == 0) { block = 37; continue; }
                case 24:
                    i0 = ((api.b9.Bracket) o2).c;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.e9.Image.$allocate();
                    ((api.e9.Image) o0).$init(o4, o5);
                    block = 27; continue;
                case 26:
                    o0 = api.e9.Link.$allocate();
                    ((api.e9.Link) o0).$init(o4, o5);
                case 27:
                    o1 = ((api.b9.Bracket) o2).a;
                    o1 = ((api.e9.Node) o1).e();
                case 28:
                    if (o1 == null) { block = 30; continue; }
                case 29:
                    o3 = ((api.e9.Node) o1).e();
                    ((api.e9.Node) o0).b(o1);
                    o1 = o3;
                    block = 28; continue;
                case 30:
                    o1 = ((api.b9.Bracket) o2).e;
                    ((api.b9.InlineParserImpl) self).C(o1);
                    ((api.b9.InlineParserImpl) self).i(o0);
                    o1 = ((api.b9.Bracket) o2).a;
                    ((api.e9.Node) o1).l();
                    ((api.b9.InlineParserImpl) self).H();
                    i1 = ((api.b9.Bracket) o2).c;
                    if (i1 != 0) { block = 36; continue; }
                case 31:
                    o1 = ((api.b9.InlineParserImpl) self).h;
                case 32:
                    if (o1 == null) { block = 36; continue; }
                case 33:
                    i2 = ((api.b9.Bracket) o1).c;
                    if (i2 != 0) { block = 35; continue; }
                case 34:
                    ((api.b9.Bracket) o1).f = i6;
                case 35:
                    o1 = ((api.b9.Bracket) o1).d;
                    block = 32; continue;
                case 36:
                    return o0;
                case 37:
                    ((api.b9.InlineParserImpl) self).f = i0;
                    ((api.b9.InlineParserImpl) self).H();
                    o0 = ((api.b9.InlineParserImpl) self).L(o3);
                    return o0;
            }
        }
    }

    /** r(Lh9/a;C)Le9/r; */
    public static Object r(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.b9.InlineParserImpl) self).J(arg1, arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.b9.InlineParserImpl$a) arg1).a;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i2 = i1 + i0;
                    ((api.b9.InlineParserImpl) self).f = i2;
                    o3 = ((api.b9.InlineParserImpl) self).e;
                    o1 = ((api.b9.InlineParserImpl) self).M(o3, i1, i2);
                    o2 = api.b9.Delimiter.$allocate();
                    i7 = ((api.b9.InlineParserImpl$a) arg1).c;
                    i8 = ((api.b9.InlineParserImpl$a) arg1).b;
                    o9 = ((api.b9.InlineParserImpl) self).g;
                    o4 = o2;
                    o5 = o1;
                    i6 = arg2;
                    ((api.b9.Delimiter) o4).$init(o5, i6, i7, i8, o9);
                    ((api.b9.InlineParserImpl) self).g = o2;
                    ((api.b9.Delimiter) o2).g = i0;
                    ((api.b9.Delimiter) o2).h = i0;
                    arg1 = ((api.b9.Delimiter) o2).e;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.b9.Delimiter) arg1).f = o2;
                case 4:
                    return o1;
            }
        }
    }

    /** s()Le9/r; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b9.InlineParserImpl.l;
                    o0 = ((api.b9.InlineParserImpl) self).h(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.d9.Html5Entities.a(o0);
                    o0 = ((api.b9.InlineParserImpl) self).L(o0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** t()Le9/r; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b9.InlineParserImpl.j;
                    o0 = ((api.b9.InlineParserImpl) self).h(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.e9.HtmlInline.$allocate();
                    ((api.e9.HtmlInline) o1).$init();
                    ((api.e9.HtmlInline) o1).m(o0);
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** u(Le9/r;)Le9/r; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).B();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i1 = 10;
                    if (i0 == i1) { block = 19; continue; }
                case 3:
                    iA1 = 33;
                    if (i0 == iA1) { block = 18; continue; }
                case 4:
                    iA1 = 38;
                    if (i0 == iA1) { block = 17; continue; }
                case 5:
                    iA1 = 60;
                    if (i0 == iA1) { block = 15; continue; }
                case 6:
                    iA1 = 96;
                    if (i0 == iA1) { block = 14; continue; }
                case 7:
                    switch (i0) {
                        case 91: block = 13; continue;
                        case 92: block = 12; continue;
                        case 93: block = 11; continue;
                    }
                case 8:
                    arg1 = ((api.b9.InlineParserImpl) self).b;
                    iA1 = ((api.java.util.BitSet) arg1).get(i0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.b9.InlineParserImpl) self).c;
                    o1 = api.java.lang.Character.valueOf(i0);
                    arg1 = ((api.java.util.Map) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.h9.DelimiterProcessor.class);
                    arg1 = ((api.b9.InlineParserImpl) self).r(arg1, i0);
                    block = 20; continue;
                case 10:
                    arg1 = ((api.b9.InlineParserImpl) self).A();
                    block = 20; continue;
                case 11:
                    arg1 = ((api.b9.InlineParserImpl) self).q();
                    block = 20; continue;
                case 12:
                    arg1 = ((api.b9.InlineParserImpl) self).n();
                    block = 20; continue;
                case 13:
                    arg1 = ((api.b9.InlineParserImpl) self).z();
                    block = 20; continue;
                case 14:
                    arg1 = ((api.b9.InlineParserImpl) self).o();
                    block = 20; continue;
                case 15:
                    arg1 = ((api.b9.InlineParserImpl) self).m();
                    if (arg1 != null) { block = 20; continue; }
                case 16:
                    arg1 = ((api.b9.InlineParserImpl) self).t();
                    block = 20; continue;
                case 17:
                    arg1 = ((api.b9.InlineParserImpl) self).s();
                    block = 20; continue;
                case 18:
                    arg1 = ((api.b9.InlineParserImpl) self).p();
                    block = 20; continue;
                case 19:
                    arg1 = ((api.b9.InlineParserImpl) self).y(arg1);
                case 20:
                    if (arg1 == null) { block = 22; continue; }
                case 21:
                    return arg1;
                case 22:
                    iA1 = ((api.b9.InlineParserImpl) self).f;
                    iA1 = iA1 + 1;
                    ((api.b9.InlineParserImpl) self).f = iA1;
                    arg1 = api.java.lang.String.valueOf$2(i0);
                    arg1 = ((api.b9.InlineParserImpl) self).L(arg1);
                    return arg1;
            }
        }
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i0 = api.d9.LinkScanner.a(o0, i1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i1 = ((api.b9.InlineParserImpl) self).B();
                    i2 = 60;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    i2 = i2 + 1;
                    i3 = i0 + -1;
                    o1 = ((api.java.lang.String) o1).substring(i2, i3);
                    block = 5; continue;
                case 4:
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.java.lang.String) o1).substring(i2, i0);
                case 5:
                    ((api.b9.InlineParserImpl) self).f = i0;
                    o0 = api.d9.Escaping.e(o1);
                    return o0;
            }
        }
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.java.lang.String) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 10; continue; }
                case 1:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i0 = ((api.java.lang.String) o0).charAt(i1);
                    i1 = 91;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i0 = i0 + 1;
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i1 = api.d9.LinkScanner.c(o1, i0);
                    i0 = i1 - i0;
                    i3 = -1;
                    if (i1 == i3) { block = 10; continue; }
                case 4:
                    i3 = 999;
                    if (i0 <= i3) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o3 = ((api.b9.InlineParserImpl) self).e;
                    i3 = ((api.java.lang.String) o3).length();
                    if (i1 >= i3) { block = 10; continue; }
                case 7:
                    o3 = ((api.b9.InlineParserImpl) self).e;
                    i3 = ((api.java.lang.String) o3).charAt(i1);
                    i4 = 93;
                    if (i3 == i4) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i1 + 1;
                    ((api.b9.InlineParserImpl) self).f = i1;
                    i0 = i0 + 2;
                    return i0;
                case 10:
                    return i2;
            }
        }
    }

    /** x()Ljava/lang/String; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b9.InlineParserImpl) self).e;
                    i1 = ((api.b9.InlineParserImpl) self).f;
                    i0 = api.d9.LinkScanner.d(o0, i1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.b9.InlineParserImpl) self).e;
                    i2 = ((api.b9.InlineParserImpl) self).f;
                    i2 = i2 + 1;
                    i3 = i0 + -1;
                    o1 = ((api.java.lang.String) o1).substring(i2, i3);
                    ((api.b9.InlineParserImpl) self).f = i0;
                    o0 = api.d9.Escaping.e(o1);
                    return o0;
            }
        }
    }

    /** y(Le9/r;)Le9/r; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b9.InlineParserImpl) self).f;
                    i0 = i0 + 1;
                    ((api.b9.InlineParserImpl) self).f = i0;
                    i0 = (arg1 instanceof api.e9.Text ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.e9.Text.class);
                    o0 = ((api.e9.Text) arg1).m();
                    o1 = " ";
                    i0 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.e9.Text) arg1).m();
                    o1 = api.b9.InlineParserImpl.t;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o0);
                    i2 = ((api.java.util.regex.Matcher) o1).find();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.java.util.regex.Matcher) o1).end();
                    i1 = ((api.java.util.regex.Matcher) o1).start();
                    i2 = i2 - i1;
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.String) o0).length();
                    i1 = i1 - i2;
                    o0 = ((api.java.lang.String) o0).substring(i3, i1);
                    ((api.e9.Text) arg1).n(o0);
                case 7:
                    iA1 = 2;
                    if (i2 < iA1) { block = 9; continue; }
                case 8:
                    arg1 = api.e9.HardLineBreak.$allocate();
                    ((api.e9.HardLineBreak) arg1).$init();
                    return arg1;
                case 9:
                    arg1 = api.e9.SoftLineBreak.$allocate();
                    ((api.e9.SoftLineBreak) arg1).$init();
                    return arg1;
                case 10:
                    arg1 = api.e9.SoftLineBreak.$allocate();
                    ((api.e9.SoftLineBreak) arg1).$init();
                    return arg1;
            }
        }
    }

    /** z()Le9/r; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.b9.InlineParserImpl) self).f;
        i1 = i0 + 1;
        ((api.b9.InlineParserImpl) self).f = i1;
        o1 = "[";
        o1 = ((api.b9.InlineParserImpl) self).L(o1);
        o2 = ((api.b9.InlineParserImpl) self).h;
        o3 = ((api.b9.InlineParserImpl) self).g;
        o0 = api.b9.Bracket.b(o1, i0, o2, o3);
        ((api.b9.InlineParserImpl) self).b(o0);
        return o1;
    }
}
