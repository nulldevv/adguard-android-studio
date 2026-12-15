package lowered.kotlinx.datetime.serializers;

/** MonthSerializers.kt (kotlinx.datetime.serializers.MonthSerializersKt) */
public final class MonthSerializersKt {

    /** createEnumSerializer(Ljava/lang/String;[Ljava/lang/Enum;)Lkotlinx/serialization/KSerializer; */
    public static Object createEnumSerializer(Object serialName, Object values) throws Throwable {
        Object o0 = null;
        o0 = "serialName";
        api.kotlin.jvm.internal.Intrinsics.f(serialName, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o0 = api.kotlinx.serialization.internal.EnumSerializer.$allocate();
        ((api.kotlinx.serialization.internal.EnumSerializer) o0).$init(serialName, values);
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
