package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$x) */
public final class HtmlTreeBuilderState$x {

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
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o0 = ((api.l9.Element) o0).v0();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.C;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).z0(i0);
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).z0(i0);
                    block = 3; continue;
                case 2:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                case 3:
                    return iA1;
            }
        }
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).g();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).g0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).e0();
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTableText;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    return i1;
                case 4:
                    i0 = ((api.org.jsoup.parser.Token) arg1).i();
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 6:
                    i0 = ((api.org.jsoup.parser.Token) arg1).l();
                    o3 = "table";
                    if (i0 == 0) { block = 32; continue; }
                case 7:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o4 = ((api.org.jsoup.parser.Token$i) o0).D();
                    o5 = "caption";
                    i5 = ((api.java.lang.String) o4).$equals(o5);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).o();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).T();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InCaption;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 30; continue;
                case 9:
                    o5 = "colgroup";
                    i6 = ((api.java.lang.String) o4).$equals(o5);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).o();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InColumnGroup;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 30; continue;
                case 11:
                    o6 = "col";
                    i6 = ((api.java.lang.String) o4).$equals(o6);
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).h(o5);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 13:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.u;
                    i5 = api.k9.StringUtil.d(o4, o5);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).o();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InTableBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 30; continue;
                case 15:
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.v;
                    i5 = api.k9.StringUtil.d(o4, o5);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o0 = "tbody";
                    ((api.org.jsoup.parser.TreeBuilder) arg2).h(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 17:
                    i5 = ((api.java.lang.String) o4).$equals(o3);
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    i0 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o3);
                    if (i0 == 0) { block = 30; continue; }
                case 19:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
                case 20:
                    o3 = api.org.jsoup.parser.HtmlTreeBuilderState$y.w;
                    i3 = api.k9.StringUtil.d(o4, o3);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 22:
                    o3 = "input";
                    i3 = ((api.java.lang.String) o4).$equals(o3);
                    if (i3 == 0) { block = 26; continue; }
                case 23:
                    o2 = ((api.org.jsoup.parser.Token$i) o0).j;
                    o3 = "type";
                    o2 = ((api.l9.Attributes) o2).o(o3);
                    o3 = "hidden";
                    i2 = ((api.java.lang.String) o2).equalsIgnoreCase(o3);
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$x) self).anythingElse(arg1, arg2);
                    return iA1;
                case 25:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Q(o0);
                    block = 30; continue;
                case 26:
                    o3 = "form";
                    i3 = ((api.java.lang.String) o4).$equals(o3);
                    if (i3 == 0) { block = 31; continue; }
                case 27:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).y();
                    if (arg1 == null) { block = 29; continue; }
                case 28:
                    return i2;
                case 29:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).R(o0, i2);
                case 30:
                    return i1;
                case 31:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$x) self).anythingElse(arg1, arg2);
                    return iA1;
                case 32:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 40; continue; }
                case 33:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i4 = ((api.java.lang.String) o0).$equals(o3);
                    if (i4 == 0) { block = 37; continue; }
                case 34:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).L(o0);
                    if (iA1 != 0) { block = 36; continue; }
                case 35:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 36:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o3);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).x0();
                    return i1;
                case 37:
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.B;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 39:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$x) self).anythingElse(arg1, arg2);
                    return iA1;
                case 40:
                    i0 = ((api.org.jsoup.parser.Token) arg1).j();
                    if (i0 == 0) { block = 44; continue; }
                case 41:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    o0 = "html";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 43; continue; }
                case 42:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 43:
                    return i1;
                case 44:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$x) self).anythingElse(arg1, arg2);
                    return iA1;
            }
        }
    }
}
