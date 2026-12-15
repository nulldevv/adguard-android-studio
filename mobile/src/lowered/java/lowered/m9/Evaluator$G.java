package lowered.m9;

/** Evaluator.java (m9.d$G) */
public final class Evaluator$G {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.m9.Evaluator) self).$init();
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = (arg2 instanceof api.l9.PseudoTextElement ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = ((api.l9.Element) arg2).K0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.l9.TextNode.class);
                    o1 = api.l9.PseudoTextElement.$allocate();
                    o2 = ((api.l9.Element) arg2).I0();
                    o2 = api.org.jsoup.parser.Tag.n(o2);
                    o3 = ((api.l9.Element) arg2).f();
                    o4 = ((api.l9.Element) arg2).e();
                    ((api.l9.PseudoTextElement) o1).$init(o2, o3, o4);
                    ((api.l9.Node) o0).J(o1);
                    ((api.l9.Element) o1).T(o0);
                    block = 3; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ":matchText";
        return o0;
    }
}
