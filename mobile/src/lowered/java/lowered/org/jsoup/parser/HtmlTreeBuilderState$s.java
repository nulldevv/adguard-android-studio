package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$s) */
public final class HtmlTreeBuilderState$s {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2, o0);
        return;
    }

    /** anythingElse(Lorg/jsoup/parser/i;Lorg/jsoup/parser/m;)Z */
    public static int anythingElse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "head";
        ((api.org.jsoup.parser.TreeBuilder) arg2).g(o0);
        iA1 = ((api.org.jsoup.parser.TreeBuilder) arg2).f(arg1);
        return iA1;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.org.jsoup.parser.HtmlTreeBuilderState.access$100(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    return i1;
                case 2:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$p.a;
                    o2 = ((api.org.jsoup.parser.Token) arg1).a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i1) { block = 32; continue; }
                case 3:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 31; continue; }
                case 4:
                    i2 = 3;
                    o4 = "head";
                    if (i0 == i2) { block = 12; continue; }
                case 5:
                    i2 = 4;
                    if (i0 == i2) { block = 7; continue; }
                case 6:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$s) self).anythingElse(arg1, arg2);
                    return iA1;
                case 7:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i2 = ((api.java.lang.String) o0).$equals(o4);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.AfterHead;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 33; continue;
                case 9:
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.c;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$s) self).anythingElse(arg1, arg2);
                    return iA1;
                case 11:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 12:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o2 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o5 = "html";
                    i5 = ((api.java.lang.String) o2).$equals(o5);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState) o0).process(arg1, arg2);
                    return iA1;
                case 14:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.a;
                    i5 = api.k9.StringUtil.d(o2, o5);
                    if (i5 == 0) { block = 18; continue; }
                case 15:
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Q(o0);
                    o0 = "base";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 == 0) { block = 33; continue; }
                case 16:
                    o0 = "href";
                    i0 = ((api.l9.Node) arg1).p(o0);
                    if (i0 == 0) { block = 33; continue; }
                case 17:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f0(arg1);
                    block = 33; continue;
                case 18:
                    o5 = "meta";
                    i5 = ((api.java.lang.String) o2).$equals(o5);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Q(o0);
                    block = 33; continue;
                case 20:
                    o5 = "title";
                    i5 = ((api.java.lang.String) o2).$equals(o5);
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    api.org.jsoup.parser.HtmlTreeBuilderState.access$200(o0, arg2);
                    block = 33; continue;
                case 22:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.b;
                    i5 = api.k9.StringUtil.d(o2, o5);
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    api.org.jsoup.parser.HtmlTreeBuilderState.access$300(o0, arg2);
                    block = 33; continue;
                case 24:
                    o5 = "noscript";
                    i5 = ((api.java.lang.String) o2).$equals(o5);
                    if (i5 == 0) { block = 26; continue; }
                case 25:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InHeadNoscript;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 33; continue;
                case 26:
                    o5 = "script";
                    i5 = ((api.java.lang.String) o2).$equals(o5);
                    if (i5 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).c;
                    o2 = api.org.jsoup.parser.TokeniserState.ScriptData;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).e0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.Text;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    block = 33; continue;
                case 28:
                    i0 = ((api.java.lang.String) o2).$equals(o4);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 30:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$s) self).anythingElse(arg1, arg2);
                    return iA1;
                case 31:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 32:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                case 33:
                    return i1;
            }
        }
    }
}
