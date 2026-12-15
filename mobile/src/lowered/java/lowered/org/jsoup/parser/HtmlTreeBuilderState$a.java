package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c$a) */
public final class HtmlTreeBuilderState$a {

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
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token) arg1).a;
                    o1 = api.org.jsoup.parser.Token$j.Character;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    o0 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilderState.access$400();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    return i3;
                case 3:
                    arg2 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).B();
                    arg1 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    ((api.java.util.List) arg2).add(arg1);
                    return i2;
                case 4:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).B();
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).B();
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i4 = api.org.jsoup.parser.HtmlTreeBuilderState.access$500(o1);
                    if (i4 != 0) { block = 11; continue; }
                case 8:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).q(self);
                    o4 = ((api.org.jsoup.parser.TreeBuilder) arg2).a();
                    o4 = ((api.l9.Element) o4).v0();
                    o5 = api.org.jsoup.parser.HtmlTreeBuilderState$y.C;
                    i4 = api.k9.StringUtil.d(o4, o5);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).z0(i2);
                    o4 = api.org.jsoup.parser.Token$c.$allocate();
                    ((api.org.jsoup.parser.Token$c) o4).$init();
                    o1 = ((api.org.jsoup.parser.Token$c) o4).p(o1);
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(o1, o4);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).z0(i3);
                    block = 6; continue;
                case 10:
                    o4 = api.org.jsoup.parser.Token$c.$allocate();
                    ((api.org.jsoup.parser.Token$c) o4).$init();
                    o1 = ((api.org.jsoup.parser.Token$c) o4).p(o1);
                    o4 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).n0(o1, o4);
                    block = 6; continue;
                case 11:
                    o4 = api.org.jsoup.parser.Token$c.$allocate();
                    ((api.org.jsoup.parser.Token$c) o4).$init();
                    o1 = ((api.org.jsoup.parser.Token$c) o4).p(o1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).O(o1);
                    block = 6; continue;
                case 12:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).g0();
                case 13:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).i0();
                    ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
                    iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).f(arg1);
                    return iA1;
            }
        }
    }
}
