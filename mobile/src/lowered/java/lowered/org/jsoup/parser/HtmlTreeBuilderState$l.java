package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$l) */
public final class HtmlTreeBuilderState$l {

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
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    block = 16; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    block = 16; continue;
                case 4:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 6:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    o2 = "html";
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 9:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.AfterAfterFrameset;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 16; continue;
                case 12:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = "noframes";
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 15:
                    iA1 = ((api.org.jsoup.parser.Token) arg1).j();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    iA1 = 1;
                    return iA1;
                case 17:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
            }
        }
    }
}
