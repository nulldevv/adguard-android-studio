package lowered.m9;

/** Evaluator.java (m9.d$C) */
public final class Evaluator$C {

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.m9.Evaluator$o) self).$init(arg1, arg2);
        return;
    }

    /** b(Ll9/h;Ll9/h;)I */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.Element) arg2).y0();
                    arg1 = ((api.l9.Element) arg1).c0();
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.l9.Element) o1).H0();
                    o3 = ((api.l9.Element) arg2).H0();
                    i2 = ((api.org.jsoup.parser.Tag) o2).$equals(o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    if (o1 != arg2) { block = 1; continue; }
                case 5:
                    return i0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = "nth-of-type";
        return o0;
    }
}
