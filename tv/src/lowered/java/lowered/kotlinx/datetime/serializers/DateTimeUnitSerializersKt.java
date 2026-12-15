package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.DateTimeUnitSerializersKt) */
public final class DateTimeUnitSerializersKt {

    /** throwUnknownIndexException(I)Ljava/lang/Void; */
    public static Object throwUnknownIndexException(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        o0 = api.kotlinx.serialization.SerializationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "An unknown field for index ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        oA0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlinx.serialization.SerializationException) o0).$init(oA0);
        throw (Throwable) o0;
    }
}
