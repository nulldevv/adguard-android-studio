package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$k) */
public final class HtmlTreeBuilderState$k {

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
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    block = 8; continue;
                case 4:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).c();
                    o0 = api.l9.DocumentType.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) arg2).h;
                    o3 = ((api.org.jsoup.parser.Token$e) arg1).p();
                    o2 = ((api.org.jsoup.parser.ParseSettings) o2).c(o3);
                    o3 = ((api.org.jsoup.parser.Token$e) arg1).r();
                    o4 = ((api.org.jsoup.parser.Token$e) arg1).s();
                    ((api.l9.DocumentType) o0).$init(o2, o3, o4);
                    o2 = ((api.org.jsoup.parser.Token$e) arg1).q();
                    ((api.l9.DocumentType) o0).V(o2);
                    o2 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).x();
                    ((api.l9.Element) o2).T(o0);
                    iA1 = ((api.org.jsoup.parser.Token$e) arg1).t();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).x();
                    o0 = api.l9.Document$b.quirks;
                    ((api.l9.Document) arg1).V0(o0);
                case 7:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.BeforeHtml;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                case 8:
                    return i1;
                case 9:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.BeforeHtml;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
            }
        }
    }
}
