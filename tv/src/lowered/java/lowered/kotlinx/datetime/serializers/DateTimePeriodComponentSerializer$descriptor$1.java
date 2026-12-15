package lowered.kotlinx.datetime.serializers;

/** DateTimePeriodSerializers.kt (kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1) */
public final class DateTimePeriodComponentSerializer$descriptor$1 {
    /** Lkotlinx/datetime/serializers/DateTimePeriodComponentSerializer$descriptor$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1.$allocate();
        ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1) o0).$init();
        api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder.class);
        ((api.kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = "$this$buildClassSerialDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "years";
        i3 = 1;
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "months";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "days";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "hours";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "minutes";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.IntSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "seconds";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        o0 = api.n6.q.m();
        o1 = api.kotlinx.serialization.internal.LongSerializer.INSTANCE;
        o1 = ((api.kotlinx.serialization.KSerializer) o1).getDescriptor();
        o2 = "nanoseconds";
        ((api.kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder) arg1).element(o2, o1, o0, i3);
        return;
    }
}
