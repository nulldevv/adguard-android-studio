package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$j) */
public final class HtmlTreeBuilderState$j {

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
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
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
                    block = 37; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.Token) arg1).h();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).b();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).P(arg1);
                    block = 37; continue;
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
                    o3 = "html";
                    o4 = "frameset";
                    if (i0 == 0) { block = 27; continue; }
                case 7:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).e();
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).D();
                    ((api.java.lang.String) o0).$hashCode();
                    i5 = ((api.java.lang.String) o0).$hashCode();
                    i6 = -1;
                    switch (i5) {
                        case -1644953643: block = 18; continue;
                        case 3213227: block = 15; continue;
                        case 97692013: block = 12; continue;
                        case 1192721831: block = 9; continue;
                    }
                case 8:
                    block = 21; continue;
                case 9:
                    o3 = "noframes";
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    i6 = 3;
                    block = 21; continue;
                case 12:
                    o3 = "frame";
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    i6 = 2;
                    block = 21; continue;
                case 15:
                    i0 = ((api.java.lang.String) o0).$equals(o3);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    i6 = i1;
                    block = 21; continue;
                case 18:
                    i0 = ((api.java.lang.String) o0).$equals(o4);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i6 = i2;
                case 21:
                    switch (i6) {
                        case 0: block = 26; continue;
                        case 1: block = 25; continue;
                        case 2: block = 24; continue;
                        case 3: block = 23; continue;
                    }
                case 22:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 23:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InHead;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 24:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Q(arg1);
                    block = 37; continue;
                case 25:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(arg1, o0);
                    return iA1;
                case 26:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(arg1);
                    block = 37; continue;
                case 27:
                    i0 = ((api.org.jsoup.parser.Token) arg1).k();
                    if (i0 == 0) { block = 34; continue; }
                case 28:
                    o0 = ((api.org.jsoup.parser.Token) arg1).d();
                    o0 = ((api.org.jsoup.parser.Token$i) o0).D();
                    i0 = ((api.java.lang.String) o0).$equals(o4);
                    if (i0 == 0) { block = 34; continue; }
                case 29:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o3);
                    if (iA1 == 0) { block = 31; continue; }
                case 30:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
                case 31:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).j0();
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).Z();
                    if (iA1 != 0) { block = 37; continue; }
                case 32:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o4);
                    if (iA1 != 0) { block = 37; continue; }
                case 33:
                    arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.AfterFrameset;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(arg1);
                    block = 37; continue;
                case 34:
                    iA1 = ((api.org.jsoup.parser.Token) arg1).j();
                    if (iA1 == 0) { block = 38; continue; }
                case 35:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    arg1 = ((api.l9.Element) arg1).v0();
                    iA1 = ((api.java.lang.String) arg1).$equals(o3);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                case 37:
                    return i1;
                case 38:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i2;
            }
        }
    }
}
