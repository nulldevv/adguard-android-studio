package lowered.com.fasterxml.jackson.databind.ser;

/** com.fasterxml.jackson.databind.ser.ContainerSerializer */
public abstract class ContainerSerializer {

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public abstract Object _withValueTypeSerializer(Object arg1);

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object getContentSerializer();

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public abstract Object getContentType();

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public abstract boolean hasSingleElement(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/ContainerSerializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg1, i0);
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/Class;Z)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg1, arg2);
        return;
    }

    /** hasContentTypeAnnotation(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Z */
    public static int hasContentTypeAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self)._withValueTypeSerializer(arg1);
                    return arg1;
            }
        }
    }
}
