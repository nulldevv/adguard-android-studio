package lowered.kotlinx.datetime.serializers;

/** DateTimePeriodSerializers.kt (kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) */
public final class DateTimePeriodComponentSerializer {
    /** Lkotlinx/datetime/serializers/DateTimePeriodComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.DateTimePeriod";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                    i4 = i1;
                    i5 = i4;
                    i6 = i5;
                    i7 = i6;
                    i8 = i7;
                    i9 = i8;
                    l10 = l2;
                case 1:
                    o2 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o3 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o3);
                    switch (i3) {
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
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.serialization.SerializationException) decoder).$init(o0);
                    throw (Throwable) decoder;
                case 3:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 6;
                    l10 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeLongElement(o2, i3);
                    block = 1; continue;
                case 4:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 5;
                    i9 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i3);
                    block = 1; continue;
                case 5:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 4;
                    i8 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i3);
                    block = 1; continue;
                case 6:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 3;
                    i7 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i3);
                    block = 1; continue;
                case 7:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 2;
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i3);
                    block = 1; continue;
                case 8:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i3 = 1;
                    i5 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i3);
                    block = 1; continue;
                case 9:
                    o2 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o2).getDescriptor();
                    i4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o2, i1);
                    block = 1; continue;
                case 10:
                    o1 = api.kotlinx.datetime.DateTimePeriodKt.DateTimePeriod(i4, i5, i6, i7, i8, i9, l10);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    return o1;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DateTimePeriod.class);
        ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DateTimePeriod;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "encoder";
                    api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) self).getDescriptor();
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
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getDays();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 2;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getDays();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 6:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getHours();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 3;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getHours();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 8:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getMinutes();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 4;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getMinutes();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 10:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getSeconds();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    i2 = 5;
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) value).getSeconds();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, i3);
                case 12:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) value).getNanoseconds();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer) o1).getDescriptor();
                    iA2 = ((api.kotlinx.datetime.DateTimePeriod) value).getNanoseconds();
                    l2 = (long) iA2;
                    iA2 = 6;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeLongElement(o1, iA2, l2);
                case 14:
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
                    return;
            }
        }
    }
}
