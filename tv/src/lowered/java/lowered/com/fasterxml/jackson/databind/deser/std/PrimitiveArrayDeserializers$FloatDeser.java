package lowered.com.fasterxml.jackson.databind.deser.std;

/** PrimitiveArrayDeserializers.java (com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) */
public final class PrimitiveArrayDeserializers$FloatDeser {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = float[].class;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$FloatDeser;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(arg1, arg2, arg3);
        return;
    }

    /** _concat(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _concat(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, float[].class);
        arg2 = bridge.Runtime.cast(arg2, float[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) self)._concat(arg1, arg2);
        return arg1;
    }

    /** _concat([F[F)[F */
    public static Object _concat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = java.lang.reflect.Array.getLength(arg2);
        i2 = i0 + i1;
        arg1 = api.java.util.Arrays.copyOf$3(arg1, i2);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(arg2, i2, arg1, i0, i1);
        return arg1;
    }

    /** _constructEmpty()Ljava/lang/Object; */
    public static Object _constructEmpty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) self)._constructEmpty();
        return o0;
    }

    /** _constructEmpty()[F */
    public static Object _constructEmpty$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new float[i0];
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[F */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).handleNonArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getArrayBuilders();
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) o0).getFloatBuilder();
                    o1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).resetAndStart();
                    o1 = bridge.Runtime.cast(o1, float[].class);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o4 == o5) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o5) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller;
                        if (o4 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i4 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseFloatPrimitive(arg1, arg2));
                        i5 = java.lang.reflect.Array.getLength(o1);
                        if (i3 < i5) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).appendCompletedChunk(o1, i3);
                        o5 = bridge.Runtime.cast(o5, float[].class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    i3 = i2;
                    o1 = o5;
                case 11:
                    i5 = i3 + 1;
                case 12:
                    try {
                        ((float[]) o1)[i3] = Float.intBitsToFloat(i4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    i3 = i5;
                    block = 3; continue;
                case 14:
                    arg1 = caughtError;
                    i3 = i5;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).completeAndClearBuffer(o1, i3);
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    return arg1;
                case 16:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).bufferedSize();
                    iA2 = iA2 + i3;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o1, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object handleSingleElementUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) self).handleSingleElementUnwrapped(arg1, arg2);
        return arg1;
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[F */
    public static Object handleSingleElementUnwrapped$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseFloatPrimitive(arg1, arg2));
        iA2 = 1;
        arg2 = new float[iA2];
        i0 = 0;
        o0 = null;
        ((float[]) arg2)[i0] = Float.intBitsToFloat(iA1);
        return arg2;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers; */
    public static Object withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) o0).$init(self, arg1, arg2);
        return o0;
    }
}
