package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$h) */
public final class HtmlTreeBuilderState$h {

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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    o1 = "select";
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.I;
                    i0 = api.k9.StringUtil.d(o0, o2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o1);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 3:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.I;
                    i0 = api.k9.StringUtil.d(o0, o2);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o1);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 8:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InSelect;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
            }
        }
    }
}
