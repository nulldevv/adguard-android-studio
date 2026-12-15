package lowered.com.fasterxml.jackson.databind.deser.std;

/** PrimitiveArrayDeserializers.java (com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) */
public abstract class PrimitiveArrayDeserializers {
    /** Ljava/lang/Object; */
    public transient Object _emptyValue;
    /** Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public Object _nuller;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** _concat(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object _concat(Object arg1, Object arg2);

    /** _constructEmpty()Ljava/lang/Object; */
    public abstract Object _constructEmpty();

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object handleSingleElementUnwrapped(Object arg1, Object arg2);

    /** withResolved(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers; */
    public abstract Object withResolved(Object arg1, Object arg2);

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1)._valueClass;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._unwrapSingle = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller = arg2;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._unwrapSingle = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller = arg1;
        return;
    }

    /** forType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object forType(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Integer.TYPE;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser.instance;
                    return arg1;
                case 2:
                    o0 = api.java.lang.Long.TYPE;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser.instance;
                    return arg1;
                case 4:
                    o0 = api.java.lang.Byte.TYPE;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ByteDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ByteDeser) arg1).$init();
                    return arg1;
                case 6:
                    o0 = api.java.lang.Short.TYPE;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ShortDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ShortDeser) arg1).$init();
                    return arg1;
                case 8:
                    o0 = api.java.lang.Float.TYPE;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser) arg1).$init();
                    return arg1;
                case 10:
                    o0 = api.java.lang.Double.TYPE;
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$DoubleDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$DoubleDeser) arg1).$init();
                    return arg1;
                case 12:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$BooleanDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$BooleanDeser) arg1).$init();
                    return arg1;
                case 14:
                    o0 = api.java.lang.Character.TYPE;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) arg1).$init();
                    return arg1;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** _failOnNull(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void _failOnNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o0);
        i1 = 0;
        o1 = null;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidNullException.from(arg1, o1, o0);
        throw (Throwable) arg1;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o0, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullStyle(arg1, arg2);
                    o2 = api.com.fasterxml.jackson.annotation.Nulls.SKIP;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.skipper();
                    block = 7; continue;
                case 2:
                    o2 = api.com.fasterxml.jackson.annotation.Nulls.FAIL;
                    if (o1 != o2) { block = 6; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg2 = ((api.java.lang.Class) arg2).getComponentType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForRootValue(arg1);
                    block = 7; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getType();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForProperty(arg2, arg1);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._unwrapSingle;
                    iA2 = api.java.util.Objects.$equals(o0, arg2);
                    if (iA2 == 0) { block = 10; continue; }
                case 8:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller;
                    if (arg1 != arg2) { block = 10; continue; }
                case 9:
                    return self;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).withResolved(arg1, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).deserialize(arg1, arg2);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA2 = api.java.lang.reflect.Array.getLength(arg3);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._concat(arg3, arg1);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromArray(arg1, arg2);
        return arg1;
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._emptyValue;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._constructEmpty();
                    ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._emptyValue = arg1;
                case 2:
                    return arg1;
            }
        }
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 7; continue; }
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).handleSingleElementUnwrapped(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Array;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.TRUE;
        return arg1;
    }
}
