package lowered.com.fasterxml.jackson.databind.ser.std;

/** EnumSetSerializer.java (com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) */
public final class EnumSetSerializer {

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = api.java.util.EnumSet.class;
        i3 = 1;
        o0 = self;
        o2 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/EnumSetSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self)._withValueTypeSerializer(arg1);
        return arg1;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/std/EnumSetSerializer; */
    public static Object _withValueTypeSerializer$2(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement(Ljava/util/EnumSet;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.AbstractCollection) arg1).size();
                    i0 = 1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.util.EnumSet.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/EnumSet;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.AbstractCollection) arg2).isEmpty();
        return iA1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/EnumSet;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractCollection) arg1).size();
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
                    o2 = api.java.lang.Boolean.TRUE;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents(Ljava/util/EnumSet;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Enum.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Enum) o1).getDeclaringClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findContentValueSerializer$2(o0, o2);
                case 4:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o1, arg2, arg3);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) self).withResolved(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/EnumSetSerializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer.$allocate();
        o0 = o6;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }
}
