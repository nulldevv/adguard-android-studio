package lowered.kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt (kotlinx.datetime.internal.format.parser.UnconditionalModification) */
public final class UnconditionalModification {
    /** Lkotlin/jvm/functions/Function1; */
    public Object operation;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object operation) throws Throwable {
        Object o0 = null;
        o0 = "operation";
        api.kotlin.jvm.internal.Intrinsics.f(operation, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.UnconditionalModification) self).operation = operation;
        return;
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume(Object self, Object storage, Object input, int startIndex) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.f(input, o0);
        input = ((api.kotlinx.datetime.internal.format.parser.UnconditionalModification) self).operation;
        ((api.kotlin.jvm.functions.Function1) input).invoke(storage);
        storage = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
        storage = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) storage).Ok$u002dQi1bsqg(startIndex);
        return storage;
    }
}
