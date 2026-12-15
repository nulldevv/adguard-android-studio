package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$d) */
public final class HtmlTreeBuilderState$d {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2, o0);
        return;
    }

    /** anythingElse(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int anythingElse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
        return iA1;
    }

    /** exitTableBody(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int exitTableBody(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tbody";
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "thead";
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = "tfoot";
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).F(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n();
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$p.a;
                    o1 = ((api.org.jsoup.parser.Token) arg1).a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 3;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 4;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$d) self).anythingElse(arg1, arg2);
                    return iA1;
                case 3:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.J;
                    i1 = api.k9.StringUtil.d(o0, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 6:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 16; continue;
                case 7:
                    o1 = "table";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$d) self).exitTableBody(arg1, arg2);
                    return iA1;
                case 9:
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.E;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 11:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$d) self).anythingElse(arg1, arg2);
                    return iA1;
                case 12:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o1 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = "template";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    block = 16; continue;
                case 14:
                    o2 = "tr";
                    i3 = ((api.java.lang.String) o1).$equals(o2);
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InRow;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                case 16:
                    iA1 = 1;
                    return iA1;
                case 17:
                    o3 = api.org.jsoup.parser.HtmlTreeBuilderState$y.x;
                    i3 = api.k9.StringUtil.d(o1, o3);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    ((api.org.jsoup.parser.TreeBuilder) arg2).h(o2);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(o0);
                    return iA1;
                case 19:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.D;
                    i0 = api.k9.StringUtil.d(o1, o0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$d) self).exitTableBody(arg1, arg2);
                    return iA1;
                case 21:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$d) self).anythingElse(arg1, arg2);
                    return iA1;
            }
        }
    }
}
