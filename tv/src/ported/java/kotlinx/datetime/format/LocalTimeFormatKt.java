package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public final class LocalTimeFormatKt {
    private static final m6.g ISO_TIME$delegate;
    private static final kotlinx.datetime.format.IncompleteLocalTime emptyIncompleteLocalTime;

    private LocalTimeFormatKt() {}

    static {
        kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2 item = kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2.INSTANCE;
        m6.g item2 = m6.h.a((B6.a) item);
        ISO_TIME$delegate = item2;
        kotlinx.datetime.format.IncompleteLocalTime incompleteLocalTime = new kotlinx.datetime.format.IncompleteLocalTime((Integer) null, (Integer) null, (kotlinx.datetime.format.AmPmMarker) null, (Integer) null, (Integer) null, (Integer) null, 63, (kotlin.jvm.internal.h) null);
        emptyIncompleteLocalTime = incompleteLocalTime;
    }

    public static final kotlinx.datetime.format.IncompleteLocalTime access$getEmptyIncompleteLocalTime$p() {
        return kotlinx.datetime.format.LocalTimeFormatKt.emptyIncompleteLocalTime;
    }

    public static final kotlinx.datetime.format.LocalTimeFormat getISO_TIME() {
        m6.g item = kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.LocalTimeFormat) object;
    }
}
