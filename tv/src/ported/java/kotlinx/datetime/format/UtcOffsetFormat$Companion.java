package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public final class UtcOffsetFormat$Companion {
    private UtcOffsetFormat$Companion() {}

    public UtcOffsetFormat$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.format.UtcOffsetFormat build(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        kotlinx.datetime.format.UtcOffsetFormat$Builder builder = new kotlinx.datetime.format.UtcOffsetFormat$Builder(appendableFormatStructure);
        block.invoke((Object) builder);
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = builder.build();
        return new kotlinx.datetime.format.UtcOffsetFormat(cachedFormatStructure);
    }
}
