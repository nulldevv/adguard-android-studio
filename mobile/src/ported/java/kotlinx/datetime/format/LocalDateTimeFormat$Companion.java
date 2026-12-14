package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public final class LocalDateTimeFormat$Companion {
    private LocalDateTimeFormat$Companion() {}

    public LocalDateTimeFormat$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.format.LocalDateTimeFormat build(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        kotlinx.datetime.format.LocalDateTimeFormat$Builder builder = new kotlinx.datetime.format.LocalDateTimeFormat$Builder(appendableFormatStructure);
        block.invoke((Object) builder);
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = builder.build();
        return new kotlinx.datetime.format.LocalDateTimeFormat(cachedFormatStructure);
    }
}
