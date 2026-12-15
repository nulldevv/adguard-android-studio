package lowered.kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt (kotlinx.datetime.internal.format.parser.SignParser) */
public final class SignParser {
    /** Lkotlin/jvm/functions/Function2; */
    public Object isNegativeSetter;
    public String whatThisExpects;
    public boolean withPlusSign;

    /** <init>(Lkotlin/jvm/functions/Function2;ZLjava/lang/String;)V */
    public static void initialize(Object self, Object isNegativeSetter, int withPlusSign, Object whatThisExpects) throws Throwable {
        Object o0 = null;
        o0 = "isNegativeSetter";
        api.kotlin.jvm.internal.Intrinsics.f(isNegativeSetter, o0);
        o0 = "whatThisExpects";
        api.kotlin.jvm.internal.Intrinsics.f(whatThisExpects, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter = isNegativeSetter;
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).withPlusSign = withPlusSign;
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).whatThisExpects = whatThisExpects;
        return;
    }

    /** access$getWhatThisExpects$p(Lkotlinx/datetime/internal/format/parser/SignParser;)Ljava/lang/String; */
    public static Object access$getWhatThisExpects$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.parser.SignParser) arg1).whatThisExpects;
        return arg1;
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume(Object self, Object storage, Object input, int startIndex) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, o0);
                    i0 = ((api.java.lang.CharSequence) input).length();
                    if (startIndex < i0) { block = 2; continue; }
                case 1:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Ok$u002dQi1bsqg(startIndex);
                    return storage;
                case 2:
                    iA2 = ((api.java.lang.CharSequence) input).charAt(startIndex);
                    i0 = 45;
                    if (iA2 != i0) { block = 4; continue; }
                case 3:
                    input = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter;
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.kotlin.jvm.functions.Function2) input).invoke(storage, o0);
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    startIndex = startIndex + 1;
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Ok$u002dQi1bsqg(startIndex);
                    return storage;
                case 4:
                    i0 = 43;
                    if (iA2 != i0) { block = 7; continue; }
                case 5:
                    i0 = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).withPlusSign;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    input = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter;
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.kotlin.jvm.functions.Function2) input).invoke(storage, o0);
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    startIndex = startIndex + 1;
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Ok$u002dQi1bsqg(startIndex);
                    return storage;
                case 7:
                    storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o0 = api.kotlinx.datetime.internal.format.parser.SignParser$consume$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.SignParser$consume$1) o0).$init(self, iA2);
                    storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Error(startIndex, o0);
                    return storage;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).whatThisExpects;
        return o0;
    }
}
