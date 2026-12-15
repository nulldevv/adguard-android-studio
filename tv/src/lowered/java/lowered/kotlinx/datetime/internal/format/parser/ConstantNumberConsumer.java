package lowered.kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt (kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) */
public final class ConstantNumberConsumer {
    public String expected;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object expected) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        o0 = "expected";
        api.kotlin.jvm.internal.Intrinsics.f(expected, o0);
        i0 = ((api.java.lang.String) expected).length();
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "the predefined string ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(expected);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        i2 = 0;
        o2 = null;
        ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o0, o1, o2);
        ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected = expected;
        return;
    }

    /** consume(Ljava/lang/Object;Ljava/lang/CharSequence;II)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object consume(Object self, Object storage, Object input, int start, int end) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    storage = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, storage);
                    storage = ((api.java.lang.CharSequence) input).subSequence(start, end);
                    storage = ((api.java.lang.Object) storage).$toString();
                    input = ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(storage, input);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    storage = null;
                    block = 3; continue;
                case 2:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$WrongConstant.$allocate();
                    input = ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) self).expected;
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$WrongConstant) storage).$init(input);
                case 3:
                    return storage;
            }
        }
    }
}
