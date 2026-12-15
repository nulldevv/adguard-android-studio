package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$f) */
public final class HtmlTreeBuilderState$f {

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
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
        return iA1;
    }

    /** closeCell(Lorg/jsoup/parser/b;)V */
    public static void closeCell(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "td";
                    i1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg1).L(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.TreeBuilder) arg1).g(o0);
                    block = 3; continue;
                case 2:
                    o0 = "th";
                    ((api.org.jsoup.parser.TreeBuilder) arg1).g(o0);
                case 3:
                    return;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.x;
                    i2 = api.k9.StringUtil.d(o0, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InRow;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    return i1;
                case 4:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 6:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o0);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InRow;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    iA1 = 1;
                    return iA1;
                case 7:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.y;
                    i2 = api.k9.StringUtil.d(o0, o2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 9:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.z;
                    i2 = api.k9.StringUtil.d(o0, o2);
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 12:
                    ((api.org.jsoup.parser.HtmlTreeBuilderState$f) self).closeCell(arg2);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 13:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$f) self).anythingElse(arg1, arg2);
                    return iA1;
                case 14:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 20; continue; }
                case 15:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.A;
                    i0 = api.k9.StringUtil.d(o0, o2);
                    if (i0 == 0) { block = 20; continue; }
                case 16:
                    o0 = "td";
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 17:
                    o0 = "th";
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 19:
                    ((api.org.jsoup.parser.HtmlTreeBuilderState$f) self).closeCell(arg2);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 20:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$f) self).anythingElse(arg1, arg2);
                    return iA1;
            }
        }
    }
}
