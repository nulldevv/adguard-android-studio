package lowered.org.jsoup.parser;

/** XmlTreeBuilder.java (org.jsoup.parser.n) */
public final class XmlTreeBuilder {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.org.jsoup.parser.TreeBuilder) self).$init();
        return;
    }

    /** o(Ll9/m;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).a();
        ((api.l9.Element) o0).T(arg1);
        return;
    }

    /** b()Lorg/jsoup/parser/f; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.ParseSettings.d;
        return o0;
    }

    /** d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.org.jsoup.parser.TreeBuilder) self).$parent$d(arg1, arg2, arg3);
        arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        arg2 = ((api.org.jsoup.parser.TreeBuilder) self).d;
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg1 = ((api.org.jsoup.parser.TreeBuilder) self).d;
        arg1 = ((api.l9.Document) arg1).R0();
        arg2 = api.l9.Document$a$a.xml;
        ((api.l9.Document$a) arg1).l(arg2);
        return;
    }

    /** f(Lorg/jsoup/parser/i;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.XmlTreeBuilder$a.a;
                    o1 = ((api.org.jsoup.parser.Token) arg1).a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 6; continue;
                        case 2: block = 5; continue;
                        case 3: block = 4; continue;
                        case 4: block = 3; continue;
                        case 5: block = 2; continue;
                        case 6: block = 7; continue;
                    }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected token type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.j9.Validate.a(arg1);
                    block = 7; continue;
                case 2:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).c();
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).n(arg1);
                    block = 7; continue;
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).l(arg1);
                    block = 7; continue;
                case 4:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).m(arg1);
                    block = 7; continue;
                case 5:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).d();
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).p(arg1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).e();
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).k(arg1);
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** k(Lorg/jsoup/parser/i$h;)Ll9/h; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).A();
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o0 = api.org.jsoup.parser.Tag.o(o0, o1);
                    o1 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    ((api.l9.Attributes) o1).m(o2);
                case 2:
                    o1 = api.l9.Element.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o3 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    o2 = ((api.org.jsoup.parser.ParseSettings) o2).b(o3);
                    i3 = 0;
                    o3 = null;
                    ((api.l9.Element) o1).$init(o0, o3, o2);
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).o(o1);
                    iA1 = ((api.org.jsoup.parser.Token$i) arg1).z();
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.org.jsoup.parser.Tag) o0).h();
                    if (iA1 != 0) { block = 6; continue; }
                case 4:
                    ((api.org.jsoup.parser.Tag) o0).m();
                    block = 6; continue;
                case 5:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) arg1).add(o1);
                case 6:
                    return o1;
            }
        }
    }

    /** l(Lorg/jsoup/parser/i$c;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    iA1 = ((api.org.jsoup.parser.Token) arg1).f();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.l9.CDataNode.$allocate();
                    ((api.l9.CDataNode) arg1).$init(o0);
                    block = 3; continue;
                case 2:
                    arg1 = api.l9.TextNode.$allocate();
                    ((api.l9.TextNode) arg1).$init(o0);
                case 3:
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).o(arg1);
                    return;
            }
        }
    }

    /** m(Lorg/jsoup/parser/i$d;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Comment.$allocate();
                    o1 = ((api.org.jsoup.parser.Token$d) arg1).s();
                    ((api.l9.Comment) o0).$init(o1);
                    iA1 = ((api.org.jsoup.parser.Token$d) arg1).d;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.l9.Comment) o0).Y();
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.l9.Comment) o0).U();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                case 4:
                    ((api.org.jsoup.parser.XmlTreeBuilder) self).o(o0);
                    return;
            }
        }
    }

    /** n(Lorg/jsoup/parser/i$e;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.l9.DocumentType.$allocate();
        o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
        o2 = ((api.org.jsoup.parser.Token$e) arg1).p();
        o1 = ((api.org.jsoup.parser.ParseSettings) o1).c(o2);
        o2 = ((api.org.jsoup.parser.Token$e) arg1).r();
        o3 = ((api.org.jsoup.parser.Token$e) arg1).s();
        ((api.l9.DocumentType) o0).$init(o1, o2, o3);
        arg1 = ((api.org.jsoup.parser.Token$e) arg1).q();
        ((api.l9.DocumentType) o0).V(arg1);
        ((api.org.jsoup.parser.XmlTreeBuilder) self).o(o0);
        return;
    }

    /** p(Lorg/jsoup/parser/i$g;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).b;
                    arg1 = ((api.org.jsoup.parser.ParseSettings) o0).c(arg1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.l9.Element) o1).u();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    iA1 = iA1 + -1;
                case 9:
                    if (iA1 < 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o0 = ((api.java.util.ArrayList) o0).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o2).remove(iA1);
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = iA1 + -1;
                    block = 9; continue;
                case 13:
                    return;
            }
        }
    }
}
