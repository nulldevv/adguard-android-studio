package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public final class LocalTimeFormat$Companion {
    private LocalTimeFormat$Companion() {}

    public LocalTimeFormat$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.format.LocalTimeFormat build(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        kotlinx.datetime.format.LocalTimeFormat$Builder builder = new kotlinx.datetime.format.LocalTimeFormat$Builder(appendableFormatStructure);
        block.invoke((Object) builder);
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = builder.build();
        return new kotlinx.datetime.format.LocalTimeFormat(cachedFormatStructure);
    }
}
