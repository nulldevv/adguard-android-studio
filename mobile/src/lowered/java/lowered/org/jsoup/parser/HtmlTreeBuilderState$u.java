package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$u) */
public final class HtmlTreeBuilderState$u {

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
        int i0 = 0, iA1 = 0;
        o0 = "body";
        ((api.org.jsoup.parser.TreeBuilder) arg2).h(o0);
        i0 = 1;
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r(i0);
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
        return iA1;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    block = 23; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    block = 23; continue;
                case 4:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 23; continue;
                case 6:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 18; continue; }
                case 7:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o2 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o3 = "html";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 9:
                    o3 = "body";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).r(i1);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 23; continue;
                case 11:
                    o3 = "frameset";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InFrameset;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 23; continue;
                case 13:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.g;
                    i0 = api.k9.StringUtil.d(o2, o0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).A();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).o0(o0);
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).s0(o0);
                    block = 23; continue;
                case 15:
                    o0 = "head";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 17:
                    ((api.org.jsoup.parser.HtmlTreeBuilderState$u) self).anythingElse(arg1, arg2);
                    block = 23; continue;
                case 18:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 22; continue; }
                case 19:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.d;
                    i0 = api.k9.StringUtil.d(o0, o2);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    ((api.org.jsoup.parser.HtmlTreeBuilderState$u) self).anythingElse(arg1, arg2);
                    block = 23; continue;
                case 21:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i1;
                case 22:
                    ((api.org.jsoup.parser.HtmlTreeBuilderState$u) self).anythingElse(arg1, arg2);
                case 23:
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
