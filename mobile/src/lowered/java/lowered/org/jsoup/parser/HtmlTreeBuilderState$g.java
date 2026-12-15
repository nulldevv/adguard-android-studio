package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$g) */
public final class HtmlTreeBuilderState$g {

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
        int iA1 = 0;
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public static int process(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState$p.a;
                    o1 = ((api.org.jsoup.parser.Token) arg1).a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    o2 = "html";
                    o3 = "select";
                    i4 = 0;
                    o4 = null;
                    o5 = "optgroup";
                    o6 = "option";
                    switch (i0) {
                        case 1: block = 55; continue;
                        case 2: block = 54; continue;
                        case 3: block = 33; continue;
                        case 4: block = 7; continue;
                        case 5: block = 4; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$g) self).anythingElse(arg1, arg2);
                    return iA1;
                case 2:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o2);
                    if (iA1 != 0) { block = 56; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 56; continue;
                case 4:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    o0 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    o2 = api.org.jsoup.parser.HtmlTreeBuilderState.access$400();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i4;
                case 6:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(arg1);
                    block = 56; continue;
                case 7:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    ((api.java.lang.String) o0).$hashCode();
                    i2 = ((api.java.lang.String) o0).$hashCode();
                    i7 = -1;
                    switch (i2) {
                        case -1010136971: block = 15; continue;
                        case -906021636: block = 12; continue;
                        case -80773204: block = 9; continue;
                    }
                case 8:
                    block = 18; continue;
                case 9:
                    i2 = ((api.java.lang.String) o0).$equals(o5);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    i7 = 2;
                    block = 18; continue;
                case 12:
                    i2 = ((api.java.lang.String) o0).$equals(o3);
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    block = 18; continue;
                case 14:
                    i7 = i1;
                    block = 18; continue;
                case 15:
                    i2 = ((api.java.lang.String) o0).$equals(o6);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i7 = i4;
                case 18:
                    switch (i7) {
                        case 0: block = 30; continue;
                        case 1: block = 27; continue;
                        case 2: block = 20; continue;
                    }
                case 19:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$g) self).anythingElse(arg1, arg2);
                    return iA1;
                case 20:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o6);
                    if (iA1 == 0) { block = 24; continue; }
                case 21:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).k(arg1);
                    if (arg1 == null) { block = 24; continue; }
                case 22:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).k(arg1);
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o5);
                    if (iA1 == 0) { block = 24; continue; }
                case 23:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o6);
                case 24:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o5);
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    block = 56; continue;
                case 26:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 56; continue;
                case 27:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).I(o0);
                    if (iA1 != 0) { block = 29; continue; }
                case 28:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i4;
                case 29:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).l0(o0);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).x0();
                    block = 56; continue;
                case 30:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o6);
                    if (iA1 == 0) { block = 32; continue; }
                case 31:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    block = 56; continue;
                case 32:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    block = 56; continue;
                case 33:
                    o0 = ((api.org.jsoup.parser.Token) arg1).e();
                    o7 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i2 = ((api.java.lang.String) o7).$equals(o2);
                    if (i2 == 0) { block = 35; continue; }
                case 34:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(o0, arg1);
                    return iA1;
                case 35:
                    i2 = ((api.java.lang.String) o7).$equals(o6);
                    if (i2 == 0) { block = 39; continue; }
                case 36:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o6);
                    if (iA1 == 0) { block = 38; continue; }
                case 37:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o6);
                case 38:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    block = 56; continue;
                case 39:
                    i2 = ((api.java.lang.String) o7).$equals(o5);
                    if (i2 == 0) { block = 45; continue; }
                case 40:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o6);
                    if (iA1 == 0) { block = 42; continue; }
                case 41:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o6);
                case 42:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o5);
                    if (iA1 == 0) { block = 44; continue; }
                case 43:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o5);
                case 44:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(o0);
                    block = 56; continue;
                case 45:
                    i1 = ((api.java.lang.String) o7).$equals(o3);
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = ((api.org.jsoup.parser.TreeBuilder) arg2).g(o3);
                    return iA1;
                case 47:
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState$y.H;
                    i1 = api.k9.StringUtil.d(o7, o1);
                    if (i1 == 0) { block = 51; continue; }
                case 48:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).I(o3);
                    if (iA1 != 0) { block = 50; continue; }
                case 49:
                    return i4;
                case 50:
                    ((api.org.jsoup.parser.TreeBuilder) arg2).g(o3);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(o0);
                    return iA1;
                case 51:
                    o0 = "script";
                    i0 = ((api.java.lang.String) o7).$equals(o0);
                    if (i0 == 0) { block = 53; continue; }
                case 52:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 53:
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState$g) self).anythingElse(arg1, arg2);
                    return iA1;
                case 54:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i4;
                case 55:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                case 56:
                    return i1;
            }
        }
    }
}
