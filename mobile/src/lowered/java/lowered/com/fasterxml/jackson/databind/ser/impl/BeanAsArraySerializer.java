package lowered.com.fasterxml.jackson.databind.ser.impl;

/** BeanAsArraySerializer.java (com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) */
public final class BeanAsArraySerializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public Object _defaultSerializer;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, o0);
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self)._defaultSerializer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self)._defaultSerializer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self)._defaultSerializer = arg1;
        return;
    }

    /** hasSingleElement(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getActiveView();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                case 4:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 1;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** asArraySerializer()Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object asArraySerializer(Object self) throws Throwable {
        return self;
    }

    /** isUnwrappingSerializer()Z */
    public static int isUnwrappingSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).hasSingleElement(arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).serializeAsArray(arg1, arg2, arg3);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).serializeAsArray(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeAsArray(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "[anySetter]";
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getActiveView();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._filteredProps;
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._props;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    try {
                        i3 = java.lang.reflect.Array.getLength(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (i2 >= i3) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o4 = ((Object[]) o1)[i2];
                        if (o4 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg3 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg2 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o4).serializeAsElement(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.StackOverflowError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 13:
                    o3 = "Infinite recursion (StackOverflowError)";
                    arg2 = api.com.fasterxml.jackson.databind.JsonMappingException.from(arg2, o3, arg3);
                    iA3 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != iA3) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg3 = ((Object[]) o1)[i2];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg3).getName();
                case 16:
                    arg3 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) arg3).$init(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg2).prependPath(arg3);
                    throw (Throwable) arg2;
                case 17:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != i3) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o0 = ((Object[]) o1)[i2];
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).getName();
                case 20:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, o0);
                case 21:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializeWithObjectId(arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._typeIdDef(arg4, arg1, o0);
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).serializeAsArray(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "BeanAsArraySerializer for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** unwrappingSerializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object unwrappingSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self)._defaultSerializer;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).unwrappingSerializer(arg1);
        return arg1;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/ser/impl/BeanAsArraySerializer; */
    public static Object withByNameInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withByNameInclusion$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).withByNameInclusion(arg1, arg2);
        return arg1;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object withFilterId(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self).withFilterId(arg1);
        return arg1;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withFilterId$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
        ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) o0).$init$2(self, o1, arg1);
        return o0;
    }

    /** withObjectIdWriter(Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withObjectIdWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) self)._defaultSerializer;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) o0).withObjectIdWriter(arg1);
        return arg1;
    }

    /** withProperties([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withProperties(Object self, Object arg1, Object arg2) throws Throwable {
        return self;
    }
}
