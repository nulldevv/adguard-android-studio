package lowered.kotlinx.datetime.internal.format.formatter;

/** FormatterOperation.kt (kotlinx.datetime.internal.format.formatter.StringFormatterStructure) */
public final class StringFormatterStructure {
    /** Lkotlin/jvm/functions/Function1; */
    public Object string;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object string) throws Throwable {
        Object o0 = null;
        o0 = "string";
        api.kotlin.jvm.internal.Intrinsics.f(string, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure) self).string = string;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object oA3 = null;
        oA3 = "builder";
        api.kotlin.jvm.internal.Intrinsics.f(builder, oA3);
        oA3 = ((api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure) self).string;
        obj = ((api.kotlin.jvm.functions.Function1) oA3).invoke(obj);
        obj = bridge.Runtime.cast(obj, api.java.lang.CharSequence.class);
        ((api.java.lang.Appendable) builder).append(obj);
        return;
    }
}
