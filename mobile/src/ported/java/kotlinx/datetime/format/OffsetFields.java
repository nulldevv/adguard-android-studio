package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class OffsetFields {
    public static final kotlinx.datetime.format.OffsetFields INSTANCE;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec minutesOfHour;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec secondsOfMinute;
    private static final kotlinx.datetime.format.OffsetFields$sign$1 sign;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec totalHoursAbs;

    static {
        kotlinx.datetime.format.OffsetFields offsetFields = new kotlinx.datetime.format.OffsetFields();
        INSTANCE = offsetFields;
        kotlinx.datetime.format.OffsetFields$sign$1 item = new kotlinx.datetime.format.OffsetFields$sign$1();
        sign = item;
        kotlinx.datetime.format.OffsetFields$totalHoursAbs$1 item2 = kotlinx.datetime.format.OffsetFields$totalHoursAbs$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item2);
        Integer integer = Integer.valueOf(0);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor, 0, 18, (String) null, integer, (kotlinx.datetime.internal.format.FieldSign) item, 8, (kotlin.jvm.internal.h) null);
        totalHoursAbs = unsignedFieldSpec;
        kotlinx.datetime.format.OffsetFields$minutesOfHour$1 item3 = kotlinx.datetime.format.OffsetFields$minutesOfHour$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor2 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item3);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec2 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor2, 0, 59, (String) null, integer, (kotlinx.datetime.internal.format.FieldSign) item, 8, (kotlin.jvm.internal.h) null);
        minutesOfHour = unsignedFieldSpec2;
        kotlinx.datetime.format.OffsetFields$secondsOfMinute$1 item4 = kotlinx.datetime.format.OffsetFields$secondsOfMinute$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor3 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item4);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec3 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor3, 0, 59, (String) null, integer, (kotlinx.datetime.internal.format.FieldSign) item, 8, (kotlin.jvm.internal.h) null);
        secondsOfMinute = unsignedFieldSpec3;
    }

    private OffsetFields() {}

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getMinutesOfHour() {
        return kotlinx.datetime.format.OffsetFields.minutesOfHour;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getSecondsOfMinute() {
        return kotlinx.datetime.format.OffsetFields.secondsOfMinute;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getTotalHoursAbs() {
        return kotlinx.datetime.format.OffsetFields.totalHoursAbs;
    }
}
