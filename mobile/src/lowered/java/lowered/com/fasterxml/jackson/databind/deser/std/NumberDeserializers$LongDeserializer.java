package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer) */
public final class NumberDeserializers$LongDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$LongDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$LongDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l2 = 0L;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.$allocate();
        o1 = api.java.lang.Long.TYPE;
        l2 = 0L;
        o2 = api.java.lang.Long.valueOf(l2);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.$allocate();
        o1 = api.java.lang.Long.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        l1 = 0L;
        o1 = api.java.lang.Long.valueOf(l1);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Long; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedNumberIntToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 4:
                    o0 = api.java.lang.Long.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLong(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer) self).deserialize(arg1, arg2);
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
