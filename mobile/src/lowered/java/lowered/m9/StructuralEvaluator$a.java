package lowered.m9;

/** StructuralEvaluator.java (m9.j$a) */
public final class StructuralEvaluator$a {

    /** <init>(Lm9/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.m9.StructuralEvaluator) self).$init();
        ((api.m9.StructuralEvaluator) self).a = arg1;
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.Element) arg2).j0();
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    if (o0 == arg2) { block = 1; continue; }
                case 3:
                    o1 = ((api.m9.StructuralEvaluator) self).a;
                    i0 = ((api.m9.Evaluator) o1).a(arg2, o0);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.StructuralEvaluator) self).a;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = ":has(%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }
}
