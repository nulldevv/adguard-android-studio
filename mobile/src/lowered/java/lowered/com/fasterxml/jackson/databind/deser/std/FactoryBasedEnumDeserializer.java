package lowered.com.fasterxml.jackson.databind.deser.std;

/** FactoryBasedEnumDeserializer.java (com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) */
public final class FactoryBasedEnumDeserializer {
    public static final long serialVersionUID = 1L;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _creatorProps;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _deser;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _factory;
    public boolean _hasArgs;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _inputType;
    /** Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public transient Object _propCreator;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/FactoryBasedEnumDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1)._valueClass;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1)._inputType;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._inputType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1)._factory;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1)._hasArgs;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._hasArgs = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._valueInstantiator = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1)._creatorProps;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser = arg2;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._hasArgs = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._inputType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._valueInstantiator = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(arg1);
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory = arg2;
                    iA1 = 1;
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._hasArgs = iA1;
                    arg1 = api.java.lang.String.class;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasRawClass(arg1);
                    iA2 = 0;
                    arg2 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg2;
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._inputType = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._valueInstantiator = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps = arg5;
                    return;
            }
        }
    }

    /** throwOrReturnThrowable(Ljava/lang/Throwable;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Throwable; */
    public static Object throwOrReturnThrowable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    block = 5; continue;
                case 4:
                    iA2 = 1;
                case 5:
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
                case 10:
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 12:
                    return arg1;
            }
        }
    }

    /** _deserializeWithErrorWrapping(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Ljava/lang/Object; */
    public static Object _deserializeWithErrorWrapping(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg3).deserialize(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg3).getName();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self).wrapAndThrow(arg1, o0, arg3, arg2);
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._inputType;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o0, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) o1).$init$2(self, arg1);
                    return o1;
                case 4:
                    return self;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    block = 16; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._hasArgs;
                    if (i0 == 0) { block = 22; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps;
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o0);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory;
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects JSON Object (JsonToken.START_OBJECT), got JsonToken.%s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$2(o0, o2, o1);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._propCreator;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._creatorProps;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled(o2);
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.construct(arg2, o0, o1, i2);
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._propCreator = o0;
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._propCreator;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self).deserializeEnumUsingPropertyBased(arg1, arg2, o0);
                    return arg1;
                case 9:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o2) { block = 15; continue; }
                case 10:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o2) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o2) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    block = 16; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                case 16:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory;
                        o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).callOnWith(o2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    return arg1;
                case 18:
                    o0 = caughtError;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwRootCauseIfIOE(o0);
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    i2 = (o0 instanceof api.java.lang.IllegalArgumentException ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    return o1;
                case 21:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    return arg1;
                case 22:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                case 23:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._factory;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).call();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    return arg1;
                case 25:
                    arg1 = caughtError;
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwRootCauseIfIOE(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o0, o1, arg1);
                    return arg1;
            }
        }
    }

    /** deserializeEnumUsingPropertyBased(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator;)Ljava/lang/Object; */
    public static Object deserializeEnumUsingPropertyBased(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) arg3).startBuilding(arg1, arg2, o0);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 != o2) { block = 8; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) arg3).findCreatorProperty(o1);
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o0).readIdProperty(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o0).assignParameter(o2, o1);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) arg3).build(arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._deser;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self)._valueInstantiator;
        return o0;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Enum;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.FALSE;
        return arg1;
    }

    /** wrapAndThrow(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object wrapAndThrow(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) self).throwOrReturnThrowable(arg1, arg4);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
        throw (Throwable) arg1;
    }
}
