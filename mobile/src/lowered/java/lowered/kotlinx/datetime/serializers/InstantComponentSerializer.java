package lowered.kotlinx.datetime.serializers;

/** InstantSerializers.kt (kotlinx.datetime.serializers.InstantComponentSerializer) */
public final class InstantComponentSerializer {
    /** Lkotlinx/datetime/serializers/InstantComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.InstantComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.InstantComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.InstantComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.Instant";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.InstantComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/Instant; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    o4 = api.kotlinx.datetime.serializers.InstantComponentSerializer.INSTANCE;
                    o5 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o4).getDescriptor();
                    i5 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o5);
                    i6 = -1;
                    if (i5 == i6) { block = 7; continue; }
                case 2:
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    i3 = 1;
                    if (i5 != i3) { block = 5; continue; }
                case 4:
                    o4 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o4).getDescriptor();
                    i3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o4, i3);
                    block = 1; continue;
                case 5:
                    decoder = api.kotlinx.serialization.SerializationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.serialization.SerializationException) decoder).$init(o0);
                    throw (Throwable) decoder;
                case 6:
                    o1 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o4).getDescriptor();
                    l4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeLongElement(o1, i2);
                    o1 = api.java.lang.Long.valueOf(l4);
                    block = 1; continue;
                case 7:
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = api.kotlinx.datetime.Instant.Companion;
                    l4 = ((api.java.lang.Long) o1).longValue();
                    o1 = ((api.kotlinx.datetime.Instant$Companion) o2).fromEpochSeconds(l4, i3);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    return o1;
                case 9:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o4).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "epochSeconds";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.InstantComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.Instant.class);
        ((api.kotlinx.datetime.serializers.InstantComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/Instant;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i5 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "encoder";
                    api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) self).getDescriptor();
                    encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
                    o1 = api.kotlinx.datetime.serializers.InstantComponentSerializer.INSTANCE;
                    o2 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o1).getDescriptor();
                    l3 = ((api.kotlinx.datetime.Instant) value).getEpochSeconds();
                    i5 = 0;
                    o5 = null;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeLongElement(o2, i5, l3);
                    i2 = ((api.kotlinx.datetime.Instant) value).getNanosecondsOfSecond();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.kotlinx.datetime.serializers.InstantComponentSerializer) o1).getDescriptor();
                    i2 = 1;
                    iA2 = ((api.kotlinx.datetime.Instant) value).getNanosecondsOfSecond();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, iA2);
                case 2:
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
                    return;
            }
        }
    }
}
