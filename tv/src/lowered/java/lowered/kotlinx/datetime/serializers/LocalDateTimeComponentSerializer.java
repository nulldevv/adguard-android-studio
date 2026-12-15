package lowered.kotlinx.datetime.serializers;

/** LocalDateTimeSerializers.kt (kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) */
public final class LocalDateTimeComponentSerializer {
    /** Lkotlinx/datetime/serializers/LocalDateTimeComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.LocalDateTime";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalDateTime; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = decoder;
                    o1 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) self).getDescriptor();
                    o0 = ((api.kotlinx.serialization.encoding.Decoder) o0).beginStructure(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = o2;
                    o5 = o4;
                    o6 = o5;
                    o7 = o6;
                    i14 = i3;
                    i15 = i14;
                case 1:
                    o8 = api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.INSTANCE;
                    o9 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i9 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeElementIndex(o9);
                    switch (i9) {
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
                    o0 = api.kotlinx.serialization.SerializationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i9);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.serialization.SerializationException) o0).$init(o1);
                    throw (Throwable) o0;
                case 3:
                    o8 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i9 = 6;
                    i15 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeIntElement(o8, i9);
                    block = 1; continue;
                case 4:
                    o8 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i9 = 5;
                    i14 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeShortElement(o8, i9);
                    block = 1; continue;
                case 5:
                    o7 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i8 = 4;
                    i7 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeShortElement(o7, i8);
                    o7 = api.java.lang.Short.valueOf(i7);
                    block = 1; continue;
                case 6:
                    o6 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i8 = 3;
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeShortElement(o6, i8);
                    o6 = api.java.lang.Short.valueOf(i6);
                    block = 1; continue;
                case 7:
                    o5 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i8 = 2;
                    i5 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeShortElement(o5, i8);
                    o5 = api.java.lang.Short.valueOf(i5);
                    block = 1; continue;
                case 8:
                    o4 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i8 = 1;
                    i4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeShortElement(o4, i8);
                    o4 = api.java.lang.Short.valueOf(i4);
                    block = 1; continue;
                case 9:
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    i2 = ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).decodeIntElement(o2, i3);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 1; continue;
                case 10:
                    if (o2 == null) { block = 20; continue; }
                case 11:
                    if (o4 == null) { block = 19; continue; }
                case 12:
                    if (o5 == null) { block = 18; continue; }
                case 13:
                    if (o6 == null) { block = 17; continue; }
                case 14:
                    if (o7 == null) { block = 16; continue; }
                case 15:
                    o3 = api.kotlinx.datetime.LocalDateTime.$allocate();
                    i9 = ((api.java.lang.Integer) o2).intValue();
                    i10 = ((api.java.lang.Short) o4).shortValue();
                    i11 = ((api.java.lang.Short) o5).shortValue();
                    i12 = ((api.java.lang.Short) o6).shortValue();
                    i13 = ((api.java.lang.Short) o7).shortValue();
                    o8 = o3;
                    ((api.kotlinx.datetime.LocalDateTime) o8).$init(i9, i10, i11, i12, i13, i14, i15);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) o0).endStructure(o1);
                    return o3;
                case 16:
                    o0 = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    o1 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o1).getSerialName();
                    o2 = "minute";
                    ((api.kotlinx.serialization.MissingFieldException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 17:
                    o0 = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    o1 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o1).getSerialName();
                    o2 = "hour";
                    ((api.kotlinx.serialization.MissingFieldException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 18:
                    o0 = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    o1 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o1).getSerialName();
                    o2 = "day";
                    ((api.kotlinx.serialization.MissingFieldException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 19:
                    o0 = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    o1 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o1).getSerialName();
                    o2 = "month";
                    ((api.kotlinx.serialization.MissingFieldException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 20:
                    o0 = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o8).getDescriptor();
                    o1 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o1).getSerialName();
                    o2 = "year";
                    ((api.kotlinx.serialization.MissingFieldException) o0).$init(o2, o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.LocalDateTime.class);
        ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalDateTime;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "encoder";
                    api.kotlin.jvm.internal.Intrinsics.f(encoder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(value, o0);
                    o0 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) self).getDescriptor();
                    encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
                    o1 = api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer.INSTANCE;
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getYear();
                    i4 = 0;
                    o4 = null;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o2, i4, i3);
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getMonthNumber();
                    i3 = (short) i3;
                    i4 = 1;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getDayOfMonth();
                    i3 = (short) i3;
                    i4 = 2;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getHour();
                    i3 = (short) i3;
                    i4 = 3;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getMinute();
                    i3 = (short) i3;
                    i4 = 4;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    i2 = ((api.kotlinx.datetime.LocalDateTime) value).getSecond();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.kotlinx.datetime.LocalDateTime) value).getNanosecond();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalDateTime) value).getSecond();
                    i3 = (short) i3;
                    i4 = 5;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    i2 = ((api.kotlinx.datetime.LocalDateTime) value).getNanosecond();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateTimeComponentSerializer) o1).getDescriptor();
                    i2 = 6;
                    iA2 = ((api.kotlinx.datetime.LocalDateTime) value).getNanosecond();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, iA2);
                case 4:
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
                    return;
            }
        }
    }
}
