package kotlinx.datetime.format;

/** LocalDateFormat.kt */
final class DateFields {
    public static final kotlinx.datetime.format.DateFields INSTANCE;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec dayOfMonth;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec dayOfYear;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec isoDayOfWeek;
    private static final kotlinx.datetime.internal.format.UnsignedFieldSpec month;
    private static final kotlinx.datetime.internal.format.GenericFieldSpec year;

    static {
        kotlinx.datetime.format.DateFields dateFields = new kotlinx.datetime.format.DateFields();
        INSTANCE = dateFields;
        kotlinx.datetime.format.DateFields$year$1 item = kotlinx.datetime.format.DateFields$year$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item);
        kotlinx.datetime.internal.format.GenericFieldSpec genericFieldSpec = new kotlinx.datetime.internal.format.GenericFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor, (String) null, (Object) null, (kotlinx.datetime.internal.format.FieldSign) null, 14, (kotlin.jvm.internal.h) null);
        year = genericFieldSpec;
        kotlinx.datetime.format.DateFields$month$1 item2 = kotlinx.datetime.format.DateFields$month$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor2 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item2);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor2, 1, 12, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        month = unsignedFieldSpec;
        kotlinx.datetime.format.DateFields$dayOfMonth$1 item3 = kotlinx.datetime.format.DateFields$dayOfMonth$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor3 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item3);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec2 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor3, 1, 31, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        dayOfMonth = unsignedFieldSpec2;
        kotlinx.datetime.format.DateFields$isoDayOfWeek$1 item4 = kotlinx.datetime.format.DateFields$isoDayOfWeek$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor4 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item4);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec3 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor4, 1, 7, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        isoDayOfWeek = unsignedFieldSpec3;
        kotlinx.datetime.format.DateFields$dayOfYear$1 item5 = kotlinx.datetime.format.DateFields$dayOfYear$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor5 = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item5);
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec4 = new kotlinx.datetime.internal.format.UnsignedFieldSpec((kotlinx.datetime.internal.format.Accessor) propertyAccessor5, 1, 366, (String) null, (Integer) null, (kotlinx.datetime.internal.format.FieldSign) null, 56, (kotlin.jvm.internal.h) null);
        dayOfYear = unsignedFieldSpec4;
    }

    private DateFields() {}

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getDayOfMonth() {
        return kotlinx.datetime.format.DateFields.dayOfMonth;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getDayOfYear() {
        return kotlinx.datetime.format.DateFields.dayOfYear;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getIsoDayOfWeek() {
        return kotlinx.datetime.format.DateFields.isoDayOfWeek;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getMonth() {
        return kotlinx.datetime.format.DateFields.month;
    }

    public final kotlinx.datetime.internal.format.GenericFieldSpec getYear() {
        return kotlinx.datetime.format.DateFields.year;
    }
}
