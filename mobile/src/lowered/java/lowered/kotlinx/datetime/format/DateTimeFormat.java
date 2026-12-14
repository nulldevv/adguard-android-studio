package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DateTimeFormat */
public abstract class DateTimeFormat {
    /** Lkotlinx/datetime/format/DateTimeFormat$Companion; */
    public static Object Companion;

    /** format(Ljava/lang/Object;)Ljava/lang/String; */
    public abstract String format(Object arg1);

    /** formatTo(Ljava/lang/Appendable;Ljava/lang/Object;)Ljava/lang/Appendable; */
    public abstract Object formatTo(Object arg1, Object arg2);

    /** parse(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public abstract Object parse(Object arg1);

    /** parseOrNull(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public abstract Object parseOrNull(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeFormat$Companion.$$INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormat.Companion = o0;
        return;
    }
}
