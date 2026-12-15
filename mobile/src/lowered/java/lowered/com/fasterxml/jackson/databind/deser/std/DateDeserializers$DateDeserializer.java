package lowered.com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java (com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer) */
public final class DateDeserializers$DateDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateDeserializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Date.class;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateDeserializer;Ljava/text/DateFormat;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$init(arg1, arg2, arg3);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$parent$createContextual(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Date; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._parseDate(arg1, arg2);
        return arg1;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = api.java.util.Date.$allocate();
        l0 = 0L;
        ((api.java.util.Date) arg1).$init(l0);
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$parent$logicalType();
        return o0;
    }

    /** withDateFormat(Ljava/text/DateFormat;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateBasedDeserializer; */
    public static Object withDateFormat(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer) self).withDateFormat(arg1, arg2);
        return arg1;
    }

    /** withDateFormat(Ljava/text/DateFormat;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer) o0).$init(self, arg1, arg2);
        return o0;
    }
}
