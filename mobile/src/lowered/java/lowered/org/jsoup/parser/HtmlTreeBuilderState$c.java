package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$c) */
public final class HtmlTreeBuilderState$c {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2, o0);
        return;
    }

    /** anythingElse(Lorg/jsoup/parser/i;Lorg/jsoup/parser/m;)Z */
    public static int anythingElse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colgroup";
                    i0 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) arg2).f(arg1);
                    return iA1;
                case 2:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    return i1;
                case 2:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$p.a;
                    o2 = ((api.org.jsoup.parser.Token) arg1).a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i1) { block = 22; continue; }
                case 3:
                    i2 = 2;
                    if (i0 == i2) { block = 21; continue; }
                case 4:
                    i2 = 3;
                    o3 = "html";
                    if (i0 == i2) { block = 16; continue; }
                case 5:
                    i2 = 4;
                    if (i0 == i2) { block = 11; continue; }
                case 6:
                    i2 = 6;
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$c) self).anythingElse(arg1, arg2);
                    return iA1;
                case 8:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$c) self).anythingElse(arg1, arg2);
                    return iA1;
                case 11:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).c;
                    o2 = "colgroup";
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o3);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 14:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 23; continue;
                case 15:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$c) self).anythingElse(arg1, arg2);
                    return iA1;
                case 16:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o2 = ((api.org.jsoup.parser.Token$i) o0).D();
                    ((api.java.lang.String) o2).$hashCode();
                    o4 = "col";
                    i4 = ((api.java.lang.String) o2).$equals(o4);
                    if (i4 != 0) { block = 20; continue; }
                case 17:
                    i0 = ((api.java.lang.String) o2).$equals(o3);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$c) self).anythingElse(arg1, arg2);
                    return iA1;
                case 19:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 20:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Q(o0);
                    block = 23; continue;
                case 21:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 23; continue;
                case 22:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                case 23:
                    return i1;
            }
        }
    }
}
