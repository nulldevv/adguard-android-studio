package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public final class LocalDateFormat$Companion {
    private LocalDateFormat$Companion() {}

    public LocalDateFormat$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.format.DateTimeFormat build(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        kotlinx.datetime.format.LocalDateFormat$Builder builder = new kotlinx.datetime.format.LocalDateFormat$Builder(appendableFormatStructure);
        block.invoke((Object) builder);
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = builder.build();
        kotlinx.datetime.format.LocalDateFormat localDateFormat = new kotlinx.datetime.format.LocalDateFormat(cachedFormatStructure);
        return localDateFormat;
    }
}
