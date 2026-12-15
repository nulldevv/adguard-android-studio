package lowered.j8;

/** DocumentParser.java (j8.h) */
public final class DocumentParser {
    /** Ljava/util/Set; */
    public static Object p;
    /** Ljava/util/Map; */
    public static Object q;
    /** Ljava/lang/CharSequence; */
    public Object a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    /** Ljava/util/List; */
    public Object i;
    /** Ln8/c; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Lj8/g; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** Ljava/util/Set; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = api.java.util.LinkedHashSet.$allocate();
        o6 = api.m8.ListBlock.class;
        o7 = api.m8.IndentedCodeBlock.class;
        o1 = api.m8.BlockQuote.class;
        o2 = api.m8.Heading.class;
        o3 = api.m8.FencedCodeBlock.class;
        o4 = api.m8.HtmlBlock.class;
        o5 = api.m8.ThematicBreak.class;
        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
        o1 = api.java.util.Arrays.asList(o1);
        ((api.java.util.LinkedHashSet) o0).$init(o1);
        api.j8.DocumentParser.p = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.j8.BlockQuoteParser$a.$allocate();
        ((api.j8.BlockQuoteParser$a) o1).$init();
        o2 = api.m8.BlockQuote.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.HeadingParser$a.$allocate();
        ((api.j8.HeadingParser$a) o1).$init();
        o2 = api.m8.Heading.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.FencedCodeBlockParser$a.$allocate();
        ((api.j8.FencedCodeBlockParser$a) o1).$init();
        o2 = api.m8.FencedCodeBlock.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.HtmlBlockParser$b.$allocate();
        ((api.j8.HtmlBlockParser$b) o1).$init();
        o2 = api.m8.HtmlBlock.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.ThematicBreakParser$a.$allocate();
        ((api.j8.ThematicBreakParser$a) o1).$init();
        o2 = api.m8.ThematicBreak.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.ListBlockParser$a.$allocate();
        ((api.j8.ListBlockParser$a) o1).$init();
        o2 = api.m8.ListBlock.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j8.IndentedCodeBlockParser$a.$allocate();
        ((api.j8.IndentedCodeBlockParser$a) o1).$init();
        o2 = api.m8.IndentedCodeBlock.class;
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        api.j8.DocumentParser.q = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ln8/c;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.j8.DocumentParser) self).b = i0;
        ((api.j8.DocumentParser) self).c = i0;
        ((api.j8.DocumentParser) self).e = i0;
        ((api.j8.DocumentParser) self).f = i0;
        ((api.j8.DocumentParser) self).g = i0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.j8.DocumentParser) self).m = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.j8.DocumentParser) self).n = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.j8.DocumentParser) self).o = o0;
        ((api.j8.DocumentParser) self).i = arg1;
        ((api.j8.DocumentParser) self).j = arg2;
        ((api.j8.DocumentParser) self).k = arg3;
        arg1 = api.j8.DocumentBlockParser.$allocate();
        ((api.j8.DocumentBlockParser) arg1).$init();
        ((api.j8.DocumentParser) self).l = arg1;
        ((api.j8.DocumentParser) self).h(arg1);
        return;
    }

    /** m(Ljava/util/List;Ljava/util/Set;)Ljava/util/List; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.java.util.List) o0).addAll(arg1);
                    arg1 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    o1 = api.j8.DocumentParser.q;
                    arg2 = ((api.java.util.Map) o1).get(arg2);
                    ((api.java.util.List) o0).add(arg2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** t()Ljava/util/Set; */
    public static Object t() throws Throwable {
        Object o0 = null;
        o0 = api.j8.DocumentParser.p;
        return o0;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j8.DocumentParser) self).h;
        return i0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j8.DocumentParser) self).g;
        return i0;
    }

    /** c()Ljava/lang/CharSequence; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.DocumentParser) self).a;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j8.DocumentParser) self).e;
        return i0;
    }

    /** e()Lo8/d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.j8.DocumentParser) self).n;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.o8.BlockParser.class);
        return o0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j8.DocumentParser) self).b;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.j8.DocumentParser) self).c;
        return i0;
    }

    /** h(Lo8/d;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.DocumentParser) self).n;
        ((api.java.util.List) o0).add(arg1);
        o0 = ((api.j8.DocumentParser) self).o;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** i(Lo8/d;)Lo8/d; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.DocumentParser) self).e();
                    o1 = ((api.o8.BlockParser) arg1).g();
                    i0 = ((api.o8.BlockParser) o0).f(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.j8.DocumentParser) self).e();
                    ((api.j8.DocumentParser) self).o(o0);
                    block = 0; continue;
                case 2:
                    o0 = ((api.j8.DocumentParser) self).e();
                    o0 = ((api.o8.BlockParser) o0).g();
                    o1 = ((api.o8.BlockParser) arg1).g();
                    ((api.m8.Node) o0).b(o1);
                    ((api.j8.DocumentParser) self).h(arg1);
                    return arg1;
            }
        }
    }

    /** j(Lj8/r;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.ParagraphParser) arg1).j();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.m8.LinkReferenceDefinition.class);
                    o2 = ((api.j8.ParagraphParser) arg1).g();
                    ((api.m8.Node) o2).i(o1);
                    o2 = ((api.m8.LinkReferenceDefinition) o1).n();
                    o3 = ((api.j8.DocumentParser) self).m;
                    i3 = ((api.java.util.Map) o3).containsKey(o2);
                    if (i3 != 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.j8.DocumentParser) self).m;
                    ((api.java.util.Map) o3).put(o2, o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.DocumentParser) self).d;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.j8.DocumentParser) self).b;
                    i0 = i0 + 1;
                    o1 = ((api.j8.DocumentParser) self).a;
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    o0 = ((api.java.lang.CharSequence) o1).subSequence(i0, i2);
                    i1 = ((api.j8.DocumentParser) self).c;
                    i1 = api.l8.Parsing.a(i1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    i3 = ((api.java.lang.CharSequence) o0).length();
                    i3 = i3 + i1;
                    ((api.java.lang.StringBuilder) o2).$init(i3);
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i1) { block = 4; continue; }
                case 3:
                    i4 = 32;
                    ((api.java.lang.StringBuilder) o2).append$2(i4);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    ((api.java.lang.StringBuilder) o2).append$3(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 6; continue;
                case 5:
                    o0 = ((api.j8.DocumentParser) self).a;
                    i1 = ((api.j8.DocumentParser) self).b;
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    o0 = ((api.java.lang.CharSequence) o0).subSequence(i1, i2);
                case 6:
                    o1 = ((api.j8.DocumentParser) self).e();
                    ((api.o8.BlockParser) o1).h(o0);
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.DocumentParser) self).a;
                    i1 = ((api.j8.DocumentParser) self).b;
                    i0 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    i1 = 9;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.j8.DocumentParser) self).b;
                    i0 = i0 + 1;
                    ((api.j8.DocumentParser) self).b = i0;
                    i0 = ((api.j8.DocumentParser) self).c;
                    i1 = api.l8.Parsing.a(i0);
                    i0 = i0 + i1;
                    ((api.j8.DocumentParser) self).c = i0;
                    block = 3; continue;
                case 2:
                    i0 = ((api.j8.DocumentParser) self).b;
                    i0 = i0 + 1;
                    ((api.j8.DocumentParser) self).b = i0;
                    i0 = ((api.j8.DocumentParser) self).c;
                    i0 = i0 + 1;
                    ((api.j8.DocumentParser) self).c = i0;
                case 3:
                    return;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.j8.DocumentParser) self).n;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        ((api.java.util.List) o0).remove(i1);
        return;
    }

    /** o(Lo8/d;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.DocumentParser) self).e();
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    ((api.j8.DocumentParser) self).n();
                case 2:
                    i0 = (arg1 instanceof api.j8.ParagraphParser ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.j8.ParagraphParser.class);
                    ((api.j8.DocumentParser) self).j(o0);
                case 4:
                    ((api.o8.BlockParser) arg1).b();
                    return;
            }
        }
    }

    /** p()Lm8/e; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j8.DocumentParser) self).n;
        ((api.j8.DocumentParser) self).q(o0);
        ((api.j8.DocumentParser) self).x();
        o0 = ((api.j8.DocumentParser) self).l;
        o0 = ((api.j8.DocumentBlockParser) o0).i();
        return o0;
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.o8.BlockParser.class);
                    ((api.j8.DocumentParser) self).o(o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** r(Lo8/d;)Lj8/d; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j8.DocumentParser$a.$allocate();
                    ((api.j8.DocumentParser$a) o0).$init(arg1);
                    arg1 = ((api.j8.DocumentParser) self).i;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.o8.BlockParserFactory.class);
                    o1 = ((api.o8.BlockParserFactory) o1).a(self, o0);
                    i2 = (o1 instanceof api.j8.BlockStartImpl ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.j8.BlockStartImpl.class);
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.DocumentParser) self).b;
                    i1 = ((api.j8.DocumentParser) self).c;
                    i2 = 1;
                    ((api.j8.DocumentParser) self).h = i2;
                    o2 = ((api.j8.DocumentParser) self).a;
                    i2 = ((api.java.lang.CharSequence) o2).length();
                case 1:
                    if (i0 >= i2) { block = 7; continue; }
                case 2:
                    o3 = ((api.j8.DocumentParser) self).a;
                    i3 = ((api.java.lang.CharSequence) o3).charAt(i0);
                    i4 = 9;
                    if (i3 == i4) { block = 6; continue; }
                case 3:
                    i4 = 32;
                    if (i3 == i4) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.j8.DocumentParser) self).h = i2;
                    block = 7; continue;
                case 5:
                    i0 = i0 + 1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    i0 = i0 + 1;
                    i3 = i1 % 4;
                    i3 = 4 - i3;
                    i1 = i1 + i3;
                    block = 1; continue;
                case 7:
                    ((api.j8.DocumentParser) self).e = i0;
                    ((api.j8.DocumentParser) self).f = i1;
                    i0 = ((api.j8.DocumentParser) self).c;
                    i1 = i1 - i0;
                    ((api.j8.DocumentParser) self).g = i1;
                    return;
            }
        }
    }

    /** u(Ljava/lang/CharSequence;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.l8.Parsing.j(arg1);
                    ((api.j8.DocumentParser) self).a = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.j8.DocumentParser) self).b = iA1;
                    ((api.j8.DocumentParser) self).c = iA1;
                    ((api.j8.DocumentParser) self).d = iA1;
                    o0 = ((api.j8.DocumentParser) self).n;
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    o0 = ((api.java.util.List) o0).subList(i2, i1);
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = i2;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = -1;
                    if (i3 == 0) { block = 10; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.o8.BlockParser.class);
                    ((api.j8.DocumentParser) self).s();
                    o5 = ((api.o8.BlockParser) o3).d(self);
                    i6 = (o5 instanceof api.j8.BlockContinueImpl ? 1 : 0);
                    if (i6 == 0) { block = 10; continue; }
                case 3:
                    o5 = bridge.Runtime.cast(o5, api.j8.BlockContinueImpl.class);
                    i6 = ((api.j8.BlockContinueImpl) o5).g();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    ((api.j8.DocumentParser) self).o(o3);
                    return;
                case 5:
                    i3 = ((api.j8.BlockContinueImpl) o5).f();
                    if (i3 == i4) { block = 7; continue; }
                case 6:
                    i3 = ((api.j8.BlockContinueImpl) o5).f();
                    ((api.j8.DocumentParser) self).z(i3);
                    block = 9; continue;
                case 7:
                    i3 = ((api.j8.BlockContinueImpl) o5).e();
                    if (i3 == i4) { block = 9; continue; }
                case 8:
                    i3 = ((api.j8.BlockContinueImpl) o5).e();
                    ((api.j8.DocumentParser) self).y(i3);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    o0 = api.java.util.ArrayList.$allocate();
                    o3 = ((api.j8.DocumentParser) self).n;
                    i5 = ((api.java.util.List) o3).size();
                    o3 = ((api.java.util.List) o3).subList(i1, i5);
                    ((api.java.util.ArrayList) o0).$init(o3);
                    o3 = ((api.j8.DocumentParser) self).n;
                    i1 = i1 - i2;
                    o1 = ((api.java.util.List) o3).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.o8.BlockParser.class);
                    i3 = ((api.java.util.List) o0).isEmpty();
                    o5 = ((api.o8.BlockParser) o1).g();
                    i5 = (o5 instanceof api.m8.Paragraph ? 1 : 0);
                    if (i5 != 0) { block = 14; continue; }
                case 11:
                    i5 = ((api.o8.BlockParser) o1).a();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i5 = iA1;
                    block = 15; continue;
                case 14:
                    i5 = i2;
                case 15:
                    if (i5 == 0) { block = 34; continue; }
                case 16:
                    ((api.j8.DocumentParser) self).s();
                    i6 = ((api.j8.DocumentParser) self).a();
                    if (i6 != 0) { block = 33; continue; }
                case 17:
                    i6 = ((api.j8.DocumentParser) self).g;
                    i7 = api.l8.Parsing.a;
                    if (i6 >= i7) { block = 20; continue; }
                case 18:
                    o6 = ((api.j8.DocumentParser) self).a;
                    i7 = ((api.j8.DocumentParser) self).e;
                    i6 = api.l8.Parsing.h(o6, i7);
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    block = 33; continue;
                case 20:
                    o6 = ((api.j8.DocumentParser) self).r(o1);
                    if (o6 != null) { block = 22; continue; }
                case 21:
                    iA1 = ((api.j8.DocumentParser) self).e;
                    ((api.j8.DocumentParser) self).z(iA1);
                    block = 34; continue;
                case 22:
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    ((api.j8.DocumentParser) self).q(o0);
                    i3 = i2;
                case 24:
                    i7 = ((api.j8.BlockStartImpl) o6).h();
                    if (i7 == i4) { block = 26; continue; }
                case 25:
                    i7 = ((api.j8.BlockStartImpl) o6).h();
                    ((api.j8.DocumentParser) self).z(i7);
                    block = 28; continue;
                case 26:
                    i7 = ((api.j8.BlockStartImpl) o6).g();
                    if (i7 == i4) { block = 28; continue; }
                case 27:
                    i7 = ((api.j8.BlockStartImpl) o6).g();
                    ((api.j8.DocumentParser) self).y(i7);
                case 28:
                    i7 = ((api.j8.BlockStartImpl) o6).i();
                    if (i7 == 0) { block = 30; continue; }
                case 29:
                    ((api.j8.DocumentParser) self).w();
                case 30:
                    o6 = ((api.j8.BlockStartImpl) o6).f();
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = iA1;
                case 31:
                    if (i8 >= i7) { block = 15; continue; }
                case 32:
                    o1 = ((Object[]) o6)[i8];
                    o5 = ((api.j8.DocumentParser) self).i(o1);
                    i1 = ((api.o8.BlockParser) o1).a();
                    i8 = i8 + 1;
                    o9 = o5;
                    i5 = i1;
                    o1 = o9;
                    block = 31; continue;
                case 33:
                    iA1 = ((api.j8.DocumentParser) self).e;
                    ((api.j8.DocumentParser) self).z(iA1);
                case 34:
                    if (i3 != 0) { block = 38; continue; }
                case 35:
                    iA1 = ((api.j8.DocumentParser) self).a();
                    if (iA1 != 0) { block = 38; continue; }
                case 36:
                    arg1 = ((api.j8.DocumentParser) self).e();
                    iA1 = ((api.o8.BlockParser) arg1).e();
                    if (iA1 == 0) { block = 38; continue; }
                case 37:
                    ((api.j8.DocumentParser) self).k();
                    block = 44; continue;
                case 38:
                    if (i3 != 0) { block = 40; continue; }
                case 39:
                    ((api.j8.DocumentParser) self).q(o0);
                case 40:
                    iA1 = ((api.o8.BlockParser) o1).a();
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    ((api.j8.DocumentParser) self).k();
                    block = 44; continue;
                case 42:
                    iA1 = ((api.j8.DocumentParser) self).a();
                    if (iA1 != 0) { block = 44; continue; }
                case 43:
                    arg1 = api.j8.ParagraphParser.$allocate();
                    ((api.j8.ParagraphParser) arg1).$init();
                    ((api.j8.DocumentParser) self).i(arg1);
                    ((api.j8.DocumentParser) self).k();
                case 44:
                    return;
            }
        }
    }

    /** v(Ljava/lang/String;)Lm8/e; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = api.l8.Parsing.c(arg1, i0);
                    i2 = -1;
                    if (i1 == i2) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    ((api.j8.DocumentParser) self).u(o0);
                    i0 = i1 + 1;
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i2) { block = 1; continue; }
                case 3:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 13;
                    if (i2 != i3) { block = 1; continue; }
                case 4:
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    i3 = 10;
                    if (i2 != i3) { block = 1; continue; }
                case 5:
                    i1 = i1 + 2;
                    i0 = i1;
                    block = 1; continue;
                case 6:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 <= 0) { block = 10; continue; }
                case 7:
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i0 >= i1) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    ((api.j8.DocumentParser) self).u(arg1);
                case 10:
                    arg1 = ((api.j8.DocumentParser) self).p();
                    return arg1;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j8.DocumentParser) self).e();
                    ((api.j8.DocumentParser) self).n();
                    o1 = ((api.j8.DocumentParser) self).o;
                    ((api.java.util.Set) o1).remove(o0);
                    i1 = (o0 instanceof api.j8.ParagraphParser ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.j8.ParagraphParser.class);
                    ((api.j8.DocumentParser) self).j(o1);
                case 2:
                    o0 = ((api.o8.BlockParser) o0).g();
                    ((api.m8.Node) o0).l();
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j8.InlineParserContextImpl.$allocate();
                    o1 = ((api.j8.DocumentParser) self).k;
                    o2 = ((api.j8.DocumentParser) self).m;
                    ((api.j8.InlineParserContextImpl) o0).$init(o1, o2);
                    o1 = ((api.j8.DocumentParser) self).j;
                    o0 = ((api.n8.InlineParserFactory) o1).a(o0);
                    o1 = ((api.j8.DocumentParser) self).o;
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o8.BlockParser.class);
                    ((api.o8.BlockParser) o2).c(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** y(I)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.DocumentParser) self).f;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    i1 = ((api.j8.DocumentParser) self).e;
                    ((api.j8.DocumentParser) self).b = i1;
                    ((api.j8.DocumentParser) self).c = i0;
                case 2:
                    o0 = ((api.j8.DocumentParser) self).a;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                case 3:
                    i1 = ((api.j8.DocumentParser) self).c;
                    if (i1 >= arg1) { block = 6; continue; }
                case 4:
                    i2 = ((api.j8.DocumentParser) self).b;
                    if (i2 == i0) { block = 6; continue; }
                case 5:
                    ((api.j8.DocumentParser) self).l();
                    block = 3; continue;
                case 6:
                    if (i1 <= arg1) { block = 8; continue; }
                case 7:
                    i0 = ((api.j8.DocumentParser) self).b;
                    i1 = 1;
                    i0 = i0 - i1;
                    ((api.j8.DocumentParser) self).b = i0;
                    ((api.j8.DocumentParser) self).c = arg1;
                    ((api.j8.DocumentParser) self).d = i1;
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    ((api.j8.DocumentParser) self).d = arg1;
                case 9:
                    return;
            }
        }
    }

    /** z(I)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j8.DocumentParser) self).e;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.j8.DocumentParser) self).b = i0;
                    i0 = ((api.j8.DocumentParser) self).f;
                    ((api.j8.DocumentParser) self).c = i0;
                case 2:
                    o0 = ((api.j8.DocumentParser) self).a;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                case 3:
                    i1 = ((api.j8.DocumentParser) self).b;
                    if (i1 >= arg1) { block = 6; continue; }
                case 4:
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.j8.DocumentParser) self).l();
                    block = 3; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    ((api.j8.DocumentParser) self).d = arg1;
                    return;
            }
        }
    }
}
