package lowered.kotlinx.datetime.format;

/** DateTimeFormat.kt (kotlinx.datetime.format.DateTimeFormat) */
public abstract class DateTimeFormat {
    /** Lkotlinx/datetime/format/DateTimeFormat$Companion; */
    public static Object Companion;

    /** format(Ljava/lang/Object;)Ljava/lang/String; */
    public abstract String format(Object value);

    /** formatTo(Ljava/lang/Appendable;Ljava/lang/Object;)Ljava/lang/Appendable; */
    public abstract Object formatTo(Object appendable, Object value);

    /** parse(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public abstract Object parse(Object input);

    /** parseOrNull(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public abstract Object parseOrNull(Object input);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeFormat$Companion.$$INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormat.Companion = o0;
        return;
    }
}
