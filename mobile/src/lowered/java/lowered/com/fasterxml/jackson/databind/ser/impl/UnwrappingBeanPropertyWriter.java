package lowered.com.fasterxml.jackson.databind.ser.impl;

/** UnwrappingBeanPropertyWriter.java (com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) */
public final class UnwrappingBeanPropertyWriter {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public Object _nameTransformer;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanPropertyWriter;Lcom/fasterxml/jackson/databind/util/NameTransformer;Lcom/fasterxml/jackson/core/io/SerializedString;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init(arg1, arg3);
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer = arg2;
        return;
    }

    /** _depositSchemaProperty(Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/JsonNode;)V */
    public static void _depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "properties";
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) arg2).get(o0);
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) arg2).fields();
                case 2:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer) o2).transform(o1);
                case 5:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(o1, o0);
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nonTrivialBaseType;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findValueSerializer(arg1, self);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findValueSerializer$2(arg2, self);
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer;
                    i0 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).isUnwrappingSerializer();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0)._nameTransformer;
                    arg3 = api.com.fasterxml.jackson.databind.util.NameTransformer.chainedTransformer(arg3, o0);
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).unwrappingSerializer(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg3).newWith(arg2, arg1);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = arg2;
                    return arg1;
            }
        }
    }

    /** _new(Lcom/fasterxml/jackson/databind/util/NameTransformer;Lcom/fasterxml/jackson/core/io/SerializedString;)Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanPropertyWriter; */
    public static Object _new(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** assignSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void assignSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer;
                    i1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).isUnwrappingSerializer();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o1)._nameTransformer;
                    o0 = api.com.fasterxml.jackson.databind.util.NameTransformer.chainedTransformer(o0, o1);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).unwrappingSerializer(o0);
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$parent$assignSerializer(arg1);
                    return;
            }
        }
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getType();
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findValueSerializer(o0, self);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).unwrappingSerializer(o1);
                    i1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).isUnwrappingSerializer();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1) o1).$init(self, arg2, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getType();
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).acceptJsonFormatVisitor(o1, arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$parent$depositSchemaProperty(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** isUnwrapping()Z */
    public static int isUnwrapping(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** rename(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object rename(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self).rename(arg1);
        return arg1;
    }

    /** rename(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanPropertyWriter; */
    public static Object rename$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).getValue();
        o0 = ((api.com.fasterxml.jackson.databind.util.NameTransformer) arg1).transform(o0);
        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._nameTransformer;
        arg1 = api.com.fasterxml.jackson.databind.util.NameTransformer.chainedTransformer(arg1, o1);
        o1 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
        ((api.com.fasterxml.jackson.core.io.SerializedString) o1).$init(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._new(arg1, o1);
        return arg1;
    }

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).get(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 6; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) self)._findAndAddDynamic(o2, o1, arg3);
                    block = 6; continue;
                case 5:
                    o1 = o3;
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue;
                    if (o2 == null) { block = 12; continue; }
                case 7:
                    o3 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    if (o3 != o2) { block = 10; continue; }
                case 8:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg3, o0);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    return;
                case 10:
                    i2 = ((api.java.lang.Object) o2).$equals(o0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    if (o0 != arg1) { block = 15; continue; }
                case 13:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._handleSelfReference(arg1, arg2, arg3, o1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isUnwrappingSerializer();
                    if (iA1 != 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    block = 20; continue;
                case 19:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg1);
                case 20:
                    return;
            }
        }
    }
}
