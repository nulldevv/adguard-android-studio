package lowered.kotlinx.datetime.serializers;

/** kotlinx.datetime.serializers.MonthSerializersKt */
public final class MonthSerializersKt {

    /** createEnumSerializer(Ljava/lang/String;[Ljava/lang/Enum;)Lkotlinx/serialization/KSerializer; */
    public static Object createEnumSerializer(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "serialName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "values";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.kotlinx.serialization.internal.EnumSerializer.$allocate();
        ((api.kotlinx.serialization.internal.EnumSerializer) o0).$init(arg1, arg2);
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
