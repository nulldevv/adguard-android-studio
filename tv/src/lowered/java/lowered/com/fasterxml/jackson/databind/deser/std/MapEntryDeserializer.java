package lowered.com.fasterxml.jackson.databind.deser.std;

/** MapEntryDeserializer.java (com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) */
public final class MapEntryDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public Object _keyDeserializer;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init$2(arg1);
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).containedTypeCount();
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer = arg4;
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Missing generic type information for ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/MapEntryDeserializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) arg1)._keyDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) arg1)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) arg1)._valueTypeDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/MapEntryDeserializer;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer = arg4;
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).containedType(i1);
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findKeyDeserializer(o0, arg2);
                    block = 4; continue;
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer) o0).createContextual(arg1, arg2);
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o1);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    i3 = 1;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).containedType(i3);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o2, arg2);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, arg2, o2);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o1).forProperty(arg2);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self).withResolved(o0, o1, arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Map$Entry; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 7; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o1) { block = 7; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == o1) { block = 7; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    return arg1;
                case 7:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i2 = 0;
                    o2 = null;
                    if (o0 == o1) { block = 11; continue; }
                case 8:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    arg1 = "Cannot deserialize a Map.Entry out of empty JSON Object";
                    o0 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    return arg1;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer;
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o0 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o0).deserializeKey(o4, arg2);
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i6 = 0;
                    o6 = null;
                case 12:
                    try {
                        o7 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o5 != o7) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).getNullValue(arg2);
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        if (o3 != null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2);
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    o3 = api.java.util.Map$Entry.class;
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(o1, o3, o4);
                    o1 = o6;
                case 20:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o3 == o4) { block = 25; continue; }
                case 21:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o3 != o0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o0 = "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: \'%s\')";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, o0, arg1);
                    block = 24; continue;
                case 23:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = new api.java.lang.Object[i2];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, arg1, o0);
                case 24:
                    return o6;
                case 25:
                    arg1 = api.java.util.AbstractMap$SimpleEntry.$allocate();
                    ((api.java.util.AbstractMap$SimpleEntry) arg1).$init(o0, o1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map$Entry;)Ljava/util/Map$Entry; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = "Cannot update Map.Entry values";
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
        return arg1;
    }

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getContentDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        i1 = 1;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).containedType(i1);
        return o0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Map;
        return o0;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/std/MapEntryDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._keyDeserializer;
                    if (o0 != arg1) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueDeserializer;
                    if (o0 != arg3) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) self)._valueTypeDeserializer;
                    if (o0 != arg2) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) o0).$init$2(self, arg1, arg3, arg2);
                    return o0;
            }
        }
    }
}
