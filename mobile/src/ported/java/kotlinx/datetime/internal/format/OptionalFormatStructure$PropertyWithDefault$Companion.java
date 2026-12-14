package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
public final class OptionalFormatStructure$PropertyWithDefault$Companion {
    private OptionalFormatStructure$PropertyWithDefault$Companion() {}

    public OptionalFormatStructure$PropertyWithDefault$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault fromField(kotlinx.datetime.internal.format.FieldSpec field) {
        kotlin.jvm.internal.p.g((Object) field, "field");
        Object object = field.getDefaultValue();
        if (object == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The field \'");
            String text = field.getName();
            stringBuilder.append(text);
            stringBuilder.append("\' does not define a default value");
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        kotlinx.datetime.internal.format.Accessor accessor = field.getAccessor();
        return new kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault(accessor, object, (kotlin.jvm.internal.h) null);
    }
}
