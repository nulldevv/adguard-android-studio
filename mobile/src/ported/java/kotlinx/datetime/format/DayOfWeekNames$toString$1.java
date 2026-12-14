package kotlinx.datetime.format;

/** LocalDateFormat.kt */
final class DayOfWeekNames$toString$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.DayOfWeekNames$toString$1 INSTANCE;

    static {
        kotlinx.datetime.format.DayOfWeekNames$toString$1 item = new kotlinx.datetime.format.DayOfWeekNames$toString$1();
        INSTANCE = item;
    }

    public DayOfWeekNames$toString$1() {
        super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.invoke(text);
        return text2;
    }

    public final String invoke(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return p0.toString();
    }
}
