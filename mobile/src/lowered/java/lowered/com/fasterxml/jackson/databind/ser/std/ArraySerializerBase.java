package lowered.com.fasterxml.jackson.databind.ser.std;

/** com.fasterxml.jackson.databind.ser.std.ArraySerializerBase */
public abstract class ArraySerializerBase {
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object _withResolved(Object arg1, Object arg2);

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeContents(Object arg1, Object arg2, Object arg3);

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ArraySerializerBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) arg1)._property;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) arg1)._unwrapSingle;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ArraySerializerBase;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) arg1)._unwrapSingle;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ArraySerializerBase;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(arg1, i0);
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle = arg3;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init$2(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle = arg1;
        return;
    }

    /** _shouldUnwrapSingle(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int _shouldUnwrapSingle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    return iA1;
                case 2:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getFeature(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    i0 = api.java.util.Objects.$equals(arg1, o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._withResolved(arg2, arg1);
                    return arg1;
                case 4:
                    return self;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._shouldUnwrapSingle(arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).hasSingleElement(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }
}
