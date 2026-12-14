package lowered.com.fasterxml.jackson.databind.ser.impl;

/** com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1 */
public final class UnwrappingBeanPropertyWriter$1 {
    /** Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanPropertyWriter; */
    public Object this$0;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor; */
    public Object val$visitor;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanPropertyWriter;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1) self).val$visitor = arg3;
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper$Base) self).$init(arg2);
        return;
    }

    /** expectObjectFormat(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor; */
    public static Object expectObjectFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1) self).val$visitor;
        return arg1;
    }
}
