package lowered.com.fasterxml.jackson.databind.ser.std;

/** SqlTimeSerializer.java (com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer) */
public final class SqlTimeSerializer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.sql.Time.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0);
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE_TIME;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitStringFormat(arg1, arg2, o0);
        return;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg1 = "string";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        return arg1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.sql.Time.class);
        ((api.com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/sql/Time;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.java.sql.Time) arg1).$toString();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
        return;
    }
}
