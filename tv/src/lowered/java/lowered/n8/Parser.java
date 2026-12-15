package lowered.n8;

/** Parser.java (n8.d) */
public final class Parser {
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ln8/c; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;

    /** <init>(Ln8/d$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.n8.Parser$b.a(arg1);
        o1 = api.n8.Parser$b.b(arg1);
        o0 = api.j8.DocumentParser.m(o0, o1);
        ((api.n8.Parser) self).a = o0;
        o0 = api.n8.Parser$b.c(arg1);
        ((api.n8.Parser) self).c = o0;
        o1 = api.n8.Parser$b.d(arg1);
        ((api.n8.Parser) self).d = o1;
        arg1 = api.n8.Parser$b.e(arg1);
        ((api.n8.Parser) self).b = arg1;
        o1 = api.j8.InlineParserContextImpl.$allocate();
        o2 = api.java.util.Collections.emptyMap();
        ((api.j8.InlineParserContextImpl) o1).$init(arg1, o2);
        ((api.n8.InlineParserFactory) o0).a(o1);
        return;
    }

    /** <init>(Ln8/d$b;Ln8/d$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.n8.Parser) self).$init(arg1);
        return;
    }

    /** a()Lj8/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.j8.DocumentParser.$allocate();
        o1 = ((api.n8.Parser) self).a;
        o2 = ((api.n8.Parser) self).c;
        o3 = ((api.n8.Parser) self).b;
        ((api.j8.DocumentParser) o0).$init(o1, o2, o3);
        return o0;
    }

    /** b(Ljava/lang/String;)Lm8/r; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.n8.Parser) self).a();
                    arg1 = ((api.j8.DocumentParser) o0).v(arg1);
                    arg1 = ((api.n8.Parser) self).c(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "input must not be null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lm8/r;)Lm8/r; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n8.Parser) self).d;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.n8.PostProcessor.class);
                    arg1 = ((api.n8.PostProcessor) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }
}
