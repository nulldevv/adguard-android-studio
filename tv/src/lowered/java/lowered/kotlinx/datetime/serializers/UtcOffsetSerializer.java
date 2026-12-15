package lowered.kotlinx.datetime.serializers;

/** TimeZoneSerializers.kt (kotlinx.datetime.serializers.UtcOffsetSerializer) */
public final class UtcOffsetSerializer {
    /** Lkotlinx/datetime/serializers/UtcOffsetSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.serializers.UtcOffsetSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.UtcOffsetSerializer) o0).$init();
        api.kotlinx.datetime.serializers.UtcOffsetSerializer.INSTANCE = o0;
        o0 = api.kotlinx.serialization.descriptors.PrimitiveKind$STRING.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.descriptors.PrimitiveKind.class);
        o1 = "kotlinx.datetime.UtcOffset";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.PrimitiveSerialDescriptor(o1, o0);
        api.kotlinx.datetime.serializers.UtcOffsetSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.UtcOffsetSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/UtcOffset; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "decoder";
        api.kotlin.jvm.internal.Intrinsics.f(decoder, o0);
        o0 = api.kotlinx.datetime.UtcOffset.Companion;
        decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).decodeString();
        i1 = 0;
        o1 = null;
        i2 = 2;
        decoder = api.kotlinx.datetime.UtcOffset$Companion.parse$default(o0, decoder, o1, i2, o1);
        return decoder;
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.UtcOffsetSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.UtcOffset.class);
        ((api.kotlinx.datetime.serializers.UtcOffsetSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/UtcOffset;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.f(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        value = ((api.kotlinx.datetime.UtcOffset) value).$toString();
        ((api.kotlinx.serialization.encoding.Encoder) encoder).encodeString(value);
        return;
    }
}
