package kotlinx.datetime;

/** UtcOffsetJvm.kt */
final class UtcOffsetJvmKt$isoBasicFormat$2 extends kotlin.jvm.internal.r implements B6.a {
    public static final kotlinx.datetime.UtcOffsetJvmKt$isoBasicFormat$2 INSTANCE;

    static {
        kotlinx.datetime.UtcOffsetJvmKt$isoBasicFormat$2 item = new kotlinx.datetime.UtcOffsetJvmKt$isoBasicFormat$2();
        INSTANCE = item;
    }

    public UtcOffsetJvmKt$isoBasicFormat$2() {
        super(0);
    }

    public Object invoke() {
        java.time.format.DateTimeFormatter dateTimeFormatter = this.invokeTyped();
        return dateTimeFormatter;
    }

    public final java.time.format.DateTimeFormatter invokeTyped() {
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder = new java.time.format.DateTimeFormatterBuilder();
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder2 = dateTimeFormatterBuilder.parseCaseInsensitive();
        java.time.format.DateTimeFormatterBuilder dateTimeFormatterBuilder3 = dateTimeFormatterBuilder2.appendOffset("+HHmmss", "Z");
        return dateTimeFormatterBuilder3.toFormatter();
    }
}
