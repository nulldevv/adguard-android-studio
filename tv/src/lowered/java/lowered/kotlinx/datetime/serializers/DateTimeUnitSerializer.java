package lowered.kotlinx.datetime.serializers;

/** kotlinx.datetime.serializers.DateTimeUnitSerializer */
public final class DateTimeUnitSerializer {
    /** Lkotlinx/datetime/serializers/DateTimeUnitSerializer; */
    public static Object INSTANCE;
    /** Lm6/g; */
    public static Object impl$delegate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimeUnitSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer) o0).$init();
        api.kotlinx.datetime.serializers.DateTimeUnitSerializer.INSTANCE = o0;
        o0 = api.m6.k.PUBLICATION;
        o1 = api.kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2.INSTANCE;
        o0 = api.m6.h.b(o0, o1);
        api.kotlinx.datetime.serializers.DateTimeUnitSerializer.impl$delegate = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.kotlinx.serialization.internal.AbstractPolymorphicSerializer) self).$init();
        return;
    }

    /** getDescriptor$annotations()V */
    public static void getDescriptor$annotations() throws Throwable {
        return;
    }

    /** getImpl()Lkotlinx/serialization/SealedClassSerializer; */
    public static Object getImpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimeUnitSerializer.impl$delegate;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.SealedClassSerializer.class);
        return o0;
    }

    /** findPolymorphicSerializerOrNull(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy; */
    public static Object findPolymorphicSerializerOrNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "decoder";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer) self).getImpl();
        arg1 = ((api.kotlinx.serialization.SealedClassSerializer) o0).findPolymorphicSerializerOrNull(arg1, arg2);
        return arg1;
    }

    /** findPolymorphicSerializerOrNull(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy; */
    public static Object findPolymorphicSerializerOrNull$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DateTimeUnit.class);
        arg1 = ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer) self).findPolymorphicSerializerOrNull(arg1, arg2);
        return arg1;
    }

    /** findPolymorphicSerializerOrNull(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DateTimeUnit;)Lkotlinx/serialization/SerializationStrategy; */
    public static Object findPolymorphicSerializerOrNull$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "encoder";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer) self).getImpl();
        arg1 = ((api.kotlinx.serialization.SealedClassSerializer) o0).findPolymorphicSerializerOrNull$2(arg1, arg2);
        return arg1;
    }

    /** getBaseClass()Lkotlin/reflect/KClass; */
    public static Object getBaseClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        return o0;
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer) self).getImpl();
        o0 = ((api.kotlinx.serialization.SealedClassSerializer) o0).getDescriptor();
        return o0;
    }
}
