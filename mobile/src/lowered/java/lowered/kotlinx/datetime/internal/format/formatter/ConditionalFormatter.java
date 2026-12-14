package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.ConditionalFormatter */
public final class ConditionalFormatter {
    /** Ljava/util/List; */
    public Object formatters;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "formatters";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.ConditionalFormatter) self).formatters = arg1;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.formatter.ConditionalFormatter) self).formatters;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.functions.Function1.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.formatter.FormatterStructure.class);
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(arg1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.kotlinx.datetime.internal.format.formatter.FormatterStructure) o1).format(arg1, arg2, arg3);
                case 4:
                    return;
            }
        }
    }
}
