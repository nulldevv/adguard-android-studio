package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
final class OptionalFormatStructure$PropertyWithDefault {
    public static final kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$Companion Companion;
    private final kotlinx.datetime.internal.format.Accessor accessor;
    private final Object defaultValue;

    static {
        kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$Companion companion = new kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    private OptionalFormatStructure$PropertyWithDefault(kotlinx.datetime.internal.format.Accessor accessor, Object object) {
        this.accessor = accessor;
        this.defaultValue = object;
    }

    public OptionalFormatStructure$PropertyWithDefault(kotlinx.datetime.internal.format.Accessor accessor, Object object, kotlin.jvm.internal.h item) {
        this(accessor, object);
    }

    public static final kotlinx.datetime.internal.format.Accessor access$getAccessor$p(kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault propertyWithDefault) {
        return propertyWithDefault.accessor;
    }

    public static final Object access$getDefaultValue$p(kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault propertyWithDefault) {
        return propertyWithDefault.defaultValue;
    }

    public final void assignDefault(Object object) {
        kotlinx.datetime.internal.format.Accessor accessor = kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getAccessor$p(this);
        Object object2 = kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getDefaultValue$p(this);
        ((kotlinx.datetime.internal.format.parser.AssignableField) accessor).trySetWithoutReassigning(object, object2);
    }

    public final kotlinx.datetime.internal.format.ComparisonPredicate isDefaultComparisonPredicate() {
        Object object = kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getDefaultValue$p(this);
        kotlinx.datetime.internal.format.Accessor accessor = kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getAccessor$p(this);
        kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 item = new kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1((Object) accessor);
        return new kotlinx.datetime.internal.format.ComparisonPredicate(object, (kotlin.jvm.functions.Function1) item);
    }
}
