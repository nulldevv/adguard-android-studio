package lowered.com.fasterxml.jackson.databind.deser.std;

/** PrimitiveArrayDeserializers.java (com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) */
public final class PrimitiveArrayDeserializers$IntDeser {
    /** Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$IntDeser; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = int[].class;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$IntDeser;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(arg1, arg2, arg3);
        return;
    }

    /** _concat(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _concat(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, int[].class);
        arg2 = bridge.Runtime.cast(arg2, int[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) self)._concat(arg1, arg2);
        return arg1;
    }

    /** _concat([I[I)[I */
    public static Object _concat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = java.lang.reflect.Array.getLength(arg2);
        i2 = i0 + i1;
        arg1 = api.java.util.Arrays.copyOf$4(arg1, i2);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(arg2, i2, arg1, i0, i1);
        return arg1;
    }

    /** _constructEmpty()Ljava/lang/Object; */
    public static Object _constructEmpty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) self)._constructEmpty();
        return o0;
    }

    /** _constructEmpty()[I */
    public static Object _constructEmpty$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[I */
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
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getArrayBuilders();
                    o0 = ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) o0).getIntBuilder();
                    o1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).resetAndStart();
                    o1 = bridge.Runtime.cast(o1, int[].class);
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
                        i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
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
                        i4 = i2;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        i5 = java.lang.reflect.Array.getLength(o1);
                        if (i3 < i5) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).appendCompletedChunk(o1, i3);
                        o5 = bridge.Runtime.cast(o5, int[].class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    i3 = i2;
                    o1 = o5;
                case 15:
                    i5 = i3 + 1;
                case 16:
                    try {
                        ((int[]) o1)[i3] = i4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    i3 = i5;
                    block = 3; continue;
                case 18:
                    arg1 = caughtError;
                    i3 = i5;
                    block = 20; continue;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) o0).completeAndClearBuffer(o1, i3);
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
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
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) self).handleSingleElementUnwrapped(arg1, arg2);
        return arg1;
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[I */
    public static Object handleSingleElementUnwrapped$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
        arg1 = new int[] {iA1};
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers; */
    public static Object withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser) o0).$init(self, arg1, arg2);
        return o0;
    }
}
