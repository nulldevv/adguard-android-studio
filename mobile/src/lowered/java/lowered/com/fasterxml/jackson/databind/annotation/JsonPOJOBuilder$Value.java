package lowered.com.fasterxml.jackson.databind.annotation;

/** com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value */
public final class JsonPOJOBuilder$Value {
    public String buildMethodName;
    public String withPrefix;

    /** <init>(Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder) arg1).buildMethodName();
        arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder) arg1).withPrefix();
        ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) self).$init(o0, arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) self).buildMethodName = arg1;
        ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) self).withPrefix = arg2;
        return;
    }
}
