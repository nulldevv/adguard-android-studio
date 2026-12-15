package lowered.com.fasterxml.jackson.databind.ser.std;

/** StaticListSerializerBase.java (com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) */
public abstract class StaticListSerializerBase {
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object _withResolved(Object arg1, Object arg2);

    /** acceptContentVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonArrayFormatVisitor;)V */
    public abstract void acceptContentVisitor(Object arg1);

    /** contentSchema()Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object contentSchema();

    /** serializeWithType(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public abstract void serializeWithType$(Object arg1, Object arg2, Object arg3, Object arg4);

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/StaticListSerializerBase;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$3(arg1);
        ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._unwrapSingle = arg2;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg1, i0);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._unwrapSingle = arg1;
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).acceptContentVisitor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o2 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findContentSerializer(o2);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o1);
                    block = 5; continue;
                case 4:
                    o1 = o0;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o2);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o2).getFeature(o3);
                    block = 8; continue;
                case 7:
                    o2 = o0;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o1);
                    o3 = api.java.lang.String.class;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer$2(o3, arg2);
                case 10:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).isDefaultSerializer(o1);
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._unwrapSingle;
                    iA1 = api.java.util.Objects.$equals(o2, arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    return self;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._withResolved(arg2, o2);
                    return arg1;
                case 14:
                    arg2 = api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).constructType(o3);
                    i2 = 1;
                    ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) arg2).$init(arg1, i2, o0, o1);
                    return arg2;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg1 = "array";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        arg2 = "items";
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).contentSchema();
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(arg2, o0);
        return arg1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/Collection;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.util.Collection) arg2).size();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }
}
