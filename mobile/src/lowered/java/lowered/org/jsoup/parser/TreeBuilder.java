package lowered.org.jsoup.parser;

/** TreeBuilder.java (org.jsoup.parser.m) */
public abstract class TreeBuilder {
    /** Lorg/jsoup/parser/g; */
    public Object a;
    /** Lorg/jsoup/parser/a; */
    public Object b;
    /** Lorg/jsoup/parser/k; */
    public Object c;
    /** Ll9/f; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;
    public String f;
    /** Lorg/jsoup/parser/i; */
    public Object g;
    /** Lorg/jsoup/parser/f; */
    public Object h;
    /** Lorg/jsoup/parser/i$h; */
    public Object i;
    /** Lorg/jsoup/parser/i$g; */
    public Object j;

    /** b()Lorg/jsoup/parser/f; */
    public abstract Object b();

    /** f(Lorg/jsoup/parser/i;)Z */
    public abstract boolean f(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.org.jsoup.parser.Token$h.$allocate();
        ((api.org.jsoup.parser.Token$h) o0).$init();
        ((api.org.jsoup.parser.TreeBuilder) self).i = o0;
        o0 = api.org.jsoup.parser.Token$g.$allocate();
        ((api.org.jsoup.parser.Token$g) o0).$init();
        ((api.org.jsoup.parser.TreeBuilder) self).j = o0;
        return;
    }

    /** a()Ll9/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = i0 + -1;
                    o0 = ((api.java.util.ArrayList) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a;
                    o0 = ((api.org.jsoup.parser.Parser) o0).a();
                    i1 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).b;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        o0 = "String input must not be null";
        api.j9.Validate.k(arg1, o0);
        o0 = "BaseURI must not be null";
        api.j9.Validate.k(arg2, o0);
        o0 = api.l9.Document.$allocate();
        ((api.l9.Document) o0).$init(arg2);
        ((api.org.jsoup.parser.TreeBuilder) self).d = o0;
        ((api.l9.Document) o0).S0(arg3);
        ((api.org.jsoup.parser.TreeBuilder) self).a = arg3;
        o0 = ((api.org.jsoup.parser.Parser) arg3).e();
        ((api.org.jsoup.parser.TreeBuilder) self).h = o0;
        o0 = api.org.jsoup.parser.CharacterReader.$allocate();
        ((api.org.jsoup.parser.CharacterReader) o0).$init$2(arg1);
        ((api.org.jsoup.parser.TreeBuilder) self).b = o0;
        iA1 = 0;
        arg1 = null;
        ((api.org.jsoup.parser.TreeBuilder) self).g = arg1;
        arg1 = api.org.jsoup.parser.Tokeniser.$allocate();
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).b;
        arg3 = ((api.org.jsoup.parser.Parser) arg3).a();
        ((api.org.jsoup.parser.Tokeniser) arg1).$init(o0, arg3);
        ((api.org.jsoup.parser.TreeBuilder) self).c = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        iA3 = 32;
        ((api.java.util.ArrayList) arg1).$init(iA3);
        ((api.org.jsoup.parser.TreeBuilder) self).e = arg1;
        ((api.org.jsoup.parser.TreeBuilder) self).f = arg2;
        return;
    }

    /** e(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.org.jsoup.parser.TreeBuilder) self).d(arg1, arg2, arg3);
        ((api.org.jsoup.parser.TreeBuilder) self).j();
        arg1 = ((api.org.jsoup.parser.TreeBuilder) self).b;
        ((api.org.jsoup.parser.CharacterReader) arg1).d();
        iA1 = 0;
        arg1 = null;
        ((api.org.jsoup.parser.TreeBuilder) self).b = arg1;
        ((api.org.jsoup.parser.TreeBuilder) self).c = arg1;
        ((api.org.jsoup.parser.TreeBuilder) self).e = arg1;
        arg1 = ((api.org.jsoup.parser.TreeBuilder) self).d;
        return arg1;
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).g;
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).j;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.Token$g.$allocate();
                    ((api.org.jsoup.parser.Token$g) o0).$init();
                    arg1 = ((api.org.jsoup.parser.Token$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.org.jsoup.parser.Token$i) o1).E();
                    arg1 = ((api.org.jsoup.parser.Token$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(arg1);
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).i;
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).g;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.Token$h.$allocate();
                    ((api.org.jsoup.parser.Token$h) o0).$init();
                    arg1 = ((api.org.jsoup.parser.Token$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.org.jsoup.parser.Token$h) o0).E();
                    arg1 = ((api.org.jsoup.parser.Token$i) o0).B(arg1);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(arg1);
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;Ll9/b;)Z */
    public static int i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).i;
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).g;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    o0 = api.org.jsoup.parser.Token$h.$allocate();
                    ((api.org.jsoup.parser.Token$h) o0).$init();
                    arg1 = ((api.org.jsoup.parser.Token$h) o0).G(arg1, arg2);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(arg1);
                    return iA1;
                case 2:
                    ((api.org.jsoup.parser.Token$h) o0).E();
                    ((api.org.jsoup.parser.Token$h) o0).G(arg1, arg2);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) self).f(o0);
                    return iA1;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).c;
                    o1 = api.org.jsoup.parser.Token$j.EOF;
                case 1:
                    o2 = ((api.org.jsoup.parser.Tokeniser) o0).u();
                    ((api.org.jsoup.parser.TreeBuilder) self).f(o2);
                    ((api.org.jsoup.parser.Token) o2).m();
                    o2 = ((api.org.jsoup.parser.Token) o2).a;
                    if (o2 != o1) { block = 1; continue; }
                case 2:
                    return;
            }
        }
    }
}
