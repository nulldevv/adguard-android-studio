package lowered.com.fasterxml.jackson.databind.deser.std;

/** ObjectArrayDeserializer.java (com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) */
public final class ObjectArrayDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Class; */
    public Object _elementClass;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _elementDeserializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _elementTypeDeserializer;
    /** [Ljava/lang/Object; */
    public Object[] _emptyValue;
    public boolean _untyped;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, o0, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.ArrayType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) arg1).getContentType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass = o0;
                    o1 = api.java.lang.Object.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._untyped = i0;
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer = arg3;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) arg1).getEmptyArray();
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._emptyValue = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/ObjectArrayDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init$2(arg1, arg4, arg5);
        arg4 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) arg1)._elementClass;
        ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass = arg4;
        iA4 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) arg1)._untyped;
        ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._untyped = iA4;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) arg1)._emptyValue;
        ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._emptyValue = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer = arg3;
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o1, o2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o0);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getContentType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o2, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, arg2, o2);
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o2).forProperty(arg2);
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).withResolved(o2, o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/Object; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).handleNonArray(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    try {
                        o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        o6 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o5 == o6) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o5 != o6) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i5 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o5 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o5).getNullValue(arg2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        if (o2 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o5).deserialize(arg1, arg2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o5).deserializeWithType(arg1, arg2, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i6 = java.lang.reflect.Array.getLength(o1);
                        if (i4 < i6) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    i4 = i3;
                case 15:
                    i6 = i4 + 1;
                case 16:
                    try {
                        ((Object[]) o1)[i4] = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    i4 = i6;
                    block = 3; continue;
                case 18:
                    arg1 = caughtError;
                    i4 = i6;
                    block = 23; continue;
                case 19:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._untyped;
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(o1, i4);
                    block = 22; continue;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(o1, i4, arg1);
                case 22:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).returnObjectBuffer(o0);
                    return arg1;
                case 23:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).bufferedSize();
                    iA2 = iA2 + i4;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o1, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;[Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).handleNonArray(arg1, arg2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + iA2;
                    o0 = new api.java.lang.Object[i0];
                    api.java.lang.System.arraycopy(arg3, i1, o0, i1, iA2);
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    api.java.lang.System.arraycopy(arg1, i1, o0, iA2, iA3);
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart(arg3, i2);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                case 5:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o4 == o5) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o5) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o4 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        if (o3 != null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserialize(arg1, arg2);
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserializeWithType(arg1, arg2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        i5 = java.lang.reflect.Array.getLength(arg3);
                        if (i2 < i5) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    i2 = i1;
                case 17:
                    i5 = i2 + 1;
                case 18:
                    try {
                        ((Object[]) arg3)[i2] = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    i2 = i5;
                    block = 5; continue;
                case 20:
                    arg1 = caughtError;
                    i2 = i5;
                    block = 25; continue;
                case 21:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._untyped;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(arg3, i2);
                    block = 24; continue;
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(arg3, i2, arg1);
                case 24:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).returnObjectBuffer(o0);
                    return arg1;
                case 25:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).bufferedSize();
                    iA2 = iA2 + i2;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserializeFromBase64(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/Byte; */
    public static Object deserializeFromBase64(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getBase64Variant();
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBinaryValue(arg2);
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    arg2 = new api.java.lang.Byte[iA2];
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i1];
                    o2 = api.java.lang.Byte.valueOf(i2);
                    ((Object[]) arg2)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)[Ljava/lang/Object; */
    public static Object deserializeWithType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromArray(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
        return arg1;
    }

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getContentDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
        return o0;
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._emptyValue;
        return arg1;
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/Object; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 9; continue; }
                case 1:
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass;
                    o1 = api.java.lang.Byte.class;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).deserializeFromBase64(arg1, arg2);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    return arg1;
                case 9:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._emptyValue;
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                    block = 16; continue;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    block = 16; continue;
                case 15:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                case 16:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._untyped;
                    i0 = 1;
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    arg2 = new api.java.lang.Object[i0];
                    block = 19; continue;
                case 18:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementClass;
                    arg2 = api.java.lang.reflect.Array.newInstance(arg2, i0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                case 19:
                    i0 = 0;
                    o0 = null;
                    ((Object[]) arg2)[i0] = arg1;
                    return arg2;
            }
        }
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Array;
        return o0;
    }

    /** withDeserializer(Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/std/ObjectArrayDeserializer; */
    public static Object withDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self).withResolved(arg1, arg2, o0, o1);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/ObjectArrayDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    i0 = api.java.util.Objects.$equals(arg4, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    if (arg3 != o0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementDeserializer;
                    if (arg2 != o0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) self)._elementTypeDeserializer;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg2;
                    o4 = arg1;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
