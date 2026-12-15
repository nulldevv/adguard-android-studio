package lowered.com.fasterxml.jackson.databind.ser;

/** SerializerFactory.java (com.fasterxml.jackson.databind.ser.SerializerFactory) */
public abstract class SerializerFactory {

    /** createKeySerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object createKeySerializer$(Object arg1, Object arg2, Object arg3);

    /** createSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object createSerializer(Object arg1, Object arg2);

    /** createTypeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public abstract Object createTypeSerializer(Object arg1, Object arg2);

    /** withAdditionalKeySerializers(Lcom/fasterxml/jackson/databind/ser/Serializers;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public abstract Object withAdditionalKeySerializers(Object arg1);

    /** withAdditionalSerializers(Lcom/fasterxml/jackson/databind/ser/Serializers;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public abstract Object withAdditionalSerializers(Object arg1);

    /** withSerializerModifier(Lcom/fasterxml/jackson/databind/ser/BeanSerializerModifier;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public abstract Object withSerializerModifier(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createKeySerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createKeySerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) self).createKeySerializer$2(arg1, arg2, arg3);
        return arg1;
    }
}
