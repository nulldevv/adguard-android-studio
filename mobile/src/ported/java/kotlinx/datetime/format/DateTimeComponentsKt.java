package kotlinx.datetime.format;

/** DateTimeComponents.kt */
public final class DateTimeComponentsKt {
    private static final kotlinx.datetime.format.DateTimeComponentsContents emptyDateTimeComponentsContents;
    private static final kotlinx.datetime.internal.format.GenericFieldSpec timeZoneField;

    private DateTimeComponentsKt() {}

    static {
        kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1 item = kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item);
        kotlinx.datetime.internal.format.GenericFieldSpec genericFieldSpec = new kotlinx.datetime.internal.format.GenericFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor, (String) null, (Object) null, (kotlinx.datetime.internal.format.FieldSign) null, 14, (kotlin.jvm.internal.h) null);
        timeZoneField = genericFieldSpec;
        kotlinx.datetime.format.DateTimeComponentsContents dateTimeComponentsContents = new kotlinx.datetime.format.DateTimeComponentsContents((kotlinx.datetime.format.IncompleteLocalDate) null, (kotlinx.datetime.format.IncompleteLocalTime) null, (kotlinx.datetime.format.IncompleteUtcOffset) null, (String) null, 15, (kotlin.jvm.internal.h) null);
        emptyDateTimeComponentsContents = dateTimeComponentsContents;
    }

    public static final kotlinx.datetime.format.DateTimeComponentsContents access$getEmptyDateTimeComponentsContents$p() {
        return kotlinx.datetime.format.DateTimeComponentsKt.emptyDateTimeComponentsContents;
    }

    public static final String format(kotlinx.datetime.format.DateTimeFormat dateTimeFormat, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) dateTimeFormat, "<this>");
        kotlin.jvm.internal.p.g((Object) block, "block");
        kotlinx.datetime.format.DateTimeComponents dateTimeComponents = new kotlinx.datetime.format.DateTimeComponents((kotlinx.datetime.format.DateTimeComponentsContents) null, 1, (kotlin.jvm.internal.h) null);
        block.invoke((Object) dateTimeComponents);
        return dateTimeFormat.format((Object) dateTimeComponents);
    }

    public static final kotlinx.datetime.internal.format.GenericFieldSpec getTimeZoneField() {
        return kotlinx.datetime.format.DateTimeComponentsKt.timeZoneField;
    }

    public static final kotlinx.datetime.format.DateTimeComponents parse(kotlinx.datetime.format.DateTimeComponents$Companion companion, CharSequence input, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) companion, "<this>");
        kotlin.jvm.internal.p.g((Object) input, "input");
        kotlin.jvm.internal.p.g((Object) format, "format");
        Object object = format.parse(input);
        return (kotlinx.datetime.format.DateTimeComponents) object;
    }
}
