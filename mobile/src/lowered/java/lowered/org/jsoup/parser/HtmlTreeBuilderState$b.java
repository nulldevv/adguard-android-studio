package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$b) */
public final class HtmlTreeBuilderState$b {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2, o0);
        return;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    i1 = 0;
                    o1 = null;
                    o2 = "caption";
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).d();
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).D();
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 4:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).t();
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o2);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 6:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 13; continue;
                case 7:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o3 = api.org.jsoup.parser.HtmlTreeBuilderState$y.A;
                    i0 = api.k9.StringUtil.d(o0, o3);
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o3 = "table";
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 == 0) { block = 14; continue; }
                case 11:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    i0 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o2);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 13:
                    iA1 = 1;
                    return iA1;
                case 14:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.L;
                    i0 = api.k9.StringUtil.d(o0, o2);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 17:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
            }
        }
    }
}
