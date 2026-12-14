package lowered.com.fasterxml.jackson.databind.ser;

/** com.fasterxml.jackson.databind.ser.PropertyWriter */
public abstract class PropertyWriter {
    public static final long serialVersionUID = 1L;

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void depositSchemaProperty(Object arg1, Object arg2);

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void depositSchemaProperty$(Object arg1, Object arg2);

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public abstract Object getAnnotation(Object arg1);

    /** getContextAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public abstract Object getContextAnnotation(Object arg1);

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object getFullName();

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** serializeAsElement(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeAsElement(Object arg1, Object arg2, Object arg3);

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeAsField(Object arg1, Object arg2, Object arg3);

    /** serializeAsOmittedField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeAsOmittedField(Object arg1, Object arg2, Object arg3);

    /** serializeAsPlaceholder(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeAsPlaceholder(Object arg1, Object arg2, Object arg3);

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getMetadata();
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/PropertyWriter;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init$2(arg1);
        return;
    }

    /** findAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object findAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).getAnnotation(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).getContextAnnotation(arg1);
                case 2:
                    return o0;
            }
        }
    }
}
