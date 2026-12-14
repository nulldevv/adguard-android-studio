package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public final class OffsetFields$sign$1 implements kotlinx.datetime.internal.format.FieldSign {
    private final kotlinx.datetime.internal.format.PropertyAccessor isNegative;

    public OffsetFields$sign$1() {
        kotlinx.datetime.format.OffsetFields$sign$1$isNegative$1 item = kotlinx.datetime.format.OffsetFields$sign$1$isNegative$1.INSTANCE;
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = new kotlinx.datetime.internal.format.PropertyAccessor((A7.i) item);
        this.isNegative = propertyAccessor;
    }

    public kotlinx.datetime.internal.format.Accessor isNegative() {
        kotlinx.datetime.internal.format.PropertyAccessor propertyAccessor = this.isNegativeTyped();
        return propertyAccessor;
    }

    public kotlinx.datetime.internal.format.PropertyAccessor isNegativeTyped() {
        return this.isNegative;
    }

    public boolean isZero(Object object) {
        kotlinx.datetime.format.UtcOffsetFieldContainer utcOffsetFieldContainer = (kotlinx.datetime.format.UtcOffsetFieldContainer) object;
        return this.isZero(utcOffsetFieldContainer);
    }

    public boolean isZero(kotlinx.datetime.format.UtcOffsetFieldContainer obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        Integer integer = obj.getTotalHoursAbs();
        if (integer == null) {
            Integer integer2 = obj.getMinutesOfHour();
            if (integer2 == null) {
                Integer integer3 = obj.getSecondsOfMinute();
                if (integer3 == null) {
                    return true;
                }
                int value = integer3.intValue();
                if (value != 0) {
                    return false;
                }
                return true;
            }
            int value2 = integer2.intValue();
            if (value2 != 0) {
                return false;
            }
            Integer integer4 = obj.getSecondsOfMinute();
            if (integer4 == null) {
                return true;
            }
            int value3 = integer4.intValue();
            if (value3 != 0) {
                return false;
            }
            return true;
        }
        int value4 = integer.intValue();
        if (value4 != 0) {
            return false;
        }
        Integer integer5 = obj.getMinutesOfHour();
        if (integer5 == null) {
            Integer integer6 = obj.getSecondsOfMinute();
            if (integer6 == null) {
                return true;
            }
            int value5 = integer6.intValue();
            if (value5 != 0) {
                return false;
            }
            return true;
        }
        int value6 = integer5.intValue();
        if (value6 != 0) {
            return false;
        }
        Integer integer7 = obj.getSecondsOfMinute();
        if (integer7 == null) {
            return true;
        }
        int value7 = integer7.intValue();
        if (value7 != 0) {
            return false;
        }
        return true;
    }
}
