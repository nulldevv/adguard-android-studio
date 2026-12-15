package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer) */
public final class NumberDeserializers$BooleanDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$BooleanDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$BooleanDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.$allocate();
        o1 = api.java.lang.Boolean.TYPE;
        o2 = api.java.lang.Boolean.FALSE;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.$allocate();
        o1 = api.java.lang.Boolean.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
        o1 = api.java.lang.Boolean.FALSE;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Boolean; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBooleanPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBoolean(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Boolean; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (arg3 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (arg3 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 4:
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBooleanPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBoolean(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer) self).deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getEmptyValue(arg1);
        return arg1;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getNullAccessPattern();
        return o0;
    }
}
