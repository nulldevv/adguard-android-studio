package kotlinx.datetime.format;

/** Unicode.kt */
final class UnicodeKt$byUnicodePattern$rec$3 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlinx.datetime.format.UnicodeFormat $format;

    public UnicodeKt$byUnicodePattern$rec$3(kotlinx.datetime.format.UnicodeFormat unicodeFormat) {
        super(1);
        this.$format = unicodeFormat;
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder dateTimeFormatBuilder = (kotlinx.datetime.format.DateTimeFormatBuilder) object;
        this.invoke(dateTimeFormatBuilder);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder dateTimeFormatBuilder) {
        kotlin.jvm.internal.p.g((Object) dateTimeFormatBuilder, "$this$alternativeParsing");
        kotlinx.datetime.format.UnicodeFormat unicodeFormat = this.$format;
        kotlinx.datetime.format.UnicodeFormat$OptionalGroup optionalGroup = (kotlinx.datetime.format.UnicodeFormat$OptionalGroup) unicodeFormat;
        kotlinx.datetime.format.UnicodeFormat unicodeFormat2 = optionalGroup.getFormat();
        kotlinx.datetime.format.UnicodeKt.access$byUnicodePattern$rec(dateTimeFormatBuilder, unicodeFormat2);
    }
}
