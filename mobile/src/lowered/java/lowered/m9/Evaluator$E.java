package lowered.m9;

/** Evaluator.java (m9.d$E) */
public final class Evaluator$E {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.m9.Evaluator) self).$init();
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.Element) arg2).y0();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = (arg1 instanceof api.l9.Document ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg1 = ((api.l9.Element) arg1).c0();
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                    i1 = i0;
                case 4:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    o2 = ((api.l9.Element) o2).H0();
                    o3 = ((api.l9.Element) arg2).H0();
                    i2 = ((api.org.jsoup.parser.Tag) o2).$equals(o3);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 7:
                    iA1 = 1;
                    if (i1 != iA1) { block = 9; continue; }
                case 8:
                    i0 = iA1;
                case 9:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ":only-of-type";
        return o0;
    }
}
