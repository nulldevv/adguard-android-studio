package lowered.com.fasterxml.jackson.databind.ser.impl;

/** IteratorSerializer.java (com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) */
public final class IteratorSerializer {

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i5 = 0;
        o1 = api.java.util.Iterator.class;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        i3 = arg2;
        o4 = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/IteratorSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** _serializeDynamicContents(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void _serializeDynamicContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers;
                case 1:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 12; continue;
                case 3:
                    o3 = ((api.java.lang.Object) o2).$getClass();
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o1).serializerFor(o3);
                    if (o4 != null) { block = 9; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).hasGenericTypes();
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(o4, o3);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._findAndAddDynamic(o1, o3, arg3);
                case 6:
                    o4 = o1;
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._findAndAddDynamic$2(o1, o3, arg3);
                    block = 6; continue;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o2, arg2, arg3);
                    block = 12; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serializeWithType(o2, arg2, arg3, o0);
                case 12:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 != 0) { block = 1; continue; }
                case 13:
                    return;
            }
        }
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
        o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
        o5 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
        o0 = o6;
        o1 = self;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement(Ljava/util/Iterator;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Iterator.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/Iterator;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.Iterator) arg2).hasNext();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).serializeContents(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
        return;
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self)._serializeDynamicContents(arg1, arg2, arg3);
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                case 5:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 10; continue;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o2, arg2, arg3);
                    block = 10; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(o2, arg2, arg3, o1);
                case 10:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 != 0) { block = 5; continue; }
                case 11:
                    return;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/impl/IteratorSerializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer.$allocate();
        o0 = o6;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) self).withResolved(arg1, arg2, arg3, arg4);
        return arg1;
    }
}
