package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$e) */
public final class HtmlTreeBuilderState$e {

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
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
        return iA1;
    }

    /** handleMissingTr(Lorg/jsoup/parser/i;Lorg/jsoup/parser/m;)Z */
    public static int handleMissingTr(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tr";
                    i0 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) arg2).f(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o1 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o2 = "template";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    block = 13; continue;
                case 3:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.x;
                    i2 = api.k9.StringUtil.d(o1, o2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).p();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InCell;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).T();
                    block = 13; continue;
                case 5:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$y.F;
                    i0 = api.k9.StringUtil.d(o1, o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$e) self).handleMissingTr(arg1, arg2);
                    return iA1;
                case 7:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$e) self).anythingElse(arg1, arg2);
                    return iA1;
                case 8:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 23; continue; }
                case 9:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o1 = "tr";
                    i2 = ((api.java.lang.String) o0).$equals(o1);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 14; continue; }
                case 10:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 12:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).p();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InTableBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                case 13:
                    iA1 = 1;
                    return iA1;
                case 14:
                    o2 = "table";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$e) self).handleMissingTr(arg1, arg2);
                    return iA1;
                case 16:
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState$y.u;
                    i2 = api.k9.StringUtil.d(o0, o2);
                    if (i2 == 0) { block = 20; continue; }
                case 17:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 19:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o1);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 20:
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.G;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 22:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$e) self).anythingElse(arg1, arg2);
                    return iA1;
                case 23:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$e) self).anythingElse(arg1, arg2);
                    return iA1;
            }
        }
    }
}
