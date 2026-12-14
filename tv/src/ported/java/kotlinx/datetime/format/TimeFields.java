package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
final class TimeFields {
    public static final kotlinx.datetime.format.TimeFields INSTANCE;
    private static final kotlinx.datetime.internal.format.GenericFieldSpec amPm;
    private static final kotlinx.datetime.internal.format.GenericFieldSpec fractionOfSecond;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec hour;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec hourOfAmPm;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec minute;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec second;

    static {
        kotlinx.datetime.format.TimeFields timeFields = new kotlinx.datetime.format.TimeFields();
        INSTANCE = timeFields;
        kotlinx.datetime.format.TimeFields$hour$1 item = kotlinx.datetime.format.TimeFields$hour$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor, 0, 23, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        hour = unsignedFieldSpec;
        kotlinx.datetime.format.TimeFields$minute$1 item2 = kotlinx.datetime.format.TimeFields$minute$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor2 = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item2);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec2 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor2, 0, 59, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        minute = unsignedFieldSpec2;
        kotlinx.datetime.format.TimeFields$second$1 item3 = kotlinx.datetime.format.TimeFields$second$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor3 = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item3);
        Integer integer = Integer.valueOf(0);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec3 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor3, 0, 59, (String) null, integer, (kotlinx.datetime.internal.format.FieldSign) null, 40, (kotlin.jvm.internal.h) null);
        second = unsignedFieldSpec3;
        kotlinx.datetime.format.TimeFields$fractionOfSecond$1 item4 = kotlinx.datetime.format.TimeFields$fractionOfSecond$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor4 = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item4);
        kotlinx.datetime.internal.DecimalFraction decimalFraction = new kotlinx.datetime.internal.DecimalFraction(0, 9);
        kotlinx.datetime.internal.format.GenericFieldSpec genericFieldSpec = new kotlinx.datetime.internal.format.GenericFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor4, (String) null, (Object) decimalFraction, (kotlinx.datetime.internal.format.FieldSign) null, 10, (kotlin.jvm.internal.h) null);
        fractionOfSecond = genericFieldSpec;
        kotlinx.datetime.format.TimeFields$amPm$1 item5 = kotlinx.datetime.format.TimeFields$amPm$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor5 = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item5);
        kotlinx.datetime.internal.format.GenericFieldSpec genericFieldSpec2 = new kotlinx.datetime.internal.format.GenericFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor5, (String) null, (Object) null, (kotlinx.datetime.internal.format.FieldSign) null, 14, (kotlin.jvm.internal.h) null);
        amPm = genericFieldSpec2;
        kotlinx.datetime.format.TimeFields$hourOfAmPm$1 item6 = kotlinx.datetime.format.TimeFields$hourOfAmPm$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor6 = new kotlinx.datetime.internal.format.PropertyAccessor((I6.i) item6);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec4 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor6, 1, 12, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        hourOfAmPm = unsignedFieldSpec4;
    }

    private TimeFields() {}

    public final kotlinx.datetime.internal.format.GenericFieldSpec getAmPm() {
        return kotlinx.datetime.format.TimeFields.amPm;
    }

    public final kotlinx.datetime.internal.format.GenericFieldSpec getFractionOfSecond() {
        return kotlinx.datetime.format.TimeFields.fractionOfSecond;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getHour() {
        return kotlinx.datetime.format.TimeFields.hour;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getHourOfAmPm() {
        return kotlinx.datetime.format.TimeFields.hourOfAmPm;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getMinute() {
        return kotlinx.datetime.format.TimeFields.minute;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getSecond() {
        return kotlinx.datetime.format.TimeFields.second;
    }
}
