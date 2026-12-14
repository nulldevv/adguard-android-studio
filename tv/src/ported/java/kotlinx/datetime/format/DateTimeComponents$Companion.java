package kotlinx.datetime.format;

/** DateTimeComponents.kt */
public final class DateTimeComponents$Companion {
    private DateTimeComponents$Companion() {}

    public DateTimeComponents$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.format.DateTimeFormat Format(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        kotlinx.datetime.format.DateTimeComponentsFormat$Builder builder = new kotlinx.datetime.format.DateTimeComponentsFormat$Builder(appendableFormatStructure);
        block.invoke((Object) builder);
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = builder.build();
        kotlinx.datetime.format.DateTimeComponentsFormat dateTimeComponentsFormat = new kotlinx.datetime.format.DateTimeComponentsFormat(cachedFormatStructure);
        return dateTimeComponentsFormat;
    }
}
