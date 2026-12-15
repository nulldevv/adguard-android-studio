package lowered.com.fasterxml.jackson.databind.ser.std;

/** SerializableSerializer.java (com.fasterxml.jackson.databind.ser.std.SerializableSerializer) */
public final class SerializableSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/SerializableSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonSerializable.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectAnyFormat(arg2);
        return;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializable;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonSerializable$Base ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializable$Base.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializable$Base) arg2).isEmpty(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializable.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** serialize(Lcom/fasterxml/jackson/databind/JsonSerializable;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializable) arg1).serialize(arg2, arg3);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializable.class);
        ((api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serializeWithType(Lcom/fasterxml/jackson/databind/JsonSerializable;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializable) arg1).serializeWithType(arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializable.class);
        ((api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }
}
