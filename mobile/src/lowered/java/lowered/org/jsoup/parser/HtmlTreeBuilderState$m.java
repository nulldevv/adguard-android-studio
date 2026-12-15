package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$m) */
public final class HtmlTreeBuilderState$m {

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
                    block = 9; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    o1 = "html";
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o1);
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).e;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).e;
                    arg2 = "body";
                    arg2 = ((api.l9.Element) o0).F0(arg2);
                    ((api.java.util.ArrayList) arg1).add(arg2);
                    block = 9; continue;
                case 8:
                    i0 = ((api.org.jsoup.parser.Token) arg1).j();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    return iA1;
                case 10:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 11:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
            }
        }
    }
}
