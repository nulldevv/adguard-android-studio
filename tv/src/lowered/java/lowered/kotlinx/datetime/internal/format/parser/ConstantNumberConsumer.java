package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.ConstantNumberConsumer */
public final class ConstantNumberConsumer {
    public String expected;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        o0 = "expected";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = ((api.java.lang.String) arg1).length();
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "the predefined string ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        i2 = 0;
        o2 = null;
        ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o0, o1, o2);
        ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected = arg1;
        return;
    }

    /** consume(Ljava/lang/Object;Ljava/lang/CharSequence;II)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object consume(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "input";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = ((api.java.lang.CharSequence) arg2).subSequence(arg3, arg4);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$WrongConstant.$allocate();
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected;
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$WrongConstant) arg1).$init(arg2);
                case 3:
                    return arg1;
            }
        }
    }
}
