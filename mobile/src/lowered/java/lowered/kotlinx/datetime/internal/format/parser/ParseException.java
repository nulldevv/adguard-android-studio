package lowered.kotlinx.datetime.internal.format.parser;

/** Parser.kt (kotlinx.datetime.internal.format.parser.ParseException) */
public final class ParseException {

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object errors) throws Throwable {
        Object o0 = null;
        o0 = "errors";
        api.kotlin.jvm.internal.Intrinsics.g(errors, o0);
        errors = api.kotlinx.datetime.internal.format.parser.ParserKt.access$formatError(errors);
        ((api.java.lang.Exception) self).$init(errors);
        return;
    }
}
