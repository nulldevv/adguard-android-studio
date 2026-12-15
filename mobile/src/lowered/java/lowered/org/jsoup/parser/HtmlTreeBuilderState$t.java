package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$t) */
public final class HtmlTreeBuilderState$t {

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
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
        o0 = api.org.jsoup.parser.Token$c.$allocate();
        ((api.org.jsoup.parser.Token$c) o0).$init();
        arg1 = ((api.java.lang.Object) arg1).$toString();
        arg1 = ((api.org.jsoup.parser.Token$c) o0).p(arg1);
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
        iA1 = 1;
        return iA1;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 8; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "html";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 5:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "noscript";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 != 0) { block = 22; continue; }
                case 10:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 != 0) { block = 22; continue; }
                case 11:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.f;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 22; continue;
                case 14:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "br";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$t) self).anythingElse(arg1, arg2);
                    return iA1;
                case 17:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.K;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 21:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$t) self).anythingElse(arg1, arg2);
                    return iA1;
                case 22:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
            }
        }
    }
}
