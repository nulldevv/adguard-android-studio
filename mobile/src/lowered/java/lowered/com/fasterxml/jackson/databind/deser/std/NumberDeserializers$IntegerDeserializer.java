package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer) */
public final class NumberDeserializers$IntegerDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$IntegerDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$IntegerDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.$allocate();
        o1 = api.java.lang.Integer.TYPE;
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.$allocate();
        o1 = api.java.lang.Integer.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Integer; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedNumberIntToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 4:
                    o0 = api.java.lang.Integer.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseInteger(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Integer; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedNumberIntToken();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 4:
                    arg3 = api.java.lang.Integer.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseInteger(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer) self).deserializeWithType(arg1, arg2, arg3);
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

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
