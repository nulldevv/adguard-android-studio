package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.UnconditionalModification */
public final class UnconditionalModification {
    /** Lkotlin/jvm/functions/Function1; */
    public Object operation;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "operation";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.UnconditionalModification) self).operation = arg1;
        return;
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume$u002dFANa98k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = ((api.kotlinx.datetime.internal.format.parser.UnconditionalModification) self).operation;
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
        arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg3);
        return arg1;
    }
}
