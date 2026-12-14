package kotlinx.datetime.format;

/** LocalDateFormat.kt */
final class LocalDateFormatKt$toKotlinCode$2 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2 INSTANCE;

    static {
        kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2 item = new kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2();
        INSTANCE = item;
    }

    public LocalDateFormatKt$toKotlinCode$2() {
        super(1, kotlinx.datetime.internal.ToKotlinCodeKt.class, "toKotlinCode", "toKotlinCode(Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.invoke(text);
        return text2;
    }

    public final String invoke(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return kotlinx.datetime.internal.ToKotlinCodeKt.toKotlinCode(p0);
    }
}
