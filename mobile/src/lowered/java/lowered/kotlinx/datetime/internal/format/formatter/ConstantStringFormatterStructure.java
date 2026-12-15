package lowered.kotlinx.datetime.internal.format.formatter;

/** FormatterOperation.kt (kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) */
public final class ConstantStringFormatterStructure {
    public String string;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object string) throws Throwable {
        Object o0 = null;
        o0 = "string";
        api.kotlin.jvm.internal.Intrinsics.g(string, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) self).string = string;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        obj = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, obj);
        obj = ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) self).string;
        ((api.java.lang.Appendable) builder).append(obj);
        return;
    }
}
