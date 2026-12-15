package lowered.kotlinx.datetime.serializers;

/** DateTimePeriodSerializers.kt (kotlinx.datetime.serializers.DatePeriodComponentSerializer) */
public final class DatePeriodComponentSerializer {
    /** Lkotlinx/datetime/serializers/DatePeriodComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.DatePeriodComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.DatePeriod";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$unexpectedNonzero(Lkotlinx/datetime/serializers/DatePeriodComponentSerializer;Ljava/lang/String;I)V */
    public static void access$unexpectedNonzero(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) arg1).unexpectedNonzero(arg2, arg3);
        return;
    }

    /** access$unexpectedNonzero(Lkotlinx/datetime/serializers/DatePeriodComponentSerializer;Ljava/lang/String;J)V */
    public static void access$unexpectedNonzero$2(Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) arg1).unexpectedNonzero(arg2, arg3);
        return;
    }

    /** unexpectedNonzero(Ljava/lang/String;I)V */
    public static void unexpectedNonzero(Object self, Object fieldName, int value) throws Throwable {
        long l0 = 0L;
        l0 = (long) value;
        ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) self).unexpectedNonzero(fieldName, l0);
        return;
    }

    /** unexpectedNonzero(Ljava/lang/String;J)V */
    public static void unexpectedNonzero2(Object self, Object fieldName, long value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(value, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.kotlinx.serialization.SerializationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "DatePeriod should have non-date components be zero, but got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(value);
                    oA2 = " in \'";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(fieldName);
                    iA1 = 39;
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    fieldName = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.serialization.SerializationException) o0).$init(fieldName);
                    throw (Throwable) o0;
            }
        }
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DatePeriod; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.f(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    o5 = api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.INSTANCE;
                    o6 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o6);
                    switch (i6) {
                        case -1: block = 10; continue;
                        case 0: block = 9; continue;
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                    }
                case 2:
                    decoder = api.kotlinx.serialization.SerializationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i6);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.serialization.SerializationException) decoder).$init(o0);
                    throw (Throwable) decoder;
                case 3:
                    o6 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i7 = 6;
                    l6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeLongElement(o6, i7);
                    o8 = "nanoseconds";
                    api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.access$unexpectedNonzero(o5, o8, l6);
                    block = 1; continue;
                case 4:
                    o6 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i7 = 5;
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o6, i7);
                    o7 = "seconds";
                    api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.access$unexpectedNonzero(o5, o7, i6);
                    block = 1; continue;
                case 5:
                    o6 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i7 = 4;
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o6, i7);
                    o7 = "minutes";
                    api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.access$unexpectedNonzero(o5, o7, i6);
                    block = 1; continue;
                case 6:
                    o6 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i7 = 3;
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o6, i7);
                    o7 = "hours";
                    api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.access$unexpectedNonzero(o5, o7, i6);
                    block = 1; continue;
                case 7:
                    o4 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i5 = 2;
                    i4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o4, i5);
                    block = 1; continue;
                case 8:
                    o3 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i5 = 1;
                    i3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o3, i5);
                    block = 1; continue;
                case 9:
                    o2 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) o5).getDescriptor();
                    i2 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i1);
                    block = 1; continue;
                case 10:
                    o1 = api.kotlinx.datetime.DatePeriod.$allocate();
                    ((api.kotlinx.datetime.DatePeriod) o1).$init(i2, i3, i4);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    return o1;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DatePeriodComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DatePeriod.class);
        ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DatePeriod;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "encoder";
                    api.kotlin.jvm.internal.Intrinsics.f(encoder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(value, o0);
                    o0 = ((api.kotlinx.datetime.serializers.DatePeriodComponentSerializer) self).getDescriptor();
                    encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getYears();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getYears();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 2:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getMonths();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 1;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getMonths();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 4:
                    i1 = ((api.kotlinx.datetime.DatePeriod) value).getDays();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 2;
                    iA2 = ((api.kotlinx.datetime.DatePeriod) value).getDays();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, iA2);
                case 6:
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
                    return;
            }
        }
    }
}
