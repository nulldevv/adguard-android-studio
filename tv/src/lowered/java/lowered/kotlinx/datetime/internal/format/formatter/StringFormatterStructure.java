package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.StringFormatterStructure */
public final class StringFormatterStructure {
    /** Lkotlin/jvm/functions/Function1; */
    public Object string;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "string";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure) self).string = arg1;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        oA3 = "builder";
        api.kotlin.jvm.internal.p.f(arg2, oA3);
        oA3 = ((api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure) self).string;
        arg1 = ((api.kotlin.jvm.functions.Function1) oA3).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
        ((api.java.lang.Appendable) arg2).append(arg1);
        return;
    }
}
