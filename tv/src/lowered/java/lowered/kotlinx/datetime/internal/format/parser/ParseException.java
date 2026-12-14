package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.ParseException */
public final class ParseException {

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "errors";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.kotlinx.datetime.internal.format.parser.ParserKt.access$formatError(arg1);
        ((api.java.lang.Exception) self).$init(arg1);
        return;
    }
}
