package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public final class LocalDateTimeFormatKt {
    private static final m6.g ISO_DATETIME$delegate;
    private static final kotlinx.datetime.format.IncompleteLocalDateTime emptyIncompleteLocalDateTime;

    private LocalDateTimeFormatKt() {}

    static {
        kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2 item = kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2.INSTANCE;
        m6.g item2 = m6.h.a((B6.a) item);
        ISO_DATETIME$delegate = item2;
        kotlinx.datetime.format.IncompleteLocalDateTime incompleteLocalDateTime = new kotlinx.datetime.format.IncompleteLocalDateTime((kotlinx.datetime.format.IncompleteLocalDate) null, (kotlinx.datetime.format.IncompleteLocalTime) null, 3, (kotlin.jvm.internal.h) null);
        emptyIncompleteLocalDateTime = incompleteLocalDateTime;
    }

    public static final kotlinx.datetime.format.IncompleteLocalDateTime access$getEmptyIncompleteLocalDateTime$p() {
        return kotlinx.datetime.format.LocalDateTimeFormatKt.emptyIncompleteLocalDateTime;
    }

    public static final kotlinx.datetime.format.LocalDateTimeFormat getISO_DATETIME() {
        m6.g item = kotlinx.datetime.format.LocalDateTimeFormatKt.ISO_DATETIME$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.LocalDateTimeFormat) object;
    }
}
