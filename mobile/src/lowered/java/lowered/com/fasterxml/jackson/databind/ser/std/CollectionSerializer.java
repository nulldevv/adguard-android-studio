package lowered.com.fasterxml.jackson.databind.ser.std;

/** CollectionSerializer.java (com.fasterxml.jackson.databind.ser.std.CollectionSerializer) */
public final class CollectionSerializer {
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).$init(arg1, arg2, arg3, arg5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        o1 = api.java.util.Collection.class;
        o0 = self;
        o2 = arg1;
        i3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/CollectionSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
        o4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
        o5 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
        o0 = o6;
        o1 = self;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement(Ljava/util/Collection;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.Collection) arg1).size();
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
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/Collection;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.Collection) arg2).isEmpty();
        return iA1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).size();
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
                    ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).serializeContentsUsing(arg1, arg2, arg3, o0);
                    return;
                case 2:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    i3 = 0;
                    o3 = null;
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o0).next();
                        if (o4 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg2 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.java.lang.Object) o4).$getClass();
                        o6 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o1).serializerFor(o5);
                        if (o6 != null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                        i6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).hasGenericTypes();
                        if (i6 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                        o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(o6, o5);
                        o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._findAndAddDynamic(o1, o5, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o6 = o1;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._findAndAddDynamic$2(o1, o5, arg3);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        if (o2 != null) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).serialize(o4, arg2, arg3);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).serializeWithType(o4, arg2, arg3, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        i3 = i3 + 1;
                        i4 = ((api.java.util.Iterator) o0).hasNext();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    if (i4 != 0) { block = 5; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, i3);
                case 21:
                    return;
            }
        }
    }

    /** serializeContentsUsing(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void serializeContentsUsing(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    i2 = 0;
                    o2 = null;
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    if (o3 != null) { block = 5; continue; }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o3 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        if (o1 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serialize(o3, arg2, arg3);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serializeWithType(o3, arg2, arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    i2 = i2 + 1;
                    block = 10; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o3, arg1, i2);
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 != 0) { block = 2; continue; }
                case 11:
                    return;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) self).withResolved(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/CollectionSerializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer.$allocate();
        o0 = o6;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }
}
