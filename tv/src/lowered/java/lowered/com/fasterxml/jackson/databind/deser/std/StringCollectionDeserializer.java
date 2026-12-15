package lowered.com.fasterxml.jackson.databind.deser.std;

/** StringCollectionDeserializer.java (com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) */
public final class StringCollectionDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegateDeserializer;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i6 = 0;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg3;
        o4 = arg2;
        o5 = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, arg5, arg6);
        ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._delegateDeserializer = arg3;
        return;
    }

    /** deserializeUsingCustom(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Ljava/util/Collection; */
    public static Object deserializeUsingCustom(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextTextValue();
                        if (o0 != null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o0 != o1) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        return arg3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o0 != o1) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        block = 0; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o0 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).deserialize(arg1, arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).deserialize(arg1, arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        ((api.java.util.Collection) arg3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    block = 0; continue;
                case 12:
                    iA2 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 7; continue; }
                case 1:
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    iA3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(arg3);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o1 != o2) { block = 11; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 15; continue;
                case 11:
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseString(arg1, arg2);
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    ((api.java.util.Collection) arg3).add(arg1);
                    return arg3;
                case 16:
                    iA2 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getArrayDelegateCreator();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getArrayDelegateType(o2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, arg2);
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getDelegateCreator();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getDelegateType(o2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, arg2);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getContentType();
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o2);
                    if (o2 != null) { block = 10; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o3, arg2);
                    block = 10; continue;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o2, arg2, o3);
                case 10:
                    o3 = api.java.util.Collection.class;
                    o4 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o3, o4);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o2);
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).isDefaultDeserializer(o2);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = o2;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).withResolved(o0, o1, arg1, o3);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Collection.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Collection; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._delegateDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).deserialize(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).handleNonArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self).deserializeUsingCustom(arg1, arg2, arg3, o0);
                    return arg1;
                case 4:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextTextValue();
                        if (o0 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Collection) arg3).add(o0);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o0 != o1) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        return arg3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o0 != o1) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i0 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o0 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseString(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        ((api.java.util.Collection) arg3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    block = 4; continue;
                case 16:
                    iA2 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromArray(arg1, arg2);
        return arg1;
    }

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getContentDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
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
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._delegateDeserializer;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Collection;
        return o0;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/StringCollectionDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    i0 = api.java.util.Objects.$equals(o0, arg4);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    if (o0 != arg3) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueDeserializer;
                    if (o0 != arg2) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._delegateDeserializer;
                    if (o0 != arg1) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) self)._valueInstantiator;
                    o1 = o0;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) o1).$init(o2, o3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }
}
