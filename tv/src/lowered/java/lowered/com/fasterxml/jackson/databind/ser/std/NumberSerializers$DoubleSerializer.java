package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer) */
public final class NumberSerializers$DoubleSerializer {

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
        o1 = "number";
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(arg1, o0, o1);
        return;
    }

    /** notFinite(D)Z */
    public static int notFinite(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Double.isNaN(Double.longBitsToDouble(bits0));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(bits0));
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Double.longBitsToDouble(l0));
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg1;
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Double.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    i0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer.notFinite(Double.longBitsToDouble(l0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, arg1);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Double.longBitsToDouble(l0));
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, arg1);
                    block = 3; continue;
                case 2:
                    lA3 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Double.longBitsToDouble(lA3));
                case 3:
                    return;
            }
        }
    }
}
