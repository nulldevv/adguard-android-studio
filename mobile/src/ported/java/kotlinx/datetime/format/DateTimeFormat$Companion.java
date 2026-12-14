package kotlinx.datetime.format;

/** DateTimeFormat.kt */
public final class DateTimeFormat$Companion {
    static final kotlinx.datetime.format.DateTimeFormat$Companion $$INSTANCE;

    static {
        kotlinx.datetime.format.DateTimeFormat$Companion companion = new kotlinx.datetime.format.DateTimeFormat$Companion();
        $$INSTANCE = companion;
    }

    private DateTimeFormat$Companion() {}

    public final String formatAsKotlinBuilderDsl(kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.AbstractDateTimeFormat;
        if (!flag) {
            e7.l item = new e7.l();
            throw item;
        }
        kotlinx.datetime.format.AbstractDateTimeFormat abstractDateTimeFormat = (kotlinx.datetime.format.AbstractDateTimeFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = abstractDateTimeFormat.getActualFormat();
        java.util.List list = kotlinx.datetime.format.DateTimeFormatKt.access$getAllFormatConstants();
        return kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure, list);
    }
}
