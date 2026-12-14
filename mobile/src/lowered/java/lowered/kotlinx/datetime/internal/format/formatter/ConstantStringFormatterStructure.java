package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure */
public final class ConstantStringFormatterStructure {
    public String string;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "string";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) self).string = arg1;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = "builder";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) self).string;
        ((api.java.lang.Appendable) arg2).append(arg1);
        return;
    }
}
