package lowered.m9;

/** Evaluator.java (m9.d$B) */
public final class Evaluator$B {

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.m9.Evaluator$o) self).$init(arg1, arg2);
        return;
    }

    /** b(Ll9/h;Ll9/h;)I */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.Element) arg2).y0();
                    arg1 = ((api.l9.Element) arg1).c0();
                    i0 = ((api.l9.Element) arg2).h0();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.AbstractCollection) arg1).size();
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.AbstractList) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    o2 = ((api.l9.Element) o2).H0();
                    o3 = ((api.l9.Element) arg2).H0();
                    i2 = ((api.org.jsoup.parser.Tag) o2).$equals(o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = "nth-last-of-type";
        return o0;
    }
}
