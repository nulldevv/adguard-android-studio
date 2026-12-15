package lowered.com.fasterxml.jackson.databind.ser.std;

/** IterableSerializer.java (com.fasterxml.jackson.databind.ser.std.IterableSerializer) */
public final class IterableSerializer {

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i5 = 0;
        o1 = api.java.lang.Iterable.class;
        i5 = 0;
        o5 = null;
        o0 = self;
        o2 = arg1;
        i3 = arg2;
        o4 = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/IterableSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.IterableSerializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
        o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
        o5 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
        o0 = o6;
        o1 = self;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** hasSingleElement(Ljava/lang/Iterable;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    ((api.java.util.Iterator) arg1).next();
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Iterable;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.java.lang.Iterable) arg2).iterator();
        iA1 = ((api.java.util.Iterator) arg1).hasNext();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** serialize(Ljava/lang/Iterable;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).hasSingleElement(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
        ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serializeContents(Ljava/lang/Iterable;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 13; continue;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o4 != null) { block = 8; continue; }
                case 5:
                    o4 = ((api.java.lang.Object) o3).$getClass();
                    if (o4 != o1) { block = 7; continue; }
                case 6:
                    o4 = o2;
                    block = 9; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findValueSerializer$2(o4, o1);
                    o1 = o4;
                    block = 6; continue;
                case 8:
                    o5 = o4;
                    o4 = o2;
                    o2 = o5;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o2).serialize(o3, arg2, arg3);
                    block = 12; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o2).serializeWithType(o3, arg2, arg3, o0);
                case 12:
                    o2 = o4;
                case 13:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 != 0) { block = 2; continue; }
                case 14:
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
        ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) self).withResolved(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/IterableSerializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.IterableSerializer.$allocate();
        o0 = o6;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }
}
