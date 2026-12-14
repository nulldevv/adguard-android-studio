package kotlinx.datetime.format;

/** DateTimeFormat.kt */
final class DateTimeFormatKt$allFormatConstants$2 extends kotlin.jvm.internal.r implements t7.a {
    public static final kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2 INSTANCE;

    static {
        kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2 item = new kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2();
        INSTANCE = item;
    }

    public DateTimeFormatKt$allFormatConstants$2() {
        super(0);
    }

    private static final kotlinx.datetime.internal.format.CachedFormatStructure invoke$unwrap(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlin.jvm.internal.p.e((Object) dateTimeFormat, "null cannot be cast to non-null type kotlinx.datetime.format.AbstractDateTimeFormat<*, *>");
        kotlinx.datetime.format.AbstractDateTimeFormat abstractDateTimeFormat = (kotlinx.datetime.format.AbstractDateTimeFormat) dateTimeFormat;
        return abstractDateTimeFormat.getActualFormat();
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        kotlinx.datetime.format.DateTimeComponents$Formats formats = kotlinx.datetime.format.DateTimeComponents$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = formats.getRFC_1123();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat);
        e7.n item = e7.t.a((Object) "dateTimeComponents(DateTimeComponents.Formats.RFC_1123)", (Object) cachedFormatStructure);
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat2 = formats.getISO_DATE_TIME_OFFSET();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure2 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat2);
        e7.n item2 = e7.t.a((Object) "dateTimeComponents(DateTimeComponents.Formats.ISO_DATE_TIME_OFFSET)", (Object) cachedFormatStructure2);
        kotlinx.datetime.LocalDateTime$Formats formats2 = kotlinx.datetime.LocalDateTime$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat3 = formats2.getISO();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure3 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat3);
        e7.n item3 = e7.t.a((Object) "date(LocalDateTime.Formats.ISO)", (Object) cachedFormatStructure3);
        kotlinx.datetime.LocalDate$Formats formats3 = kotlinx.datetime.LocalDate$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat4 = formats3.getISO();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure4 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat4);
        e7.n item4 = e7.t.a((Object) "date(LocalDate.Formats.ISO)", (Object) cachedFormatStructure4);
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat5 = formats3.getISO_BASIC();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure5 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat5);
        e7.n item5 = e7.t.a((Object) "date(LocalDate.Formats.ISO_BASIC)", (Object) cachedFormatStructure5);
        kotlinx.datetime.LocalTime$Formats formats4 = kotlinx.datetime.LocalTime$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat6 = formats4.getISO();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure6 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat6);
        e7.n item6 = e7.t.a((Object) "time(LocalTime.Formats.ISO)", (Object) cachedFormatStructure6);
        kotlinx.datetime.UtcOffset$Formats formats5 = kotlinx.datetime.UtcOffset$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat7 = formats5.getISO();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure7 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat7);
        e7.n item7 = e7.t.a((Object) "offset(UtcOffset.Formats.ISO)", (Object) cachedFormatStructure7);
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat8 = formats5.getISO_BASIC();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure8 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat8);
        e7.n item8 = e7.t.a((Object) "offset(UtcOffset.Formats.ISO_BASIC)", (Object) cachedFormatStructure8);
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat9 = formats5.getFOUR_DIGITS();
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure9 = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.invoke$unwrap(dateTimeFormat9);
        e7.n item9 = e7.t.a((Object) "offset(UtcOffset.Formats.FOUR_DIGITS)", (Object) cachedFormatStructure9);
        e7.n[] array = new e7.n[] {item, item2, item3, item4, item5, item6, item7, item8, item9};
        return f7.q.p((Object[]) array);
    }
}
