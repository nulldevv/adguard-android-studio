package lowered.m9;

/** QueryParser.java (m9.h) */
public final class QueryParser {
    /** [Ljava/lang/String; */
    public static String[] d;
    /** [Ljava/lang/String; */
    public static String[] e;
    /** Ljava/util/regex/Pattern; */
    public static Object f;
    /** Ljava/util/regex/Pattern; */
    public static Object g;
    /** Lorg/jsoup/parser/j; */
    public Object a;
    public String b;
    /** Ljava/util/List; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        o0 = "~";
        o1 = " ";
        o2 = ",";
        o3 = ">";
        o4 = "+";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.m9.QueryParser.d = o0;
        o5 = "*=";
        o6 = "~=";
        o1 = "=";
        o2 = "!=";
        o3 = "^=";
        o4 = "$=";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        api.m9.QueryParser.e = o0;
        o0 = "(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?";
        i1 = 2;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.m9.QueryParser.f = o0;
        o0 = "([+-])?(\\d+)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.m9.QueryParser.g = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.m9.QueryParser) self).c = o0;
        api.j9.Validate.h(arg1);
        arg1 = ((api.java.lang.String) arg1).trim();
        ((api.m9.QueryParser) self).b = arg1;
        o0 = api.org.jsoup.parser.TokenQueue.$allocate();
        ((api.org.jsoup.parser.TokenQueue) o0).$init(arg1);
        ((api.m9.QueryParser) self).a = o0;
        return;
    }

    /** t(Ljava/lang/String;)Lm9/d; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.m9.QueryParser.$allocate();
                        ((api.m9.QueryParser) o0).$init(arg1);
                        arg1 = ((api.m9.QueryParser) o0).s();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.m9.Selector$a.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    ((api.m9.Selector$a) o0).$init(arg1, o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.QueryParser) self).c;
        o1 = api.m9.Evaluator$a.$allocate();
        ((api.m9.Evaluator$a) o1).$init();
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.TokenQueue.$allocate();
                    o1 = ((api.m9.QueryParser) self).a;
                    i2 = 91;
                    i3 = 93;
                    o1 = ((api.org.jsoup.parser.TokenQueue) o1).a(i2, i3);
                    ((api.org.jsoup.parser.TokenQueue) o0).$init(o1);
                    o1 = api.m9.QueryParser.e;
                    o1 = ((api.org.jsoup.parser.TokenQueue) o0).h(o1);
                    api.j9.Validate.h(o1);
                    ((api.org.jsoup.parser.TokenQueue) o0).i();
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).j();
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    o0 = "^";
                    i0 = ((api.java.lang.String) o1).startsWith(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.m9.QueryParser) self).c;
                    o2 = api.m9.Evaluator$d.$allocate();
                    i3 = 1;
                    o1 = ((api.java.lang.String) o1).substring(i3);
                    ((api.m9.Evaluator$d) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 16; continue;
                case 3:
                    o0 = ((api.m9.QueryParser) self).c;
                    o2 = api.m9.Evaluator$b.$allocate();
                    ((api.m9.Evaluator$b) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 16; continue;
                case 4:
                    o2 = "=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$e.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    ((api.m9.Evaluator$e) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                    block = 16; continue;
                case 6:
                    o2 = "!=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$i.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    ((api.m9.Evaluator$i) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                    block = 16; continue;
                case 8:
                    o2 = "^=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$j.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    ((api.m9.Evaluator$j) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                    block = 16; continue;
                case 10:
                    o2 = "$=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$g.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    ((api.m9.Evaluator$g) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                    block = 16; continue;
                case 12:
                    o2 = "*=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$f.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    ((api.m9.Evaluator$f) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                    block = 16; continue;
                case 14:
                    o2 = "~=";
                    i2 = ((api.org.jsoup.parser.TokenQueue) o0).k(o2);
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.m9.QueryParser) self).c;
                    o3 = api.m9.Evaluator$h.$allocate();
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    ((api.m9.Evaluator$h) o3).$init(o1, o0);
                    ((api.java.util.List) o2).add(o3);
                case 16:
                    return;
                case 17:
                    o1 = api.m9.Selector$a.$allocate();
                    o2 = ((api.m9.QueryParser) self).b;
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).q();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    o2 = "Could not parse attribute query \'%s\': unexpected token at \'%s\'";
                    ((api.m9.Selector$a) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.m9.QueryParser) self).a;
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).e();
        api.j9.Validate.h(o0);
        o1 = ((api.m9.QueryParser) self).c;
        o2 = api.m9.Evaluator$k.$allocate();
        o0 = ((api.java.lang.String) o0).trim();
        ((api.m9.Evaluator$k) o2).$init(o0);
        ((api.java.util.List) o1).add(o2);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.m9.QueryParser) self).a;
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).e();
        api.j9.Validate.h(o0);
        o1 = ((api.m9.QueryParser) self).c;
        o2 = api.m9.Evaluator$p.$allocate();
        ((api.m9.Evaluator$p) o2).$init(o0);
        ((api.java.util.List) o1).add(o2);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).f();
                    o0 = api.k9.Normalizer.b(o0);
                    api.j9.Validate.h(o0);
                    o1 = "*|";
                    i2 = ((api.java.lang.String) o0).startsWith(o1);
                    o3 = ":";
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.m9.QueryParser) self).c;
                    o4 = api.m9.CombiningEvaluator$b.$allocate();
                    o5 = api.m9.Evaluator$J.$allocate();
                    ((api.m9.Evaluator$J) o5).$init(o0);
                    o6 = api.m9.Evaluator$K.$allocate();
                    o0 = ((api.java.lang.String) o0).replace(o1, o3);
                    ((api.m9.Evaluator$K) o6).$init(o0);
                    i0 = 2;
                    o0 = new api.m9.Evaluator[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o5;
                    i1 = 1;
                    ((Object[]) o0)[i1] = o6;
                    ((api.m9.CombiningEvaluator$b) o4).$init$2(o0);
                    ((api.java.util.List) o2).add(o4);
                    block = 5; continue;
                case 2:
                    o1 = "|";
                    i2 = ((api.java.lang.String) o0).contains(o1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.String) o0).replace(o1, o3);
                case 4:
                    o1 = ((api.m9.QueryParser) self).c;
                    o2 = api.m9.Evaluator$J.$allocate();
                    ((api.m9.Evaluator$J) o2).$init(o0);
                    ((api.java.util.List) o1).add(o2);
                case 5:
                    return;
            }
        }
    }

    /** f(C)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.m9.QueryParser) self).a;
                    ((api.org.jsoup.parser.TokenQueue) o1).i();
                    o1 = ((api.m9.QueryParser) self).h();
                    o1 = api.m9.QueryParser.t(o1);
                    o2 = ((api.m9.QueryParser) self).c;
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 44;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 != i5) { block = 5; continue; }
                case 1:
                    o2 = ((api.m9.QueryParser) self).c;
                    o2 = ((api.java.util.List) o2).get(i4);
                    o2 = bridge.Runtime.cast(o2, api.m9.Evaluator.class);
                    i6 = (o2 instanceof api.m9.CombiningEvaluator$b ? 1 : 0);
                    if (i6 == 0) { block = 4; continue; }
                case 2:
                    if (arg1 == i3) { block = 4; continue; }
                case 3:
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.m9.CombiningEvaluator$b.class);
                    o6 = ((api.m9.CombiningEvaluator) o6).c();
                    i7 = i5;
                    o9 = o6;
                    o6 = o2;
                    o2 = o9;
                    block = 6; continue;
                case 4:
                    o6 = o2;
                    i7 = i4;
                    block = 6; continue;
                case 5:
                    o2 = api.m9.CombiningEvaluator$a.$allocate();
                    o6 = ((api.m9.QueryParser) self).c;
                    ((api.m9.CombiningEvaluator$a) o2).$init(o6);
                    block = 4; continue;
                case 6:
                    o8 = ((api.m9.QueryParser) self).c;
                    ((api.java.util.List) o8).clear();
                    i8 = 62;
                    if (arg1 != i8) { block = 8; continue; }
                case 7:
                    oA1 = api.m9.CombiningEvaluator$a.$allocate();
                    o3 = api.m9.StructuralEvaluator$b.$allocate();
                    ((api.m9.StructuralEvaluator$b) o3).$init(o2);
                    o0 = new api.m9.Evaluator[i0];
                    ((Object[]) o0)[i4] = o1;
                    ((Object[]) o0)[i5] = o3;
                    ((api.m9.CombiningEvaluator$a) oA1).$init$2(o0);
                    block = 18; continue;
                case 8:
                    i8 = 32;
                    if (arg1 != i8) { block = 10; continue; }
                case 9:
                    oA1 = api.m9.CombiningEvaluator$a.$allocate();
                    o3 = api.m9.StructuralEvaluator$e.$allocate();
                    ((api.m9.StructuralEvaluator$e) o3).$init(o2);
                    o0 = new api.m9.Evaluator[i0];
                    ((Object[]) o0)[i4] = o1;
                    ((Object[]) o0)[i5] = o3;
                    ((api.m9.CombiningEvaluator$a) oA1).$init$2(o0);
                    block = 18; continue;
                case 10:
                    i8 = 43;
                    if (arg1 != i8) { block = 12; continue; }
                case 11:
                    oA1 = api.m9.CombiningEvaluator$a.$allocate();
                    o3 = api.m9.StructuralEvaluator$c.$allocate();
                    ((api.m9.StructuralEvaluator$c) o3).$init(o2);
                    o0 = new api.m9.Evaluator[i0];
                    ((Object[]) o0)[i4] = o1;
                    ((Object[]) o0)[i5] = o3;
                    ((api.m9.CombiningEvaluator$a) oA1).$init$2(o0);
                    block = 18; continue;
                case 12:
                    i8 = 126;
                    if (arg1 != i8) { block = 14; continue; }
                case 13:
                    oA1 = api.m9.CombiningEvaluator$a.$allocate();
                    o3 = api.m9.StructuralEvaluator$f.$allocate();
                    ((api.m9.StructuralEvaluator$f) o3).$init(o2);
                    o0 = new api.m9.Evaluator[i0];
                    ((Object[]) o0)[i4] = o1;
                    ((Object[]) o0)[i5] = o3;
                    ((api.m9.CombiningEvaluator$a) oA1).$init$2(o0);
                    block = 18; continue;
                case 14:
                    if (arg1 != i3) { block = 22; continue; }
                case 15:
                    arg1 = (o2 instanceof api.m9.CombiningEvaluator$b ? 1 : 0);
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.m9.CombiningEvaluator$b.class);
                    ((api.m9.CombiningEvaluator$b) o2).e(o1);
                    oA1 = o2;
                    block = 18; continue;
                case 17:
                    oA1 = api.m9.CombiningEvaluator$b.$allocate();
                    ((api.m9.CombiningEvaluator$b) oA1).$init();
                    ((api.m9.CombiningEvaluator$b) oA1).e(o2);
                    ((api.m9.CombiningEvaluator$b) oA1).e(o1);
                case 18:
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    o0 = o6;
                    o0 = bridge.Runtime.cast(o0, api.m9.CombiningEvaluator$b.class);
                    ((api.m9.CombiningEvaluator) o0).b(oA1);
                    block = 21; continue;
                case 20:
                    o6 = oA1;
                case 21:
                    oA1 = ((api.m9.QueryParser) self).c;
                    ((api.java.util.List) oA1).add(o6);
                    return;
                case 22:
                    o0 = api.m9.Selector$a.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown combinator: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$3(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = new api.java.lang.Object[i4];
                    ((api.m9.Selector$a) o0).$init(oA1, o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.m9.QueryParser) self).a;
        o1 = ")";
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).b(o1);
        o0 = ((api.java.lang.String) o0).trim();
        i1 = api.k9.StringUtil.h(o0);
        o2 = "Index must be numeric";
        api.j9.Validate.e(i1, o2);
        i0 = api.java.lang.Integer.parseInt(o0);
        return i0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                case 1:
                    o1 = ((api.m9.QueryParser) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).j();
                    if (i1 != 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.m9.QueryParser) self).a;
                    o2 = "(";
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).l(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.m9.QueryParser) self).a;
                    i2 = 40;
                    i3 = 41;
                    o1 = ((api.org.jsoup.parser.TokenQueue) o1).a(i2, i3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 4:
                    o1 = ((api.m9.QueryParser) self).a;
                    o2 = "[";
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).l(o2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.m9.QueryParser) self).a;
                    i2 = 91;
                    i3 = 93;
                    o1 = ((api.org.jsoup.parser.TokenQueue) o1).a(i2, i3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 6:
                    o1 = ((api.m9.QueryParser) self).a;
                    o2 = api.m9.QueryParser.d;
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).n(o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.m9.QueryParser) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).c();
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    block = 1; continue;
                case 9:
                    o0 = api.k9.StringUtil.n(o0);
                    return o0;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ":containsOwn";
                    block = 3; continue;
                case 2:
                    o1 = ":contains";
                case 3:
                    ((api.org.jsoup.parser.TokenQueue) o0).d(o1);
                    o0 = ((api.m9.QueryParser) self).a;
                    i1 = 40;
                    i2 = 41;
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).a(i1, i2);
                    o0 = api.org.jsoup.parser.TokenQueue.s(o0);
                    o1 = ":contains(text) query must not be empty";
                    api.j9.Validate.i(o0, o1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$m.$allocate();
                    ((api.m9.Evaluator$m) o1).$init(o0);
                    ((api.java.util.List) oA1).add(o1);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$n.$allocate();
                    ((api.m9.Evaluator$n) o1).$init(o0);
                    ((api.java.util.List) oA1).add(o1);
                case 6:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.m9.QueryParser) self).a;
        o1 = ":containsData";
        ((api.org.jsoup.parser.TokenQueue) o0).d(o1);
        o0 = ((api.m9.QueryParser) self).a;
        i1 = 40;
        i2 = 41;
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).a(i1, i2);
        o0 = api.org.jsoup.parser.TokenQueue.s(o0);
        o1 = ":containsData(text) query must not be empty";
        api.j9.Validate.i(o0, o1);
        o1 = ((api.m9.QueryParser) self).c;
        o2 = api.m9.Evaluator$l.$allocate();
        ((api.m9.Evaluator$l) o2).$init(o0);
        ((api.java.util.List) o1).add(o2);
        return;
    }

    /** k(ZZ)V */
    public static void k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ")";
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).b(o1);
                    o0 = api.k9.Normalizer.b(o0);
                    o1 = api.m9.QueryParser.f;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o0);
                    o2 = api.m9.QueryParser.g;
                    o2 = ((api.java.util.regex.Pattern) o2).matcher(o0);
                    o3 = "odd";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    i4 = 2;
                    i5 = 1;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 14; continue;
                case 2:
                    o3 = "even";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    i6 = 0;
                    o6 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i5 = i6;
                    block = 14; continue;
                case 4:
                    i3 = ((api.java.util.regex.Matcher) o1).matches();
                    o4 = "";
                    o7 = "^\\+";
                    if (i3 == 0) { block = 12; continue; }
                case 5:
                    i0 = 3;
                    o0 = ((api.java.util.regex.Matcher) o1).group(i0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.regex.Matcher) o1).group(i5);
                    o0 = ((api.java.lang.String) o0).replaceFirst(o7, o4);
                    i0 = api.java.lang.Integer.parseInt(o0);
                    block = 8; continue;
                case 7:
                    i0 = i5;
                case 8:
                    i2 = 4;
                    o3 = ((api.java.util.regex.Matcher) o1).group(i2);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.regex.Matcher) o1).group(i2);
                    o1 = ((api.java.lang.String) o1).replaceFirst(o7, o4);
                    i1 = api.java.lang.Integer.parseInt(o1);
                    i5 = i1;
                    block = 11; continue;
                case 10:
                    i5 = i6;
                case 11:
                    i4 = i0;
                    block = 14; continue;
                case 12:
                    i1 = ((api.java.util.regex.Matcher) o2).matches();
                    if (i1 == 0) { block = 22; continue; }
                case 13:
                    o0 = ((api.java.util.regex.Matcher) o2).group();
                    o0 = ((api.java.lang.String) o0).replaceFirst(o7, o4);
                    i5 = api.java.lang.Integer.parseInt(o0);
                    i4 = i6;
                case 14:
                    if (arg2 == 0) { block = 18; continue; }
                case 15:
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.m9.QueryParser) self).c;
                    oA2 = api.m9.Evaluator$B.$allocate();
                    ((api.m9.Evaluator$B) oA2).$init(i4, i5);
                    ((api.java.util.List) oA1).add(oA2);
                    block = 21; continue;
                case 17:
                    oA1 = ((api.m9.QueryParser) self).c;
                    oA2 = api.m9.Evaluator$C.$allocate();
                    ((api.m9.Evaluator$C) oA2).$init(i4, i5);
                    ((api.java.util.List) oA1).add(oA2);
                    block = 21; continue;
                case 18:
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    oA1 = ((api.m9.QueryParser) self).c;
                    oA2 = api.m9.Evaluator$A.$allocate();
                    ((api.m9.Evaluator$A) oA2).$init(i4, i5);
                    ((api.java.util.List) oA1).add(oA2);
                    block = 21; continue;
                case 20:
                    oA1 = ((api.m9.QueryParser) self).c;
                    oA2 = api.m9.Evaluator$z.$allocate();
                    ((api.m9.Evaluator$z) oA2).$init(i4, i5);
                    ((api.java.util.List) oA1).add(oA2);
                case 21:
                    return;
                case 22:
                    oA1 = api.m9.Selector$a.$allocate();
                    oA2 = "Could not parse nth-index \'%s\': unexpected format";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.m9.Selector$a) oA1).$init(oA2, o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = "#";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.m9.QueryParser) self).d();
                    block = 59; continue;
                case 2:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ".";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.m9.QueryParser) self).c();
                    block = 59; continue;
                case 4:
                    o0 = ((api.m9.QueryParser) self).a;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).p();
                    if (i0 != 0) { block = 58; continue; }
                case 5:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = "*|";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 58; continue;
                case 7:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = "[";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    ((api.m9.QueryParser) self).b();
                    block = 59; continue;
                case 9:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = "*";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.m9.QueryParser) self).a();
                    block = 59; continue;
                case 11:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":lt(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    ((api.m9.QueryParser) self).p();
                    block = 59; continue;
                case 13:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":gt(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    ((api.m9.QueryParser) self).o();
                    block = 59; continue;
                case 15:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":eq(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.m9.QueryParser) self).n();
                    block = 59; continue;
                case 17:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":has(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o1);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    ((api.m9.QueryParser) self).m();
                    block = 59; continue;
                case 19:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":contains(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    ((api.m9.QueryParser) self).i(i1);
                    block = 59; continue;
                case 21:
                    o0 = ((api.m9.QueryParser) self).a;
                    o2 = ":containsOwn(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o2);
                    i2 = 1;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    ((api.m9.QueryParser) self).i(i2);
                    block = 59; continue;
                case 23:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":containsData(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o3);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.m9.QueryParser) self).j();
                    block = 59; continue;
                case 25:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":matches(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o3);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    ((api.m9.QueryParser) self).q(i1);
                    block = 59; continue;
                case 27:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":matchesOwn(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o3);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    ((api.m9.QueryParser) self).q(i2);
                    block = 59; continue;
                case 29:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":not(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).l(o3);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    ((api.m9.QueryParser) self).r();
                    block = 59; continue;
                case 31:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":nth-child(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o3);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    ((api.m9.QueryParser) self).k(i1, i1);
                    block = 59; continue;
                case 33:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":nth-last-child(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o3);
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    ((api.m9.QueryParser) self).k(i2, i1);
                    block = 59; continue;
                case 35:
                    o0 = ((api.m9.QueryParser) self).a;
                    o3 = ":nth-of-type(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o3);
                    if (i0 == 0) { block = 37; continue; }
                case 36:
                    ((api.m9.QueryParser) self).k(i1, i2);
                    block = 59; continue;
                case 37:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":nth-last-of-type(";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    ((api.m9.QueryParser) self).k(i2, i2);
                    block = 59; continue;
                case 39:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":first-child";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$v.$allocate();
                    ((api.m9.Evaluator$v) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 41:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":last-child";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 43; continue; }
                case 42:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$x.$allocate();
                    ((api.m9.Evaluator$x) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 43:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":first-of-type";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 45; continue; }
                case 44:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$w.$allocate();
                    ((api.m9.Evaluator$w) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 45:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":last-of-type";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 47; continue; }
                case 46:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$y.$allocate();
                    ((api.m9.Evaluator$y) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 47:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":only-child";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$D.$allocate();
                    ((api.m9.Evaluator$D) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 49:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":only-of-type";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 51; continue; }
                case 50:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$E.$allocate();
                    ((api.m9.Evaluator$E) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 51:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":empty";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 53; continue; }
                case 52:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$u.$allocate();
                    ((api.m9.Evaluator$u) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 53:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":root";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 55; continue; }
                case 54:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$F.$allocate();
                    ((api.m9.Evaluator$F) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 55:
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = ":matchText";
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).k(o1);
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$G.$allocate();
                    ((api.m9.Evaluator$G) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 57:
                    o0 = api.m9.Selector$a.$allocate();
                    o1 = ((api.m9.QueryParser) self).b;
                    o2 = ((api.m9.QueryParser) self).a;
                    o2 = ((api.org.jsoup.parser.TokenQueue) o2).q();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Could not parse query \'%s\': unexpected token at \'%s\'";
                    ((api.m9.Selector$a) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 58:
                    ((api.m9.QueryParser) self).e();
                case 59:
                    return;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.m9.QueryParser) self).a;
        o1 = ":has";
        ((api.org.jsoup.parser.TokenQueue) o0).d(o1);
        o0 = ((api.m9.QueryParser) self).a;
        i1 = 40;
        i2 = 41;
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).a(i1, i2);
        o1 = ":has(el) subselect must not be empty";
        api.j9.Validate.i(o0, o1);
        o1 = ((api.m9.QueryParser) self).c;
        o2 = api.m9.StructuralEvaluator$a.$allocate();
        o0 = api.m9.QueryParser.t(o0);
        ((api.m9.StructuralEvaluator$a) o2).$init(o0);
        ((api.java.util.List) o1).add(o2);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.m9.QueryParser) self).c;
        o1 = api.m9.Evaluator$q.$allocate();
        i2 = ((api.m9.QueryParser) self).g();
        ((api.m9.Evaluator$q) o1).$init(i2);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.m9.QueryParser) self).c;
        o1 = api.m9.Evaluator$s.$allocate();
        i2 = ((api.m9.QueryParser) self).g();
        ((api.m9.Evaluator$s) o1).$init(i2);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.m9.QueryParser) self).c;
        o1 = api.m9.Evaluator$t.$allocate();
        i2 = ((api.m9.QueryParser) self).g();
        ((api.m9.Evaluator$t) o1).$init(i2);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** q(Z)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ":matchesOwn";
                    block = 3; continue;
                case 2:
                    o1 = ":matches";
                case 3:
                    ((api.org.jsoup.parser.TokenQueue) o0).d(o1);
                    o0 = ((api.m9.QueryParser) self).a;
                    i1 = 40;
                    i2 = 41;
                    o0 = ((api.org.jsoup.parser.TokenQueue) o0).a(i1, i2);
                    o1 = ":matches(regex) query must not be empty";
                    api.j9.Validate.i(o0, o1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$I.$allocate();
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    ((api.m9.Evaluator$I) o1).$init(o0);
                    ((api.java.util.List) oA1).add(o1);
                    block = 6; continue;
                case 5:
                    oA1 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.Evaluator$H.$allocate();
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    ((api.m9.Evaluator$H) o1).$init(o0);
                    ((api.java.util.List) oA1).add(o1);
                case 6:
                    return;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.m9.QueryParser) self).a;
        o1 = ":not";
        ((api.org.jsoup.parser.TokenQueue) o0).d(o1);
        o0 = ((api.m9.QueryParser) self).a;
        i1 = 40;
        i2 = 41;
        o0 = ((api.org.jsoup.parser.TokenQueue) o0).a(i1, i2);
        o1 = ":not(selector) subselect must not be empty";
        api.j9.Validate.i(o0, o1);
        o1 = ((api.m9.QueryParser) self).c;
        o2 = api.m9.StructuralEvaluator$d.$allocate();
        o0 = api.m9.QueryParser.t(o0);
        ((api.m9.StructuralEvaluator$d) o2).$init(o0);
        ((api.java.util.List) o1).add(o2);
        return;
    }

    /** s()Lm9/d; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m9.QueryParser) self).a;
                    ((api.org.jsoup.parser.TokenQueue) o0).i();
                    o0 = ((api.m9.QueryParser) self).a;
                    o1 = api.m9.QueryParser.d;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).n(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.m9.QueryParser) self).c;
                    o1 = api.m9.StructuralEvaluator$g.$allocate();
                    ((api.m9.StructuralEvaluator$g) o1).$init();
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.m9.QueryParser) self).a;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).c();
                    ((api.m9.QueryParser) self).f(i0);
                    block = 3; continue;
                case 2:
                    ((api.m9.QueryParser) self).l();
                case 3:
                    o0 = ((api.m9.QueryParser) self).a;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).j();
                    if (i0 != 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.m9.QueryParser) self).a;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).i();
                    o1 = ((api.m9.QueryParser) self).a;
                    o2 = api.m9.QueryParser.d;
                    i1 = ((api.org.jsoup.parser.TokenQueue) o1).n(o2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.m9.QueryParser) self).a;
                    i0 = ((api.org.jsoup.parser.TokenQueue) o0).c();
                    ((api.m9.QueryParser) self).f(i0);
                    block = 3; continue;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 32;
                    ((api.m9.QueryParser) self).f(i0);
                    block = 3; continue;
                case 8:
                    ((api.m9.QueryParser) self).l();
                    block = 3; continue;
                case 9:
                    o0 = ((api.m9.QueryParser) self).c;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    o0 = ((api.m9.QueryParser) self).c;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.m9.Evaluator.class);
                    return o0;
                case 11:
                    o0 = api.m9.CombiningEvaluator$a.$allocate();
                    o1 = ((api.m9.QueryParser) self).c;
                    ((api.m9.CombiningEvaluator$a) o0).$init(o1);
                    return o0;
            }
        }
    }
}
