package kotlinx.datetime;

/** UtcOffsetJvm.kt */
final class UtcOffsetJvmKt$isoFormat$2 extends kotlin.jvm.internal.r implements t7.a {
    public static final kotlinx.datetime.UtcOffsetJvmKt$isoFormat$2 INSTANCE;

    static {
        kotlinx.datetime.UtcOffsetJvmKt$isoFormat$2 item = new kotlinx.datetime.UtcOffsetJvmKt$isoFormat$2();
        INSTANCE = item;
    }

    public UtcOffsetJvmKt$isoFormat$2() {
        super(0);
    }

    public Object invoke() {
        java.time.format.DateTimeFormatter dateTimeFormatter = this.invokeTyped();
        return dateTimeFormatter;
    }

    public final java.time.format.DateTimeFormatter invokeTyped() {
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder = new java.time.format.DateTimeFormatterBuilder();
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder2 = dateTimeFormatterBuilder.parseCaseInsensitive();
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder3 = dateTimeFormatterBuilder2.appendOffsetId();
        return dateTimeFormatterBuilder3.toFormatter();
    }
}
