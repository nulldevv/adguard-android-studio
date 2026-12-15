package lowered.com.fasterxml.jackson.databind.deser.std;

/** PrimitiveArrayDeserializers.java (com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) */
public final class PrimitiveArrayDeserializers$LongDeser {
    /** Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$LongDeser; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = long[].class;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$LongDeser;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(arg1, arg2, arg3);
        return;
    }

    /** _concat(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _concat(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, long[].class);
        arg2 = bridge.Runtime.cast(arg2, long[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) self)._concat(arg1, arg2);
        return arg1;
    }

    /** _concat([J[J)[J */
    public static Object _concat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = java.lang.reflect.Array.getLength(arg2);
        i2 = i0 + i1;
        arg1 = api.java.util.Arrays.copyOf$8(arg1, i2);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(arg2, i2, arg1, i0, i1);
        return arg1;
    }

    /** _constructEmpty()Ljava/lang/Object; */
    public static Object _constructEmpty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) self)._constructEmpty();
        return o0;
    }

    /** _constructEmpty()[J */
    public static Object _constructEmpty$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new long[i0];
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[J */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, iA2 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).handleNonArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, long[].class);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getArrayBuilders();
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) o0).getLongBuilder();
                    o1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).resetAndStart();
                    o1 = bridge.Runtime.cast(o1, long[].class);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o4 == o5) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                        if (o4 != o5) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o5) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller;
                        if (o4 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                        l4 = 0L;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        l4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        i6 = java.lang.reflect.Array.getLength(o1);
                        if (i3 < i6) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).appendCompletedChunk(o1, i3);
                        o6 = bridge.Runtime.cast(o6, long[].class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    i3 = i2;
                    o1 = o6;
                case 15:
                    i6 = i3 + 1;
                case 16:
                    try {
                        ((long[]) o1)[i3] = l4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    i3 = i6;
                    block = 3; continue;
                case 18:
                    arg1 = caughtError;
                    i3 = i6;
                    block = 20; continue;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).completeAndClearBuffer(o1, i3);
                    arg1 = bridge.Runtime.cast(arg1, long[].class);
                    return arg1;
                case 20:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).bufferedSize();
                    iA2 = iA2 + i3;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o1, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object handleSingleElementUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) self).handleSingleElementUnwrapped(arg1, arg2);
        return arg1;
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[J */
    public static Object handleSingleElementUnwrapped$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long lA1 = 0L;
        lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive(arg1, arg2);
        i0 = 1;
        o0 = new long[i0];
        i1 = 0;
        o1 = null;
        ((long[]) o0)[i1] = lA1;
        return o0;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers; */
    public static Object withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser) o0).$init(self, arg1, arg2);
        return o0;
    }
}
