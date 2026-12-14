package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.SignParser */
public final class SignParser {
    /** Lkotlin/jvm/functions/Function2; */
    public Object isNegativeSetter;
    public String whatThisExpects;
    public boolean withPlusSign;

    /** <init>(Lkotlin/jvm/functions/Function2;ZLjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "isNegativeSetter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "whatThisExpects";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter = arg1;
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).withPlusSign = arg2;
        ((api.kotlinx.datetime.internal.format.parser.SignParser) self).whatThisExpects = arg3;
        return;
    }

    /** access$getWhatThisExpects$p(Lkotlinx/datetime/internal/format/parser/SignParser;)Ljava/lang/String; */
    public static Object access$getWhatThisExpects$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.parser.SignParser) arg1).whatThisExpects;
        return arg1;
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume$u002dFANa98k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                    if (arg3 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg3);
                    return arg1;
                case 2:
                    iA2 = ((api.java.lang.CharSequence) arg2).charAt(arg3);
                    i0 = 45;
                    if (iA2 != i0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter;
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(arg1, o0);
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg3 = arg3 + 1;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg3);
                    return arg1;
                case 4:
                    i0 = 43;
                    if (iA2 != i0) { block = 7; continue; }
                case 5:
                    i0 = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).withPlusSign;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.SignParser) self).isNegativeSetter;
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(arg1, o0);
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg3 = arg3 + 1;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg3);
                    return arg1;
                case 7:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o0 = api.kotlinx.datetime.internal.format.parser.SignParser$consume$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.SignParser$consume$1) o0).$init(self, iA2);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Error$u002dRg3Co2E(arg3, o0);
                    return arg1;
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
