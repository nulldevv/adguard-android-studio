package lowered.com.fasterxml.jackson.databind.deser.std;

/** EnumMapDeserializer.java (com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) */
public final class EnumMapDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegateDeserializer;
    /** Ljava/lang/Class; */
    public Object _enumClass;
    /** Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public Object _keyDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public Object _propertyBasedCreator;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        i2 = 0;
        o2 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, arg6, o0);
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getKeyType();
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._enumClass = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer = arg5;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/EnumMapDeserializer;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._unwrapSingle;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init$2(arg1, arg5, o0);
        arg5 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) arg1)._enumClass;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._enumClass = arg5;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer = arg4;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._delegateDeserializer = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._propertyBasedCreator = arg1;
        return;
    }

    /** _deserializeUsingProperties(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/EnumMap; */
    public static Object _deserializeUsingProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._propertyBasedCreator;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).startBuilding(arg1, arg2, o1);
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 2:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    block = 5; continue;
                case 4:
                    o3 = o1;
                case 5:
                    if (o3 == null) { block = 27; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o3);
                    if (o5 == null) { block = 12; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).deserialize(arg1, arg2);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).assignParameter(o5, o4);
                    if (i4 == 0) { block = 25; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 9:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.util.EnumMap.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).deserialize(arg1, arg2, o0);
                    return arg1;
                case 11:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 12:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer;
                    o5 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o5).deserializeKey(o3, arg2);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Enum.class);
                    if (o5 != null) { block = 16; continue; }
                case 13:
                    o4 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    i4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o4);
                    if (i4 != 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._enumClass;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getKeyType();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "value not one of declared Enum instance names for %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(arg1, o3, o1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 15:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 25; continue;
                case 16:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o6) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 17:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i4 == 0) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    try {
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o3 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 21:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer;
                        if (o4 != null) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 22:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                        o3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserialize(arg1, arg2);
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 23:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                        o3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o6).deserializeWithType(arg1, arg2, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).bufferMapProperty(o5, o3);
                case 25:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 26:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o3);
                    return o1;
                case 27:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    return arg1;
                case 29:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o3);
                    return o1;
            }
        }
    }

    /** constructMap(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/EnumMap; */
    public static Object constructMap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.EnumMap.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._enumClass;
                    ((api.java.util.EnumMap) arg1).$init(o0);
                    return arg1;
                case 2:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDefault();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).getValueInstantiator();
                        o5 = "no default constructor found";
                        i0 = 0;
                        o0 = null;
                        o6 = new api.java.lang.Object[i0];
                        i4 = 0;
                        o4 = null;
                        o1 = arg1;
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).handleMissingInstantiator(o2, o3, o4, o5, o6);
                        o0 = bridge.Runtime.cast(o0, api.java.util.EnumMap.class);
                        return o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                        o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg1);
                        o0 = bridge.Runtime.cast(o0, api.java.util.EnumMap.class);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return o0;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsMappingException(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getKeyType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findKeyDeserializer(o0, arg2);
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getContentType();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o2, arg2);
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, arg2, o2);
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o2).forProperty(arg2);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).withResolved(o0, o1, o2, arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.EnumMap.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/EnumMap; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._propertyBasedCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._deserializeUsingProperties(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._delegateDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 6:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 7:
                    i1 = 5;
                    if (i0 == i1) { block = 12; continue; }
                case 8:
                    i1 = 6;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).constructMap(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).deserialize(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/EnumMap;)Ljava/util/EnumMap; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer;
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o2 == o3) { block = 6; continue; }
                case 3:
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o2 != o4) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    i4 = 0;
                    o4 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o3, o4, o2);
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 7:
                    if (o2 == null) { block = 23; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer;
                    o3 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o3).deserializeKey(o2, arg2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Enum.class);
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o3 != null) { block = 12; continue; }
                case 9:
                    o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    i3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o3);
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._enumClass;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    o0 = "value not one of declared Enum instance names for %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(arg1, o2, o0, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 21; continue;
                case 12:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o5) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i4 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 14:
                    try {
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        if (o1 != null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 19:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 20:
                    ((api.java.util.EnumMap) arg3).put(o3, o2);
                case 21:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg3, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    return arg1;
                case 23:
                    return arg3;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
        return arg1;
    }

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getContentDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self).constructMap(arg1);
        return arg1;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
        return o0;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Map;
        return o0;
    }

    /** resolve(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDelegate();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getDelegateType(o2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o4 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingDelegate()\', but null for \'getDelegateType()\'";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, o3);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._delegateDeserializer = arg1;
                    block = 11; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingArrayDelegate();
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getArrayDelegateType(o2);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o4 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingArrayDelegate()\', but null for \'getArrayDelegateType()\'";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, o3);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._delegateDeserializer = arg1;
                    block = 11; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateFromObjectWith();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getFromObjectArguments(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueInstantiator;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o2);
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.construct(arg1, o1, o0, i2);
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._propertyBasedCreator = arg1;
                case 11:
                    return;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/std/EnumMapDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._keyDeserializer;
                    if (arg1 != o0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    if (arg4 != o0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueDeserializer;
                    if (arg2 != o0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) self)._valueTypeDeserializer;
                    if (arg3 != o0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
