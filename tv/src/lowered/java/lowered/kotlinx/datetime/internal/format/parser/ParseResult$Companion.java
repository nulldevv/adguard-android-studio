package lowered.kotlinx.datetime.internal.format.parser;

/** ParseResult.kt (kotlinx.datetime.internal.format.parser.ParseResult$Companion) */
public final class ParseResult$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) self).$init();
        return;
    }

    /** Error-Rg3Co2E(ILB6/a;)Ljava/lang/Object; */
    public static Object Error(Object self, int position, Object message) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.f(message, o0);
        o0 = api.kotlinx.datetime.internal.format.parser.ParseError.$allocate();
        ((api.kotlinx.datetime.internal.format.parser.ParseError) o0).$init(position, message);
        oA1 = api.kotlinx.datetime.internal.format.parser.ParseResult.access$constructor$u002dimpl(o0);
        return oA1;
    }

    /** Ok-Qi1bsqg(I)Ljava/lang/Object; */
    public static Object Ok$u002dQi1bsqg(Object self, int indexOfNextUnparsed) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(indexOfNextUnparsed);
        oA1 = api.kotlinx.datetime.internal.format.parser.ParseResult.access$constructor$u002dimpl(oA1);
        return oA1;
    }
}
