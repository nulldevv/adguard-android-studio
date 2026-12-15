package lowered.com.fasterxml.jackson.databind.deser.std;

/** CollectionDeserializer.java (com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) */
public final class CollectionDeserializer {
    public static final long serialVersionUID = -1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegateDeserializer;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, arg6, arg7);
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._delegateDeserializer = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/CollectionDeserializer;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arg1)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arg1)._valueTypeDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._delegateDeserializer = arg1;
        return;
    }

    /** _deserializeFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object _deserializeFromArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._deserializeWithObjectId(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o2 == o3) { block = 19; continue; }
                case 4:
                    try {
                        o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o2 != o3) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i2 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o2).getNullValue(arg2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        if (o1 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.java.util.Collection) arg3).add(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    block = 3; continue;
                case 14:
                    if (arg2 == null) { block = 18; continue; }
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 18:
                    iA2 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
                case 19:
                    return arg3;
            }
        }
    }

    /** _deserializeFromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/util/Collection; */
    public static Object _deserializeFromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    i0 = ((api.java.lang.String) arg3).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).logicalType();
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(o0, o6, o1);
                    o5 = "empty String (\"\")";
                    o0 = self;
                    o1 = arg2;
                    o3 = o6;
                    o4 = arg3;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o0)._checkCoercionFail(o1, o2, o3, o4, o5);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    o5 = "empty String (\"\")";
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o4 = o6;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o0)._deserializeFromEmptyString(o1, o2, o3, o4, o5);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).createDefaultInstance(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).handleNonArray(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** _deserializeWithObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object _deserializeWithObjectId(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).handleNonArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                    o2 = api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getContentType();
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) o2).$init(o3, arg3);
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o3 == o4) { block = 21; continue; }
                case 4:
                    try {
                        o4 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o3 != o4) { block = 10; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 3; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o3 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o3).getNullValue(arg2);
                        block = 13; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o3 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        if (o1 != null) { block = 12; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 13; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) o2).add(o3);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    block = 3; continue;
                case 15:
                    if (arg2 == null) { block = 19; continue; }
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 19:
                    iA2 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
                case 20:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$CollectionReferringAccumulator) o2).handleUnresolvedReference(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) o3).getRoid();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o3).appendReferring(o4);
                    block = 3; continue;
                case 21:
                    return arg3;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).createContextual(arg1, arg2);
        return arg1;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/deser/std/CollectionDeserializer; */
    public static Object createContextual$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDelegate();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getDelegateType(o1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingDelegate()\', but null for \'getDelegateType()\'";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, o2);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, arg2);
                case 5:
                    o2 = o0;
                    block = 11; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingArrayDelegate();
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getArrayDelegateType(o1);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingArrayDelegate()\', but null for \'getArrayDelegateType()\'";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, o2);
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, arg2);
                    block = 5; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 11:
                    o0 = api.java.util.Collection.class;
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getContentType();
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, arg2);
                case 13:
                    o3 = o0;
                    block = 15; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, arg2, o1);
                    block = 13; continue;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o0).forProperty(arg2);
                case 17:
                    o4 = o0;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o3);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    iA1 = api.java.util.Objects.$equals(o6, arg1);
                    if (iA1 == 0) { block = 24; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    if (o5 != arg1) { block = 24; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._delegateDeserializer;
                    if (o2 != arg1) { block = 24; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    if (o3 != arg1) { block = 24; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                    if (o4 == arg1) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    return self;
                case 24:
                    o1 = self;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) o1).withResolved(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** createDefaultInstance(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Collection; */
    public static Object createDefaultInstance(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Collection.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Collection; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._delegateDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).createDefaultInstance(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._deserializeFromArray(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._deserializeFromString(arg1, arg2, o0);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).createDefaultInstance(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).handleNonArray(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._deserializeFromArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self).handleNonArray(arg1, arg2, arg3);
                    return arg1;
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
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
        return o0;
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                case 6:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o2);
                        if (i2 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        return arg3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        if (o1 != null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    ((api.java.util.Collection) arg3).add(arg1);
                    return arg3;
                case 15:
                    if (arg2 == null) { block = 19; continue; }
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 19:
                    arg2 = api.java.lang.Object.class;
                    iA3 = ((api.java.util.Collection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, iA3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._delegateDeserializer;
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
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Collection;
        return o0;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/CollectionDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        o4 = ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) self)._valueInstantiator;
        o0 = o8;
        o2 = arg2;
        o3 = arg3;
        o5 = arg1;
        o6 = arg4;
        o7 = arg5;
        ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }
}
