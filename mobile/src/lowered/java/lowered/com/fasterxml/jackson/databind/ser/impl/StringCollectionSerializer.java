package lowered.com.fasterxml.jackson.databind.ser.impl;

/** StringCollectionSerializer.java (com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) */
public final class StringCollectionSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/impl/StringCollectionSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collection.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/StringCollectionSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self).$init(arg1, arg2);
        return;
    }

    /** serializeContents(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.java.util.Collection) arg1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        if (o2 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg2 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, i0);
                case 9:
                    return;
            }
        }
    }

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) arg1).$init(self, arg2);
        return arg1;
    }

    /** acceptContentVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonArrayFormatVisitor;)V */
    public static void acceptContentVisitor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.STRING;
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(o0);
        return;
    }

    /** contentSchema()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object contentSchema(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "string";
        i1 = 1;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(o0, i1);
        return o0;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) self).serialize(arg1, arg2, arg3);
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
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._unwrapSingle;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase) self)._unwrapSingle;
                    o2 = api.java.lang.Boolean.TRUE;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/util/Collection;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer) self).serializeContents(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }
}
