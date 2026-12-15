package lowered.kotlinx.datetime.serializers;

/** LocalDateSerializers.kt (kotlinx.datetime.serializers.LocalDateComponentSerializer) */
public final class LocalDateComponentSerializer {
    /** Lkotlinx/datetime/serializers/LocalDateComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.LocalDateComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.LocalDateComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.LocalDateComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.LocalDate";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.LocalDateComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalDate; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    o4 = api.kotlinx.datetime.serializers.LocalDateComponentSerializer.INSTANCE;
                    o5 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    i5 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o5);
                    i6 = -1;
                    if (i5 == i6) { block = 9; continue; }
                case 2:
                    if (i5 == 0) { block = 8; continue; }
                case 3:
                    i6 = 1;
                    if (i5 == i6) { block = 7; continue; }
                case 4:
                    i3 = 2;
                    if (i5 != i3) { block = 6; continue; }
                case 5:
                    o4 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    i3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeShortElement(o4, i3);
                    o3 = api.java.lang.Short.valueOf(i3);
                    block = 1; continue;
                case 6:
                    api.kotlinx.datetime.serializers.DateTimeUnitSerializersKt.throwUnknownIndexException(i5);
                    decoder = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) decoder).$init();
                    throw (Throwable) decoder;
                case 7:
                    o2 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    i2 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeShortElement(o2, i6);
                    o2 = api.java.lang.Short.valueOf(i2);
                    block = 1; continue;
                case 8:
                    o1 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    i4 = 0;
                    o4 = null;
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o1, i4);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 1; continue;
                case 9:
                    if (o1 == null) { block = 15; continue; }
                case 10:
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o4 = api.kotlinx.datetime.LocalDate.$allocate();
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i2 = ((api.java.lang.Short) o2).shortValue();
                    i3 = ((api.java.lang.Short) o3).shortValue();
                    ((api.kotlinx.datetime.LocalDate) o4).$init(i1, i2, i3);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    return o4;
                case 13:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "day";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
                case 14:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "month";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
                case 15:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o4).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "year";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.LocalDateComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.LocalDate.class);
        ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalDate;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) self).getDescriptor();
        encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
        o1 = api.kotlinx.datetime.serializers.LocalDateComponentSerializer.INSTANCE;
        o2 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o1).getDescriptor();
        i3 = ((api.kotlinx.datetime.LocalDate) value).getYear();
        i4 = 0;
        o4 = null;
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o2, i4, i3);
        o2 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o1).getDescriptor();
        i3 = ((api.kotlinx.datetime.LocalDate) value).getMonthNumber();
        i3 = (short) i3;
        i4 = 1;
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
        o1 = ((api.kotlinx.datetime.serializers.LocalDateComponentSerializer) o1).getDescriptor();
        iA2 = ((api.kotlinx.datetime.LocalDate) value).getDayOfMonth();
        iA2 = (short) iA2;
        i2 = 2;
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o1, i2, iA2);
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
        return;
    }
}
