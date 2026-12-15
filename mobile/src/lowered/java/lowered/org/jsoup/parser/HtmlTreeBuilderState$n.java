package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$n) */
public final class HtmlTreeBuilderState$n {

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
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    block = 8; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    if (i0 != 0) { block = 13; continue; }
                case 3:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 != 0) { block = 13; continue; }
                case 4:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "html";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    i0 = ((api.org.jsoup.parser.Token) arg1).j();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "noframes";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 12:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 13:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
            }
        }
    }
}
