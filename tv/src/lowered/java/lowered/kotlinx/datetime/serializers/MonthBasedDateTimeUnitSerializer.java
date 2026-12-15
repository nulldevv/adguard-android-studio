package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) */
public final class MonthBasedDateTimeUnitSerializer {
    /** Lkotlinx/datetime/serializers/MonthBasedDateTimeUnitSerializer; */
    public static Object INSTANCE;
    /** Lm6/g; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) o0).$init();
        api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE = o0;
        o0 = api.m6.Lazy$k.PUBLICATION;
        o1 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2.INSTANCE;
        o0 = api.m6.h.b(o0, o1);
        api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.f(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeSequentially();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) o1).getDescriptor();
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o1, i3);
                    block = 8; continue;
                case 2:
                    i1 = i3;
                    i4 = i1;
                case 3:
                    o5 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
                    o6 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) o5).getDescriptor();
                    i6 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o6);
                    i7 = -1;
                    if (i6 == i7) { block = 7; continue; }
                case 4:
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) o5).getDescriptor();
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o1, i3);
                    i4 = i2;
                    block = 3; continue;
                case 6:
                    api.kotlinx.datetime.serializers.DateTimeUnitSerializersKt.throwUnknownIndexException(i6);
                    decoder = api.m6.ExceptionsH.$allocate();
                    ((api.m6.ExceptionsH) decoder).$init();
                    throw (Throwable) decoder;
                case 7:
                    i2 = i4;
                case 8:
                    o3 = api.m6.Unit.a;
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    decoder = api.kotlinx.datetime.DateTimeUnit$MonthBased.$allocate();
                    ((api.kotlinx.datetime.DateTimeUnit$MonthBased) decoder).$init(i1);
                    return decoder;
                case 10:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) self).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "months";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.descriptor;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.descriptors.SerialDescriptor.class);
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
        ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DateTimeUnit$MonthBased;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.f(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        o0 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) self).getDescriptor();
        encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
        o1 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
        o1 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer) o1).getDescriptor();
        i2 = 0;
        o2 = null;
        iA2 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) value).getMonths();
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, iA2);
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
        return;
    }
}
